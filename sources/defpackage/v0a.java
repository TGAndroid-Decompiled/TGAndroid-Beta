package defpackage;

import android.animation.ValueAnimator;
import android.view.VelocityTracker;
import android.view.View;
import java.util.ArrayList;
import java.util.List;
import org.telegram.tgnet.tl.TL_iv;
public final class v0a implements View.OnClickListener {
    public final byte a;
    public final y0a b;

    public v0a(y0a y0aVar, byte b) {
        this.a = b;
        this.b = y0aVar;
    }

    @Override
    public final void onClick(View view) {
        int i;
        int i2;
        nn0 nn0Var;
        nn0 nn0Var2;
        TL_iv.pageBlockSlideshow pageblockslideshow;
        byte b = this.a;
        final y0a y0aVar = this.b;
        switch (b) {
            case 0:
                ArrayList arrayList = y0aVar.I;
                int indexOf = arrayList.indexOf(view);
                if (y0aVar.R != null && y0aVar.a != null) {
                    List o = y0aVar.o();
                    if (indexOf >= 0 && indexOf < o.size() && indexOf < arrayList.size()) {
                        final ae7 ae7Var = (ae7) o.get(indexOf);
                        g76 W = y0aVar.R.a.s3.W((View) arrayList.get(indexOf));
                        if (ae7Var.n) {
                            i = 2131232392;
                            i2 = 2131751353;
                        } else {
                            i = 2131232391;
                            i2 = 2131751077;
                        }
                        W.b(i, xo6.M0(i2, null), new Runnable() {
                            @Override
                            public final void run() {
                                nn0 nn0Var3;
                                nn0 nn0Var4;
                                byte b2 = r3;
                                ae7 ae7Var2 = ae7Var;
                                y0a y0aVar2 = y0aVar;
                                switch (b2) {
                                    case 0:
                                        uz9 uz9Var = y0aVar2.R;
                                        if (uz9Var != null && (nn0Var3 = y0aVar2.a) != null) {
                                            b0a b0aVar = uz9Var.a;
                                            py9 py9Var = b0aVar.U3;
                                            if (py9Var != null) {
                                                py9Var.d();
                                            }
                                            ae7Var2.n = !ae7Var2.n;
                                            TL_iv.PageBlock R3 = b0a.R3(nn0Var3, ae7Var2);
                                            if (R3 instanceof TL_iv.pageBlockPhoto) {
                                                ((TL_iv.pageBlockPhoto) R3).spoiler = ae7Var2.n;
                                            } else if (R3 instanceof TL_iv.pageBlockVideo) {
                                                ((TL_iv.pageBlockVideo) R3).spoiler = ae7Var2.n;
                                            }
                                            b0aVar.w4(nn0Var3);
                                            py9 py9Var2 = b0aVar.U3;
                                            if (py9Var2 != null) {
                                                py9Var2.h();
                                            }
                                            b0aVar.s3.onContentChanged();
                                            return;
                                        }
                                        return;
                                    default:
                                        uz9 uz9Var2 = y0aVar2.R;
                                        if (uz9Var2 != null && (nn0Var4 = y0aVar2.a) != null) {
                                            uz9Var2.a.v2(nn0Var4, ae7Var2);
                                            return;
                                        }
                                        return;
                                }
                            }
                        }, false);
                        W.b(2131232123, xo6.M0(2131751521, null), new Runnable() {
                            @Override
                            public final void run() {
                                nn0 nn0Var3;
                                nn0 nn0Var4;
                                byte b2 = r3;
                                ae7 ae7Var2 = ae7Var;
                                y0a y0aVar2 = y0aVar;
                                switch (b2) {
                                    case 0:
                                        uz9 uz9Var = y0aVar2.R;
                                        if (uz9Var != null && (nn0Var3 = y0aVar2.a) != null) {
                                            b0a b0aVar = uz9Var.a;
                                            py9 py9Var = b0aVar.U3;
                                            if (py9Var != null) {
                                                py9Var.d();
                                            }
                                            ae7Var2.n = !ae7Var2.n;
                                            TL_iv.PageBlock R3 = b0a.R3(nn0Var3, ae7Var2);
                                            if (R3 instanceof TL_iv.pageBlockPhoto) {
                                                ((TL_iv.pageBlockPhoto) R3).spoiler = ae7Var2.n;
                                            } else if (R3 instanceof TL_iv.pageBlockVideo) {
                                                ((TL_iv.pageBlockVideo) R3).spoiler = ae7Var2.n;
                                            }
                                            b0aVar.w4(nn0Var3);
                                            py9 py9Var2 = b0aVar.U3;
                                            if (py9Var2 != null) {
                                                py9Var2.h();
                                            }
                                            b0aVar.s3.onContentChanged();
                                            return;
                                        }
                                        return;
                                    default:
                                        uz9 uz9Var2 = y0aVar2.R;
                                        if (uz9Var2 != null && (nn0Var4 = y0aVar2.a) != null) {
                                            uz9Var2.a.v2(nn0Var4, ae7Var2);
                                            return;
                                        }
                                        return;
                                }
                            }
                        }, true);
                        W.d0(0.0f, -cn.M(38.0f));
                        if (y0aVar.L) {
                            W.u = false;
                            W.v = true;
                            W.s = (short) 0;
                        }
                        W.c0();
                        return;
                    }
                    return;
                }
                return;
            case 1:
                uz9 uz9Var = y0aVar.R;
                if (uz9Var != null && (nn0Var = y0aVar.a) != null) {
                    b0a b0aVar = uz9Var.a;
                    b0aVar.m4 = nn0Var;
                    b0aVar.s3.k(0);
                    return;
                }
                return;
            default:
                uz9 uz9Var2 = y0aVar.R;
                if (uz9Var2 != null && (nn0Var2 = y0aVar.a) != null) {
                    b0a b0aVar2 = uz9Var2.a;
                    if (b0a.F3(nn0Var2.b)) {
                        py9 py9Var = b0aVar2.U3;
                        if (py9Var != null) {
                            py9Var.d();
                        }
                        ArrayList<TL_iv.PageBlock> k3 = b0a.k3(nn0Var2.b);
                        TL_iv.PageBlock pageBlock = nn0Var2.b;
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
                        nn0Var2.b = pageblockslideshow;
                        py9 py9Var2 = b0aVar2.U3;
                        if (py9Var2 != null) {
                            py9Var2.h();
                        }
                        View K1 = b0aVar2.K1(nn0Var2);
                        if (K1 instanceof y0a) {
                            y0a y0aVar2 = (y0a) K1;
                            ValueAnimator valueAnimator = y0aVar2.m0;
                            if (valueAnimator != null) {
                                valueAnimator.cancel();
                                y0aVar2.m0 = null;
                            }
                            if (y0aVar2.getParent() != null) {
                                y0aVar2.getParent().requestDisallowInterceptTouchEvent(false);
                            }
                            VelocityTracker velocityTracker = y0aVar2.l0;
                            if (velocityTracker != null) {
                                velocityTracker.recycle();
                                y0aVar2.l0 = null;
                            }
                            y0aVar2.d0 = 0;
                            y0aVar2.e0 = 0.0f;
                            y0aVar2.q(true);
                            y0aVar2.requestLayout();
                            y0aVar2.invalidate();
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
