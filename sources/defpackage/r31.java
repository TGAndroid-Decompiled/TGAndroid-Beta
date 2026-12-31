package defpackage;

import android.animation.ValueAnimator;
import android.content.Context;
import android.os.Bundle;
import android.view.GestureDetector;
import android.view.MotionEvent;
import android.view.View;
import android.widget.FrameLayout;
import java.util.ArrayList;
import java.util.List;
import org.telegram.messenger.Utilities;
import org.telegram.ui.ActionBar.ActionBarPopupWindow$ActionBarPopupWindowLayout;
import org.telegram.ui.ActionBar.e;
public final class r31 extends GestureDetector.SimpleOnGestureListener {
    public final byte a;
    public final Object b;
    public final FrameLayout c;

    public r31(FrameLayout frameLayout, Object obj, byte b) {
        this.a = b;
        this.c = frameLayout;
        this.b = obj;
    }

    public final o91 a(float f, float f2) {
        o91 o91Var;
        n91 n91Var = (n91) this.c;
        if (n91Var.n != null) {
            int i = n91Var.e;
            float measuredWidth = n91Var.getMeasuredWidth() / 7.0f;
            float M = pm.M(52.0f);
            int M2 = pm.M(44.0f) / 2;
            int i2 = 0;
            for (int i3 = 0; i3 < n91Var.d; i3++) {
                float f3 = (measuredWidth / 2.0f) + (i * measuredWidth);
                float M3 = (M / 2.0f) + (i2 * M) + pm.M(44.0f);
                float f4 = M2;
                if (f >= f3 - f4 && f <= f3 + f4 && f2 >= M3 - f4 && f2 <= M3 + f4 && (o91Var = (o91) n91Var.n.get(i3, null)) != null) {
                    return o91Var;
                }
                i++;
                if (i >= 7) {
                    i2++;
                    i = 0;
                }
            }
        }
        return null;
    }

    @Override
    public final boolean onDown(MotionEvent motionEvent) {
        switch (this.a) {
            case 0:
                h31 h31Var = (h31) this.b;
                t21 t21Var = (t21) this.c;
                if (t21Var.s) {
                    return false;
                }
                bn4 bn4Var = h31.IN_OUT_OFFSET_Y;
                t21Var.w = h31Var.c(true);
                t21Var.x = h31Var.c(false);
                return true;
            default:
                return true;
        }
    }

    @Override
    public final boolean onFling(MotionEvent motionEvent, MotionEvent motionEvent2, float f, float f2) {
        boolean z;
        switch (this.a) {
            case 0:
                t21 t21Var = (t21) this.c;
                h31 h31Var = (h31) this.b;
                if (Math.abs(f) <= 2000.0f) {
                    return false;
                }
                if ((f < 0.0f && t21Var.w) || (f > 0.0f && t21Var.x)) {
                    z = true;
                } else {
                    z = false;
                }
                ata ataVar = new ata(h31Var, ata.o, Math.signum(f) * h31Var.getWidth() * 2.0f);
                if (!z) {
                    ataVar.a(new pu3(this) {
                        public final r31 b;

                        {
                            this.b = this;
                        }

                        @Override
                        public final void a(ata ataVar2, boolean z2, float f3, float f4) {
                            byte b = r2;
                            r31 r31Var = this.b;
                            switch (b) {
                                case 0:
                                    ((t21) r31Var.c).H.b();
                                    return;
                                default:
                                    ((t21) r31Var.c).H.b();
                                    return;
                            }
                        }
                    });
                    ataVar.b(new e30(h31Var, (byte) 2));
                }
                ataVar.m.a(1.0f);
                ataVar.m.b(100.0f);
                ataVar.a = f;
                ataVar.h();
                if (z) {
                    ata ataVar2 = new ata((Object) h31Var, (bn4) ata.v, 0.0f);
                    ataVar2.a(new pu3(this) {
                        public final r31 b;

                        {
                            this.b = this;
                        }

                        @Override
                        public final void a(ata ataVar22, boolean z2, float f3, float f4) {
                            byte b = r2;
                            r31 r31Var = this.b;
                            switch (b) {
                                case 0:
                                    ((t21) r31Var.c).H.b();
                                    return;
                                default:
                                    ((t21) r31Var.c).H.b();
                                    return;
                            }
                        }
                    });
                    ataVar2.b(new Object());
                    ataVar.m.a(1.0f);
                    ataVar.m.b(10.0f);
                    ataVar.a = f;
                    ataVar2.h();
                }
                t21Var.s = true;
                return true;
            default:
                return super.onFling(motionEvent, motionEvent2, f, f2);
        }
    }

