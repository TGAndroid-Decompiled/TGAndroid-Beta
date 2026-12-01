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
public final class s81 extends GestureDetector.SimpleOnGestureListener {
    public final Context a;
    public final u81 b;

    public s81(u81 u81Var, Context context) {
        this.b = u81Var;
        this.a = context;
    }

    public final v81 a(float f, float f2) {
        v81 v81Var;
        u81 u81Var = this.b;
        if (u81Var.n != null) {
            int i = u81Var.e;
            float measuredWidth = u81Var.getMeasuredWidth() / 7.0f;
            float M = gl.M(52.0f);
            int M2 = gl.M(44.0f) / 2;
            int i2 = 0;
            for (int i3 = 0; i3 < u81Var.d; i3++) {
                float f3 = (measuredWidth / 2.0f) + (i * measuredWidth);
                float M3 = (M / 2.0f) + (i2 * M) + gl.M(44.0f);
                float f4 = M2;
                if (f >= f3 - f4 && f <= f3 + f4 && f2 >= M3 - f4 && f2 <= M3 + f4 && (v81Var = (v81) u81Var.n.get(i3, null)) != null) {
                    return v81Var;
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
        final v81 a;
        super.onLongPress(motionEvent);
        u81 u81Var = this.b;
        x81 x81Var = u81Var.y;
        if (x81Var.f0 == 0 && !gl.P1() && (a = a(motionEvent.getX(), motionEvent.getY())) != null) {
            try {
                u81Var.performHapticFeedback(0);
            } catch (Exception unused) {
            }
            Bundle bundle = new Bundle();
            long j = x81Var.y;
            if (j > 0) {
                bundle.putLong("user_id", j);
            } else {
                bundle.putLong("chat_id", -j);
            }
            bundle.putInt("start_from_date", a.h);
            bundle.putBoolean("need_remove_previous_same_chat_activity", false);
            ov1 ov1Var = new ov1(bundle);
            ActionBarPopupWindow$ActionBarPopupWindowLayout actionBarPopupWindow$ActionBarPopupWindowLayout = new ActionBarPopupWindow$ActionBarPopupWindowLayout(2131232584, 0, x81Var.getResourceProvider(), x81Var.getParentActivity());
            cub.h(etb.G8, x81Var.getResourceProvider(), actionBarPopupWindow$ActionBarPopupWindowLayout);
            a8 a8Var = new a8(x81Var.getParentActivity(), true, false);
            a8Var.j(ue6.M0(2131748811, null), 2131232232, null);
            a8Var.setMinimumWidth(160);
            a8Var.setOnClickListener(new View.OnClickListener(this) {
                public final s81 b;

                {
                    this.b = this;
                }

                @Override
                public final void onClick(View view) {
                    wn5 wn5Var;
                    wn5 wn5Var2;
                    wn5 wn5Var3;
                    wn5 wn5Var4;
                    byte b = r3;
                    v81 v81Var = a;
                    s81 s81Var = this.b;
                    switch (b) {
                        case 0:
                            x81 x81Var2 = s81Var.b.y;
                            wn5Var = ((e) x81Var2).parentLayout;
                            if (wn5Var != null) {
                                wn5Var2 = ((e) x81Var2).parentLayout;
                                if (wn5Var2.getFragmentStack().size() >= 3) {
                                    wn5Var3 = ((e) x81Var2).parentLayout;
                                    List fragmentStack = wn5Var3.getFragmentStack();
                                    wn5Var4 = ((e) x81Var2).parentLayout;
                                    e eVar = (e) fragmentStack.get(wn5Var4.getFragmentStack().size() - 3);
                                    if (eVar instanceof ov1) {
                                        gl.e3(new fv0(s81Var, (ov1) eVar, v81Var, (byte) 12), 300L);
                                    }
                                }
                            }
                            x81Var2.finishPreviewFragment();
                            return;
                        default:
                            x81 x81Var3 = s81Var.b.y;
                            int i = v81Var.h;
                            x81Var3.R = i;
                            x81Var3.Q = i;
                            x81Var3.H = true;
                            x81Var3.C0();
                            x81Var3.t0();
                            x81Var3.finishPreviewFragment();
                            return;
                    }
                }
            });
            actionBarPopupWindow$ActionBarPopupWindowLayout.addView(a8Var);
            if (x81Var.e0) {
                a8 a8Var2 = new a8(x81Var.getParentActivity(), false, false);
                a8Var2.j(ue6.M0(2131745368, null), 2131232365, null);
                a8Var2.setMinimumWidth(160);
                a8Var2.setOnClickListener(new View.OnClickListener(this) {
                    public final s81 b;

                    {
                        this.b = this;
                    }

                    @Override
                    public final void onClick(View view) {
                        wn5 wn5Var;
                        wn5 wn5Var2;
                        wn5 wn5Var3;
                        wn5 wn5Var4;
                        byte b = r3;
                        v81 v81Var = a;
                        s81 s81Var = this.b;
                        switch (b) {
                            case 0:
                                x81 x81Var2 = s81Var.b.y;
                                wn5Var = ((e) x81Var2).parentLayout;
                                if (wn5Var != null) {
                                    wn5Var2 = ((e) x81Var2).parentLayout;
                                    if (wn5Var2.getFragmentStack().size() >= 3) {
                                        wn5Var3 = ((e) x81Var2).parentLayout;
                                        List fragmentStack = wn5Var3.getFragmentStack();
                                        wn5Var4 = ((e) x81Var2).parentLayout;
                                        e eVar = (e) fragmentStack.get(wn5Var4.getFragmentStack().size() - 3);
                                        if (eVar instanceof ov1) {
                                            gl.e3(new fv0(s81Var, (ov1) eVar, v81Var, (byte) 12), 300L);
                                        }
                                    }
                                }
                                x81Var2.finishPreviewFragment();
                                return;
                            default:
                                x81 x81Var3 = s81Var.b.y;
                                int i = v81Var.h;
                                x81Var3.R = i;
                                x81Var3.Q = i;
                                x81Var3.H = true;
                                x81Var3.C0();
                                x81Var3.t0();
                                x81Var3.finishPreviewFragment();
                                return;
                        }
                    }
                });
                actionBarPopupWindow$ActionBarPopupWindowLayout.addView(a8Var2);
                a8 a8Var3 = new a8(x81Var.getParentActivity(), false, true);
                a8Var3.j(ue6.M0(2131752046, null), 2131232116, null);
                a8Var3.setMinimumWidth(160);
                a8Var3.setOnClickListener(new View.OnClickListener(this) {
                    public final s81 b;

                    {
                        this.b = this;
                    }

                    @Override
                    public final void onClick(View view) {
                        wn5 wn5Var;
                        wn5 wn5Var2;
                        wn5 wn5Var3;
                        byte b = r2;
                        s81 s81Var = this.b;
                        switch (b) {
                            case 0:
                                x81 x81Var2 = s81Var.b.y;
                                wn5Var = ((e) x81Var2).parentLayout;
                                if (wn5Var.getFragmentStack().size() >= 3) {
                                    wn5Var2 = ((e) x81Var2).parentLayout;
                                    List fragmentStack = wn5Var2.getFragmentStack();
                                    wn5Var3 = ((e) x81Var2).parentLayout;
                                    e eVar = (e) fragmentStack.get(wn5Var3.getFragmentStack().size() - 3);
                                    if (eVar instanceof ov1) {
                                        ij.q(x81Var2, 1, x81Var2.getMessagesController().X1(Long.valueOf(x81Var2.y)), null, false, new ni2(s81Var, (ov1) eVar, false, (byte) 13), null);
                                    }
                                }
                                x81Var2.finishPreviewFragment();
                                return;
                            default:
                                s81Var.b.y.finishPreviewFragment();
                                return;
                        }
                    }
                });
                actionBarPopupWindow$ActionBarPopupWindowLayout.addView(a8Var3);
            }
            actionBarPopupWindow$ActionBarPopupWindowLayout.setFitItems(true);
            x81Var.w = new sb((byte) 4, this.a, this);
            x81Var.w.setOnClickListener(new View.OnClickListener(this) {
                public final s81 b;

                {
                    this.b = this;
                }

                @Override
                public final void onClick(View view) {
                    wn5 wn5Var;
                    wn5 wn5Var2;
                    wn5 wn5Var3;
                    byte b = r2;
                    s81 s81Var = this.b;
                    switch (b) {
                        case 0:
                            x81 x81Var2 = s81Var.b.y;
                            wn5Var = ((e) x81Var2).parentLayout;
                            if (wn5Var.getFragmentStack().size() >= 3) {
                                wn5Var2 = ((e) x81Var2).parentLayout;
                                List fragmentStack = wn5Var2.getFragmentStack();
                                wn5Var3 = ((e) x81Var2).parentLayout;
                                e eVar = (e) fragmentStack.get(wn5Var3.getFragmentStack().size() - 3);
                                if (eVar instanceof ov1) {
                                    ij.q(x81Var2, 1, x81Var2.getMessagesController().X1(Long.valueOf(x81Var2.y)), null, false, new ni2(s81Var, (ov1) eVar, false, (byte) 13), null);
                                }
                            }
                            x81Var2.finishPreviewFragment();
                            return;
                        default:
                            s81Var.b.y.finishPreviewFragment();
                            return;
                    }
                }
            });
            x81Var.w.setVisibility(8);
            x81Var.w.setFitsSystemWindows(true);
            x81.q0(x81Var).getOverlayContainerView().addView(x81Var.w, vxe.c(-1.0f, -1));
            x81Var.y0();
            x81Var.presentFragmentAsPreviewWithMenu(ov1Var, actionBarPopupWindow$ActionBarPopupWindowLayout);
        }
    }

    @Override
    public final boolean onSingleTapUp(MotionEvent motionEvent) {
        v81 a;
        z77 z77Var;
        ru8 ru8Var;
        u81 u81Var = this.b;
        x81 x81Var = u81Var.y;
        if (x81.l0(x81Var) != null) {
            if (((x81Var.f0 == 1 && u81Var.n != null) || x81Var.g0 != null) && (a = a(motionEvent.getX(), motionEvent.getY())) != null && (z77Var = a.a) != null && (ru8Var = x81Var.N) != null) {
                if (x81Var.g0 != null) {
                    ohb orCreateStoryViewer = x81Var.getOrCreateStoryViewer();
                    Context context = u81Var.getContext();
                    z77 z77Var2 = a.a;
                    TL_stories.StoryItem storyItem = z77Var2.l;
                    int e1 = z77Var2.e1();
                    xab xabVar = x81Var.g0;
                    sed sedVar = x81Var.h0;
                    orCreateStoryViewer.h = dgc.t0;
                    ArrayList arrayList = new ArrayList();
                    arrayList.add(Long.valueOf(xabVar.d));
                    orCreateStoryViewer.P0 = e1;
                    orCreateStoryViewer.K(context, storyItem, arrayList, 0, xabVar, null, sedVar, true);
                } else {
                    int e12 = z77Var.e1();
                    int i = a.c;
                    foa foaVar = (foa) ru8Var.b;
                    una[] unaVarArr = foaVar.w1;
                    int i2 = -1;
                    for (int i3 = 0; i3 < unaVarArr[0].a.size(); i3++) {
                        if (((z77) unaVarArr[0].a.get(i3)).e1() == e12) {
                            i2 = i3;
                        }
                    }
                    zma P = foaVar.P(0);
                    if (i2 >= 0 && P != null) {
                        P.x.g1(i2, 0);
                    } else {
                        foaVar.v0(0, e12, i, true);
                    }
                    if (P != null) {
                        P.J = e12;
                        P.K = false;
                    }
                    x81Var.finishFragment();
                }
            }
            if (u81Var.n != null) {
                if (x81Var.H) {
                    v81 a2 = a(motionEvent.getX(), motionEvent.getY());
                    if (a2 != null) {
                        ValueAnimator valueAnimator = x81Var.S;
                        if (valueAnimator != null) {
                            valueAnimator.cancel();
                            x81Var.S = null;
                        }
                        int i4 = x81Var.Q;
                        if (i4 == 0 && x81Var.R == 0) {
                            int i5 = a2.h;
                            x81Var.R = i5;
                            x81Var.Q = i5;
                        } else {
                            int i6 = a2.h;
                            int i7 = x81Var.R;
                            if (i4 == i6) {
                                if (i7 == i6) {
                                    x81Var.R = 0;
                                    x81Var.Q = 0;
                                } else {
                                    x81Var.Q = i7;
                                }
                            } else if (i7 == i6) {
                                x81Var.R = i4;
                            } else if (i4 == i7) {
                                if (i6 > i7) {
                                    x81Var.R = i6;
                                } else {
                                    x81Var.Q = i6;
                                }
                            } else {
                                x81Var.R = i6;
                                x81Var.Q = i6;
                            }
                        }
                        x81Var.C0();
                        x81Var.t0();
                        return false;
                    }
                } else {
                    v81 a3 = a(motionEvent.getX(), motionEvent.getY());
                    if (a3 != null && x81.m0(x81Var) != null && x81.n0(x81Var).getFragmentStack().size() >= 2) {
                        e eVar = (e) x81.p0(x81Var).getFragmentStack().get(x81.o0(x81Var).getFragmentStack().size() - 2);
                        if (eVar instanceof ov1) {
                            x81Var.finishFragment();
                            ((ov1) eVar).l8(a3.h);
                            return false;
                        }
                    } else if (a3 != null && x81Var.O != null) {
                        x81Var.finishFragment();
                        x81Var.O.l8(a3.h);
                    }
                }
            }
        }
        return false;
    }
}
