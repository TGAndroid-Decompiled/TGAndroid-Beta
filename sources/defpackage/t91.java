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
public final class t91 extends GestureDetector.SimpleOnGestureListener {
    public final Context a;
    public final v91 b;

    public t91(v91 v91Var, Context context) {
        this.b = v91Var;
        this.a = context;
    }

    public final w91 a(float f, float f2) {
        w91 w91Var;
        v91 v91Var = this.b;
        if (v91Var.n != null) {
            int i = v91Var.e;
            float measuredWidth = v91Var.getMeasuredWidth() / 7.0f;
            float M = bm.M(52.0f);
            int M2 = bm.M(44.0f) / 2;
            int i2 = 0;
            for (int i3 = 0; i3 < v91Var.d; i3++) {
                float f3 = (measuredWidth / 2.0f) + (i * measuredWidth);
                float M3 = (M / 2.0f) + (i2 * M) + bm.M(44.0f);
                float f4 = M2;
                if (f >= f3 - f4 && f <= f3 + f4 && f2 >= M3 - f4 && f2 <= M3 + f4 && (w91Var = (w91) v91Var.n.get(i3, null)) != null) {
                    return w91Var;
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
        final w91 a;
        super.onLongPress(motionEvent);
        v91 v91Var = this.b;
        y91 y91Var = v91Var.y;
        if (y91Var.f0 == 0 && !bm.R1() && (a = a(motionEvent.getX(), motionEvent.getY())) != null) {
            try {
                v91Var.performHapticFeedback(0);
            } catch (Exception unused) {
            }
            Bundle bundle = new Bundle();
            long j = y91Var.y;
            if (j > 0) {
                bundle.putLong("user_id", j);
            } else {
                bundle.putLong("chat_id", -j);
            }
            bundle.putInt("start_from_date", a.h);
            bundle.putBoolean("need_remove_previous_same_chat_activity", false);
            gw1 gw1Var = new gw1(bundle);
            ActionBarPopupWindow$ActionBarPopupWindowLayout actionBarPopupWindow$ActionBarPopupWindowLayout = new ActionBarPopupWindow$ActionBarPopupWindowLayout(2131232590, 0, y91Var.getResourceProvider(), y91Var.getParentActivity());
            xyb.h(vxb.A8, y91Var.getResourceProvider(), actionBarPopupWindow$ActionBarPopupWindowLayout);
            c8 c8Var = new c8(y91Var.getParentActivity(), true, false);
            c8Var.k(fi6.M0(2131748786, null), 2131232234, null);
            c8Var.setMinimumWidth(160);
            c8Var.setOnClickListener(new View.OnClickListener(this) {
                public final t91 b;

                {
                    this.b = this;
                }

                @Override
                public final void onClick(View view) {
                    dr5 dr5Var;
                    dr5 dr5Var2;
                    dr5 dr5Var3;
                    dr5 dr5Var4;
                    byte b = r3;
                    w91 w91Var = a;
                    t91 t91Var = this.b;
                    switch (b) {
                        case 0:
                            y91 y91Var2 = t91Var.b.y;
                            dr5Var = ((e) y91Var2).parentLayout;
                            if (dr5Var != null) {
                                dr5Var2 = ((e) y91Var2).parentLayout;
                                if (dr5Var2.getFragmentStack().size() >= 3) {
                                    dr5Var3 = ((e) y91Var2).parentLayout;
                                    List fragmentStack = dr5Var3.getFragmentStack();
                                    dr5Var4 = ((e) y91Var2).parentLayout;
                                    e eVar = (e) fragmentStack.get(dr5Var4.getFragmentStack().size() - 3);
                                    if (eVar instanceof gw1) {
                                        bm.g3(new xw0(t91Var, (gw1) eVar, w91Var, (byte) 11), 300L);
                                    }
                                }
                            }
                            y91Var2.finishPreviewFragment();
                            return;
                        default:
                            y91 y91Var3 = t91Var.b.y;
                            int i = w91Var.h;
                            y91Var3.R = i;
                            y91Var3.Q = i;
                            y91Var3.H = true;
                            y91Var3.D0();
                            y91Var3.u0();
                            y91Var3.finishPreviewFragment();
                            return;
                    }
                }
            });
            actionBarPopupWindow$ActionBarPopupWindowLayout.addView(c8Var);
            if (y91Var.e0) {
                c8 c8Var2 = new c8(y91Var.getParentActivity(), false, false);
                c8Var2.k(fi6.M0(2131745284, null), 2131232367, null);
                c8Var2.setMinimumWidth(160);
                c8Var2.setOnClickListener(new View.OnClickListener(this) {
                    public final t91 b;

                    {
                        this.b = this;
                    }

                    @Override
                    public final void onClick(View view) {
                        dr5 dr5Var;
                        dr5 dr5Var2;
                        dr5 dr5Var3;
                        dr5 dr5Var4;
                        byte b = r3;
                        w91 w91Var = a;
                        t91 t91Var = this.b;
                        switch (b) {
                            case 0:
                                y91 y91Var2 = t91Var.b.y;
                                dr5Var = ((e) y91Var2).parentLayout;
                                if (dr5Var != null) {
                                    dr5Var2 = ((e) y91Var2).parentLayout;
                                    if (dr5Var2.getFragmentStack().size() >= 3) {
                                        dr5Var3 = ((e) y91Var2).parentLayout;
                                        List fragmentStack = dr5Var3.getFragmentStack();
                                        dr5Var4 = ((e) y91Var2).parentLayout;
                                        e eVar = (e) fragmentStack.get(dr5Var4.getFragmentStack().size() - 3);
                                        if (eVar instanceof gw1) {
                                            bm.g3(new xw0(t91Var, (gw1) eVar, w91Var, (byte) 11), 300L);
                                        }
                                    }
                                }
                                y91Var2.finishPreviewFragment();
                                return;
                            default:
                                y91 y91Var3 = t91Var.b.y;
                                int i = w91Var.h;
                                y91Var3.R = i;
                                y91Var3.Q = i;
                                y91Var3.H = true;
                                y91Var3.D0();
                                y91Var3.u0();
                                y91Var3.finishPreviewFragment();
                                return;
                        }
                    }
                });
                actionBarPopupWindow$ActionBarPopupWindowLayout.addView(c8Var2);
                c8 c8Var3 = new c8(y91Var.getParentActivity(), false, true);
                c8Var3.k(fi6.M0(2131752048, null), 2131232118, null);
                c8Var3.setMinimumWidth(160);
                c8Var3.setOnClickListener(new View.OnClickListener(this) {
                    public final t91 b;

                    {
                        this.b = this;
                    }

                    @Override
                    public final void onClick(View view) {
                        dr5 dr5Var;
                        dr5 dr5Var2;
                        dr5 dr5Var3;
                        byte b = r2;
                        t91 t91Var = this.b;
                        switch (b) {
                            case 0:
                                y91 y91Var2 = t91Var.b.y;
                                dr5Var = ((e) y91Var2).parentLayout;
                                if (dr5Var.getFragmentStack().size() >= 3) {
                                    dr5Var2 = ((e) y91Var2).parentLayout;
                                    List fragmentStack = dr5Var2.getFragmentStack();
                                    dr5Var3 = ((e) y91Var2).parentLayout;
                                    e eVar = (e) fragmentStack.get(dr5Var3.getFragmentStack().size() - 3);
                                    if (eVar instanceof gw1) {
                                        dk.q(y91Var2, 1, y91Var2.getMessagesController().X1(Long.valueOf(y91Var2.y)), null, false, new vj2(t91Var, (gw1) eVar, false, (byte) 12), null);
                                    }
                                }
                                y91Var2.finishPreviewFragment();
                                return;
                            default:
                                t91Var.b.y.finishPreviewFragment();
                                return;
                        }
                    }
                });
                actionBarPopupWindow$ActionBarPopupWindowLayout.addView(c8Var3);
            }
            actionBarPopupWindow$ActionBarPopupWindowLayout.setFitItems(true);
            y91Var.w = new wb((byte) 4, this.a, this);
            y91Var.w.setOnClickListener(new View.OnClickListener(this) {
                public final t91 b;

                {
                    this.b = this;
                }

                @Override
                public final void onClick(View view) {
                    dr5 dr5Var;
                    dr5 dr5Var2;
                    dr5 dr5Var3;
                    byte b = r2;
                    t91 t91Var = this.b;
                    switch (b) {
                        case 0:
                            y91 y91Var2 = t91Var.b.y;
                            dr5Var = ((e) y91Var2).parentLayout;
                            if (dr5Var.getFragmentStack().size() >= 3) {
                                dr5Var2 = ((e) y91Var2).parentLayout;
                                List fragmentStack = dr5Var2.getFragmentStack();
                                dr5Var3 = ((e) y91Var2).parentLayout;
                                e eVar = (e) fragmentStack.get(dr5Var3.getFragmentStack().size() - 3);
                                if (eVar instanceof gw1) {
                                    dk.q(y91Var2, 1, y91Var2.getMessagesController().X1(Long.valueOf(y91Var2.y)), null, false, new vj2(t91Var, (gw1) eVar, false, (byte) 12), null);
                                }
                            }
                            y91Var2.finishPreviewFragment();
                            return;
                        default:
                            t91Var.b.y.finishPreviewFragment();
                            return;
                    }
                }
            });
            y91Var.w.setVisibility(8);
            y91Var.w.setFitsSystemWindows(true);
            y91.r0(y91Var).getOverlayContainerView().addView(y91Var.w, x2f.c(-1.0f, -1));
            y91Var.z0();
            y91Var.presentFragmentAsPreviewWithMenu(gw1Var, actionBarPopupWindow$ActionBarPopupWindowLayout);
        }
    }

    @Override
    public final boolean onSingleTapUp(MotionEvent motionEvent) {
        w91 a;
        xa7 xa7Var;
        uz8 uz8Var;
        v91 v91Var = this.b;
        y91 y91Var = v91Var.y;
        if (y91.m0(y91Var) != null) {
            if (((y91Var.f0 == 1 && v91Var.n != null) || y91Var.g0 != null) && (a = a(motionEvent.getX(), motionEvent.getY())) != null && (xa7Var = a.a) != null && (uz8Var = y91Var.N) != null) {
                if (y91Var.g0 != null) {
                    gmb orCreateStoryViewer = y91Var.getOrCreateStoryViewer();
                    Context context = v91Var.getContext();
                    xa7 xa7Var2 = a.a;
                    TL_stories.StoryItem storyItem = xa7Var2.l;
                    int f1 = xa7Var2.f1();
                    rfb rfbVar = y91Var.g0;
                    rjd rjdVar = y91Var.h0;
                    orCreateStoryViewer.h = wkc.t0;
                    ArrayList arrayList = new ArrayList();
                    arrayList.add(Long.valueOf(rfbVar.d));
                    orCreateStoryViewer.P0 = f1;
                    orCreateStoryViewer.K(context, storyItem, arrayList, 0, rfbVar, null, rjdVar, true);
                } else {
                    int f12 = xa7Var.f1();
                    int i = a.c;
                    nsa nsaVar = (nsa) uz8Var.b;
                    csa[] csaVarArr = nsaVar.w1;
                    int i2 = -1;
                    for (int i3 = 0; i3 < csaVarArr[0].a.size(); i3++) {
                        if (((xa7) csaVarArr[0].a.get(i3)).f1() == f12) {
                            i2 = i3;
                        }
                    }
                    gra R = nsaVar.R(0);
                    if (i2 >= 0 && R != null) {
                        R.x.g1(i2, 0);
                    } else {
                        nsaVar.z0(0, f12, i, true);
                    }
                    if (R != null) {
                        R.J = f12;
                        R.K = false;
                    }
                    y91Var.finishFragment();
                }
            }
            if (v91Var.n != null) {
                if (y91Var.H) {
                    w91 a2 = a(motionEvent.getX(), motionEvent.getY());
                    if (a2 != null) {
                        ValueAnimator valueAnimator = y91Var.S;
                        if (valueAnimator != null) {
                            valueAnimator.cancel();
                            y91Var.S = null;
                        }
                        int i4 = y91Var.Q;
                        if (i4 == 0 && y91Var.R == 0) {
                            int i5 = a2.h;
                            y91Var.R = i5;
                            y91Var.Q = i5;
                        } else {
                            int i6 = a2.h;
                            int i7 = y91Var.R;
                            if (i4 == i6) {
                                if (i7 == i6) {
                                    y91Var.R = 0;
                                    y91Var.Q = 0;
                                } else {
                                    y91Var.Q = i7;
                                }
                            } else if (i7 == i6) {
                                y91Var.R = i4;
                            } else if (i4 == i7) {
                                if (i6 > i7) {
                                    y91Var.R = i6;
                                } else {
                                    y91Var.Q = i6;
                                }
                            } else {
                                y91Var.R = i6;
                                y91Var.Q = i6;
                            }
                        }
                        y91Var.D0();
                        y91Var.u0();
                        return false;
                    }
                } else {
                    w91 a3 = a(motionEvent.getX(), motionEvent.getY());
                    if (a3 != null && y91.n0(y91Var) != null && y91.o0(y91Var).getFragmentStack().size() >= 2) {
                        e eVar = (e) y91.q0(y91Var).getFragmentStack().get(y91.p0(y91Var).getFragmentStack().size() - 2);
                        if (eVar instanceof gw1) {
                            y91Var.finishFragment();
                            ((gw1) eVar).i8(a3.h);
                            return false;
                        }
                    } else if (a3 != null && y91Var.O != null) {
                        y91Var.finishFragment();
                        y91Var.O.i8(a3.h);
                    }
                }
            }
        }
        return false;
    }
}
