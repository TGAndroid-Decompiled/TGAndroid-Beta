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
public final class h91 extends GestureDetector.SimpleOnGestureListener {
    public final Context a;
    public final j91 b;

    public h91(j91 j91Var, Context context) {
        this.b = j91Var;
        this.a = context;
    }

    public final k91 a(float f, float f2) {
        k91 k91Var;
        j91 j91Var = this.b;
        if (j91Var.n != null) {
            int i = j91Var.e;
            float measuredWidth = j91Var.getMeasuredWidth() / 7.0f;
            float L = hm.L(52.0f);
            int L2 = hm.L(44.0f) / 2;
            int i2 = 0;
            for (int i3 = 0; i3 < j91Var.d; i3++) {
                float f3 = (measuredWidth / 2.0f) + (i * measuredWidth);
                float L3 = (L / 2.0f) + (i2 * L) + hm.L(44.0f);
                float f4 = L2;
                if (f >= f3 - f4 && f <= f3 + f4 && f2 >= L3 - f4 && f2 <= L3 + f4 && (k91Var = (k91) j91Var.n.get(i3, null)) != null) {
                    return k91Var;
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
        final k91 a;
        super.onLongPress(motionEvent);
        j91 j91Var = this.b;
        m91 m91Var = j91Var.y;
        if (m91Var.f0 == 0 && !hm.O1() && (a = a(motionEvent.getX(), motionEvent.getY())) != null) {
            try {
                j91Var.performHapticFeedback(0);
            } catch (Exception unused) {
            }
            Bundle bundle = new Bundle();
            long j = m91Var.y;
            if (j > 0) {
                bundle.putLong("user_id", j);
            } else {
                bundle.putLong("chat_id", -j);
            }
            bundle.putInt("start_from_date", a.h);
            bundle.putBoolean("need_remove_previous_same_chat_activity", false);
            zv1 zv1Var = new zv1(bundle);
            ActionBarPopupWindow$ActionBarPopupWindowLayout actionBarPopupWindow$ActionBarPopupWindowLayout = new ActionBarPopupWindow$ActionBarPopupWindowLayout(2131232581, 0, m91Var.getResourceProvider(), m91Var.getParentActivity());
            asb.h(brb.G8, m91Var.getResourceProvider(), actionBarPopupWindow$ActionBarPopupWindowLayout);
            a8 a8Var = new a8(m91Var.getParentActivity(), true, false);
            a8Var.j(nd6.M0(2131748787, null), 2131232230, null);
            a8Var.setMinimumWidth(160);
            a8Var.setOnClickListener(new View.OnClickListener(this) {
                public final h91 b;

                {
                    this.b = this;
                }

                @Override
                public final void onClick(View view) {
                    qm5 qm5Var;
                    qm5 qm5Var2;
                    qm5 qm5Var3;
                    qm5 qm5Var4;
                    byte b = r3;
                    k91 k91Var = a;
                    h91 h91Var = this.b;
                    switch (b) {
                        case 0:
                            m91 m91Var2 = h91Var.b.y;
                            qm5Var = ((e) m91Var2).parentLayout;
                            if (qm5Var != null) {
                                qm5Var2 = ((e) m91Var2).parentLayout;
                                if (qm5Var2.getFragmentStack().size() >= 3) {
                                    qm5Var3 = ((e) m91Var2).parentLayout;
                                    List fragmentStack = qm5Var3.getFragmentStack();
                                    qm5Var4 = ((e) m91Var2).parentLayout;
                                    e eVar = (e) fragmentStack.get(qm5Var4.getFragmentStack().size() - 3);
                                    if (eVar instanceof zv1) {
                                        hm.d3(new tv0(h91Var, (zv1) eVar, k91Var, (byte) 12), 300L);
                                    }
                                }
                            }
                            m91Var2.finishPreviewFragment();
                            return;
                        default:
                            m91 m91Var3 = h91Var.b.y;
                            int i = k91Var.h;
                            m91Var3.R = i;
                            m91Var3.Q = i;
                            m91Var3.H = true;
                            m91Var3.C0();
                            m91Var3.t0();
                            m91Var3.finishPreviewFragment();
                            return;
                    }
                }
            });
            actionBarPopupWindow$ActionBarPopupWindowLayout.addView(a8Var);
            if (m91Var.e0) {
                a8 a8Var2 = new a8(m91Var.getParentActivity(), false, false);
                a8Var2.j(nd6.M0(2131745346, null), 2131232363, null);
                a8Var2.setMinimumWidth(160);
                a8Var2.setOnClickListener(new View.OnClickListener(this) {
                    public final h91 b;

                    {
                        this.b = this;
                    }

                    @Override
                    public final void onClick(View view) {
                        qm5 qm5Var;
                        qm5 qm5Var2;
                        qm5 qm5Var3;
                        qm5 qm5Var4;
                        byte b = r3;
                        k91 k91Var = a;
                        h91 h91Var = this.b;
                        switch (b) {
                            case 0:
                                m91 m91Var2 = h91Var.b.y;
                                qm5Var = ((e) m91Var2).parentLayout;
                                if (qm5Var != null) {
                                    qm5Var2 = ((e) m91Var2).parentLayout;
                                    if (qm5Var2.getFragmentStack().size() >= 3) {
                                        qm5Var3 = ((e) m91Var2).parentLayout;
                                        List fragmentStack = qm5Var3.getFragmentStack();
                                        qm5Var4 = ((e) m91Var2).parentLayout;
                                        e eVar = (e) fragmentStack.get(qm5Var4.getFragmentStack().size() - 3);
                                        if (eVar instanceof zv1) {
                                            hm.d3(new tv0(h91Var, (zv1) eVar, k91Var, (byte) 12), 300L);
                                        }
                                    }
                                }
                                m91Var2.finishPreviewFragment();
                                return;
                            default:
                                m91 m91Var3 = h91Var.b.y;
                                int i = k91Var.h;
                                m91Var3.R = i;
                                m91Var3.Q = i;
                                m91Var3.H = true;
                                m91Var3.C0();
                                m91Var3.t0();
                                m91Var3.finishPreviewFragment();
                                return;
                        }
                    }
                });
                actionBarPopupWindow$ActionBarPopupWindowLayout.addView(a8Var2);
                a8 a8Var3 = new a8(m91Var.getParentActivity(), false, true);
                a8Var3.j(nd6.M0(2131752022, null), 2131232114, null);
                a8Var3.setMinimumWidth(160);
                a8Var3.setOnClickListener(new View.OnClickListener(this) {
                    public final h91 b;

                    {
                        this.b = this;
                    }

                    @Override
                    public final void onClick(View view) {
                        qm5 qm5Var;
                        qm5 qm5Var2;
                        qm5 qm5Var3;
                        byte b = r2;
                        h91 h91Var = this.b;
                        switch (b) {
                            case 0:
                                m91 m91Var2 = h91Var.b.y;
                                qm5Var = ((e) m91Var2).parentLayout;
                                if (qm5Var.getFragmentStack().size() >= 3) {
                                    qm5Var2 = ((e) m91Var2).parentLayout;
                                    List fragmentStack = qm5Var2.getFragmentStack();
                                    qm5Var3 = ((e) m91Var2).parentLayout;
                                    e eVar = (e) fragmentStack.get(qm5Var3.getFragmentStack().size() - 3);
                                    if (eVar instanceof zv1) {
                                        jk.q(m91Var2, 1, m91Var2.getMessagesController().Y1(Long.valueOf(m91Var2.y)), null, false, new nz6(h91Var, (zv1) eVar, false, (byte) 12), null);
                                    }
                                }
                                m91Var2.finishPreviewFragment();
                                return;
                            default:
                                h91Var.b.y.finishPreviewFragment();
                                return;
                        }
                    }
                });
                actionBarPopupWindow$ActionBarPopupWindowLayout.addView(a8Var3);
            }
            actionBarPopupWindow$ActionBarPopupWindowLayout.setFitItems(true);
            m91Var.w = new tb((byte) 4, this.a, this);
            m91Var.w.setOnClickListener(new View.OnClickListener(this) {
                public final h91 b;

                {
                    this.b = this;
                }

                @Override
                public final void onClick(View view) {
                    qm5 qm5Var;
                    qm5 qm5Var2;
                    qm5 qm5Var3;
                    byte b = r2;
                    h91 h91Var = this.b;
                    switch (b) {
                        case 0:
                            m91 m91Var2 = h91Var.b.y;
                            qm5Var = ((e) m91Var2).parentLayout;
                            if (qm5Var.getFragmentStack().size() >= 3) {
                                qm5Var2 = ((e) m91Var2).parentLayout;
                                List fragmentStack = qm5Var2.getFragmentStack();
                                qm5Var3 = ((e) m91Var2).parentLayout;
                                e eVar = (e) fragmentStack.get(qm5Var3.getFragmentStack().size() - 3);
                                if (eVar instanceof zv1) {
                                    jk.q(m91Var2, 1, m91Var2.getMessagesController().Y1(Long.valueOf(m91Var2.y)), null, false, new nz6(h91Var, (zv1) eVar, false, (byte) 12), null);
                                }
                            }
                            m91Var2.finishPreviewFragment();
                            return;
                        default:
                            h91Var.b.y.finishPreviewFragment();
                            return;
                    }
                }
            });
            m91Var.w.setVisibility(8);
            m91Var.w.setFitsSystemWindows(true);
            m91.q0(m91Var).getOverlayContainerView().addView(m91Var.w, dve.c(-1.0f, -1));
            m91Var.y0();
            m91Var.presentFragmentAsPreviewWithMenu(zv1Var, actionBarPopupWindow$ActionBarPopupWindowLayout);
        }
    }

    @Override
    public final boolean onSingleTapUp(MotionEvent motionEvent) {
        k91 a;
        s67 s67Var;
        e29 e29Var;
        j91 j91Var = this.b;
        m91 m91Var = j91Var.y;
        if (m91.l0(m91Var) != null) {
            if (((m91Var.f0 == 1 && j91Var.n != null) || m91Var.g0 != null) && (a = a(motionEvent.getX(), motionEvent.getY())) != null && (s67Var = a.a) != null && (e29Var = m91Var.N) != null) {
                if (m91Var.g0 != null) {
                    lfb orCreateStoryViewer = m91Var.getOrCreateStoryViewer();
                    Context context = j91Var.getContext();
                    s67 s67Var2 = a.a;
                    TL_stories.StoryItem storyItem = s67Var2.l;
                    int e1 = s67Var2.e1();
                    s8b s8bVar = m91Var.g0;
                    jcd jcdVar = m91Var.h0;
                    orCreateStoryViewer.h = aec.t0;
                    ArrayList arrayList = new ArrayList();
                    arrayList.add(Long.valueOf(s8bVar.d));
                    orCreateStoryViewer.P0 = e1;
                    orCreateStoryViewer.K(context, storyItem, arrayList, 0, s8bVar, null, jcdVar, true);
                } else {
                    int e12 = s67Var.e1();
                    int i = a.c;
                    zla zlaVar = (zla) e29Var.b;
                    ola[] olaVarArr = zlaVar.w1;
                    int i2 = -1;
                    for (int i3 = 0; i3 < olaVarArr[0].a.size(); i3++) {
                        if (((s67) olaVarArr[0].a.get(i3)).e1() == e12) {
                            i2 = i3;
                        }
                    }
                    uka P = zlaVar.P(0);
                    if (i2 >= 0 && P != null) {
                        P.x.g1(i2, 0);
                    } else {
                        zlaVar.v0(0, e12, i, true);
                    }
                    if (P != null) {
                        P.J = e12;
                        P.K = false;
                    }
                    m91Var.finishFragment();
                }
            }
            if (j91Var.n != null) {
                if (m91Var.H) {
                    k91 a2 = a(motionEvent.getX(), motionEvent.getY());
                    if (a2 != null) {
                        ValueAnimator valueAnimator = m91Var.S;
                        if (valueAnimator != null) {
                            valueAnimator.cancel();
                            m91Var.S = null;
                        }
                        int i4 = m91Var.Q;
                        if (i4 == 0 && m91Var.R == 0) {
                            int i5 = a2.h;
                            m91Var.R = i5;
                            m91Var.Q = i5;
                        } else {
                            int i6 = a2.h;
                            int i7 = m91Var.R;
                            if (i4 == i6) {
                                if (i7 == i6) {
                                    m91Var.R = 0;
                                    m91Var.Q = 0;
                                } else {
                                    m91Var.Q = i7;
                                }
                            } else if (i7 == i6) {
                                m91Var.R = i4;
                            } else if (i4 == i7) {
                                if (i6 > i7) {
                                    m91Var.R = i6;
                                } else {
                                    m91Var.Q = i6;
                                }
                            } else {
                                m91Var.R = i6;
                                m91Var.Q = i6;
                            }
                        }
                        m91Var.C0();
                        m91Var.t0();
                        return false;
                    }
                } else {
                    k91 a3 = a(motionEvent.getX(), motionEvent.getY());
                    if (a3 != null && m91.m0(m91Var) != null && m91.n0(m91Var).getFragmentStack().size() >= 2) {
                        e eVar = (e) m91.p0(m91Var).getFragmentStack().get(m91.o0(m91Var).getFragmentStack().size() - 2);
                        if (eVar instanceof zv1) {
                            m91Var.finishFragment();
                            ((zv1) eVar).m8(a3.h);
                            return false;
                        }
                    } else if (a3 != null && m91Var.O != null) {
                        m91Var.finishFragment();
                        m91Var.O.m8(a3.h);
                    }
                }
            }
        }
        return false;
    }
}