    @Override
    public final void onLongPress(MotionEvent motionEvent) {
        final o91 a;
        fo5 fo5Var;
        switch (this.a) {
            case 1:
                super.onLongPress(motionEvent);
                n91 n91Var = (n91) this.c;
                q91 q91Var = n91Var.y;
                if (q91Var.i0 == 0 && !pm.S1() && (a = a(motionEvent.getX(), motionEvent.getY())) != null) {
                    try {
                        n91Var.performHapticFeedback(0);
                    } catch (Exception unused) {
                    }
                    Bundle bundle = new Bundle();
                    long j = q91Var.y;
                    if (j > 0) {
                        bundle.putLong("user_id", j);
                    } else {
                        bundle.putLong("chat_id", -j);
                    }
                    bundle.putInt("start_from_date", a.h);
                    bundle.putBoolean("need_remove_previous_same_chat_activity", false);
                    wu1 wu1Var = new wu1(bundle);
                    ActionBarPopupWindow$ActionBarPopupWindowLayout actionBarPopupWindow$ActionBarPopupWindowLayout = new ActionBarPopupWindow$ActionBarPopupWindowLayout(2131232595, 0, q91Var.getResourceProvider(), q91Var.getParentActivity());
                    bwe.h(ave.A8, q91Var.getResourceProvider(), actionBarPopupWindow$ActionBarPopupWindowLayout);
                    c8 c8Var = new c8(q91Var.getParentActivity(), true, false);
                    c8Var.k(rf6.M0(2131748707, null), 2131232239, null);
                    c8Var.setMinimumWidth(160);
                    c8Var.setOnClickListener(new View.OnClickListener(this) {
                        public final r31 b;

                        {
                            this.b = this;
                        }

                        @Override
                        public final void onClick(View view) {
                            fo5 fo5Var2;
                            fo5 fo5Var3;
                            fo5 fo5Var4;
                            fo5 fo5Var5;
                            byte b = r3;
                            o91 o91Var = a;
                            r31 r31Var = this.b;
                            switch (b) {
                                case 0:
                                    q91 q91Var2 = ((n91) r31Var.c).y;
                                    fo5Var2 = ((e) q91Var2).parentLayout;
                                    if (fo5Var2 != null) {
                                        fo5Var3 = ((e) q91Var2).parentLayout;
                                        if (fo5Var3.getFragmentStack().size() >= 3) {
                                            fo5Var4 = ((e) q91Var2).parentLayout;
                                            List fragmentStack = fo5Var4.getFragmentStack();
                                            fo5Var5 = ((e) q91Var2).parentLayout;
                                            e eVar = (e) fragmentStack.get(fo5Var5.getFragmentStack().size() - 3);
                                            if (eVar instanceof wu1) {
                                                pm.i3(new zv0(r31Var, (wu1) eVar, o91Var, (byte) 12), 300L);
                                            }
                                        }
                                    }
                                    q91Var2.finishPreviewFragment();
                                    return;
                                default:
                                    q91 q91Var3 = ((n91) r31Var.c).y;
                                    int i = o91Var.h;
                                    q91Var3.U = i;
                                    q91Var3.T = i;
                                    q91Var3.K = true;
                                    q91Var3.K0();
                                    q91Var3.A0();
                                    q91Var3.finishPreviewFragment();
                                    return;
                            }
                        }
                    });
                    actionBarPopupWindow$ActionBarPopupWindowLayout.addView(c8Var);
                    if (q91Var.h0) {
                        c8 c8Var2 = new c8(q91Var.getParentActivity(), false, false);
                        c8Var2.k(rf6.M0(2131745173, null), 2131232372, null);
                        c8Var2.setMinimumWidth(160);
                        c8Var2.setOnClickListener(new View.OnClickListener(this) {
                            public final r31 b;

                            {
                                this.b = this;
                            }

                            @Override
                            public final void onClick(View view) {
                                fo5 fo5Var2;
                                fo5 fo5Var3;
                                fo5 fo5Var4;
                                fo5 fo5Var5;
                                byte b = r3;
                                o91 o91Var = a;
                                r31 r31Var = this.b;
                                switch (b) {
                                    case 0:
                                        q91 q91Var2 = ((n91) r31Var.c).y;
                                        fo5Var2 = ((e) q91Var2).parentLayout;
                                        if (fo5Var2 != null) {
                                            fo5Var3 = ((e) q91Var2).parentLayout;
                                            if (fo5Var3.getFragmentStack().size() >= 3) {
                                                fo5Var4 = ((e) q91Var2).parentLayout;
                                                List fragmentStack = fo5Var4.getFragmentStack();
                                                fo5Var5 = ((e) q91Var2).parentLayout;
                                                e eVar = (e) fragmentStack.get(fo5Var5.getFragmentStack().size() - 3);
                                                if (eVar instanceof wu1) {
                                                    pm.i3(new zv0(r31Var, (wu1) eVar, o91Var, (byte) 12), 300L);
                                                }
                                            }
                                        }
                                        q91Var2.finishPreviewFragment();
                                        return;
                                    default:
                                        q91 q91Var3 = ((n91) r31Var.c).y;
                                        int i = o91Var.h;
                                        q91Var3.U = i;
                                        q91Var3.T = i;
                                        q91Var3.K = true;
                                        q91Var3.K0();
                                        q91Var3.A0();
                                        q91Var3.finishPreviewFragment();
                                        return;
                                }
                            }
                        });
                        actionBarPopupWindow$ActionBarPopupWindowLayout.addView(c8Var2);
                        c8 c8Var3 = new c8(q91Var.getParentActivity(), false, true);
                        c8Var3.k(rf6.M0(2131752012, null), 2131232123, null);
                        c8Var3.setMinimumWidth(160);
                        c8Var3.setOnClickListener(new View.OnClickListener(this) {
                            public final r31 b;

                            {
                                this.b = this;
                            }

                            @Override
                            public final void onClick(View view) {
                                fo5 fo5Var2;
                                fo5 fo5Var3;
                                fo5 fo5Var4;
                                byte b = r2;
                                r31 r31Var = this.b;
                                switch (b) {
                                    case 0:
                                        q91 q91Var2 = ((n91) r31Var.c).y;
                                        fo5Var2 = ((e) q91Var2).parentLayout;
                                        if (fo5Var2.getFragmentStack().size() >= 3) {
                                            fo5Var3 = ((e) q91Var2).parentLayout;
                                            List fragmentStack = fo5Var3.getFragmentStack();
                                            fo5Var4 = ((e) q91Var2).parentLayout;
                                            e eVar = (e) fragmentStack.get(fo5Var4.getFragmentStack().size() - 3);
                                            if (eVar instanceof wu1) {
                                                sk.q(q91Var2, 1, q91Var2.getMessagesController().b2(Long.valueOf(q91Var2.y)), null, false, new uh2(r31Var, (wu1) eVar, (byte) 12), null);
                                            }
                                        }
                                        q91Var2.finishPreviewFragment();
                                        return;
                                    default:
                                        ((n91) r31Var.c).y.finishPreviewFragment();
                                        return;
                                }
                            }
                        });
                        actionBarPopupWindow$ActionBarPopupWindowLayout.addView(c8Var3);
                    }
                    actionBarPopupWindow$ActionBarPopupWindowLayout.setFitItems(true);
                    q91Var.w = new wb((byte) 5, (Context) this.b, this);
                    q91Var.w.setOnClickListener(new View.OnClickListener(this) {
                        public final r31 b;

                        {
                            this.b = this;
                        }

                        @Override
                        public final void onClick(View view) {
                            fo5 fo5Var2;
                            fo5 fo5Var3;
                            fo5 fo5Var4;
                            byte b = r2;
                            r31 r31Var = this.b;
                            switch (b) {
                                case 0:
                                    q91 q91Var2 = ((n91) r31Var.c).y;
                                    fo5Var2 = ((e) q91Var2).parentLayout;
                                    if (fo5Var2.getFragmentStack().size() >= 3) {
                                        fo5Var3 = ((e) q91Var2).parentLayout;
                                        List fragmentStack = fo5Var3.getFragmentStack();
                                        fo5Var4 = ((e) q91Var2).parentLayout;
                                        e eVar = (e) fragmentStack.get(fo5Var4.getFragmentStack().size() - 3);
                                        if (eVar instanceof wu1) {
                                            sk.q(q91Var2, 1, q91Var2.getMessagesController().b2(Long.valueOf(q91Var2.y)), null, false, new uh2(r31Var, (wu1) eVar, (byte) 12), null);
                                        }
                                    }
                                    q91Var2.finishPreviewFragment();
                                    return;
                                default:
                                    ((n91) r31Var.c).y.finishPreviewFragment();
                                    return;
                            }
                        }
                    });
                    q91Var.w.setVisibility(8);
                    q91Var.w.setFitsSystemWindows(true);
                    fo5Var = ((e) q91Var).parentLayout;
                    fo5Var.getOverlayContainerView().addView(q91Var.w, g2i.c(-1.0f, -1));
                    q91Var.F0();
                    q91Var.presentFragmentAsPreviewWithMenu(wu1Var, actionBarPopupWindow$ActionBarPopupWindowLayout);
                    return;
                }
                return;
            default:
                super.onLongPress(motionEvent);
                return;
        }
    }

