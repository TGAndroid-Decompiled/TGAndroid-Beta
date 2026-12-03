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
public final class f91 extends GestureDetector.SimpleOnGestureListener {
    public final Context a;
    public final h91 b;

    public f91(h91 h91Var, Context context) {
        this.b = h91Var;
        this.a = context;
    }

    public final i91 a(float f, float f2) {
        i91 i91Var;
        h91 h91Var = this.b;
        if (h91Var.n != null) {
            int i = h91Var.e;
            float measuredWidth = h91Var.getMeasuredWidth() / 7.0f;
            float M = pl.M(52.0f);
            int M2 = pl.M(44.0f) / 2;
            int i2 = 0;
            for (int i3 = 0; i3 < h91Var.d; i3++) {
                float f3 = (measuredWidth / 2.0f) + (i * measuredWidth);
                float M3 = (M / 2.0f) + (i2 * M) + pl.M(44.0f);
                float f4 = M2;
                if (f >= f3 - f4 && f <= f3 + f4 && f2 >= M3 - f4 && f2 <= M3 + f4 && (i91Var = (i91) h91Var.n.get(i3, null)) != null) {
                    return i91Var;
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
        final i91 a;
        super.onLongPress(motionEvent);
        h91 h91Var = this.b;
        k91 k91Var = h91Var.y;
        if (k91Var.f0 == 0 && !pl.Q1() && (a = a(motionEvent.getX(), motionEvent.getY())) != null) {
            try {
                h91Var.performHapticFeedback(0);
            } catch (Exception unused) {
            }
            Bundle bundle = new Bundle();
            long j = k91Var.y;
            if (j > 0) {
                bundle.putLong("user_id", j);
            } else {
                bundle.putLong("chat_id", -j);
            }
            bundle.putInt("start_from_date", a.h);
            bundle.putBoolean("need_remove_previous_same_chat_activity", false);
            cw1 cw1Var = new cw1(bundle);
            ActionBarPopupWindow$ActionBarPopupWindowLayout actionBarPopupWindow$ActionBarPopupWindowLayout = new ActionBarPopupWindow$ActionBarPopupWindowLayout(2131232584, 0, k91Var.getResourceProvider(), k91Var.getParentActivity());
            uub.h(wtb.G8, k91Var.getResourceProvider(), actionBarPopupWindow$ActionBarPopupWindowLayout);
            a8 a8Var = new a8(k91Var.getParentActivity(), true, false);
            a8Var.j(qf6.M0(2131748811, null), 2131232232, null);
            a8Var.setMinimumWidth(160);
            a8Var.setOnClickListener(new View.OnClickListener(this) {
                public final f91 b;

                {
                    this.b = this;
                }

                @Override
                public final void onClick(View view) {
                    so5 so5Var;
                    so5 so5Var2;
                    so5 so5Var3;
                    so5 so5Var4;
                    byte b = r3;
                    i91 i91Var = a;
                    f91 f91Var = this.b;
                    switch (b) {
                        case 0:
                            k91 k91Var2 = f91Var.b.y;
                            so5Var = ((e) k91Var2).parentLayout;
                            if (so5Var != null) {
                                so5Var2 = ((e) k91Var2).parentLayout;
                                if (so5Var2.getFragmentStack().size() >= 3) {
                                    so5Var3 = ((e) k91Var2).parentLayout;
                                    List fragmentStack = so5Var3.getFragmentStack();
                                    so5Var4 = ((e) k91Var2).parentLayout;
                                    e eVar = (e) fragmentStack.get(so5Var4.getFragmentStack().size() - 3);
                                    if (eVar instanceof cw1) {
                                        pl.f3(new sv0(f91Var, (cw1) eVar, i91Var, (byte) 12), 300L);
                                    }
                                }
                            }
                            k91Var2.finishPreviewFragment();
                            return;
                        default:
                            k91 k91Var3 = f91Var.b.y;
                            int i = i91Var.h;
                            k91Var3.R = i;
                            k91Var3.Q = i;
                            k91Var3.H = true;
                            k91Var3.C0();
                            k91Var3.t0();
                            k91Var3.finishPreviewFragment();
                            return;
                    }
                }
            });
            actionBarPopupWindow$ActionBarPopupWindowLayout.addView(a8Var);
            if (k91Var.e0) {
                a8 a8Var2 = new a8(k91Var.getParentActivity(), false, false);
                a8Var2.j(qf6.M0(2131745363, null), 2131232365, null);
                a8Var2.setMinimumWidth(160);
                a8Var2.setOnClickListener(new View.OnClickListener(this) {
                    public final f91 b;

                    {
                        this.b = this;
                    }

                    @Override
                    public final void onClick(View view) {
                        so5 so5Var;
                        so5 so5Var2;
                        so5 so5Var3;
                        so5 so5Var4;
                        byte b = r3;
                        i91 i91Var = a;
                        f91 f91Var = this.b;
                        switch (b) {
                            case 0:
                                k91 k91Var2 = f91Var.b.y;
                                so5Var = ((e) k91Var2).parentLayout;
                                if (so5Var != null) {
                                    so5Var2 = ((e) k91Var2).parentLayout;
                                    if (so5Var2.getFragmentStack().size() >= 3) {
                                        so5Var3 = ((e) k91Var2).parentLayout;
                                        List fragmentStack = so5Var3.getFragmentStack();
                                        so5Var4 = ((e) k91Var2).parentLayout;
                                        e eVar = (e) fragmentStack.get(so5Var4.getFragmentStack().size() - 3);
                                        if (eVar instanceof cw1) {
                                            pl.f3(new sv0(f91Var, (cw1) eVar, i91Var, (byte) 12), 300L);
                                        }
                                    }
                                }
                                k91Var2.finishPreviewFragment();
                                return;
                            default:
                                k91 k91Var3 = f91Var.b.y;
                                int i = i91Var.h;
                                k91Var3.R = i;
                                k91Var3.Q = i;
                                k91Var3.H = true;
                                k91Var3.C0();
                                k91Var3.t0();
                                k91Var3.finishPreviewFragment();
                                return;
                        }
                    }
                });
                actionBarPopupWindow$ActionBarPopupWindowLayout.addView(a8Var2);
                a8 a8Var3 = new a8(k91Var.getParentActivity(), false, true);
                a8Var3.j(qf6.M0(2131752046, null), 2131232116, null);
                a8Var3.setMinimumWidth(160);
                a8Var3.setOnClickListener(new View.OnClickListener(this) {
                    public final f91 b;

                    {
                        this.b = this;
                    }

                    @Override
                    public final void onClick(View view) {
                        so5 so5Var;
                        so5 so5Var2;
                        so5 so5Var3;
                        byte b = r2;
                        f91 f91Var = this.b;
                        switch (b) {
                            case 0:
                                k91 k91Var2 = f91Var.b.y;
                                so5Var = ((e) k91Var2).parentLayout;
                                if (so5Var.getFragmentStack().size() >= 3) {
                                    so5Var2 = ((e) k91Var2).parentLayout;
                                    List fragmentStack = so5Var2.getFragmentStack();
                                    so5Var3 = ((e) k91Var2).parentLayout;
                                    e eVar = (e) fragmentStack.get(so5Var3.getFragmentStack().size() - 3);
                                    if (eVar instanceof cw1) {
                                        rj.q(k91Var2, 1, k91Var2.getMessagesController().X1(Long.valueOf(k91Var2.y)), null, false, new bj2(f91Var, (cw1) eVar, false, (byte) 13), null);
                                    }
                                }
                                k91Var2.finishPreviewFragment();
                                return;
                            default:
                                f91Var.b.y.finishPreviewFragment();
                                return;
                        }
                    }
                });
                actionBarPopupWindow$ActionBarPopupWindowLayout.addView(a8Var3);
            }
            actionBarPopupWindow$ActionBarPopupWindowLayout.setFitItems(true);
            k91Var.w = new tb((byte) 4, this.a, this);
            k91Var.w.setOnClickListener(new View.OnClickListener(this) {
                public final f91 b;

                {
                    this.b = this;
                }

                @Override
                public final void onClick(View view) {
                    so5 so5Var;
                    so5 so5Var2;
                    so5 so5Var3;
                    byte b = r2;
                    f91 f91Var = this.b;
                    switch (b) {
                        case 0:
                            k91 k91Var2 = f91Var.b.y;
                            so5Var = ((e) k91Var2).parentLayout;
                            if (so5Var.getFragmentStack().size() >= 3) {
                                so5Var2 = ((e) k91Var2).parentLayout;
                                List fragmentStack = so5Var2.getFragmentStack();
                                so5Var3 = ((e) k91Var2).parentLayout;
                                e eVar = (e) fragmentStack.get(so5Var3.getFragmentStack().size() - 3);
                                if (eVar instanceof cw1) {
                                    rj.q(k91Var2, 1, k91Var2.getMessagesController().X1(Long.valueOf(k91Var2.y)), null, false, new bj2(f91Var, (cw1) eVar, false, (byte) 13), null);
                                }
                            }
                            k91Var2.finishPreviewFragment();
                            return;
                        default:
                            f91Var.b.y.finishPreviewFragment();
                            return;
                    }
                }
            });
            k91Var.w.setVisibility(8);
            k91Var.w.setFitsSystemWindows(true);
            k91.q0(k91Var).getOverlayContainerView().addView(k91Var.w, sye.c(-1.0f, -1));
            k91Var.y0();
            k91Var.presentFragmentAsPreviewWithMenu(cw1Var, actionBarPopupWindow$ActionBarPopupWindowLayout);
        }
    }

    @Override
    public final boolean onSingleTapUp(MotionEvent motionEvent) {
        i91 a;
        u87 u87Var;
        v59 v59Var;
        h91 h91Var = this.b;
        k91 k91Var = h91Var.y;
        if (k91.l0(k91Var) != null) {
            if (((k91Var.f0 == 1 && h91Var.n != null) || k91Var.g0 != null) && (a = a(motionEvent.getX(), motionEvent.getY())) != null && (u87Var = a.a) != null && (v59Var = k91Var.N) != null) {
                if (k91Var.g0 != null) {
                    hib orCreateStoryViewer = k91Var.getOrCreateStoryViewer();
                    Context context = h91Var.getContext();
                    u87 u87Var2 = a.a;
                    TL_stories.StoryItem storyItem = u87Var2.l;
                    int f1 = u87Var2.f1();
                    qbb qbbVar = k91Var.g0;
                    rfd rfdVar = k91Var.h0;
                    orCreateStoryViewer.h = ygc.t0;
                    ArrayList arrayList = new ArrayList();
                    arrayList.add(Long.valueOf(qbbVar.d));
                    orCreateStoryViewer.P0 = f1;
                    orCreateStoryViewer.K(context, storyItem, arrayList, 0, qbbVar, null, rfdVar, true);
                } else {
                    int f12 = u87Var.f1();
                    int i = a.c;
                    uoa uoaVar = (uoa) v59Var.b;
                    joa[] joaVarArr = uoaVar.w1;
                    int i2 = -1;
                    for (int i3 = 0; i3 < joaVarArr[0].a.size(); i3++) {
                        if (((u87) joaVarArr[0].a.get(i3)).f1() == f12) {
                            i2 = i3;
                        }
                    }
                    pna R = uoaVar.R(0);
                    if (i2 >= 0 && R != null) {
                        R.x.g1(i2, 0);
                    } else {
                        uoaVar.z0(0, f12, i, true);
                    }
                    if (R != null) {
                        R.J = f12;
                        R.K = false;
                    }
                    k91Var.finishFragment();
                }
            }
            if (h91Var.n != null) {
                if (k91Var.H) {
                    i91 a2 = a(motionEvent.getX(), motionEvent.getY());
                    if (a2 != null) {
                        ValueAnimator valueAnimator = k91Var.S;
                        if (valueAnimator != null) {
                            valueAnimator.cancel();
                            k91Var.S = null;
                        }
                        int i4 = k91Var.Q;
                        if (i4 == 0 && k91Var.R == 0) {
                            int i5 = a2.h;
                            k91Var.R = i5;
                            k91Var.Q = i5;
                        } else {
                            int i6 = a2.h;
                            int i7 = k91Var.R;
                            if (i4 == i6) {
                                if (i7 == i6) {
                                    k91Var.R = 0;
                                    k91Var.Q = 0;
                                } else {
                                    k91Var.Q = i7;
                                }
                            } else if (i7 == i6) {
                                k91Var.R = i4;
                            } else if (i4 == i7) {
                                if (i6 > i7) {
                                    k91Var.R = i6;
                                } else {
                                    k91Var.Q = i6;
                                }
                            } else {
                                k91Var.R = i6;
                                k91Var.Q = i6;
                            }
                        }
                        k91Var.C0();
                        k91Var.t0();
                        return false;
                    }
                } else {
                    i91 a3 = a(motionEvent.getX(), motionEvent.getY());
                    if (a3 != null && k91.m0(k91Var) != null && k91.n0(k91Var).getFragmentStack().size() >= 2) {
                        e eVar = (e) k91.p0(k91Var).getFragmentStack().get(k91.o0(k91Var).getFragmentStack().size() - 2);
                        if (eVar instanceof cw1) {
                            k91Var.finishFragment();
                            ((cw1) eVar).l8(a3.h);
                            return false;
                        }
                    } else if (a3 != null && k91Var.O != null) {
                        k91Var.finishFragment();
                        k91Var.O.l8(a3.h);
                    }
                }
            }
        }
        return false;
    }
}
