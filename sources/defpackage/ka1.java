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
public final class ka1 extends GestureDetector.SimpleOnGestureListener {
    public final Context a;
    public final ma1 b;

    public ka1(ma1 ma1Var, Context context) {
        this.b = ma1Var;
        this.a = context;
    }

    public final na1 a(float f, float f2) {
        na1 na1Var;
        ma1 ma1Var = this.b;
        if (ma1Var.n != null) {
            int i = ma1Var.e;
            float measuredWidth = ma1Var.getMeasuredWidth() / 7.0f;
            float M = cm.M(52.0f);
            int M2 = cm.M(44.0f) / 2;
            int i2 = 0;
            for (int i3 = 0; i3 < ma1Var.d; i3++) {
                float f3 = (measuredWidth / 2.0f) + (i * measuredWidth);
                float M3 = (M / 2.0f) + (i2 * M) + cm.M(44.0f);
                float f4 = M2;
                if (f >= f3 - f4 && f <= f3 + f4 && f2 >= M3 - f4 && f2 <= M3 + f4 && (na1Var = (na1) ma1Var.n.get(i3, null)) != null) {
                    return na1Var;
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
        final na1 a;
        super.onLongPress(motionEvent);
        ma1 ma1Var = this.b;
        pa1 pa1Var = ma1Var.y;
        if (pa1Var.i0 == 0 && !cm.R1() && (a = a(motionEvent.getX(), motionEvent.getY())) != null) {
            try {
                ma1Var.performHapticFeedback(0);
            } catch (Exception unused) {
            }
            Bundle bundle = new Bundle();
            long j = pa1Var.y;
            if (j > 0) {
                bundle.putLong("user_id", j);
            } else {
                bundle.putLong("chat_id", -j);
            }
            bundle.putInt("start_from_date", a.h);
            bundle.putBoolean("need_remove_previous_same_chat_activity", false);
            zw1 zw1Var = new zw1(bundle);
            ActionBarPopupWindow$ActionBarPopupWindowLayout actionBarPopupWindow$ActionBarPopupWindowLayout = new ActionBarPopupWindow$ActionBarPopupWindowLayout(2131232594, 0, pa1Var.getResourceProvider(), pa1Var.getParentActivity());
            m7c.h(j6c.A8, pa1Var.getResourceProvider(), actionBarPopupWindow$ActionBarPopupWindowLayout);
            c8 c8Var = new c8(pa1Var.getParentActivity(), true, false);
            c8Var.k(on6.M0(2131748750, null), 2131232238, null);
            c8Var.setMinimumWidth(160);
            c8Var.setOnClickListener(new View.OnClickListener(this) {
                public final ka1 b;

                {
                    this.b = this;
                }

                @Override
                public final void onClick(View view) {
                    aw5 aw5Var;
                    aw5 aw5Var2;
                    aw5 aw5Var3;
                    aw5 aw5Var4;
                    byte b = r3;
                    na1 na1Var = a;
                    ka1 ka1Var = this.b;
                    switch (b) {
                        case 0:
                            pa1 pa1Var2 = ka1Var.b.y;
                            aw5Var = ((e) pa1Var2).parentLayout;
                            if (aw5Var != null) {
                                aw5Var2 = ((e) pa1Var2).parentLayout;
                                if (aw5Var2.getFragmentStack().size() >= 3) {
                                    aw5Var3 = ((e) pa1Var2).parentLayout;
                                    List fragmentStack = aw5Var3.getFragmentStack();
                                    aw5Var4 = ((e) pa1Var2).parentLayout;
                                    e eVar = (e) fragmentStack.get(aw5Var4.getFragmentStack().size() - 3);
                                    if (eVar instanceof zw1) {
                                        cm.g3(new lx0(ka1Var, (zw1) eVar, na1Var, (byte) 11), 300L);
                                    }
                                }
                            }
                            pa1Var2.finishPreviewFragment();
                            return;
                        default:
                            pa1 pa1Var3 = ka1Var.b.y;
                            int i = na1Var.h;
                            pa1Var3.U = i;
                            pa1Var3.T = i;
                            pa1Var3.K = true;
                            pa1Var3.K0();
                            pa1Var3.B0();
                            pa1Var3.finishPreviewFragment();
                            return;
                    }
                }
            });
            actionBarPopupWindow$ActionBarPopupWindowLayout.addView(c8Var);
            if (pa1Var.h0) {
                c8 c8Var2 = new c8(pa1Var.getParentActivity(), false, false);
                c8Var2.k(on6.M0(2131745248, null), 2131232371, null);
                c8Var2.setMinimumWidth(160);
                c8Var2.setOnClickListener(new View.OnClickListener(this) {
                    public final ka1 b;

                    {
                        this.b = this;
                    }

                    @Override
                    public final void onClick(View view) {
                        aw5 aw5Var;
                        aw5 aw5Var2;
                        aw5 aw5Var3;
                        aw5 aw5Var4;
                        byte b = r3;
                        na1 na1Var = a;
                        ka1 ka1Var = this.b;
                        switch (b) {
                            case 0:
                                pa1 pa1Var2 = ka1Var.b.y;
                                aw5Var = ((e) pa1Var2).parentLayout;
                                if (aw5Var != null) {
                                    aw5Var2 = ((e) pa1Var2).parentLayout;
                                    if (aw5Var2.getFragmentStack().size() >= 3) {
                                        aw5Var3 = ((e) pa1Var2).parentLayout;
                                        List fragmentStack = aw5Var3.getFragmentStack();
                                        aw5Var4 = ((e) pa1Var2).parentLayout;
                                        e eVar = (e) fragmentStack.get(aw5Var4.getFragmentStack().size() - 3);
                                        if (eVar instanceof zw1) {
                                            cm.g3(new lx0(ka1Var, (zw1) eVar, na1Var, (byte) 11), 300L);
                                        }
                                    }
                                }
                                pa1Var2.finishPreviewFragment();
                                return;
                            default:
                                pa1 pa1Var3 = ka1Var.b.y;
                                int i = na1Var.h;
                                pa1Var3.U = i;
                                pa1Var3.T = i;
                                pa1Var3.K = true;
                                pa1Var3.K0();
                                pa1Var3.B0();
                                pa1Var3.finishPreviewFragment();
                                return;
                        }
                    }
                });
                actionBarPopupWindow$ActionBarPopupWindowLayout.addView(c8Var2);
                c8 c8Var3 = new c8(pa1Var.getParentActivity(), false, true);
                c8Var3.k(on6.M0(2131752048, null), 2131232122, null);
                c8Var3.setMinimumWidth(160);
                c8Var3.setOnClickListener(new View.OnClickListener(this) {
                    public final ka1 b;

                    {
                        this.b = this;
                    }

                    @Override
                    public final void onClick(View view) {
                        aw5 aw5Var;
                        aw5 aw5Var2;
                        aw5 aw5Var3;
                        byte b = r2;
                        ka1 ka1Var = this.b;
                        switch (b) {
                            case 0:
                                pa1 pa1Var2 = ka1Var.b.y;
                                aw5Var = ((e) pa1Var2).parentLayout;
                                if (aw5Var.getFragmentStack().size() >= 3) {
                                    aw5Var2 = ((e) pa1Var2).parentLayout;
                                    List fragmentStack = aw5Var2.getFragmentStack();
                                    aw5Var3 = ((e) pa1Var2).parentLayout;
                                    e eVar = (e) fragmentStack.get(aw5Var3.getFragmentStack().size() - 3);
                                    if (eVar instanceof zw1) {
                                        ek.q(pa1Var2, 1, pa1Var2.getMessagesController().X1(Long.valueOf(pa1Var2.y)), null, false, new o97(ka1Var, (zw1) eVar), null);
                                    }
                                }
                                pa1Var2.finishPreviewFragment();
                                return;
                            default:
                                ka1Var.b.y.finishPreviewFragment();
                                return;
                        }
                    }
                });
                actionBarPopupWindow$ActionBarPopupWindowLayout.addView(c8Var3);
            }
            actionBarPopupWindow$ActionBarPopupWindowLayout.setFitItems(true);
            pa1Var.w = new wb((byte) 4, this.a, this);
            pa1Var.w.setOnClickListener(new View.OnClickListener(this) {
                public final ka1 b;

                {
                    this.b = this;
                }

                @Override
                public final void onClick(View view) {
                    aw5 aw5Var;
                    aw5 aw5Var2;
                    aw5 aw5Var3;
                    byte b = r2;
                    ka1 ka1Var = this.b;
                    switch (b) {
                        case 0:
                            pa1 pa1Var2 = ka1Var.b.y;
                            aw5Var = ((e) pa1Var2).parentLayout;
                            if (aw5Var.getFragmentStack().size() >= 3) {
                                aw5Var2 = ((e) pa1Var2).parentLayout;
                                List fragmentStack = aw5Var2.getFragmentStack();
                                aw5Var3 = ((e) pa1Var2).parentLayout;
                                e eVar = (e) fragmentStack.get(aw5Var3.getFragmentStack().size() - 3);
                                if (eVar instanceof zw1) {
                                    ek.q(pa1Var2, 1, pa1Var2.getMessagesController().X1(Long.valueOf(pa1Var2.y)), null, false, new o97(ka1Var, (zw1) eVar), null);
                                }
                            }
                            pa1Var2.finishPreviewFragment();
                            return;
                        default:
                            ka1Var.b.y.finishPreviewFragment();
                            return;
                    }
                }
            });
            pa1Var.w.setVisibility(8);
            pa1Var.w.setFitsSystemWindows(true);
            pa1.x0(pa1Var).getOverlayContainerView().addView(pa1Var.w, zdf.c(-1.0f, -1));
            pa1Var.G0();
            pa1Var.presentFragmentAsPreviewWithMenu(zw1Var, actionBarPopupWindow$ActionBarPopupWindowLayout);
        }
    }

    @Override
    public final boolean onSingleTapUp(MotionEvent motionEvent) {
        na1 a;
        ug7 ug7Var;
        d99 d99Var;
        ma1 ma1Var = this.b;
        pa1 pa1Var = ma1Var.y;
        if (pa1.s0(pa1Var) != null) {
            if (((pa1Var.i0 == 1 && ma1Var.n != null) || pa1Var.j0 != null) && (a = a(motionEvent.getX(), motionEvent.getY())) != null && (ug7Var = a.a) != null && (d99Var = pa1Var.Q) != null) {
                if (pa1Var.j0 != null) {
                    kub orCreateStoryViewer = pa1Var.getOrCreateStoryViewer();
                    Context context = ma1Var.getContext();
                    ug7 ug7Var2 = a.a;
                    TL_stories.StoryItem storyItem = ug7Var2.l;
                    int f1 = ug7Var2.f1();
                    onb onbVar = pa1Var.j0;
                    sud sudVar = pa1Var.k0;
                    orCreateStoryViewer.h = ztc.w0;
                    ArrayList arrayList = new ArrayList();
                    arrayList.add(Long.valueOf(onbVar.d));
                    orCreateStoryViewer.S0 = f1;
                    orCreateStoryViewer.K(context, storyItem, arrayList, 0, onbVar, null, sudVar, true);
                } else {
                    int f12 = ug7Var.f1();
                    int i = a.c;
                    m0b m0bVar = (m0b) d99Var.b;
                    b0b[] b0bVarArr = m0bVar.g1;
                    int i2 = -1;
                    for (int i3 = 0; i3 < b0bVarArr[0].a.size(); i3++) {
                        if (((ug7) b0bVarArr[0].a.get(i3)).f1() == f12) {
                            i2 = i3;
                        }
                    }
                    hza P = m0bVar.P(0);
                    if (i2 >= 0 && P != null) {
                        m0bVar.w();
                        P.s.g1(i2, 0);
                    } else {
                        m0bVar.A0(0, f12, i, true);
                    }
                    if (P != null) {
                        P.K = f12;
                        P.L = false;
                    }
                    pa1Var.finishFragment();
                }
            }
            if (ma1Var.n != null) {
                if (pa1Var.K) {
                    na1 a2 = a(motionEvent.getX(), motionEvent.getY());
                    if (a2 != null) {
                        ValueAnimator valueAnimator = pa1Var.V;
                        if (valueAnimator != null) {
                            valueAnimator.cancel();
                            pa1Var.V = null;
                        }
                        int i4 = pa1Var.T;
                        if (i4 == 0 && pa1Var.U == 0) {
                            int i5 = a2.h;
                            pa1Var.U = i5;
                            pa1Var.T = i5;
                        } else {
                            int i6 = a2.h;
                            int i7 = pa1Var.U;
                            if (i4 == i6) {
                                if (i7 == i6) {
                                    pa1Var.U = 0;
                                    pa1Var.T = 0;
                                } else {
                                    pa1Var.T = i7;
                                }
                            } else if (i7 == i6) {
                                pa1Var.U = i4;
                            } else if (i4 == i7) {
                                if (i6 > i7) {
                                    pa1Var.U = i6;
                                } else {
                                    pa1Var.T = i6;
                                }
                            } else {
                                pa1Var.U = i6;
                                pa1Var.T = i6;
                            }
                        }
                        pa1Var.K0();
                        pa1Var.B0();
                        return false;
                    }
                } else {
                    na1 a3 = a(motionEvent.getX(), motionEvent.getY());
                    if (a3 != null && pa1.t0(pa1Var) != null && pa1.u0(pa1Var).getFragmentStack().size() >= 2) {
                        e eVar = (e) pa1.w0(pa1Var).getFragmentStack().get(pa1.v0(pa1Var).getFragmentStack().size() - 2);
                        if (eVar instanceof zw1) {
                            pa1Var.finishFragment();
                            ((zw1) eVar).p8(a3.h);
                            return false;
                        }
                    } else if (a3 != null && pa1Var.R != null) {
                        pa1Var.finishFragment();
                        pa1Var.R.p8(a3.h);
                    }
                }
            }
        }
        return false;
    }
}
