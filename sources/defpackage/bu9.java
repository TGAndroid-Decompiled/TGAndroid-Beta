package defpackage;

import android.animation.ValueAnimator;
import android.view.VelocityTracker;
import android.view.View;
import java.util.ArrayList;
import java.util.List;
import org.telegram.tgnet.tl.TL_iv;
public final class bu9 implements View.OnClickListener {
    public final byte a;
    public final eu9 b;

    public bu9(eu9 eu9Var, byte b) {
        this.a = b;
        this.b = eu9Var;
    }

    @Override
    public final void onClick(View view) {
        int i;
        int i2;
        vl0 vl0Var;
        vl0 vl0Var2;
        TL_iv.pageBlockSlideshow pageblockslideshow;
        byte b = this.a;
        final eu9 eu9Var = this.b;
        switch (b) {
            case 0:
                ArrayList arrayList = eu9Var.F;
                int indexOf = arrayList.indexOf(view);
                if (eu9Var.O != null && eu9Var.a != null) {
                    List o = eu9Var.o();
                    if (indexOf >= 0 && indexOf < o.size() && indexOf < arrayList.size()) {
                        final a87 a87Var = (a87) o.get(indexOf);
                        g16 X = eu9Var.O.a.p3.X((View) arrayList.get(indexOf));
                        if (a87Var.n) {
                            i = 2131232391;
                            i2 = 2131751386;
                        } else {
                            i = 2131232390;
                            i2 = 2131751110;
                        }
                        X.b(i, wi6.M0(i2, null), new Runnable() {
                            @Override
                            public final void run() {
                                vl0 vl0Var3;
                                vl0 vl0Var4;
                                byte b2 = r3;
                                a87 a87Var2 = a87Var;
                                eu9 eu9Var2 = eu9Var;
                                switch (b2) {
                                    case 0:
                                        at9 at9Var = eu9Var2.O;
                                        if (at9Var != null && (vl0Var3 = eu9Var2.a) != null) {
                                            ht9 ht9Var = at9Var.a;
                                            wr9 wr9Var = ht9Var.R3;
                                            if (wr9Var != null) {
                                                wr9Var.d();
                                            }
                                            a87Var2.n = !a87Var2.n;
                                            TL_iv.PageBlock R3 = ht9.R3(vl0Var3, a87Var2);
                                            if (R3 instanceof TL_iv.pageBlockPhoto) {
                                                ((TL_iv.pageBlockPhoto) R3).spoiler = a87Var2.n;
                                            } else if (R3 instanceof TL_iv.pageBlockVideo) {
                                                ((TL_iv.pageBlockVideo) R3).spoiler = a87Var2.n;
                                            }
                                            ht9Var.w4(vl0Var3);
                                            wr9 wr9Var2 = ht9Var.R3;
                                            if (wr9Var2 != null) {
                                                wr9Var2.h();
                                            }
                                            ht9Var.p3.onContentChanged();
                                            return;
                                        }
                                        return;
                                    default:
                                        at9 at9Var2 = eu9Var2.O;
                                        if (at9Var2 != null && (vl0Var4 = eu9Var2.a) != null) {
                                            at9Var2.a.v2(vl0Var4, a87Var2);
                                            return;
                                        }
                                        return;
                                }
                            }
                        }, false);
                        X.b(2131232122, wi6.M0(2131751554, null), new Runnable() {
                            @Override
                            public final void run() {
                                vl0 vl0Var3;
                                vl0 vl0Var4;
                                byte b2 = r3;
                                a87 a87Var2 = a87Var;
                                eu9 eu9Var2 = eu9Var;
                                switch (b2) {
                                    case 0:
                                        at9 at9Var = eu9Var2.O;
                                        if (at9Var != null && (vl0Var3 = eu9Var2.a) != null) {
                                            ht9 ht9Var = at9Var.a;
                                            wr9 wr9Var = ht9Var.R3;
                                            if (wr9Var != null) {
                                                wr9Var.d();
                                            }
                                            a87Var2.n = !a87Var2.n;
                                            TL_iv.PageBlock R3 = ht9.R3(vl0Var3, a87Var2);
                                            if (R3 instanceof TL_iv.pageBlockPhoto) {
                                                ((TL_iv.pageBlockPhoto) R3).spoiler = a87Var2.n;
                                            } else if (R3 instanceof TL_iv.pageBlockVideo) {
                                                ((TL_iv.pageBlockVideo) R3).spoiler = a87Var2.n;
                                            }
                                            ht9Var.w4(vl0Var3);
                                            wr9 wr9Var2 = ht9Var.R3;
                                            if (wr9Var2 != null) {
                                                wr9Var2.h();
                                            }
                                            ht9Var.p3.onContentChanged();
                                            return;
                                        }
                                        return;
                                    default:
                                        at9 at9Var2 = eu9Var2.O;
                                        if (at9Var2 != null && (vl0Var4 = eu9Var2.a) != null) {
                                            at9Var2.a.v2(vl0Var4, a87Var2);
                                            return;
                                        }
                                        return;
                                }
                            }
                        }, true);
                        X.d0(0.0f, -bm.M(38.0f));
                        if (eu9Var.I) {
                            X.u = false;
                            X.v = true;
                            X.s = (short) 0;
                        }
                        X.c0();
                        return;
                    }
                    return;
                }
                return;
            case 1:
                at9 at9Var = eu9Var.O;
                if (at9Var != null && (vl0Var = eu9Var.a) != null) {
                    ht9 ht9Var = at9Var.a;
                    ht9Var.j4 = vl0Var;
                    ht9Var.p3.i(0);
                    return;
                }
                return;
            default:
                at9 at9Var2 = eu9Var.O;
                if (at9Var2 != null && (vl0Var2 = eu9Var.a) != null) {
                    ht9 ht9Var2 = at9Var2.a;
                    if (ht9.F3(vl0Var2.b)) {
                        wr9 wr9Var = ht9Var2.R3;
                        if (wr9Var != null) {
                            wr9Var.d();
                        }
                        ArrayList<TL_iv.PageBlock> k3 = ht9.k3(vl0Var2.b);
                        TL_iv.PageBlock pageBlock = vl0Var2.b;
                        TL_iv.PageCaption pageCaption = pageBlock.caption;
                        if (pageBlock instanceof TL_iv.pageBlockSlideshow) {
                            TL_iv.pageBlockCollage pageblockcollage = new TL_iv.pageBlockCollage();
                            if (k3 == null) {
                                k3 = new ArrayList<>();
                            }
                            pageblockcollage.items = k3;
                            pageblockcollage.caption = pageCaption;
                            pageblockslideshow = pageblockcollage;
                        } else {
                            TL_iv.pageBlockSlideshow pageblockslideshow2 = new TL_iv.pageBlockSlideshow();
                            if (k3 == null) {
                                k3 = new ArrayList<>();
                            }
                            pageblockslideshow2.items = k3;
                            pageblockslideshow2.caption = pageCaption;
                            pageblockslideshow = pageblockslideshow2;
                        }
                        vl0Var2.b = pageblockslideshow;
                        wr9 wr9Var2 = ht9Var2.R3;
                        if (wr9Var2 != null) {
                            wr9Var2.h();
                        }
                        View K1 = ht9Var2.K1(vl0Var2);
                        if (K1 instanceof eu9) {
                            eu9 eu9Var2 = (eu9) K1;
                            ValueAnimator valueAnimator = eu9Var2.j0;
                            if (valueAnimator != null) {
                                valueAnimator.cancel();
                                eu9Var2.j0 = null;
                            }
                            if (eu9Var2.getParent() != null) {
                                eu9Var2.getParent().requestDisallowInterceptTouchEvent(false);
                            }
                            VelocityTracker velocityTracker = eu9Var2.i0;
                            if (velocityTracker != null) {
                                velocityTracker.recycle();
                                eu9Var2.i0 = null;
                            }
                            eu9Var2.a0 = 0;
                            eu9Var2.b0 = 0.0f;
                            eu9Var2.q(true);
                            eu9Var2.requestLayout();
                            eu9Var2.invalidate();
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
