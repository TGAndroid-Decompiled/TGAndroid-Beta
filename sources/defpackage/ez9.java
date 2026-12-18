package defpackage;

import android.animation.ValueAnimator;
import android.view.VelocityTracker;
import android.view.View;
import java.util.ArrayList;
import java.util.List;
import org.telegram.tgnet.tl.TL_iv;
public final class ez9 implements View.OnClickListener {
    public final byte a;
    public final hz9 b;

    public ez9(hz9 hz9Var, byte b) {
        this.a = b;
        this.b = hz9Var;
    }

    @Override
    public final void onClick(View view) {
        int i;
        int i2;
        mm0 mm0Var;
        mm0 mm0Var2;
        TL_iv.pageBlockSlideshow pageblockslideshow;
        byte b = this.a;
        final hz9 hz9Var = this.b;
        switch (b) {
            case 0:
                ArrayList arrayList = hz9Var.I;
                int indexOf = arrayList.indexOf(view);
                if (hz9Var.R != null && hz9Var.a != null) {
                    List o = hz9Var.o();
                    if (indexOf >= 0 && indexOf < o.size() && indexOf < arrayList.size()) {
                        final nc7 nc7Var = (nc7) o.get(indexOf);
                        y56 Q = hz9Var.R.a.t3.Q((View) arrayList.get(indexOf));
                        if (nc7Var.n) {
                            i = 2131232391;
                            i2 = 2131751389;
                        } else {
                            i = 2131232390;
                            i2 = 2131751113;
                        }
                        Q.b(i, on6.M0(i2, null), new Runnable() {
                            @Override
                            public final void run() {
                                mm0 mm0Var3;
                                mm0 mm0Var4;
                                byte b2 = r3;
                                nc7 nc7Var2 = nc7Var;
                                hz9 hz9Var2 = hz9Var;
                                switch (b2) {
                                    case 0:
                                        dy9 dy9Var = hz9Var2.R;
                                        if (dy9Var != null && (mm0Var3 = hz9Var2.a) != null) {
                                            ky9 ky9Var = dy9Var.a;
                                            xw9 xw9Var = ky9Var.V3;
                                            if (xw9Var != null) {
                                                xw9Var.d();
                                            }
                                            nc7Var2.n = !nc7Var2.n;
                                            TL_iv.PageBlock Q3 = ky9.Q3(mm0Var3, nc7Var2);
                                            if (Q3 instanceof TL_iv.pageBlockPhoto) {
                                                ((TL_iv.pageBlockPhoto) Q3).spoiler = nc7Var2.n;
                                            } else if (Q3 instanceof TL_iv.pageBlockVideo) {
                                                ((TL_iv.pageBlockVideo) Q3).spoiler = nc7Var2.n;
                                            }
                                            ky9Var.v4(mm0Var3);
                                            xw9 xw9Var2 = ky9Var.V3;
                                            if (xw9Var2 != null) {
                                                xw9Var2.h();
                                            }
                                            ky9Var.t3.onContentChanged();
                                            return;
                                        }
                                        return;
                                    default:
                                        dy9 dy9Var2 = hz9Var2.R;
                                        if (dy9Var2 != null && (mm0Var4 = hz9Var2.a) != null) {
                                            dy9Var2.a.u2(mm0Var4, nc7Var2);
                                            return;
                                        }
                                        return;
                                }
                            }
                        }, false);
                        Q.b(2131232122, on6.M0(2131751557, null), new Runnable() {
                            @Override
                            public final void run() {
                                mm0 mm0Var3;
                                mm0 mm0Var4;
                                byte b2 = r3;
                                nc7 nc7Var2 = nc7Var;
                                hz9 hz9Var2 = hz9Var;
                                switch (b2) {
                                    case 0:
                                        dy9 dy9Var = hz9Var2.R;
                                        if (dy9Var != null && (mm0Var3 = hz9Var2.a) != null) {
                                            ky9 ky9Var = dy9Var.a;
                                            xw9 xw9Var = ky9Var.V3;
                                            if (xw9Var != null) {
                                                xw9Var.d();
                                            }
                                            nc7Var2.n = !nc7Var2.n;
                                            TL_iv.PageBlock Q3 = ky9.Q3(mm0Var3, nc7Var2);
                                            if (Q3 instanceof TL_iv.pageBlockPhoto) {
                                                ((TL_iv.pageBlockPhoto) Q3).spoiler = nc7Var2.n;
                                            } else if (Q3 instanceof TL_iv.pageBlockVideo) {
                                                ((TL_iv.pageBlockVideo) Q3).spoiler = nc7Var2.n;
                                            }
                                            ky9Var.v4(mm0Var3);
                                            xw9 xw9Var2 = ky9Var.V3;
                                            if (xw9Var2 != null) {
                                                xw9Var2.h();
                                            }
                                            ky9Var.t3.onContentChanged();
                                            return;
                                        }
                                        return;
                                    default:
                                        dy9 dy9Var2 = hz9Var2.R;
                                        if (dy9Var2 != null && (mm0Var4 = hz9Var2.a) != null) {
                                            dy9Var2.a.u2(mm0Var4, nc7Var2);
                                            return;
                                        }
                                        return;
                                }
                            }
                        }, true);
                        Q.d0(0.0f, -cm.M(38.0f));
                        if (hz9Var.L) {
                            Q.u = false;
                            Q.v = true;
                            Q.s = (short) 0;
                        }
                        Q.c0();
                        return;
                    }
                    return;
                }
                return;
            case 1:
                dy9 dy9Var = hz9Var.R;
                if (dy9Var != null && (mm0Var = hz9Var.a) != null) {
                    ky9 ky9Var = dy9Var.a;
                    ky9Var.n4 = mm0Var;
                    ky9Var.t3.m(0);
                    return;
                }
                return;
            default:
                dy9 dy9Var2 = hz9Var.R;
                if (dy9Var2 != null && (mm0Var2 = hz9Var.a) != null) {
                    ky9 ky9Var2 = dy9Var2.a;
                    if (ky9.E3(mm0Var2.b)) {
                        xw9 xw9Var = ky9Var2.V3;
                        if (xw9Var != null) {
                            xw9Var.d();
                        }
                        ArrayList<TL_iv.PageBlock> j3 = ky9.j3(mm0Var2.b);
                        TL_iv.PageBlock pageBlock = mm0Var2.b;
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
                        mm0Var2.b = pageblockslideshow;
                        xw9 xw9Var2 = ky9Var2.V3;
                        if (xw9Var2 != null) {
                            xw9Var2.h();
                        }
                        View J1 = ky9Var2.J1(mm0Var2);
                        if (J1 instanceof hz9) {
                            hz9 hz9Var2 = (hz9) J1;
                            ValueAnimator valueAnimator = hz9Var2.m0;
                            if (valueAnimator != null) {
                                valueAnimator.cancel();
                                hz9Var2.m0 = null;
                            }
                            if (hz9Var2.getParent() != null) {
                                hz9Var2.getParent().requestDisallowInterceptTouchEvent(false);
                            }
                            VelocityTracker velocityTracker = hz9Var2.l0;
                            if (velocityTracker != null) {
                                velocityTracker.recycle();
                                hz9Var2.l0 = null;
                            }
                            hz9Var2.d0 = 0;
                            hz9Var2.e0 = 0.0f;
                            hz9Var2.q(true);
                            hz9Var2.requestLayout();
                            hz9Var2.invalidate();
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
