package defpackage;

import android.animation.ValueAnimator;
import android.view.VelocityTracker;
import android.view.View;
import java.util.ArrayList;
import java.util.List;
import org.telegram.tgnet.tl.TL_iv;
public final class ro9 implements View.OnClickListener {
    public final byte a;
    public final uo9 b;

    public ro9(uo9 uo9Var, byte b) {
        this.a = b;
        this.b = uo9Var;
    }

    @Override
    public final void onClick(View view) {
        int i;
        int i2;
        jl0 jl0Var;
        jl0 jl0Var2;
        TL_iv.pageBlockSlideshow pageblockslideshow;
        byte b = this.a;
        final uo9 uo9Var = this.b;
        switch (b) {
            case 0:
                ArrayList arrayList = uo9Var.F;
                int indexOf = arrayList.indexOf(view);
                if (uo9Var.O != null && uo9Var.a != null) {
                    List o = uo9Var.o();
                    if (indexOf >= 0 && indexOf < o.size() && indexOf < arrayList.size()) {
                        final m47 m47Var = (m47) o.get(indexOf);
                        by5 J = uo9Var.O.a.p3.J((View) arrayList.get(indexOf));
                        if (m47Var.n) {
                            i = 2131232385;
                            i2 = 2131751387;
                        } else {
                            i = 2131232384;
                            i2 = 2131751111;
                        }
                        J.b(i, of6.M0(i2, null), new Runnable() {
                            @Override
                            public final void run() {
                                jl0 jl0Var3;
                                jl0 jl0Var4;
                                byte b2 = r3;
                                m47 m47Var2 = m47Var;
                                uo9 uo9Var2 = uo9Var;
                                switch (b2) {
                                    case 0:
                                        qn9 qn9Var = uo9Var2.O;
                                        if (qn9Var != null && (jl0Var3 = uo9Var2.a) != null) {
                                            xn9 xn9Var = qn9Var.a;
                                            km9 km9Var = xn9Var.R3;
                                            if (km9Var != null) {
                                                km9Var.d();
                                            }
                                            m47Var2.n = !m47Var2.n;
                                            TL_iv.PageBlock Q3 = xn9.Q3(jl0Var3, m47Var2);
                                            if (Q3 instanceof TL_iv.pageBlockPhoto) {
                                                ((TL_iv.pageBlockPhoto) Q3).spoiler = m47Var2.n;
                                            } else if (Q3 instanceof TL_iv.pageBlockVideo) {
                                                ((TL_iv.pageBlockVideo) Q3).spoiler = m47Var2.n;
                                            }
                                            xn9Var.v4(jl0Var3);
                                            km9 km9Var2 = xn9Var.R3;
                                            if (km9Var2 != null) {
                                                km9Var2.h();
                                            }
                                            xn9Var.p3.onContentChanged();
                                            return;
                                        }
                                        return;
                                    default:
                                        qn9 qn9Var2 = uo9Var2.O;
                                        if (qn9Var2 != null && (jl0Var4 = uo9Var2.a) != null) {
                                            qn9Var2.a.u2(jl0Var4, m47Var2);
                                            return;
                                        }
                                        return;
                                }
                            }
                        }, false);
                        J.b(2131232116, of6.M0(2131751555, null), new Runnable() {
                            @Override
                            public final void run() {
                                jl0 jl0Var3;
                                jl0 jl0Var4;
                                byte b2 = r3;
                                m47 m47Var2 = m47Var;
                                uo9 uo9Var2 = uo9Var;
                                switch (b2) {
                                    case 0:
                                        qn9 qn9Var = uo9Var2.O;
                                        if (qn9Var != null && (jl0Var3 = uo9Var2.a) != null) {
                                            xn9 xn9Var = qn9Var.a;
                                            km9 km9Var = xn9Var.R3;
                                            if (km9Var != null) {
                                                km9Var.d();
                                            }
                                            m47Var2.n = !m47Var2.n;
                                            TL_iv.PageBlock Q3 = xn9.Q3(jl0Var3, m47Var2);
                                            if (Q3 instanceof TL_iv.pageBlockPhoto) {
                                                ((TL_iv.pageBlockPhoto) Q3).spoiler = m47Var2.n;
                                            } else if (Q3 instanceof TL_iv.pageBlockVideo) {
                                                ((TL_iv.pageBlockVideo) Q3).spoiler = m47Var2.n;
                                            }
                                            xn9Var.v4(jl0Var3);
                                            km9 km9Var2 = xn9Var.R3;
                                            if (km9Var2 != null) {
                                                km9Var2.h();
                                            }
                                            xn9Var.p3.onContentChanged();
                                            return;
                                        }
                                        return;
                                    default:
                                        qn9 qn9Var2 = uo9Var2.O;
                                        if (qn9Var2 != null && (jl0Var4 = uo9Var2.a) != null) {
                                            qn9Var2.a.u2(jl0Var4, m47Var2);
                                            return;
                                        }
                                        return;
                                }
                            }
                        }, true);
                        J.d0(0.0f, -ol.M(38.0f));
                        if (uo9Var.I) {
                            J.u = false;
                            J.v = true;
                            J.s = (short) 0;
                        }
                        J.c0();
                        return;
                    }
                    return;
                }
                return;
            case 1:
                qn9 qn9Var = uo9Var.O;
                if (qn9Var != null && (jl0Var = uo9Var.a) != null) {
                    xn9 xn9Var = qn9Var.a;
                    xn9Var.j4 = jl0Var;
                    xn9Var.p3.c(0);
                    return;
                }
                return;
            default:
                qn9 qn9Var2 = uo9Var.O;
                if (qn9Var2 != null && (jl0Var2 = uo9Var.a) != null) {
                    xn9 xn9Var2 = qn9Var2.a;
                    if (xn9.E3(jl0Var2.b)) {
                        km9 km9Var = xn9Var2.R3;
                        if (km9Var != null) {
                            km9Var.d();
                        }
                        ArrayList<TL_iv.PageBlock> j3 = xn9.j3(jl0Var2.b);
                        TL_iv.PageBlock pageBlock = jl0Var2.b;
                        TL_iv.PageCaption pageCaption = pageBlock.caption;
                        if (pageBlock instanceof TL_iv.pageBlockSlideshow) {
                            TL_iv.pageBlockCollage pageblockcollage = new TL_iv.pageBlockCollage();
                            if (j3 == null) {
                                j3 = new ArrayList<>();
                            }
                            pageblockcollage.items = j3;
                            pageblockcollage.caption = pageCaption;
                            pageblockslideshow = pageblockcollage;
                        } else {
                            TL_iv.pageBlockSlideshow pageblockslideshow2 = new TL_iv.pageBlockSlideshow();
                            if (j3 == null) {
                                j3 = new ArrayList<>();
                            }
                            pageblockslideshow2.items = j3;
                            pageblockslideshow2.caption = pageCaption;
                            pageblockslideshow = pageblockslideshow2;
                        }
                        jl0Var2.b = pageblockslideshow;
                        km9 km9Var2 = xn9Var2.R3;
                        if (km9Var2 != null) {
                            km9Var2.h();
                        }
                        View J1 = xn9Var2.J1(jl0Var2);
                        if (J1 instanceof uo9) {
                            uo9 uo9Var2 = (uo9) J1;
                            ValueAnimator valueAnimator = uo9Var2.j0;
                            if (valueAnimator != null) {
                                valueAnimator.cancel();
                                uo9Var2.j0 = null;
                            }
                            if (uo9Var2.getParent() != null) {
                                uo9Var2.getParent().requestDisallowInterceptTouchEvent(false);
                            }
                            VelocityTracker velocityTracker = uo9Var2.i0;
                            if (velocityTracker != null) {
                                velocityTracker.recycle();
                                uo9Var2.i0 = null;
                            }
                            uo9Var2.a0 = 0;
                            uo9Var2.b0 = 0.0f;
                            uo9Var2.q(true);
                            uo9Var2.requestLayout();
                            uo9Var2.invalidate();
                            return;
                        }
                        return;
                    }
                    return;
                }
                return;
        }
    }
}
