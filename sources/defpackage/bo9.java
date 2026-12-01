package defpackage;

import android.animation.ValueAnimator;
import android.view.VelocityTracker;
import android.view.View;
import java.util.ArrayList;
import java.util.List;
import org.telegram.tgnet.tl.TL_iv;
public final class bo9 implements View.OnClickListener {
    public final byte a;
    public final eo9 b;

    public bo9(eo9 eo9Var, byte b) {
        this.a = b;
        this.b = eo9Var;
    }

    @Override
    public final void onClick(View view) {
        int i;
        int i2;
        xk0 xk0Var;
        xk0 xk0Var2;
        TL_iv.pageBlockSlideshow pageblockslideshow;
        byte b = this.a;
        final eo9 eo9Var = this.b;
        switch (b) {
            case 0:
                ArrayList arrayList = eo9Var.F;
                int indexOf = arrayList.indexOf(view);
                if (eo9Var.O != null && eo9Var.a != null) {
                    List o = eo9Var.o();
                    if (indexOf >= 0 && indexOf < o.size() && indexOf < arrayList.size()) {
                        final u37 u37Var = (u37) o.get(indexOf);
                        ix5 A = eo9Var.O.a.p3.A((View) arrayList.get(indexOf));
                        if (u37Var.n) {
                            i = 2131232385;
                            i2 = 2131751387;
                        } else {
                            i = 2131232384;
                            i2 = 2131751111;
                        }
                        A.b(i, ve6.M0(i2, null), new Runnable() {
                            @Override
                            public final void run() {
                                xk0 xk0Var3;
                                xk0 xk0Var4;
                                byte b2 = r3;
                                u37 u37Var2 = u37Var;
                                eo9 eo9Var2 = eo9Var;
                                switch (b2) {
                                    case 0:
                                        an9 an9Var = eo9Var2.O;
                                        if (an9Var != null && (xk0Var3 = eo9Var2.a) != null) {
                                            hn9 hn9Var = an9Var.a;
                                            ul9 ul9Var = hn9Var.R3;
                                            if (ul9Var != null) {
                                                ul9Var.d();
                                            }
                                            u37Var2.n = !u37Var2.n;
                                            TL_iv.PageBlock P3 = hn9.P3(xk0Var3, u37Var2);
                                            if (P3 instanceof TL_iv.pageBlockPhoto) {
                                                ((TL_iv.pageBlockPhoto) P3).spoiler = u37Var2.n;
                                            } else if (P3 instanceof TL_iv.pageBlockVideo) {
                                                ((TL_iv.pageBlockVideo) P3).spoiler = u37Var2.n;
                                            }
                                            hn9Var.u4(xk0Var3);
                                            ul9 ul9Var2 = hn9Var.R3;
                                            if (ul9Var2 != null) {
                                                ul9Var2.h();
                                            }
                                            hn9Var.p3.onContentChanged();
                                            return;
                                        }
                                        return;
                                    default:
                                        an9 an9Var2 = eo9Var2.O;
                                        if (an9Var2 != null && (xk0Var4 = eo9Var2.a) != null) {
                                            an9Var2.a.t2(xk0Var4, u37Var2);
                                            return;
                                        }
                                        return;
                                }
                            }
                        }, false);
                        A.b(2131232116, ve6.M0(2131751555, null), new Runnable() {
                            @Override
                            public final void run() {
                                xk0 xk0Var3;
                                xk0 xk0Var4;
                                byte b2 = r3;
                                u37 u37Var2 = u37Var;
                                eo9 eo9Var2 = eo9Var;
                                switch (b2) {
                                    case 0:
                                        an9 an9Var = eo9Var2.O;
                                        if (an9Var != null && (xk0Var3 = eo9Var2.a) != null) {
                                            hn9 hn9Var = an9Var.a;
                                            ul9 ul9Var = hn9Var.R3;
                                            if (ul9Var != null) {
                                                ul9Var.d();
                                            }
                                            u37Var2.n = !u37Var2.n;
                                            TL_iv.PageBlock P3 = hn9.P3(xk0Var3, u37Var2);
                                            if (P3 instanceof TL_iv.pageBlockPhoto) {
                                                ((TL_iv.pageBlockPhoto) P3).spoiler = u37Var2.n;
                                            } else if (P3 instanceof TL_iv.pageBlockVideo) {
                                                ((TL_iv.pageBlockVideo) P3).spoiler = u37Var2.n;
                                            }
                                            hn9Var.u4(xk0Var3);
                                            ul9 ul9Var2 = hn9Var.R3;
                                            if (ul9Var2 != null) {
                                                ul9Var2.h();
                                            }
                                            hn9Var.p3.onContentChanged();
                                            return;
                                        }
                                        return;
                                    default:
                                        an9 an9Var2 = eo9Var2.O;
                                        if (an9Var2 != null && (xk0Var4 = eo9Var2.a) != null) {
                                            an9Var2.a.t2(xk0Var4, u37Var2);
                                            return;
                                        }
                                        return;
                                }
                            }
                        }, true);
                        A.d0(0.0f, -gl.M(38.0f));
                        if (eo9Var.I) {
                            A.u = false;
                            A.v = true;
                            A.s = (short) 0;
                        }
                        A.c0();
                        return;
                    }
                    return;
                }
                return;
            case 1:
                an9 an9Var = eo9Var.O;
                if (an9Var != null && (xk0Var = eo9Var.a) != null) {
                    hn9 hn9Var = an9Var.a;
                    hn9Var.j4 = xk0Var;
                    hn9Var.p3.c(0);
                    return;
                }
                return;
            default:
                an9 an9Var2 = eo9Var.O;
                if (an9Var2 != null && (xk0Var2 = eo9Var.a) != null) {
                    hn9 hn9Var2 = an9Var2.a;
                    if (hn9.D3(xk0Var2.b)) {
                        ul9 ul9Var = hn9Var2.R3;
                        if (ul9Var != null) {
                            ul9Var.d();
                        }
                        ArrayList<TL_iv.PageBlock> i3 = hn9.i3(xk0Var2.b);
                        TL_iv.PageBlock pageBlock = xk0Var2.b;
                        TL_iv.PageCaption pageCaption = pageBlock.caption;
                        if (pageBlock instanceof TL_iv.pageBlockSlideshow) {
                            TL_iv.pageBlockCollage pageblockcollage = new TL_iv.pageBlockCollage();
                            if (i3 == null) {
                                i3 = new ArrayList<>();
                            }
                            pageblockcollage.items = i3;
                            pageblockcollage.caption = pageCaption;
                            pageblockslideshow = pageblockcollage;
                        } else {
                            TL_iv.pageBlockSlideshow pageblockslideshow2 = new TL_iv.pageBlockSlideshow();
                            if (i3 == null) {
                                i3 = new ArrayList<>();
                            }
                            pageblockslideshow2.items = i3;
                            pageblockslideshow2.caption = pageCaption;
                            pageblockslideshow = pageblockslideshow2;
                        }
                        xk0Var2.b = pageblockslideshow;
                        ul9 ul9Var2 = hn9Var2.R3;
                        if (ul9Var2 != null) {
                            ul9Var2.h();
                        }
                        View I1 = hn9Var2.I1(xk0Var2);
                        if (I1 instanceof eo9) {
                            eo9 eo9Var2 = (eo9) I1;
                            ValueAnimator valueAnimator = eo9Var2.j0;
                            if (valueAnimator != null) {
                                valueAnimator.cancel();
                                eo9Var2.j0 = null;
                            }
                            if (eo9Var2.getParent() != null) {
                                eo9Var2.getParent().requestDisallowInterceptTouchEvent(false);
                            }
                            VelocityTracker velocityTracker = eo9Var2.i0;
                            if (velocityTracker != null) {
                                velocityTracker.recycle();
                                eo9Var2.i0 = null;
                            }
                            eo9Var2.a0 = 0;
                            eo9Var2.b0 = 0.0f;
                            eo9Var2.q(true);
                            eo9Var2.requestLayout();
                            eo9Var2.invalidate();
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
