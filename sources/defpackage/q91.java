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
public final class q91 extends GestureDetector.SimpleOnGestureListener {
    public final Context a;
    public final s91 b;

    public q91(s91 s91Var, Context context) {
        this.b = s91Var;
        this.a = context;
    }

    public final t91 a(float f, float f2) {
        t91 t91Var;
        s91 s91Var = this.b;
        if (s91Var.n != null) {
            int i = s91Var.e;
            float measuredWidth = s91Var.getMeasuredWidth() / 7.0f;
            float M = bm.M(52.0f);
            int M2 = bm.M(44.0f) / 2;
            int i2 = 0;
            for (int i3 = 0; i3 < s91Var.d; i3++) {
                float f3 = (measuredWidth / 2.0f) + (i * measuredWidth);
                float M3 = (M / 2.0f) + (i2 * M) + bm.M(44.0f);
                float f4 = M2;
                if (f >= f3 - f4 && f <= f3 + f4 && f2 >= M3 - f4 && f2 <= M3 + f4 && (t91Var = (t91) s91Var.n.get(i3, null)) != null) {
                    return t91Var;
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
        final t91 a;
        super.onLongPress(motionEvent);
        s91 s91Var = this.b;
        v91 v91Var = s91Var.y;
        if (v91Var.f0 == 0 && !bm.R1() && (a = a(motionEvent.getX(), motionEvent.getY())) != null) {
            try {
                s91Var.performHapticFeedback(0);
            } catch (Exception unused) {
            }
            Bundle bundle = new Bundle();
            long j = v91Var.y;
            if (j > 0) {
                bundle.putLong("user_id", j);
            } else {
                bundle.putLong("chat_id", -j);
            }
            bundle.putInt("start_from_date", a.h);
            bundle.putBoolean("need_remove_previous_same_chat_activity", false);
            kw1 kw1Var = new kw1(bundle);
            ActionBarPopupWindow$ActionBarPopupWindowLayout actionBarPopupWindow$ActionBarPopupWindowLayout = new ActionBarPopupWindow$ActionBarPopupWindowLayout(2131232590, 0, v91Var.getResourceProvider(), v91Var.getParentActivity());
            lxb.h(nwb.G8, v91Var.getResourceProvider(), actionBarPopupWindow$ActionBarPopupWindowLayout);
            c8 c8Var = new c8(v91Var.getParentActivity(), true, false);
            c8Var.k(kh6.M0(2131748803, null), 2131232234, null);
            c8Var.setMinimumWidth(160);
            c8Var.setOnClickListener(new View.OnClickListener(this) {
                public final q91 b;

                {
                    this.b = this;
                }

                @Override
                public final void onClick(View view) {
                    jq5 jq5Var;
                    jq5 jq5Var2;
                    jq5 jq5Var3;
                    jq5 jq5Var4;
                    byte b = r3;
                    t91 t91Var = a;
                    q91 q91Var = this.b;
                    switch (b) {
                        case 0:
                            v91 v91Var2 = q91Var.b.y;
                            jq5Var = ((e) v91Var2).parentLayout;
                            if (jq5Var != null) {
                                jq5Var2 = ((e) v91Var2).parentLayout;
                                if (jq5Var2.getFragmentStack().size() >= 3) {
                                    jq5Var3 = ((e) v91Var2).parentLayout;
                                    List fragmentStack = jq5Var3.getFragmentStack();
                                    jq5Var4 = ((e) v91Var2).parentLayout;
                                    e eVar = (e) fragmentStack.get(jq5Var4.getFragmentStack().size() - 3);
                                    if (eVar instanceof kw1) {
                                        bm.g3(new cw0(q91Var, (kw1) eVar, t91Var, (byte) 12), 300L);
                                    }
                                }
                            }
                            v91Var2.finishPreviewFragment();
                            return;
                        default:
                            v91 v91Var3 = q91Var.b.y;
                            int i = t91Var.h;
                            v91Var3.R = i;
                            v91Var3.Q = i;
                            v91Var3.H = true;
                            v91Var3.C0();
                            v91Var3.t0();
                            v91Var3.finishPreviewFragment();
                            return;
                    }
                }
            });
            actionBarPopupWindow$ActionBarPopupWindowLayout.addView(c8Var);
            if (v91Var.e0) {
                c8 c8Var2 = new c8(v91Var.getParentActivity(), false, false);
                c8Var2.k(kh6.M0(2131745314, null), 2131232367, null);
                c8Var2.setMinimumWidth(160);
                c8Var2.setOnClickListener(new View.OnClickListener(this) {
                    public final q91 b;

                    {
                        this.b = this;
                    }

                    @Override
                    public final void onClick(View view) {
                        jq5 jq5Var;
                        jq5 jq5Var2;
                        jq5 jq5Var3;
                        jq5 jq5Var4;
                        byte b = r3;
                        t91 t91Var = a;
                        q91 q91Var = this.b;
                        switch (b) {
                            case 0:
                                v91 v91Var2 = q91Var.b.y;
                                jq5Var = ((e) v91Var2).parentLayout;
                                if (jq5Var != null) {
                                    jq5Var2 = ((e) v91Var2).parentLayout;
                                    if (jq5Var2.getFragmentStack().size() >= 3) {
                                        jq5Var3 = ((e) v91Var2).parentLayout;
                                        List fragmentStack = jq5Var3.getFragmentStack();
                                        jq5Var4 = ((e) v91Var2).parentLayout;
                                        e eVar = (e) fragmentStack.get(jq5Var4.getFragmentStack().size() - 3);
                                        if (eVar instanceof kw1) {
                                            bm.g3(new cw0(q91Var, (kw1) eVar, t91Var, (byte) 12), 300L);
                                        }
                                    }
                                }
                                v91Var2.finishPreviewFragment();
                                return;
                            default:
                                v91 v91Var3 = q91Var.b.y;
                                int i = t91Var.h;
                                v91Var3.R = i;
                                v91Var3.Q = i;
                                v91Var3.H = true;
                                v91Var3.C0();
                                v91Var3.t0();
                                v91Var3.finishPreviewFragment();
                                return;
                        }
                    }
                });
                actionBarPopupWindow$ActionBarPopupWindowLayout.addView(c8Var2);
                c8 c8Var3 = new c8(v91Var.getParentActivity(), false, true);
                c8Var3.k(kh6.M0(2131752047, null), 2131232118, null);
                c8Var3.setMinimumWidth(160);
                c8Var3.setOnClickListener(new View.OnClickListener(this) {
                    public final q91 b;

                    {
                        this.b = this;
                    }

                    @Override
                    public final void onClick(View view) {
                        jq5 jq5Var;
                        jq5 jq5Var2;
                        jq5 jq5Var3;
                        byte b = r2;
                        q91 q91Var = this.b;
                        switch (b) {
                            case 0:
                                v91 v91Var2 = q91Var.b.y;
                                jq5Var = ((e) v91Var2).parentLayout;
                                if (jq5Var.getFragmentStack().size() >= 3) {
                                    jq5Var2 = ((e) v91Var2).parentLayout;
                                    List fragmentStack = jq5Var2.getFragmentStack();
                                    jq5Var3 = ((e) v91Var2).parentLayout;
                                    e eVar = (e) fragmentStack.get(jq5Var3.getFragmentStack().size() - 3);
                                    if (eVar instanceof kw1) {
                                        dk.q(v91Var2, 1, v91Var2.getMessagesController().X1(Long.valueOf(v91Var2.y)), null, false, new jj2(q91Var, (kw1) eVar, false, (byte) 12), null);
                                    }
                                }
                                v91Var2.finishPreviewFragment();
                                return;
                            default:
                                q91Var.b.y.finishPreviewFragment();
                                return;
                        }
                    }
                });
                actionBarPopupWindow$ActionBarPopupWindowLayout.addView(c8Var3);
            }
            actionBarPopupWindow$ActionBarPopupWindowLayout.setFitItems(true);
            v91Var.w = new wb((byte) 4, this.a, this);
            v91Var.w.setOnClickListener(new View.OnClickListener(this) {
                public final q91 b;

                {
                    this.b = this;
                }

                @Override
                public final void onClick(View view) {
                    jq5 jq5Var;
                    jq5 jq5Var2;
                    jq5 jq5Var3;
                    byte b = r2;
                    q91 q91Var = this.b;
                    switch (b) {
                        case 0:
                            v91 v91Var2 = q91Var.b.y;
                            jq5Var = ((e) v91Var2).parentLayout;
                            if (jq5Var.getFragmentStack().size() >= 3) {
                                jq5Var2 = ((e) v91Var2).parentLayout;
                                List fragmentStack = jq5Var2.getFragmentStack();
                                jq5Var3 = ((e) v91Var2).parentLayout;
                                e eVar = (e) fragmentStack.get(jq5Var3.getFragmentStack().size() - 3);
                                if (eVar instanceof kw1) {
                                    dk.q(v91Var2, 1, v91Var2.getMessagesController().X1(Long.valueOf(v91Var2.y)), null, false, new jj2(q91Var, (kw1) eVar, false, (byte) 12), null);
                                }
                            }
                            v91Var2.finishPreviewFragment();
                            return;
                        default:
                            q91Var.b.y.finishPreviewFragment();
                            return;
                    }
                }
            });
            v91Var.w.setVisibility(8);
            v91Var.w.setFitsSystemWindows(true);
            v91.q0(v91Var).getOverlayContainerView().addView(v91Var.w, k1f.c(-1.0f, -1));
            v91Var.y0();
            v91Var.presentFragmentAsPreviewWithMenu(kw1Var, actionBarPopupWindow$ActionBarPopupWindowLayout);
        }
    }

    @Override
    public final boolean onSingleTapUp(MotionEvent motionEvent) {
        t91 a;
        pa7 pa7Var;
        n19 n19Var;
        s91 s91Var = this.b;
        v91 v91Var = s91Var.y;
        if (v91.l0(v91Var) != null) {
            if (((v91Var.f0 == 1 && s91Var.n != null) || v91Var.g0 != null) && (a = a(motionEvent.getX(), motionEvent.getY())) != null && (pa7Var = a.a) != null && (n19Var = v91Var.N) != null) {
                if (v91Var.g0 != null) {
                    zkb orCreateStoryViewer = v91Var.getOrCreateStoryViewer();
                    Context context = s91Var.getContext();
                    pa7 pa7Var2 = a.a;
                    TL_stories.StoryItem storyItem = pa7Var2.l;
                    int f1 = pa7Var2.f1();
                    keb kebVar = v91Var.g0;
                    oo6 oo6Var = v91Var.h0;
                    orCreateStoryViewer.h = njc.t0;
                    ArrayList arrayList = new ArrayList();
                    arrayList.add(Long.valueOf(kebVar.d));
                    orCreateStoryViewer.P0 = f1;
                    orCreateStoryViewer.K(context, storyItem, arrayList, 0, kebVar, null, oo6Var, true);
                } else {
                    int f12 = pa7Var.f1();
                    int i = a.c;
                    kra kraVar = (kra) n19Var.b;
                    zqa[] zqaVarArr = kraVar.w1;
                    int i2 = -1;
                    for (int i3 = 0; i3 < zqaVarArr[0].a.size(); i3++) {
                        if (((pa7) zqaVarArr[0].a.get(i3)).f1() == f12) {
                            i2 = i3;
                        }
                    }
                    eqa R = kraVar.R(0);
                    if (i2 >= 0 && R != null) {
                        R.x.g1(i2, 0);
                    } else {
                        kraVar.z0(0, f12, i, true);
                    }
                    if (R != null) {
                        R.J = f12;
                        R.K = false;
                    }
                    v91Var.finishFragment();
                }
            }
            if (s91Var.n != null) {
                if (v91Var.H) {
                    t91 a2 = a(motionEvent.getX(), motionEvent.getY());
                    if (a2 != null) {
                        ValueAnimator valueAnimator = v91Var.S;
                        if (valueAnimator != null) {
                            valueAnimator.cancel();
                            v91Var.S = null;
                        }
                        int i4 = v91Var.Q;
                        if (i4 == 0 && v91Var.R == 0) {
                            int i5 = a2.h;
                            v91Var.R = i5;
                            v91Var.Q = i5;
                        } else {
                            int i6 = a2.h;
                            int i7 = v91Var.R;
                            if (i4 == i6) {
                                if (i7 == i6) {
                                    v91Var.R = 0;
                                    v91Var.Q = 0;
                                } else {
                                    v91Var.Q = i7;
                                }
                            } else if (i7 == i6) {
                                v91Var.R = i4;
                            } else if (i4 == i7) {
                                if (i6 > i7) {
                                    v91Var.R = i6;
                                } else {
                                    v91Var.Q = i6;
                                }
                            } else {
                                v91Var.R = i6;
                                v91Var.Q = i6;
                            }
                        }
                        v91Var.C0();
                        v91Var.t0();
                        return false;
                    }
                } else {
                    t91 a3 = a(motionEvent.getX(), motionEvent.getY());
                    if (a3 != null && v91.m0(v91Var) != null && v91.n0(v91Var).getFragmentStack().size() >= 2) {
                        e eVar = (e) v91.p0(v91Var).getFragmentStack().get(v91.o0(v91Var).getFragmentStack().size() - 2);
                        if (eVar instanceof kw1) {
                            v91Var.finishFragment();
                            ((kw1) eVar).l8(a3.h);
                            return false;
                        }
                    } else if (a3 != null && v91Var.O != null) {
                        v91Var.finishFragment();
                        v91Var.O.l8(a3.h);
                    }
                }
            }
        }
        return false;
    }
}
