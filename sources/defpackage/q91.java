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
        if (v91Var.f0 == 0 && !bm.S1() && (a = a(motionEvent.getX(), motionEvent.getY())) != null) {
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
            zv1 zv1Var = new zv1(bundle);
            ActionBarPopupWindow$ActionBarPopupWindowLayout actionBarPopupWindow$ActionBarPopupWindowLayout = new ActionBarPopupWindow$ActionBarPopupWindowLayout(2131232594, 0, v91Var.getResourceProvider(), v91Var.getParentActivity());
            r1c.h(p0c.A8, v91Var.getResourceProvider(), actionBarPopupWindow$ActionBarPopupWindowLayout);
            c8 c8Var = new c8(v91Var.getParentActivity(), true, false);
            c8Var.k(wi6.M0(2131748737, null), 2131232238, null);
            c8Var.setMinimumWidth(160);
            c8Var.setOnClickListener(new View.OnClickListener(this) {
                public final q91 b;

                {
                    this.b = this;
                }

                @Override
                public final void onClick(View view) {
                    tr5 tr5Var;
                    tr5 tr5Var2;
                    tr5 tr5Var3;
                    tr5 tr5Var4;
                    byte b = r3;
                    t91 t91Var = a;
                    q91 q91Var = this.b;
                    switch (b) {
                        case 0:
                            v91 v91Var2 = q91Var.b.y;
                            tr5Var = ((e) v91Var2).parentLayout;
                            if (tr5Var != null) {
                                tr5Var2 = ((e) v91Var2).parentLayout;
                                if (tr5Var2.getFragmentStack().size() >= 3) {
                                    tr5Var3 = ((e) v91Var2).parentLayout;
                                    List fragmentStack = tr5Var3.getFragmentStack();
                                    tr5Var4 = ((e) v91Var2).parentLayout;
                                    e eVar = (e) fragmentStack.get(tr5Var4.getFragmentStack().size() - 3);
                                    if (eVar instanceof zv1) {
                                        bm.h3(new tw0(q91Var, (zv1) eVar, t91Var, (byte) 11), 300L);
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
                            v91Var3.D0();
                            v91Var3.u0();
                            v91Var3.finishPreviewFragment();
                            return;
                    }
                }
            });
            actionBarPopupWindow$ActionBarPopupWindowLayout.addView(c8Var);
            if (v91Var.e0) {
                c8 c8Var2 = new c8(v91Var.getParentActivity(), false, false);
                c8Var2.k(wi6.M0(2131745234, null), 2131232371, null);
                c8Var2.setMinimumWidth(160);
                c8Var2.setOnClickListener(new View.OnClickListener(this) {
                    public final q91 b;

                    {
                        this.b = this;
                    }

                    @Override
                    public final void onClick(View view) {
                        tr5 tr5Var;
                        tr5 tr5Var2;
                        tr5 tr5Var3;
                        tr5 tr5Var4;
                        byte b = r3;
                        t91 t91Var = a;
                        q91 q91Var = this.b;
                        switch (b) {
                            case 0:
                                v91 v91Var2 = q91Var.b.y;
                                tr5Var = ((e) v91Var2).parentLayout;
                                if (tr5Var != null) {
                                    tr5Var2 = ((e) v91Var2).parentLayout;
                                    if (tr5Var2.getFragmentStack().size() >= 3) {
                                        tr5Var3 = ((e) v91Var2).parentLayout;
                                        List fragmentStack = tr5Var3.getFragmentStack();
                                        tr5Var4 = ((e) v91Var2).parentLayout;
                                        e eVar = (e) fragmentStack.get(tr5Var4.getFragmentStack().size() - 3);
                                        if (eVar instanceof zv1) {
                                            bm.h3(new tw0(q91Var, (zv1) eVar, t91Var, (byte) 11), 300L);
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
                                v91Var3.D0();
                                v91Var3.u0();
                                v91Var3.finishPreviewFragment();
                                return;
                        }
                    }
                });
                actionBarPopupWindow$ActionBarPopupWindowLayout.addView(c8Var2);
                c8 c8Var3 = new c8(v91Var.getParentActivity(), false, true);
                c8Var3.k(wi6.M0(2131752045, null), 2131232122, null);
                c8Var3.setMinimumWidth(160);
                c8Var3.setOnClickListener(new View.OnClickListener(this) {
                    public final q91 b;

                    {
                        this.b = this;
                    }

                    @Override
                    public final void onClick(View view) {
                        tr5 tr5Var;
                        tr5 tr5Var2;
                        tr5 tr5Var3;
                        byte b = r2;
                        q91 q91Var = this.b;
                        switch (b) {
                            case 0:
                                v91 v91Var2 = q91Var.b.y;
                                tr5Var = ((e) v91Var2).parentLayout;
                                if (tr5Var.getFragmentStack().size() >= 3) {
                                    tr5Var2 = ((e) v91Var2).parentLayout;
                                    List fragmentStack = tr5Var2.getFragmentStack();
                                    tr5Var3 = ((e) v91Var2).parentLayout;
                                    e eVar = (e) fragmentStack.get(tr5Var3.getFragmentStack().size() - 3);
                                    if (eVar instanceof zv1) {
                                        dk.q(v91Var2, 1, v91Var2.getMessagesController().Z1(Long.valueOf(v91Var2.y)), null, false, new a57(q91Var, (zv1) eVar, (byte) 11), null);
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
                    tr5 tr5Var;
                    tr5 tr5Var2;
                    tr5 tr5Var3;
                    byte b = r2;
                    q91 q91Var = this.b;
                    switch (b) {
                        case 0:
                            v91 v91Var2 = q91Var.b.y;
                            tr5Var = ((e) v91Var2).parentLayout;
                            if (tr5Var.getFragmentStack().size() >= 3) {
                                tr5Var2 = ((e) v91Var2).parentLayout;
                                List fragmentStack = tr5Var2.getFragmentStack();
                                tr5Var3 = ((e) v91Var2).parentLayout;
                                e eVar = (e) fragmentStack.get(tr5Var3.getFragmentStack().size() - 3);
                                if (eVar instanceof zv1) {
                                    dk.q(v91Var2, 1, v91Var2.getMessagesController().Z1(Long.valueOf(v91Var2.y)), null, false, new a57(q91Var, (zv1) eVar, (byte) 11), null);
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
            v91.r0(v91Var).getOverlayContainerView().addView(v91Var.w, o6f.c(-1.0f, -1));
            v91Var.z0();
            v91Var.presentFragmentAsPreviewWithMenu(zv1Var, actionBarPopupWindow$ActionBarPopupWindowLayout);
        }
    }

    @Override
    public final boolean onSingleTapUp(MotionEvent motionEvent) {
        t91 a;
        fc7 fc7Var;
        oq9 oq9Var;
        s91 s91Var = this.b;
        v91 v91Var = s91Var.y;
        if (v91.l0(v91Var) != null) {
            if (((v91Var.f0 == 1 && s91Var.n != null) || v91Var.g0 != null) && (a = a(motionEvent.getX(), motionEvent.getY())) != null && (fc7Var = a.a) != null && (oq9Var = v91Var.N) != null) {
                if (v91Var.g0 != null) {
                    qob orCreateStoryViewer = v91Var.getOrCreateStoryViewer();
                    Context context = s91Var.getContext();
                    fc7 fc7Var2 = a.a;
                    TL_stories.StoryItem storyItem = fc7Var2.l;
                    int i1 = fc7Var2.i1();
                    rhb rhbVar = v91Var.g0;
                    mnd mndVar = v91Var.h0;
                    orCreateStoryViewer.h = znc.t0;
                    ArrayList arrayList = new ArrayList();
                    arrayList.add(Long.valueOf(rhbVar.d));
                    orCreateStoryViewer.P0 = i1;
                    orCreateStoryViewer.K(context, storyItem, arrayList, 0, rhbVar, null, mndVar, true);
                } else {
                    int i12 = fc7Var.i1();
                    int i = a.c;
                    kua kuaVar = (kua) oq9Var.b;
                    zta[] ztaVarArr = kuaVar.f1;
                    int i2 = -1;
                    for (int i3 = 0; i3 < ztaVarArr[0].a.size(); i3++) {
                        if (((fc7) ztaVarArr[0].a.get(i3)).i1() == i12) {
                            i2 = i3;
                        }
                    }
                    gta Q = kuaVar.Q(0);
                    if (i2 >= 0 && Q != null) {
                        kuaVar.w();
                        Q.s.g1(i2, 0);
                    } else {
                        kuaVar.B0(0, i12, i, true);
                    }
                    if (Q != null) {
                        Q.H = i12;
                        Q.I = false;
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
                        v91Var.D0();
                        v91Var.u0();
                        return false;
                    }
                } else {
                    t91 a3 = a(motionEvent.getX(), motionEvent.getY());
                    if (a3 != null && v91.m0(v91Var) != null && v91.n0(v91Var).getFragmentStack().size() >= 2) {
                        e eVar = (e) v91.q0(v91Var).getFragmentStack().get(v91.p0(v91Var).getFragmentStack().size() - 2);
                        if (eVar instanceof zv1) {
                            v91Var.finishFragment();
                            ((zv1) eVar).k8(a3.h);
                            return false;
                        }
                    } else if (a3 != null && v91Var.O != null) {
                        v91Var.finishFragment();
                        v91Var.O.k8(a3.h);
                    }
                }
            }
        }
        return false;
    }
}
