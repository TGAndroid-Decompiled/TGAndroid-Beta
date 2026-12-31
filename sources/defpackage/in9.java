package defpackage;

import android.animation.ValueAnimator;
import android.view.VelocityTracker;
import android.view.View;
import java.util.ArrayList;
import java.util.List;
public final class in9 implements View.OnClickListener {
    public final byte a;
    public final ln9 b;

    public in9(ln9 ln9Var, byte b) {
        this.a = b;
        this.b = ln9Var;
    }

    @Override
    public final void onClick(View view) {
        int i;
        int i2;
        hm0 hm0Var;
        hm0 hm0Var2;
        olc olcVar;
        byte b = this.a;
        final ln9 ln9Var = this.b;
        switch (b) {
            case 0:
                ArrayList arrayList = ln9Var.I;
                int indexOf = arrayList.indexOf(view);
                if (ln9Var.R != null && ln9Var.a != null) {
                    List o = ln9Var.o();
                    if (indexOf >= 0 && indexOf < o.size() && indexOf < arrayList.size()) {
                        final f47 f47Var = (f47) o.get(indexOf);
                        wx5 Z = ln9Var.R.a.s3.Z((View) arrayList.get(indexOf));
                        if (f47Var.n) {
                            i = 2131232392;
                            i2 = 2131751353;
                        } else {
                            i = 2131232391;
                            i2 = 2131751077;
                        }
                        Z.b(i, rf6.M0(i2, null), new Runnable() {
                            @Override
                            public final void run() {
                                hm0 hm0Var3;
                                hm0 hm0Var4;
                                byte b2 = r3;
                                f47 f47Var2 = f47Var;
                                ln9 ln9Var2 = ln9Var;
                                switch (b2) {
                                    case 0:
                                        hm9 hm9Var = ln9Var2.R;
                                        if (hm9Var != null && (hm0Var3 = ln9Var2.a) != null) {
                                            om9 om9Var = hm9Var.a;
                                            dl9 dl9Var = om9Var.U3;
                                            if (dl9Var != null) {
                                                dl9Var.d();
                                            }
                                            f47Var2.n = !f47Var2.n;
                                            wjc S3 = om9.S3(hm0Var3, f47Var2);
                                            if (S3 instanceof jlc) {
                                                ((jlc) S3).spoiler = f47Var2.n;
                                            } else if (S3 instanceof wlc) {
                                                ((wlc) S3).spoiler = f47Var2.n;
                                            }
                                            om9Var.x4(hm0Var3);
                                            dl9 dl9Var2 = om9Var.U3;
                                            if (dl9Var2 != null) {
                                                dl9Var2.h();
                                            }
                                            om9Var.s3.onContentChanged();
                                            return;
                                        }
                                        return;
                                    default:
                                        hm9 hm9Var2 = ln9Var2.R;
                                        if (hm9Var2 != null && (hm0Var4 = ln9Var2.a) != null) {
                                            hm9Var2.a.w2(hm0Var4, f47Var2);
                                            return;
                                        }
                                        return;
                                }
                            }
                        }, false);
                        Z.b(2131232123, rf6.M0(2131751521, null), new Runnable() {
                            @Override
                            public final void run() {
                                hm0 hm0Var3;
                                hm0 hm0Var4;
                                byte b2 = r3;
                                f47 f47Var2 = f47Var;
                                ln9 ln9Var2 = ln9Var;
                                switch (b2) {
                                    case 0:
                                        hm9 hm9Var = ln9Var2.R;
                                        if (hm9Var != null && (hm0Var3 = ln9Var2.a) != null) {
                                            om9 om9Var = hm9Var.a;
                                            dl9 dl9Var = om9Var.U3;
                                            if (dl9Var != null) {
                                                dl9Var.d();
                                            }
                                            f47Var2.n = !f47Var2.n;
                                            wjc S3 = om9.S3(hm0Var3, f47Var2);
                                            if (S3 instanceof jlc) {
                                                ((jlc) S3).spoiler = f47Var2.n;
                                            } else if (S3 instanceof wlc) {
                                                ((wlc) S3).spoiler = f47Var2.n;
                                            }
                                            om9Var.x4(hm0Var3);
                                            dl9 dl9Var2 = om9Var.U3;
                                            if (dl9Var2 != null) {
                                                dl9Var2.h();
                                            }
                                            om9Var.s3.onContentChanged();
                                            return;
                                        }
                                        return;
                                    default:
                                        hm9 hm9Var2 = ln9Var2.R;
                                        if (hm9Var2 != null && (hm0Var4 = ln9Var2.a) != null) {
                                            hm9Var2.a.w2(hm0Var4, f47Var2);
                                            return;
                                        }
                                        return;
                                }
                            }
                        }, true);
                        Z.d0(0.0f, -pm.M(38.0f));
                        if (ln9Var.L) {
                            Z.u = false;
                            Z.v = true;
                            Z.s = (short) 0;
                        }
                        Z.c0();
                        return;
                    }
                    return;
                }
                return;
            case 1:
                hm9 hm9Var = ln9Var.R;
                if (hm9Var != null && (hm0Var = ln9Var.a) != null) {
                    om9 om9Var = hm9Var.a;
                    om9Var.m4 = hm0Var;
                    om9Var.s3.u(0);
                    return;
                }
                return;
            default:
                hm9 hm9Var2 = ln9Var.R;
                if (hm9Var2 != null && (hm0Var2 = ln9Var.a) != null) {
                    om9 om9Var2 = hm9Var2.a;
                    if (om9.G3(hm0Var2.b)) {
                        dl9 dl9Var = om9Var2.U3;
                        if (dl9Var != null) {
                            dl9Var.d();
                        }
                        ArrayList<wjc> l3 = om9.l3(hm0Var2.b);
                        wjc wjcVar = hm0Var2.b;
                        ylc ylcVar = wjcVar.caption;
                        if (wjcVar instanceof olc) {
                            jkc jkcVar = new jkc();
                            if (l3 == null) {
                                l3 = new ArrayList<>();
                            }
                            jkcVar.items = l3;
                            jkcVar.caption = ylcVar;
                            olcVar = jkcVar;
                        } else {
                            olc olcVar2 = new olc();
                            if (l3 == null) {
                                l3 = new ArrayList<>();
                            }
                            olcVar2.items = l3;
                            olcVar2.caption = ylcVar;
                            olcVar = olcVar2;
                        }
                        hm0Var2.b = olcVar;
                        dl9 dl9Var2 = om9Var2.U3;
                        if (dl9Var2 != null) {
                            dl9Var2.h();
                        }
                        View L1 = om9Var2.L1(hm0Var2);
                        if (L1 instanceof ln9) {
                            ln9 ln9Var2 = (ln9) L1;
                            ValueAnimator valueAnimator = ln9Var2.m0;
                            if (valueAnimator != null) {
                                valueAnimator.cancel();
                                ln9Var2.m0 = null;
                            }
                            if (ln9Var2.getParent() != null) {
                                ln9Var2.getParent().requestDisallowInterceptTouchEvent(false);
                            }
                            VelocityTracker velocityTracker = ln9Var2.l0;
                            if (velocityTracker != null) {
                                velocityTracker.recycle();
                                ln9Var2.l0 = null;
                            }
                            ln9Var2.d0 = 0;
                            ln9Var2.e0 = 0.0f;
                            ln9Var2.q(true);
                            ln9Var2.requestLayout();
                            ln9Var2.invalidate();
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
