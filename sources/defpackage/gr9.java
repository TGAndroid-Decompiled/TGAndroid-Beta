package defpackage;

import android.animation.ValueAnimator;
import android.view.VelocityTracker;
import android.view.View;
import java.util.ArrayList;
import java.util.List;
import org.telegram.tgnet.tl.TL_iv;
public final class gr9 implements View.OnClickListener {
    public final byte a;
    public final jr9 b;

    public gr9(jr9 jr9Var, byte b) {
        this.a = b;
        this.b = jr9Var;
    }

    @Override
    public final void onClick(View view) {
        int i;
        int i2;
        nm0 nm0Var;
        nm0 nm0Var2;
        TL_iv.pageBlockSlideshow pageblockslideshow;
        byte b = this.a;
        final jr9 jr9Var = this.b;
        switch (b) {
            case 0:
                ArrayList arrayList = jr9Var.I;
                int indexOf = arrayList.indexOf(view);
                if (jr9Var.R != null && jr9Var.a != null) {
                    List o = jr9Var.o();
                    if (indexOf >= 0 && indexOf < o.size() && indexOf < arrayList.size()) {
                        final v67 v67Var = (v67) o.get(indexOf);
                        g16 b0 = jr9Var.R.a.s3.b0((View) arrayList.get(indexOf));
                        if (v67Var.n) {
                            i = 2131232392;
                            i2 = 2131751353;
                        } else {
                            i = 2131232391;
                            i2 = 2131751077;
                        }
                        b0.b(i, ki6.M0(i2, null), new Runnable() {
                            @Override
                            public final void run() {
                                nm0 nm0Var3;
                                nm0 nm0Var4;
                                byte b2 = r3;
                                v67 v67Var2 = v67Var;
                                jr9 jr9Var2 = jr9Var;
                                switch (b2) {
                                    case 0:
                                        fq9 fq9Var = jr9Var2.R;
                                        if (fq9Var != null && (nm0Var3 = jr9Var2.a) != null) {
                                            mq9 mq9Var = fq9Var.a;
                                            bp9 bp9Var = mq9Var.U3;
                                            if (bp9Var != null) {
                                                bp9Var.d();
                                            }
                                            v67Var2.n = !v67Var2.n;
                                            TL_iv.PageBlock S3 = mq9.S3(nm0Var3, v67Var2);
                                            if (S3 instanceof TL_iv.pageBlockPhoto) {
                                                ((TL_iv.pageBlockPhoto) S3).spoiler = v67Var2.n;
                                            } else if (S3 instanceof TL_iv.pageBlockVideo) {
                                                ((TL_iv.pageBlockVideo) S3).spoiler = v67Var2.n;
                                            }
                                            mq9Var.x4(nm0Var3);
                                            bp9 bp9Var2 = mq9Var.U3;
                                            if (bp9Var2 != null) {
                                                bp9Var2.h();
                                            }
                                            mq9Var.s3.onContentChanged();
                                            return;
                                        }
                                        return;
                                    default:
                                        fq9 fq9Var2 = jr9Var2.R;
                                        if (fq9Var2 != null && (nm0Var4 = jr9Var2.a) != null) {
                                            fq9Var2.a.w2(nm0Var4, v67Var2);
                                            return;
                                        }
                                        return;
                                }
                            }
                        }, false);
                        b0.b(2131232123, ki6.M0(2131751521, null), new Runnable() {
                            @Override
                            public final void run() {
                                nm0 nm0Var3;
                                nm0 nm0Var4;
                                byte b2 = r3;
                                v67 v67Var2 = v67Var;
                                jr9 jr9Var2 = jr9Var;
                                switch (b2) {
                                    case 0:
                                        fq9 fq9Var = jr9Var2.R;
                                        if (fq9Var != null && (nm0Var3 = jr9Var2.a) != null) {
                                            mq9 mq9Var = fq9Var.a;
                                            bp9 bp9Var = mq9Var.U3;
                                            if (bp9Var != null) {
                                                bp9Var.d();
                                            }
                                            v67Var2.n = !v67Var2.n;
                                            TL_iv.PageBlock S3 = mq9.S3(nm0Var3, v67Var2);
                                            if (S3 instanceof TL_iv.pageBlockPhoto) {
                                                ((TL_iv.pageBlockPhoto) S3).spoiler = v67Var2.n;
                                            } else if (S3 instanceof TL_iv.pageBlockVideo) {
                                                ((TL_iv.pageBlockVideo) S3).spoiler = v67Var2.n;
                                            }
                                            mq9Var.x4(nm0Var3);
                                            bp9 bp9Var2 = mq9Var.U3;
                                            if (bp9Var2 != null) {
                                                bp9Var2.h();
                                            }
                                            mq9Var.s3.onContentChanged();
                                            return;
                                        }
                                        return;
                                    default:
                                        fq9 fq9Var2 = jr9Var2.R;
                                        if (fq9Var2 != null && (nm0Var4 = jr9Var2.a) != null) {
                                            fq9Var2.a.w2(nm0Var4, v67Var2);
                                            return;
                                        }
                                        return;
                                }
                            }
                        }, true);
                        b0.d0(0.0f, -nm.M(38.0f));
                        if (jr9Var.L) {
                            b0.u = false;
                            b0.v = true;
                            b0.s = (short) 0;
                        }
                        b0.c0();
                        return;
                    }
                    return;
                }
                return;
            case 1:
                fq9 fq9Var = jr9Var.R;
                if (fq9Var != null && (nm0Var = jr9Var.a) != null) {
                    mq9 mq9Var = fq9Var.a;
                    mq9Var.m4 = nm0Var;
                    mq9Var.s3.t(0);
                    return;
                }
                return;
            default:
                fq9 fq9Var2 = jr9Var.R;
                if (fq9Var2 != null && (nm0Var2 = jr9Var.a) != null) {
                    mq9 mq9Var2 = fq9Var2.a;
                    if (mq9.G3(nm0Var2.b)) {
                        bp9 bp9Var = mq9Var2.U3;
                        if (bp9Var != null) {
                            bp9Var.d();
                        }
                        ArrayList<TL_iv.PageBlock> l3 = mq9.l3(nm0Var2.b);
                        TL_iv.PageBlock pageBlock = nm0Var2.b;
                        ghc ghcVar = pageBlock.caption;
                        if (pageBlock instanceof TL_iv.pageBlockSlideshow) {
                            TL_iv.pageBlockCollage pageblockcollage = new TL_iv.pageBlockCollage();
                            if (l3 == null) {
                                l3 = new ArrayList<>();
                            }
                            pageblockcollage.items = l3;
                            pageblockcollage.caption = ghcVar;
                            pageblockslideshow = pageblockcollage;
                        } else {
                            TL_iv.pageBlockSlideshow pageblockslideshow2 = new TL_iv.pageBlockSlideshow();
                            if (l3 == null) {
                                l3 = new ArrayList<>();
                            }
                            pageblockslideshow2.items = l3;
                            pageblockslideshow2.caption = ghcVar;
                            pageblockslideshow = pageblockslideshow2;
                        }
                        nm0Var2.b = pageblockslideshow;
                        bp9 bp9Var2 = mq9Var2.U3;
                        if (bp9Var2 != null) {
                            bp9Var2.h();
                        }
                        View L1 = mq9Var2.L1(nm0Var2);
                        if (L1 instanceof jr9) {
                            jr9 jr9Var2 = (jr9) L1;
                            ValueAnimator valueAnimator = jr9Var2.m0;
                            if (valueAnimator != null) {
                                valueAnimator.cancel();
                                jr9Var2.m0 = null;
                            }
                            if (jr9Var2.getParent() != null) {
                                jr9Var2.getParent().requestDisallowInterceptTouchEvent(false);
                            }
                            VelocityTracker velocityTracker = jr9Var2.l0;
                            if (velocityTracker != null) {
                                velocityTracker.recycle();
                                jr9Var2.l0 = null;
                            }
                            jr9Var2.d0 = 0;
                            jr9Var2.e0 = 0.0f;
                            jr9Var2.q(true);
                            jr9Var2.requestLayout();
                            jr9Var2.invalidate();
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
