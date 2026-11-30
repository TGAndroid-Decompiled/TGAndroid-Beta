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
public final class g81 extends GestureDetector.SimpleOnGestureListener {
    public final Context a;
    public final i81 b;

    public g81(i81 i81Var, Context context) {
        this.b = i81Var;
        this.a = context;
    }

    public final j81 a(float f, float f2) {
        j81 j81Var;
        i81 i81Var = this.b;
        if (i81Var.n != null) {
            int i = i81Var.e;
            float measuredWidth = i81Var.getMeasuredWidth() / 7.0f;
            float M = gl.M(52.0f);
            int M2 = gl.M(44.0f) / 2;
            int i2 = 0;
            for (int i3 = 0; i3 < i81Var.d; i3++) {
                float f3 = (measuredWidth / 2.0f) + (i * measuredWidth);
                float M3 = (M / 2.0f) + (i2 * M) + gl.M(44.0f);
                float f4 = M2;
                if (f >= f3 - f4 && f <= f3 + f4 && f2 >= M3 - f4 && f2 <= M3 + f4 && (j81Var = (j81) i81Var.n.get(i3, null)) != null) {
                    return j81Var;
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
        final j81 a;
        super.onLongPress(motionEvent);
        i81 i81Var = this.b;
        l81 l81Var = i81Var.y;
        if (l81Var.f0 == 0 && !gl.P1() && (a = a(motionEvent.getX(), motionEvent.getY())) != null) {
            try {
                i81Var.performHapticFeedback(0);
            } catch (Exception unused) {
            }
            Bundle bundle = new Bundle();
            long j = l81Var.y;
            if (j > 0) {
                bundle.putLong("user_id", j);
            } else {
                bundle.putLong("chat_id", -j);
            }
            bundle.putInt("start_from_date", a.h);
            bundle.putBoolean("need_remove_previous_same_chat_activity", false);
            cv1 cv1Var = new cv1(bundle);
            ActionBarPopupWindow$ActionBarPopupWindowLayout actionBarPopupWindow$ActionBarPopupWindowLayout = new ActionBarPopupWindow$ActionBarPopupWindowLayout(2131232583, 0, l81Var.getResourceProvider(), l81Var.getParentActivity());
            nrb.h(pqb.G8, l81Var.getResourceProvider(), actionBarPopupWindow$ActionBarPopupWindowLayout);
            a8 a8Var = new a8(l81Var.getParentActivity(), true, false);
            a8Var.j(sc6.M0(2131748811, null), 2131232232, null);
            a8Var.setMinimumWidth(160);
            a8Var.setOnClickListener(new View.OnClickListener(this) {
                public final g81 b;

                {
                    this.b = this;
                }

                @Override
                public final void onClick(View view) {
                    vl5 vl5Var;
                    vl5 vl5Var2;
                    vl5 vl5Var3;
                    vl5 vl5Var4;
                    byte b = r3;
                    j81 j81Var = a;
                    g81 g81Var = this.b;
                    switch (b) {
                        case 0:
                            l81 l81Var2 = g81Var.b.y;
                            vl5Var = ((e) l81Var2).parentLayout;
                            if (vl5Var != null) {
                                vl5Var2 = ((e) l81Var2).parentLayout;
                                if (vl5Var2.getFragmentStack().size() >= 3) {
                                    vl5Var3 = ((e) l81Var2).parentLayout;
                                    List fragmentStack = vl5Var3.getFragmentStack();
                                    vl5Var4 = ((e) l81Var2).parentLayout;
                                    e eVar = (e) fragmentStack.get(vl5Var4.getFragmentStack().size() - 3);
                                    if (eVar instanceof cv1) {
                                        gl.e3(new tu0(g81Var, (cv1) eVar, j81Var, (byte) 12), 300L);
                                    }
                                }
                            }
                            l81Var2.finishPreviewFragment();
                            return;
                        default:
                            l81 l81Var3 = g81Var.b.y;
                            int i = j81Var.h;
                            l81Var3.R = i;
                            l81Var3.Q = i;
                            l81Var3.H = true;
                            l81Var3.B0();
                            l81Var3.r0();
                            l81Var3.finishPreviewFragment();
                            return;
                    }
                }
            });
            actionBarPopupWindow$ActionBarPopupWindowLayout.addView(a8Var);
            if (l81Var.e0) {
                a8 a8Var2 = new a8(l81Var.getParentActivity(), false, false);
                a8Var2.j(sc6.M0(2131745370, null), 2131232365, null);
                a8Var2.setMinimumWidth(160);
                a8Var2.setOnClickListener(new View.OnClickListener(this) {
                    public final g81 b;

                    {
                        this.b = this;
                    }

                    @Override
                    public final void onClick(View view) {
                        vl5 vl5Var;
                        vl5 vl5Var2;
                        vl5 vl5Var3;
                        vl5 vl5Var4;
                        byte b = r3;
                        j81 j81Var = a;
                        g81 g81Var = this.b;
                        switch (b) {
                            case 0:
                                l81 l81Var2 = g81Var.b.y;
                                vl5Var = ((e) l81Var2).parentLayout;
                                if (vl5Var != null) {
                                    vl5Var2 = ((e) l81Var2).parentLayout;
                                    if (vl5Var2.getFragmentStack().size() >= 3) {
                                        vl5Var3 = ((e) l81Var2).parentLayout;
                                        List fragmentStack = vl5Var3.getFragmentStack();
                                        vl5Var4 = ((e) l81Var2).parentLayout;
                                        e eVar = (e) fragmentStack.get(vl5Var4.getFragmentStack().size() - 3);
                                        if (eVar instanceof cv1) {
                                            gl.e3(new tu0(g81Var, (cv1) eVar, j81Var, (byte) 12), 300L);
                                        }
                                    }
                                }
                                l81Var2.finishPreviewFragment();
                                return;
                            default:
                                l81 l81Var3 = g81Var.b.y;
                                int i = j81Var.h;
                                l81Var3.R = i;
                                l81Var3.Q = i;
                                l81Var3.H = true;
                                l81Var3.B0();
                                l81Var3.r0();
                                l81Var3.finishPreviewFragment();
                                return;
                        }
                    }
                });
                actionBarPopupWindow$ActionBarPopupWindowLayout.addView(a8Var2);
                a8 a8Var3 = new a8(l81Var.getParentActivity(), false, true);
                a8Var3.j(sc6.M0(2131752046, null), 2131232116, null);
                a8Var3.setMinimumWidth(160);
                a8Var3.setOnClickListener(new View.OnClickListener(this) {
                    public final g81 b;

                    {
                        this.b = this;
                    }

                    @Override
                    public final void onClick(View view) {
                        vl5 vl5Var;
                        vl5 vl5Var2;
                        vl5 vl5Var3;
                        byte b = r2;
                        g81 g81Var = this.b;
                        switch (b) {
                            case 0:
                                l81 l81Var2 = g81Var.b.y;
                                vl5Var = ((e) l81Var2).parentLayout;
                                if (vl5Var.getFragmentStack().size() >= 3) {
                                    vl5Var2 = ((e) l81Var2).parentLayout;
                                    List fragmentStack = vl5Var2.getFragmentStack();
                                    vl5Var3 = ((e) l81Var2).parentLayout;
                                    e eVar = (e) fragmentStack.get(vl5Var3.getFragmentStack().size() - 3);
                                    if (eVar instanceof cv1) {
                                        ij.q(l81Var2, 1, l81Var2.getMessagesController().X1(Long.valueOf(l81Var2.y)), null, false, new th2(g81Var, (cv1) eVar, false, (byte) 13), null);
                                    }
                                }
                                l81Var2.finishPreviewFragment();
                                return;
                            default:
                                g81Var.b.y.finishPreviewFragment();
                                return;
                        }
                    }
                });
                actionBarPopupWindow$ActionBarPopupWindowLayout.addView(a8Var3);
            }
            actionBarPopupWindow$ActionBarPopupWindowLayout.setFitItems(true);
            l81Var.w = new sb((byte) 4, this.a, this);
            l81Var.w.setOnClickListener(new View.OnClickListener(this) {
                public final g81 b;

                {
                    this.b = this;
                }

                @Override
                public final void onClick(View view) {
                    vl5 vl5Var;
                    vl5 vl5Var2;
                    vl5 vl5Var3;
                    byte b = r2;
                    g81 g81Var = this.b;
                    switch (b) {
                        case 0:
                            l81 l81Var2 = g81Var.b.y;
                            vl5Var = ((e) l81Var2).parentLayout;
                            if (vl5Var.getFragmentStack().size() >= 3) {
                                vl5Var2 = ((e) l81Var2).parentLayout;
                                List fragmentStack = vl5Var2.getFragmentStack();
                                vl5Var3 = ((e) l81Var2).parentLayout;
                                e eVar = (e) fragmentStack.get(vl5Var3.getFragmentStack().size() - 3);
                                if (eVar instanceof cv1) {
                                    ij.q(l81Var2, 1, l81Var2.getMessagesController().X1(Long.valueOf(l81Var2.y)), null, false, new th2(g81Var, (cv1) eVar, false, (byte) 13), null);
                                }
                            }
                            l81Var2.finishPreviewFragment();
                            return;
                        default:
                            g81Var.b.y.finishPreviewFragment();
                            return;
                    }
                }
            });
            l81Var.w.setVisibility(8);
            l81Var.w.setFitsSystemWindows(true);
            l81.o0(l81Var).getOverlayContainerView().addView(l81Var.w, que.c(-1.0f, -1));
            l81Var.x0();
            l81Var.presentFragmentAsPreviewWithMenu(cv1Var, actionBarPopupWindow$ActionBarPopupWindowLayout);
        }
    }

    @Override
    public final boolean onSingleTapUp(MotionEvent motionEvent) {
        j81 a;
        y57 y57Var;
        t29 t29Var;
        i81 i81Var = this.b;
        l81 l81Var = i81Var.y;
        if (l81.j0(l81Var) != null) {
            if (((l81Var.f0 == 1 && i81Var.n != null) || l81Var.g0 != null) && (a = a(motionEvent.getX(), motionEvent.getY())) != null && (y57Var = a.a) != null && (t29Var = l81Var.N) != null) {
                if (l81Var.g0 != null) {
                    cfb orCreateStoryViewer = l81Var.getOrCreateStoryViewer();
                    Context context = i81Var.getContext();
                    y57 y57Var2 = a.a;
                    TL_stories.StoryItem storyItem = y57Var2.l;
                    int e1 = y57Var2.e1();
                    l8b l8bVar = l81Var.g0;
                    wbd wbdVar = l81Var.h0;
                    orCreateStoryViewer.h = pdc.t0;
                    ArrayList arrayList = new ArrayList();
                    arrayList.add(Long.valueOf(l8bVar.d));
                    orCreateStoryViewer.P0 = e1;
                    orCreateStoryViewer.K(context, storyItem, arrayList, 0, l8bVar, null, wbdVar, true);
                } else {
                    int e12 = y57Var.e1();
                    int i = a.c;
                    sla slaVar = (sla) t29Var.b;
                    hla[] hlaVarArr = slaVar.w1;
                    int i2 = -1;
                    for (int i3 = 0; i3 < hlaVarArr[0].a.size(); i3++) {
                        if (((y57) hlaVarArr[0].a.get(i3)).e1() == e12) {
                            i2 = i3;
                        }
                    }
                    nka P = slaVar.P(0);
                    if (i2 >= 0 && P != null) {
                        P.x.g1(i2, 0);
                    } else {
                        slaVar.v0(0, e12, i, true);
                    }
                    if (P != null) {
                        P.J = e12;
                        P.K = false;
                    }
                    l81Var.finishFragment();
                }
            }
            if (i81Var.n != null) {
                if (l81Var.H) {
                    j81 a2 = a(motionEvent.getX(), motionEvent.getY());
                    if (a2 != null) {
                        ValueAnimator valueAnimator = l81Var.S;
                        if (valueAnimator != null) {
                            valueAnimator.cancel();
                            l81Var.S = null;
                        }
                        int i4 = l81Var.Q;
                        if (i4 == 0 && l81Var.R == 0) {
                            int i5 = a2.h;
                            l81Var.R = i5;
                            l81Var.Q = i5;
                        } else {
                            int i6 = a2.h;
                            int i7 = l81Var.R;
                            if (i4 == i6) {
                                if (i7 == i6) {
                                    l81Var.R = 0;
                                    l81Var.Q = 0;
                                } else {
                                    l81Var.Q = i7;
                                }
                            } else if (i7 == i6) {
                                l81Var.R = i4;
                            } else if (i4 == i7) {
                                if (i6 > i7) {
                                    l81Var.R = i6;
                                } else {
                                    l81Var.Q = i6;
                                }
                            } else {
                                l81Var.R = i6;
                                l81Var.Q = i6;
                            }
                        }
                        l81Var.B0();
                        l81Var.r0();
                        return false;
                    }
                } else {
                    j81 a3 = a(motionEvent.getX(), motionEvent.getY());
                    if (a3 != null && l81.k0(l81Var) != null && l81.l0(l81Var).getFragmentStack().size() >= 2) {
                        e eVar = (e) l81.n0(l81Var).getFragmentStack().get(l81.m0(l81Var).getFragmentStack().size() - 2);
                        if (eVar instanceof cv1) {
                            l81Var.finishFragment();
                            ((cv1) eVar).l8(a3.h);
                            return false;
                        }
                    } else if (a3 != null && l81Var.O != null) {
                        l81Var.finishFragment();
                        l81Var.O.l8(a3.h);
                    }
                }
            }
        }
        return false;
    }
}
