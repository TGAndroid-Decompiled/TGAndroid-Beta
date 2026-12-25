package defpackage;

import android.animation.ValueAnimator;
import android.view.VelocityTracker;
import android.view.View;
import java.util.ArrayList;
import java.util.List;
import org.telegram.tgnet.tl.TL_iv;
public final class uz9 implements View.OnClickListener {
    public final byte a;
    public final xz9 b;

    public uz9(xz9 xz9Var, byte b) {
        this.a = b;
        this.b = xz9Var;
    }

    @Override
    public final void onClick(View view) {
        int i;
        int i2;
        mn0 mn0Var;
        mn0 mn0Var2;
        TL_iv.pageBlockSlideshow pageblockslideshow;
        byte b = this.a;
        final xz9 xz9Var = this.b;
        switch (b) {
            case 0:
                ArrayList arrayList = xz9Var.I;
                int indexOf = arrayList.indexOf(view);
                if (xz9Var.R != null && xz9Var.a != null) {
                    List o = xz9Var.o();
                    if (indexOf >= 0 && indexOf < o.size() && indexOf < arrayList.size()) {
                        final ld7 ld7Var = (ld7) o.get(indexOf);
                        d76 W = xz9Var.R.a.s3.W((View) arrayList.get(indexOf));
                        if (ld7Var.n) {
                            i = 2131232392;
                            i2 = 2131751353;
                        } else {
                            i = 2131232391;
                            i2 = 2131751077;
                        }
                        W.b(i, uo6.M0(i2, null), new Runnable() {
                            @Override
                            public final void run() {
                                mn0 mn0Var3;
                                mn0 mn0Var4;
                                byte b2 = r3;
                                ld7 ld7Var2 = ld7Var;
                                xz9 xz9Var2 = xz9Var;
                                switch (b2) {
                                    case 0:
                                        ty9 ty9Var = xz9Var2.R;
                                        if (ty9Var != null && (mn0Var3 = xz9Var2.a) != null) {
                                            az9 az9Var = ty9Var.a;
                                            ox9 ox9Var = az9Var.U3;
                                            if (ox9Var != null) {
                                                ox9Var.d();
                                            }
                                            ld7Var2.n = !ld7Var2.n;
                                            TL_iv.PageBlock S3 = az9.S3(mn0Var3, ld7Var2);
                                            if (S3 instanceof TL_iv.pageBlockPhoto) {
                                                ((TL_iv.pageBlockPhoto) S3).spoiler = ld7Var2.n;
                                            } else if (S3 instanceof TL_iv.pageBlockVideo) {
                                                ((TL_iv.pageBlockVideo) S3).spoiler = ld7Var2.n;
                                            }
                                            az9Var.x4(mn0Var3);
                                            ox9 ox9Var2 = az9Var.U3;
                                            if (ox9Var2 != null) {
                                                ox9Var2.h();
                                            }
                                            az9Var.s3.onContentChanged();
                                            return;
                                        }
                                        return;
                                    default:
                                        ty9 ty9Var2 = xz9Var2.R;
                                        if (ty9Var2 != null && (mn0Var4 = xz9Var2.a) != null) {
                                            ty9Var2.a.w2(mn0Var4, ld7Var2);
                                            return;
                                        }
                                        return;
                                }
                            }
                        }, false);
                        W.b(2131232123, uo6.M0(2131751521, null), new Runnable() {
                            @Override
                            public final void run() {
                                mn0 mn0Var3;
                                mn0 mn0Var4;
                                byte b2 = r3;
                                ld7 ld7Var2 = ld7Var;
                                xz9 xz9Var2 = xz9Var;
                                switch (b2) {
                                    case 0:
                                        ty9 ty9Var = xz9Var2.R;
                                        if (ty9Var != null && (mn0Var3 = xz9Var2.a) != null) {
                                            az9 az9Var = ty9Var.a;
                                            ox9 ox9Var = az9Var.U3;
                                            if (ox9Var != null) {
                                                ox9Var.d();
                                            }
                                            ld7Var2.n = !ld7Var2.n;
                                            TL_iv.PageBlock S3 = az9.S3(mn0Var3, ld7Var2);
                                            if (S3 instanceof TL_iv.pageBlockPhoto) {
                                                ((TL_iv.pageBlockPhoto) S3).spoiler = ld7Var2.n;
                                            } else if (S3 instanceof TL_iv.pageBlockVideo) {
                                                ((TL_iv.pageBlockVideo) S3).spoiler = ld7Var2.n;
                                            }
                                            az9Var.x4(mn0Var3);
                                            ox9 ox9Var2 = az9Var.U3;
                                            if (ox9Var2 != null) {
                                                ox9Var2.h();
                                            }
                                            az9Var.s3.onContentChanged();
                                            return;
                                        }
                                        return;
                                    default:
                                        ty9 ty9Var2 = xz9Var2.R;
                                        if (ty9Var2 != null && (mn0Var4 = xz9Var2.a) != null) {
                                            ty9Var2.a.w2(mn0Var4, ld7Var2);
                                            return;
                                        }
                                        return;
                                }
                            }
                        }, true);
                        W.d0(0.0f, -cn.M(38.0f));
                        if (xz9Var.L) {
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
                ty9 ty9Var = xz9Var.R;
                if (ty9Var != null && (mn0Var = xz9Var.a) != null) {
                    az9 az9Var = ty9Var.a;
                    az9Var.m4 = mn0Var;
                    az9Var.s3.k(0);
                    return;
                }
                return;
            default:
                ty9 ty9Var2 = xz9Var.R;
                if (ty9Var2 != null && (mn0Var2 = xz9Var.a) != null) {
                    az9 az9Var2 = ty9Var2.a;
                    if (az9.G3(mn0Var2.b)) {
                        ox9 ox9Var = az9Var2.U3;
                        if (ox9Var != null) {
                            ox9Var.d();
                        }
                        ArrayList<TL_iv.PageBlock> l3 = az9.l3(mn0Var2.b);
                        TL_iv.PageBlock pageBlock = mn0Var2.b;
                        TL_iv.PageCaption pageCaption = pageBlock.caption;
                        if (pageBlock instanceof TL_iv.pageBlockSlideshow) {
                            TL_iv.pageBlockCollage pageblockcollage = new TL_iv.pageBlockCollage();
                            if (l3 == null) {
                                l3 = new ArrayList<>();
                            }
                            pageblockcollage.items = l3;
                            pageblockcollage.caption = pageCaption;
                            pageblockslideshow = pageblockcollage;
                        } else {
                            TL_iv.pageBlockSlideshow pageblockslideshow2 = new TL_iv.pageBlockSlideshow();
                            if (l3 == null) {
                                l3 = new ArrayList<>();
                            }
                            pageblockslideshow2.items = l3;
                            pageblockslideshow2.caption = pageCaption;
                            pageblockslideshow = pageblockslideshow2;
                        }
                        mn0Var2.b = pageblockslideshow;
                        ox9 ox9Var2 = az9Var2.U3;
                        if (ox9Var2 != null) {
                            ox9Var2.h();
                        }
                        View L1 = az9Var2.L1(mn0Var2);
                        if (L1 instanceof xz9) {
                            xz9 xz9Var2 = (xz9) L1;
                            ValueAnimator valueAnimator = xz9Var2.m0;
                            if (valueAnimator != null) {
                                valueAnimator.cancel();
                                xz9Var2.m0 = null;
                            }
                            if (xz9Var2.getParent() != null) {
                                xz9Var2.getParent().requestDisallowInterceptTouchEvent(false);
                            }
                            VelocityTracker velocityTracker = xz9Var2.l0;
                            if (velocityTracker != null) {
                                velocityTracker.recycle();
                                xz9Var2.l0 = null;
                            }
                            xz9Var2.d0 = 0;
                            xz9Var2.e0 = 0.0f;
                            xz9Var2.q(true);
                            xz9Var2.requestLayout();
                            xz9Var2.invalidate();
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
