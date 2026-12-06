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
public final class k91 extends GestureDetector.SimpleOnGestureListener {
    public final Context a;
    public final m91 b;

    public k91(m91 m91Var, Context context) {
        this.b = m91Var;
        this.a = context;
    }

    public final n91 a(float f, float f2) {
        n91 n91Var;
        m91 m91Var = this.b;
        if (m91Var.n != null) {
            int i = m91Var.e;
            float measuredWidth = m91Var.getMeasuredWidth() / 7.0f;
            float M = ul.M(52.0f);
            int M2 = ul.M(44.0f) / 2;
            int i2 = 0;
            for (int i3 = 0; i3 < m91Var.d; i3++) {
                float f3 = (measuredWidth / 2.0f) + (i * measuredWidth);
                float M3 = (M / 2.0f) + (i2 * M) + ul.M(44.0f);
                float f4 = M2;
                if (f >= f3 - f4 && f <= f3 + f4 && f2 >= M3 - f4 && f2 <= M3 + f4 && (n91Var = (n91) m91Var.n.get(i3, null)) != null) {
                    return n91Var;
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
        final n91 a;
        super.onLongPress(motionEvent);
        m91 m91Var = this.b;
        p91 p91Var = m91Var.y;
        if (p91Var.f0 == 0 && !ul.Q1() && (a = a(motionEvent.getX(), motionEvent.getY())) != null) {
            try {
                m91Var.performHapticFeedback(0);
            } catch (Exception unused) {
            }
            Bundle bundle = new Bundle();
            long j = p91Var.y;
            if (j > 0) {
                bundle.putLong("user_id", j);
            } else {
                bundle.putLong("chat_id", -j);
            }
            bundle.putInt("start_from_date", a.h);
            bundle.putBoolean("need_remove_previous_same_chat_activity", false);
            gw1 gw1Var = new gw1(bundle);
            ActionBarPopupWindow$ActionBarPopupWindowLayout actionBarPopupWindow$ActionBarPopupWindowLayout = new ActionBarPopupWindow$ActionBarPopupWindowLayout(2131232588, 0, p91Var.getResourceProvider(), p91Var.getParentActivity());
            qwb.h(svb.G8, p91Var.getResourceProvider(), actionBarPopupWindow$ActionBarPopupWindowLayout);
            c8 c8Var = new c8(p91Var.getParentActivity(), true, false);
            c8Var.k(fg6.M0(2131748812, null), 2131232232, null);
            c8Var.setMinimumWidth(160);
            c8Var.setOnClickListener(new View.OnClickListener(this) {
                public final k91 b;

                {
                    this.b = this;
                }

                @Override
                public final void onClick(View view) {
                    fp5 fp5Var;
                    fp5 fp5Var2;
                    fp5 fp5Var3;
                    fp5 fp5Var4;
                    byte b = r3;
                    n91 n91Var = a;
                    k91 k91Var = this.b;
                    switch (b) {
                        case 0:
                            p91 p91Var2 = k91Var.b.y;
                            fp5Var = ((e) p91Var2).parentLayout;
                            if (fp5Var != null) {
                                fp5Var2 = ((e) p91Var2).parentLayout;
                                if (fp5Var2.getFragmentStack().size() >= 3) {
                                    fp5Var3 = ((e) p91Var2).parentLayout;
                                    List fragmentStack = fp5Var3.getFragmentStack();
                                    fp5Var4 = ((e) p91Var2).parentLayout;
                                    e eVar = (e) fragmentStack.get(fp5Var4.getFragmentStack().size() - 3);
                                    if (eVar instanceof gw1) {
                                        ul.f3(new xv0(k91Var, (gw1) eVar, n91Var, (byte) 12), 300L);
                                    }
                                }
                            }
                            p91Var2.finishPreviewFragment();
                            return;
                        default:
                            p91 p91Var3 = k91Var.b.y;
                            int i = n91Var.h;
                            p91Var3.R = i;
                            p91Var3.Q = i;
                            p91Var3.H = true;
                            p91Var3.C0();
                            p91Var3.t0();
                            p91Var3.finishPreviewFragment();
                            return;
                    }
                }
            });
            actionBarPopupWindow$ActionBarPopupWindowLayout.addView(c8Var);
            if (p91Var.e0) {
                c8 c8Var2 = new c8(p91Var.getParentActivity(), false, false);
                c8Var2.k(fg6.M0(2131745323, null), 2131232365, null);
                c8Var2.setMinimumWidth(160);
                c8Var2.setOnClickListener(new View.OnClickListener(this) {
                    public final k91 b;

                    {
                        this.b = this;
                    }

                    @Override
                    public final void onClick(View view) {
                        fp5 fp5Var;
                        fp5 fp5Var2;
                        fp5 fp5Var3;
                        fp5 fp5Var4;
                        byte b = r3;
                        n91 n91Var = a;
                        k91 k91Var = this.b;
                        switch (b) {
                            case 0:
                                p91 p91Var2 = k91Var.b.y;
                                fp5Var = ((e) p91Var2).parentLayout;
                                if (fp5Var != null) {
                                    fp5Var2 = ((e) p91Var2).parentLayout;
                                    if (fp5Var2.getFragmentStack().size() >= 3) {
                                        fp5Var3 = ((e) p91Var2).parentLayout;
                                        List fragmentStack = fp5Var3.getFragmentStack();
                                        fp5Var4 = ((e) p91Var2).parentLayout;
                                        e eVar = (e) fragmentStack.get(fp5Var4.getFragmentStack().size() - 3);
                                        if (eVar instanceof gw1) {
                                            ul.f3(new xv0(k91Var, (gw1) eVar, n91Var, (byte) 12), 300L);
                                        }
                                    }
                                }
                                p91Var2.finishPreviewFragment();
                                return;
                            default:
                                p91 p91Var3 = k91Var.b.y;
                                int i = n91Var.h;
                                p91Var3.R = i;
                                p91Var3.Q = i;
                                p91Var3.H = true;
                                p91Var3.C0();
                                p91Var3.t0();
                                p91Var3.finishPreviewFragment();
                                return;
                        }
                    }
                });
                actionBarPopupWindow$ActionBarPopupWindowLayout.addView(c8Var2);
                c8 c8Var3 = new c8(p91Var.getParentActivity(), false, true);
                c8Var3.k(fg6.M0(2131752047, null), 2131232116, null);
                c8Var3.setMinimumWidth(160);
                c8Var3.setOnClickListener(new View.OnClickListener(this) {
                    public final k91 b;

                    {
                        this.b = this;
                    }

                    @Override
                    public final void onClick(View view) {
                        fp5 fp5Var;
                        fp5 fp5Var2;
                        fp5 fp5Var3;
                        byte b = r2;
                        k91 k91Var = this.b;
                        switch (b) {
                            case 0:
                                p91 p91Var2 = k91Var.b.y;
                                fp5Var = ((e) p91Var2).parentLayout;
                                if (fp5Var.getFragmentStack().size() >= 3) {
                                    fp5Var2 = ((e) p91Var2).parentLayout;
                                    List fragmentStack = fp5Var2.getFragmentStack();
                                    fp5Var3 = ((e) p91Var2).parentLayout;
                                    e eVar = (e) fragmentStack.get(fp5Var3.getFragmentStack().size() - 3);
                                    if (eVar instanceof gw1) {
                                        xj.q(p91Var2, 1, p91Var2.getMessagesController().X1(Long.valueOf(p91Var2.y)), null, false, new fj2(k91Var, (gw1) eVar, false, (byte) 12), null);
                                    }
                                }
                                p91Var2.finishPreviewFragment();
                                return;
                            default:
                                k91Var.b.y.finishPreviewFragment();
                                return;
                        }
                    }
                });
                actionBarPopupWindow$ActionBarPopupWindowLayout.addView(c8Var3);
            }
            actionBarPopupWindow$ActionBarPopupWindowLayout.setFitItems(true);
            p91Var.w = new vb((byte) 4, this.a, this);
            p91Var.w.setOnClickListener(new View.OnClickListener(this) {
                public final k91 b;

                {
                    this.b = this;
                }

                @Override
                public final void onClick(View view) {
                    fp5 fp5Var;
                    fp5 fp5Var2;
                    fp5 fp5Var3;
                    byte b = r2;
                    k91 k91Var = this.b;
                    switch (b) {
                        case 0:
                            p91 p91Var2 = k91Var.b.y;
                            fp5Var = ((e) p91Var2).parentLayout;
                            if (fp5Var.getFragmentStack().size() >= 3) {
                                fp5Var2 = ((e) p91Var2).parentLayout;
                                List fragmentStack = fp5Var2.getFragmentStack();
                                fp5Var3 = ((e) p91Var2).parentLayout;
                                e eVar = (e) fragmentStack.get(fp5Var3.getFragmentStack().size() - 3);
                                if (eVar instanceof gw1) {
                                    xj.q(p91Var2, 1, p91Var2.getMessagesController().X1(Long.valueOf(p91Var2.y)), null, false, new fj2(k91Var, (gw1) eVar, false, (byte) 12), null);
                                }
                            }
                            p91Var2.finishPreviewFragment();
                            return;
                        default:
                            k91Var.b.y.finishPreviewFragment();
                            return;
                    }
                }
            });
            p91Var.w.setVisibility(8);
            p91Var.w.setFitsSystemWindows(true);
            p91.q0(p91Var).getOverlayContainerView().addView(p91Var.w, n0f.c(-1.0f, -1));
            p91Var.y0();
            p91Var.presentFragmentAsPreviewWithMenu(gw1Var, actionBarPopupWindow$ActionBarPopupWindowLayout);
        }
    }

    @Override
    public final boolean onSingleTapUp(MotionEvent motionEvent) {
        n91 a;
        k97 k97Var;
        he9 he9Var;
        m91 m91Var = this.b;
        p91 p91Var = m91Var.y;
        if (p91.l0(p91Var) != null) {
            if (((p91Var.f0 == 1 && m91Var.n != null) || p91Var.g0 != null) && (a = a(motionEvent.getX(), motionEvent.getY())) != null && (k97Var = a.a) != null && (he9Var = p91Var.N) != null) {
                if (p91Var.g0 != null) {
                    dkb orCreateStoryViewer = p91Var.getOrCreateStoryViewer();
                    Context context = m91Var.getContext();
                    k97 k97Var2 = a.a;
                    TL_stories.StoryItem storyItem = k97Var2.l;
                    int f1 = k97Var2.f1();
                    odb odbVar = p91Var.g0;
                    in6 in6Var = p91Var.h0;
                    orCreateStoryViewer.h = uic.t0;
                    ArrayList arrayList = new ArrayList();
                    arrayList.add(Long.valueOf(odbVar.d));
                    orCreateStoryViewer.P0 = f1;
                    orCreateStoryViewer.K(context, storyItem, arrayList, 0, odbVar, null, in6Var, true);
                } else {
                    int f12 = k97Var.f1();
                    int i = a.c;
                    oqa oqaVar = (oqa) he9Var.b;
                    dqa[] dqaVarArr = oqaVar.w1;
                    int i2 = -1;
                    for (int i3 = 0; i3 < dqaVarArr[0].a.size(); i3++) {
                        if (((k97) dqaVarArr[0].a.get(i3)).f1() == f12) {
                            i2 = i3;
                        }
                    }
                    jpa R = oqaVar.R(0);
                    if (i2 >= 0 && R != null) {
                        R.x.g1(i2, 0);
                    } else {
                        oqaVar.z0(0, f12, i, true);
                    }
                    if (R != null) {
                        R.J = f12;
                        R.K = false;
                    }
                    p91Var.finishFragment();
                }
            }
            if (m91Var.n != null) {
                if (p91Var.H) {
                    n91 a2 = a(motionEvent.getX(), motionEvent.getY());
                    if (a2 != null) {
                        ValueAnimator valueAnimator = p91Var.S;
                        if (valueAnimator != null) {
                            valueAnimator.cancel();
                            p91Var.S = null;
                        }
                        int i4 = p91Var.Q;
                        if (i4 == 0 && p91Var.R == 0) {
                            int i5 = a2.h;
                            p91Var.R = i5;
                            p91Var.Q = i5;
                        } else {
                            int i6 = a2.h;
                            int i7 = p91Var.R;
                            if (i4 == i6) {
                                if (i7 == i6) {
                                    p91Var.R = 0;
                                    p91Var.Q = 0;
                                } else {
                                    p91Var.Q = i7;
                                }
                            } else if (i7 == i6) {
                                p91Var.R = i4;
                            } else if (i4 == i7) {
                                if (i6 > i7) {
                                    p91Var.R = i6;
                                } else {
                                    p91Var.Q = i6;
                                }
                            } else {
                                p91Var.R = i6;
                                p91Var.Q = i6;
                            }
                        }
                        p91Var.C0();
                        p91Var.t0();
                        return false;
                    }
                } else {
                    n91 a3 = a(motionEvent.getX(), motionEvent.getY());
                    if (a3 != null && p91.m0(p91Var) != null && p91.n0(p91Var).getFragmentStack().size() >= 2) {
                        e eVar = (e) p91.p0(p91Var).getFragmentStack().get(p91.o0(p91Var).getFragmentStack().size() - 2);
                        if (eVar instanceof gw1) {
                            p91Var.finishFragment();
                            ((gw1) eVar).l8(a3.h);
                            return false;
                        }
                    } else if (a3 != null && p91Var.O != null) {
                        p91Var.finishFragment();
                        p91Var.O.l8(a3.h);
                    }
                }
            }
        }
        return false;
    }
}
