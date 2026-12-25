package defpackage;

import android.animation.ValueAnimator;
import android.content.Context;
import android.os.Bundle;
import android.view.GestureDetector;
import android.view.MotionEvent;
import android.view.View;
import java.util.ArrayList;
import java.util.List;
import org.telegram.tgnet.tl.TL_stories;
import org.telegram.ui.ActionBar.ActionBarPopupWindow$ActionBarPopupWindowLayout;
import org.telegram.ui.ActionBar.e;
public final class hb1 extends GestureDetector.SimpleOnGestureListener {
    public final Context a;
    public final jb1 b;

    public hb1(jb1 jb1Var, Context context) {
        this.b = jb1Var;
        this.a = context;
    }

    public final kb1 a(float f, float f2) {
        kb1 kb1Var;
        jb1 jb1Var = this.b;
        if (jb1Var.n != null) {
            int i = jb1Var.e;
            float measuredWidth = jb1Var.getMeasuredWidth() / 7.0f;
            float M = cn.M(52.0f);
            int M2 = cn.M(44.0f) / 2;
            int i2 = 0;
            for (int i3 = 0; i3 < jb1Var.d; i3++) {
                float f3 = (measuredWidth / 2.0f) + (i * measuredWidth);
                float M3 = (M / 2.0f) + (i2 * M) + cn.M(44.0f);
                float f4 = M2;
                if (f >= f3 - f4 && f <= f3 + f4 && f2 >= M3 - f4 && f2 <= M3 + f4 && (kb1Var = (kb1) jb1Var.n.get(i3, null)) != null) {
                    return kb1Var;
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
        return true;
    }

    @Override
    public final void onLongPress(MotionEvent motionEvent) {
        final kb1 a;
        super.onLongPress(motionEvent);
        jb1 jb1Var = this.b;
        mb1 mb1Var = jb1Var.y;
        if (mb1Var.i0 == 0 && !cn.S1() && (a = a(motionEvent.getX(), motionEvent.getY())) != null) {
            try {
                jb1Var.performHapticFeedback(0);
            } catch (Exception unused) {
            }
            Bundle bundle = new Bundle();
            long j = mb1Var.y;
            if (j > 0) {
                bundle.putLong("user_id", j);
            } else {
                bundle.putLong("chat_id", -j);
            }
            bundle.putInt("start_from_date", a.h);
            bundle.putBoolean("need_remove_previous_same_chat_activity", false);
            wx1 wx1Var = new wx1(bundle);
            ActionBarPopupWindow$ActionBarPopupWindowLayout actionBarPopupWindow$ActionBarPopupWindowLayout = new ActionBarPopupWindow$ActionBarPopupWindowLayout(2131232595, 0, mb1Var.getResourceProvider(), mb1Var.getParentActivity());
            f8c.h(d7c.A8, mb1Var.getResourceProvider(), actionBarPopupWindow$ActionBarPopupWindowLayout);
            c8 c8Var = new c8(mb1Var.getParentActivity(), true, false);
            c8Var.k(uo6.M0(2131748707, null), 2131232239, null);
            c8Var.setMinimumWidth(160);
            c8Var.setOnClickListener(new View.OnClickListener(this) {
                public final hb1 b;

                {
                    this.b = this;
                }

                @Override
                public final void onClick(View view) {
                    dx5 dx5Var;
                    dx5 dx5Var2;
                    dx5 dx5Var3;
                    dx5 dx5Var4;
                    byte b = r3;
                    kb1 kb1Var = a;
                    hb1 hb1Var = this.b;
                    switch (b) {
                        case 0:
                            mb1 mb1Var2 = hb1Var.b.y;
                            dx5Var = ((e) mb1Var2).parentLayout;
                            if (dx5Var != null) {
                                dx5Var2 = ((e) mb1Var2).parentLayout;
                                if (dx5Var2.getFragmentStack().size() >= 3) {
                                    dx5Var3 = ((e) mb1Var2).parentLayout;
                                    List fragmentStack = dx5Var3.getFragmentStack();
                                    dx5Var4 = ((e) mb1Var2).parentLayout;
                                    e eVar = (e) fragmentStack.get(dx5Var4.getFragmentStack().size() - 3);
                                    if (eVar instanceof wx1) {
                                        cn.h3(new jy0(hb1Var, (wx1) eVar, kb1Var, (byte) 11), 300L);
                                    }
                                }
                            }
                            mb1Var2.finishPreviewFragment();
                            return;
                        default:
                            mb1 mb1Var3 = hb1Var.b.y;
                            int i = kb1Var.h;
                            mb1Var3.U = i;
                            mb1Var3.T = i;
                            mb1Var3.K = true;
                            mb1Var3.K0();
                            mb1Var3.B0();
                            mb1Var3.finishPreviewFragment();
                            return;
                    }
                }
            });
            actionBarPopupWindow$ActionBarPopupWindowLayout.addView(c8Var);
            if (mb1Var.h0) {
                c8 c8Var2 = new c8(mb1Var.getParentActivity(), false, false);
                c8Var2.k(uo6.M0(2131745206, null), 2131232372, null);
                c8Var2.setMinimumWidth(160);
                c8Var2.setOnClickListener(new View.OnClickListener(this) {
                    public final hb1 b;

                    {
                        this.b = this;
                    }

                    @Override
                    public final void onClick(View view) {
                        dx5 dx5Var;
                        dx5 dx5Var2;
                        dx5 dx5Var3;
                        dx5 dx5Var4;
                        byte b = r3;
                        kb1 kb1Var = a;
                        hb1 hb1Var = this.b;
                        switch (b) {
                            case 0:
                                mb1 mb1Var2 = hb1Var.b.y;
                                dx5Var = ((e) mb1Var2).parentLayout;
                                if (dx5Var != null) {
                                    dx5Var2 = ((e) mb1Var2).parentLayout;
                                    if (dx5Var2.getFragmentStack().size() >= 3) {
                                        dx5Var3 = ((e) mb1Var2).parentLayout;
                                        List fragmentStack = dx5Var3.getFragmentStack();
                                        dx5Var4 = ((e) mb1Var2).parentLayout;
                                        e eVar = (e) fragmentStack.get(dx5Var4.getFragmentStack().size() - 3);
                                        if (eVar instanceof wx1) {
                                            cn.h3(new jy0(hb1Var, (wx1) eVar, kb1Var, (byte) 11), 300L);
                                        }
                                    }
                                }
                                mb1Var2.finishPreviewFragment();
                                return;
                            default:
                                mb1 mb1Var3 = hb1Var.b.y;
                                int i = kb1Var.h;
                                mb1Var3.U = i;
                                mb1Var3.T = i;
                                mb1Var3.K = true;
                                mb1Var3.K0();
                                mb1Var3.B0();
                                mb1Var3.finishPreviewFragment();
                                return;
                        }
                    }
                });
                actionBarPopupWindow$ActionBarPopupWindowLayout.addView(c8Var2);
                c8 c8Var3 = new c8(mb1Var.getParentActivity(), false, true);
                c8Var3.k(uo6.M0(2131752012, null), 2131232123, null);
                c8Var3.setMinimumWidth(160);
                c8Var3.setOnClickListener(new View.OnClickListener(this) {
                    public final hb1 b;

                    {
                        this.b = this;
                    }

                    @Override
                    public final void onClick(View view) {
                        dx5 dx5Var;
                        dx5 dx5Var2;
                        dx5 dx5Var3;
                        byte b = r2;
                        hb1 hb1Var = this.b;
                        switch (b) {
                            case 0:
                                mb1 mb1Var2 = hb1Var.b.y;
                                dx5Var = ((e) mb1Var2).parentLayout;
                                if (dx5Var.getFragmentStack().size() >= 3) {
                                    dx5Var2 = ((e) mb1Var2).parentLayout;
                                    List fragmentStack = dx5Var2.getFragmentStack();
                                    dx5Var3 = ((e) mb1Var2).parentLayout;
                                    e eVar = (e) fragmentStack.get(dx5Var3.getFragmentStack().size() - 3);
                                    if (eVar instanceof wx1) {
                                        el.q(mb1Var2, 1, mb1Var2.getMessagesController().b2(Long.valueOf(mb1Var2.y)), null, false, new zl2(hb1Var, (wx1) eVar, (byte) 12), null);
                                    }
                                }
                                mb1Var2.finishPreviewFragment();
                                return;
                            default:
                                hb1Var.b.y.finishPreviewFragment();
                                return;
                        }
                    }
                });
                actionBarPopupWindow$ActionBarPopupWindowLayout.addView(c8Var3);
            }
            actionBarPopupWindow$ActionBarPopupWindowLayout.setFitItems(true);
            mb1Var.w = new wb((byte) 4, this.a, this);
            mb1Var.w.setOnClickListener(new View.OnClickListener(this) {
                public final hb1 b;

                {
                    this.b = this;
                }

                @Override
                public final void onClick(View view) {
                    dx5 dx5Var;
                    dx5 dx5Var2;
                    dx5 dx5Var3;
                    byte b = r2;
                    hb1 hb1Var = this.b;
                    switch (b) {
                        case 0:
                            mb1 mb1Var2 = hb1Var.b.y;
                            dx5Var = ((e) mb1Var2).parentLayout;
                            if (dx5Var.getFragmentStack().size() >= 3) {
                                dx5Var2 = ((e) mb1Var2).parentLayout;
                                List fragmentStack = dx5Var2.getFragmentStack();
                                dx5Var3 = ((e) mb1Var2).parentLayout;
                                e eVar = (e) fragmentStack.get(dx5Var3.getFragmentStack().size() - 3);
                                if (eVar instanceof wx1) {
                                    el.q(mb1Var2, 1, mb1Var2.getMessagesController().b2(Long.valueOf(mb1Var2.y)), null, false, new zl2(hb1Var, (wx1) eVar, (byte) 12), null);
                                }
                            }
                            mb1Var2.finishPreviewFragment();
                            return;
                        default:
                            hb1Var.b.y.finishPreviewFragment();
                            return;
                    }
                }
            });
            mb1Var.w.setVisibility(8);
            mb1Var.w.setFitsSystemWindows(true);
            mb1.y0(mb1Var).getOverlayContainerView().addView(mb1Var.w, eff.c(-1.0f, -1));
            mb1Var.G0();
            mb1Var.presentFragmentAsPreviewWithMenu(wx1Var, actionBarPopupWindow$ActionBarPopupWindowLayout);
        }
    }

    @Override
    public final boolean onSingleTapUp(MotionEvent motionEvent) {
        kb1 a;
        qh7 qh7Var;
        r29 r29Var;
        jb1 jb1Var = this.b;
        mb1 mb1Var = jb1Var.y;
        if (mb1.s0(mb1Var) != null) {
            if (((mb1Var.i0 == 1 && jb1Var.n != null) || mb1Var.j0 != null) && (a = a(motionEvent.getX(), motionEvent.getY())) != null && (qh7Var = a.a) != null && (r29Var = mb1Var.Q) != null) {
                if (mb1Var.j0 != null) {
                    nvb orCreateStoryViewer = mb1Var.getOrCreateStoryViewer();
                    Context context = jb1Var.getContext();
                    qh7 qh7Var2 = a.a;
                    TL_stories.StoryItem storyItem = qh7Var2.l;
                    int i1 = qh7Var2.i1();
                    nob nobVar = mb1Var.j0;
                    wvd wvdVar = mb1Var.k0;
                    orCreateStoryViewer.h = yuc.w0;
                    ArrayList arrayList = new ArrayList();
                    arrayList.add(Long.valueOf(nobVar.d));
                    orCreateStoryViewer.S0 = i1;
                    orCreateStoryViewer.K(context, storyItem, arrayList, 0, nobVar, null, wvdVar, true);
                } else {
                    int i12 = qh7Var.i1();
                    int i = a.c;
                    a1b a1bVar = (a1b) r29Var.b;
                    p0b[] p0bVarArr = a1bVar.i1;
                    int i2 = -1;
                    for (int i3 = 0; i3 < p0bVarArr[0].a.size(); i3++) {
                        if (((qh7) p0bVarArr[0].a.get(i3)).i1() == i12) {
                            i2 = i3;
                        }
                    }
                    wza Q = a1bVar.Q(0);
                    if (i2 >= 0 && Q != null) {
                        a1bVar.w();
                        Q.s.g1(i2, 0);
                    } else {
                        a1bVar.B0(0, i12, i, true);
                    }
                    if (Q != null) {
                        Q.K = i12;
                        Q.L = false;
                    }
                    mb1Var.finishFragment();
                }
            }
            if (jb1Var.n != null) {
                if (mb1Var.K) {
                    kb1 a2 = a(motionEvent.getX(), motionEvent.getY());
                    if (a2 != null) {
                        ValueAnimator valueAnimator = mb1Var.V;
                        if (valueAnimator != null) {
                            valueAnimator.cancel();
                            mb1Var.V = null;
                        }
                        int i4 = mb1Var.T;
                        if (i4 == 0 && mb1Var.U == 0) {
                            int i5 = a2.h;
                            mb1Var.U = i5;
                            mb1Var.T = i5;
                        } else {
                            int i6 = a2.h;
                            int i7 = mb1Var.U;
                            if (i4 == i6) {
                                if (i7 == i6) {
                                    mb1Var.U = 0;
                                    mb1Var.T = 0;
                                } else {
                                    mb1Var.T = i7;
                                }
                            } else if (i7 == i6) {
                                mb1Var.U = i4;
                            } else if (i4 == i7) {
                                if (i6 > i7) {
                                    mb1Var.U = i6;
                                } else {
                                    mb1Var.T = i6;
                                }
                            } else {
                                mb1Var.U = i6;
                                mb1Var.T = i6;
                            }
                        }
                        mb1Var.K0();
                        mb1Var.B0();
                        return false;
                    }
                } else {
                    kb1 a3 = a(motionEvent.getX(), motionEvent.getY());
                    if (a3 != null && mb1.t0(mb1Var) != null && mb1.v0(mb1Var).getFragmentStack().size() >= 2) {
                        e eVar = (e) mb1.x0(mb1Var).getFragmentStack().get(mb1.w0(mb1Var).getFragmentStack().size() - 2);
                        if (eVar instanceof wx1) {
                            mb1Var.finishFragment();
                            ((wx1) eVar).t8(a3.h);
                            return false;
                        }
                    } else if (a3 != null && mb1Var.R != null) {
                        mb1Var.finishFragment();
                        mb1Var.R.t8(a3.h);
                    }
                }
            }
        }
        return false;
    }
}