    @Override
    public final boolean onScroll(MotionEvent motionEvent, MotionEvent motionEvent2, float f, float f2) {
        switch (this.a) {
            case 0:
                h31 h31Var = (h31) this.b;
                t21 t21Var = (t21) this.c;
                float f3 = t21Var.h + f;
                t21Var.h = f3;
                float f4 = t21Var.n + f2;
                t21Var.n = f4;
                if (Utilities.u(0.0f, 0.0f, f3, f4) > pm.e) {
                    t21Var.r = true;
                }
                if (!t21Var.d) {
                    return false;
                }
                float f5 = t21Var.f - f;
                t21Var.f = f5;
                h31Var.setTranslationX(f5);
                float f6 = t21Var.f;
                int i = (f6 > 0.0f ? 1 : (f6 == 0.0f ? 0 : -1));
                if (i != 0 && ((f6 >= 0.0f || !t21Var.w) && (i <= 0 || !t21Var.x))) {
                    return true;
                }
                h31Var.setAlpha(1.0f - (Math.abs(f6) / h31Var.getWidth()));
                return true;
            default:
                return super.onScroll(motionEvent, motionEvent2, f, f2);
        }
    }

    @Override
    public final boolean onSingleTapUp(MotionEvent motionEvent) {
        fo5 fo5Var;
        fo5 fo5Var2;
        fo5 fo5Var3;
        fo5 fo5Var4;
        fo5 fo5Var5;
        o91 a;
        z77 z77Var;
        g88 g88Var;
        switch (this.a) {
            case 1:
                n91 n91Var = (n91) this.c;
                q91 q91Var = n91Var.y;
                fo5Var = ((e) q91Var).parentLayout;
                if (fo5Var != null) {
                    if (((q91Var.i0 == 1 && n91Var.n != null) || q91Var.j0 != null) && (a = a(motionEvent.getX(), motionEvent.getY())) != null && (z77Var = a.a) != null && (g88Var = q91Var.Q) != null) {
                        if (q91Var.j0 != null) {
                            efb orCreateStoryViewer = q91Var.getOrCreateStoryViewer();
                            Context context = n91Var.getContext();
                            z77 z77Var2 = a.a;
                            e0d e0dVar = z77Var2.l;
                            int j1 = z77Var2.j1();
                            l8b l8bVar = q91Var.j0;
                            jt2 jt2Var = q91Var.k0;
                            orCreateStoryViewer.h = zhf.w0;
                            ArrayList arrayList = new ArrayList();
                            arrayList.add(Long.valueOf(l8bVar.d));
                            orCreateStoryViewer.S0 = j1;
                            orCreateStoryViewer.K(context, e0dVar, arrayList, 0, l8bVar, null, jt2Var, true);
                        } else {
                            int j12 = z77Var.j1();
                            int i = a.c;
                            tla tlaVar = (tla) g88Var.b;
                            kla[] klaVarArr = tlaVar.i1;
                            int i2 = -1;
                            for (int i3 = 0; i3 < klaVarArr[0].a.size(); i3++) {
                                if (((z77) klaVarArr[0].a.get(i3)).j1() == j12) {
                                    i2 = i3;
                                }
                            }
                            wka R = tlaVar.R(0);
                            if (i2 >= 0 && R != null) {
                                tlaVar.w();
                                R.s.g1(i2, 0);
                            } else {
                                tlaVar.C0(0, j12, i, true);
                            }
                            if (R != null) {
                                R.K = j12;
                                R.L = false;
                            }
                            q91Var.finishFragment();
                        }
                    }
                    if (n91Var.n != null) {
                        if (q91Var.K) {
                            o91 a2 = a(motionEvent.getX(), motionEvent.getY());
                            if (a2 != null) {
                                ValueAnimator valueAnimator = q91Var.V;
                                if (valueAnimator != null) {
                                    valueAnimator.cancel();
                                    q91Var.V = null;
                                }
                                int i4 = q91Var.T;
                                if (i4 == 0 && q91Var.U == 0) {
                                    int i5 = a2.h;
                                    q91Var.U = i5;
                                    q91Var.T = i5;
                                } else {
                                    int i6 = a2.h;
                                    int i7 = q91Var.U;
                                    if (i4 == i6) {
                                        if (i7 == i6) {
                                            q91Var.U = 0;
                                            q91Var.T = 0;
                                        } else {
                                            q91Var.T = i7;
                                        }
                                    } else if (i7 == i6) {
                                        q91Var.U = i4;
                                    } else if (i4 == i7) {
                                        if (i6 > i7) {
                                            q91Var.U = i6;
                                        } else {
                                            q91Var.T = i6;
                                        }
                                    } else {
                                        q91Var.U = i6;
                                        q91Var.T = i6;
                                    }
                                }
                                q91Var.K0();
                                q91Var.A0();
                            }
                        } else {
                            o91 a3 = a(motionEvent.getX(), motionEvent.getY());
                            if (a3 != null) {
                                fo5Var2 = ((e) q91Var).parentLayout;
                                if (fo5Var2 != null) {
                                    fo5Var3 = ((e) q91Var).parentLayout;
                                    if (fo5Var3.getFragmentStack().size() >= 2) {
                                        fo5Var4 = ((e) q91Var).parentLayout;
                                        List fragmentStack = fo5Var4.getFragmentStack();
                                        fo5Var5 = ((e) q91Var).parentLayout;
                                        e eVar = (e) fragmentStack.get(fo5Var5.getFragmentStack().size() - 2);
                                        if (eVar instanceof wu1) {
                                            q91Var.finishFragment();
                                            ((wu1) eVar).w8(a3.h);
                                        }
                                    }
                                }
                            }
                            if (a3 != null && q91Var.R != null) {
                                q91Var.finishFragment();
                                q91Var.R.w8(a3.h);
                            }
                        }
                    }
                }
                return false;
            default:
                return super.onSingleTapUp(motionEvent);
        }
    }
}
