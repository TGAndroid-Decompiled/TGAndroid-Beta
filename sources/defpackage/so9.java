package defpackage;

import android.animation.ValueAnimator;
import android.view.VelocityTracker;
import android.view.View;
import java.util.ArrayList;
import java.util.List;
import org.telegram.tgnet.tl.TL_iv;
public final class so9 implements View.OnClickListener {
    public final byte a;
    public final vo9 b;

    public so9(vo9 vo9Var, byte b) {
        this.a = b;
        this.b = vo9Var;
    }

    @Override
    public final void onClick(View view) {
        int i;
        int i2;
        jl0 jl0Var;
        jl0 jl0Var2;
        TL_iv.pageBlockSlideshow pageblockslideshow;
        byte b = this.a;
        final vo9 vo9Var = this.b;
        switch (b) {
            case 0:
                ArrayList arrayList = vo9Var.F;
                int indexOf = arrayList.indexOf(view);
                if (vo9Var.O != null && vo9Var.a != null) {
                    List o = vo9Var.o();
                    if (indexOf >= 0 && indexOf < o.size() && indexOf < arrayList.size()) {
                        final n47 n47Var = (n47) o.get(indexOf);
                        cy5 J = vo9Var.O.a.p3.J((View) arrayList.get(indexOf));
                        if (n47Var.n) {
                            i = 2131232385;
                            i2 = 2131751387;
                        } else {
                            i = 2131232384;
                            i2 = 2131751111;
                        }
                        J.b(i, pf6.M0(i2, null), new Runnable() {
                            @Override
                            public final void run() {
                                jl0 jl0Var3;
                                jl0 jl0Var4;
                                byte b2 = r3;
                                n47 n47Var2 = n47Var;
                                vo9 vo9Var2 = vo9Var;
                                switch (b2) {
                                    case 0:
                                        rn9 rn9Var = vo9Var2.O;
                                        if (rn9Var != null && (jl0Var3 = vo9Var2.a) != null) {
                                            yn9 yn9Var = rn9Var.a;
                                            lm9 lm9Var = yn9Var.R3;
                                            if (lm9Var != null) {
                                                lm9Var.d();
                                            }
                                            n47Var2.n = !n47Var2.n;
                                            TL_iv.PageBlock Q3 = yn9.Q3(jl0Var3, n47Var2);
                                            if (Q3 instanceof TL_iv.pageBlockPhoto) {
                                                ((TL_iv.pageBlockPhoto) Q3).spoiler = n47Var2.n;
                                            } else if (Q3 instanceof TL_iv.pageBlockVideo) {
                                                ((TL_iv.pageBlockVideo) Q3).spoiler = n47Var2.n;
                                            }
                                            yn9Var.v4(jl0Var3);
                                            lm9 lm9Var2 = yn9Var.R3;
                                            if (lm9Var2 != null) {
                                                lm9Var2.h();
                                            }
                                            yn9Var.p3.onContentChanged();
                                            return;
                                        }
                                        return;
                                    default:
                                        rn9 rn9Var2 = vo9Var2.O;
                                        if (rn9Var2 != null && (jl0Var4 = vo9Var2.a) != null) {
                                            rn9Var2.a.u2(jl0Var4, n47Var2);
                                            return;
                                        }
                                        return;
                                }
                            }
                        }, false);
                        J.b(2131232116, pf6.M0(2131751555, null), new Runnable() {
                            @Override
                            public final void run() {
                                jl0 jl0Var3;
                                jl0 jl0Var4;
                                byte b2 = r3;
                                n47 n47Var2 = n47Var;
                                vo9 vo9Var2 = vo9Var;
                                switch (b2) {
                                    case 0:
                                        rn9 rn9Var = vo9Var2.O;
                                        if (rn9Var != null && (jl0Var3 = vo9Var2.a) != null) {
                                            yn9 yn9Var = rn9Var.a;
                                            lm9 lm9Var = yn9Var.R3;
                                            if (lm9Var != null) {
                                                lm9Var.d();
                                            }
                                            n47Var2.n = !n47Var2.n;
                                            TL_iv.PageBlock Q3 = yn9.Q3(jl0Var3, n47Var2);
                                            if (Q3 instanceof TL_iv.pageBlockPhoto) {
                                                ((TL_iv.pageBlockPhoto) Q3).spoiler = n47Var2.n;
                                            } else if (Q3 instanceof TL_iv.pageBlockVideo) {
                                                ((TL_iv.pageBlockVideo) Q3).spoiler = n47Var2.n;
                                            }
                                            yn9Var.v4(jl0Var3);
                                            lm9 lm9Var2 = yn9Var.R3;
                                            if (lm9Var2 != null) {
                                                lm9Var2.h();
                                            }
                                            yn9Var.p3.onContentChanged();
                                            return;
                                        }
                                        return;
                                    default:
                                        rn9 rn9Var2 = vo9Var2.O;
                                        if (rn9Var2 != null && (jl0Var4 = vo9Var2.a) != null) {
                                            rn9Var2.a.u2(jl0Var4, n47Var2);
                                            return;
                                        }
                                        return;
                                }
                            }
                        }, true);
                        J.d0(0.0f, -ol.M(38.0f));
                        if (vo9Var.I) {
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
                rn9 rn9Var = vo9Var.O;
                if (rn9Var != null && (jl0Var = vo9Var.a) != null) {
                    yn9 yn9Var = rn9Var.a;
                    yn9Var.j4 = jl0Var;
                    yn9Var.p3.c(0);
                    return;
                }
                return;
            default:
                rn9 rn9Var2 = vo9Var.O;
                if (rn9Var2 != null && (jl0Var2 = vo9Var.a) != null) {
                    yn9 yn9Var2 = rn9Var2.a;
                    if (yn9.E3(jl0Var2.b)) {
                        lm9 lm9Var = yn9Var2.R3;
                        if (lm9Var != null) {
                            lm9Var.d();
                        }
                        ArrayList<TL_iv.PageBlock> j3 = yn9.j3(jl0Var2.b);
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
                        lm9 lm9Var2 = yn9Var2.R3;
                        if (lm9Var2 != null) {
                            lm9Var2.h();
                        }
                        View J1 = yn9Var2.J1(jl0Var2);
                        if (J1 instanceof vo9) {
                            vo9 vo9Var2 = (vo9) J1;
                            ValueAnimator valueAnimator = vo9Var2.j0;
                            if (valueAnimator != null) {
                                valueAnimator.cancel();
                                vo9Var2.j0 = null;
                            }
                            if (vo9Var2.getParent() != null) {
                                vo9Var2.getParent().requestDisallowInterceptTouchEvent(false);
                            }
                            VelocityTracker velocityTracker = vo9Var2.i0;
                            if (velocityTracker != null) {
                                velocityTracker.recycle();
                                vo9Var2.i0 = null;
                            }
                            vo9Var2.a0 = 0;
                            vo9Var2.b0 = 0.0f;
                            vo9Var2.q(true);
                            vo9Var2.requestLayout();
                            vo9Var2.invalidate();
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
