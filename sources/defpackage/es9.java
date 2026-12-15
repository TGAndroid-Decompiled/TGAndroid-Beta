package defpackage;

import android.animation.ValueAnimator;
import android.view.VelocityTracker;
import android.view.View;
import java.util.ArrayList;
import java.util.List;
import org.telegram.tgnet.tl.TL_iv;
public final class es9 implements View.OnClickListener {
    public final byte a;
    public final hs9 b;

    public es9(hs9 hs9Var, byte b) {
        this.a = b;
        this.b = hs9Var;
    }

    @Override
    public final void onClick(View view) {
        int i;
        int i2;
        wl0 wl0Var;
        wl0 wl0Var2;
        TL_iv.pageBlockSlideshow pageblockslideshow;
        byte b = this.a;
        final hs9 hs9Var = this.b;
        switch (b) {
            case 0:
                ArrayList arrayList = hs9Var.F;
                int indexOf = arrayList.indexOf(view);
                if (hs9Var.O != null && hs9Var.a != null) {
                    List o = hs9Var.o();
                    if (indexOf >= 0 && indexOf < o.size() && indexOf < arrayList.size()) {
                        final v67 v67Var = (v67) o.get(indexOf);
                        t06 G = hs9Var.O.a.q3.G((View) arrayList.get(indexOf));
                        if (v67Var.n) {
                            i = 2131232387;
                            i2 = 2131751389;
                        } else {
                            i = 2131232386;
                            i2 = 2131751113;
                        }
                        G.b(i, ii6.M0(i2, null), new Runnable() {
                            @Override
                            public final void run() {
                                wl0 wl0Var3;
                                wl0 wl0Var4;
                                byte b2 = r3;
                                v67 v67Var2 = v67Var;
                                hs9 hs9Var2 = hs9Var;
                                switch (b2) {
                                    case 0:
                                        dr9 dr9Var = hs9Var2.O;
                                        if (dr9Var != null && (wl0Var3 = hs9Var2.a) != null) {
                                            kr9 kr9Var = dr9Var.a;
                                            yp9 yp9Var = kr9Var.S3;
                                            if (yp9Var != null) {
                                                yp9Var.d();
                                            }
                                            v67Var2.n = !v67Var2.n;
                                            TL_iv.PageBlock Q3 = kr9.Q3(wl0Var3, v67Var2);
                                            if (Q3 instanceof TL_iv.pageBlockPhoto) {
                                                ((TL_iv.pageBlockPhoto) Q3).spoiler = v67Var2.n;
                                            } else if (Q3 instanceof TL_iv.pageBlockVideo) {
                                                ((TL_iv.pageBlockVideo) Q3).spoiler = v67Var2.n;
                                            }
                                            kr9Var.v4(wl0Var3);
                                            yp9 yp9Var2 = kr9Var.S3;
                                            if (yp9Var2 != null) {
                                                yp9Var2.h();
                                            }
                                            kr9Var.q3.onContentChanged();
                                            return;
                                        }
                                        return;
                                    default:
                                        dr9 dr9Var2 = hs9Var2.O;
                                        if (dr9Var2 != null && (wl0Var4 = hs9Var2.a) != null) {
                                            dr9Var2.a.u2(wl0Var4, v67Var2);
                                            return;
                                        }
                                        return;
                                }
                            }
                        }, false);
                        G.b(2131232118, ii6.M0(2131751557, null), new Runnable() {
                            @Override
                            public final void run() {
                                wl0 wl0Var3;
                                wl0 wl0Var4;
                                byte b2 = r3;
                                v67 v67Var2 = v67Var;
                                hs9 hs9Var2 = hs9Var;
                                switch (b2) {
                                    case 0:
                                        dr9 dr9Var = hs9Var2.O;
                                        if (dr9Var != null && (wl0Var3 = hs9Var2.a) != null) {
                                            kr9 kr9Var = dr9Var.a;
                                            yp9 yp9Var = kr9Var.S3;
                                            if (yp9Var != null) {
                                                yp9Var.d();
                                            }
                                            v67Var2.n = !v67Var2.n;
                                            TL_iv.PageBlock Q3 = kr9.Q3(wl0Var3, v67Var2);
                                            if (Q3 instanceof TL_iv.pageBlockPhoto) {
                                                ((TL_iv.pageBlockPhoto) Q3).spoiler = v67Var2.n;
                                            } else if (Q3 instanceof TL_iv.pageBlockVideo) {
                                                ((TL_iv.pageBlockVideo) Q3).spoiler = v67Var2.n;
                                            }
                                            kr9Var.v4(wl0Var3);
                                            yp9 yp9Var2 = kr9Var.S3;
                                            if (yp9Var2 != null) {
                                                yp9Var2.h();
                                            }
                                            kr9Var.q3.onContentChanged();
                                            return;
                                        }
                                        return;
                                    default:
                                        dr9 dr9Var2 = hs9Var2.O;
                                        if (dr9Var2 != null && (wl0Var4 = hs9Var2.a) != null) {
                                            dr9Var2.a.u2(wl0Var4, v67Var2);
                                            return;
                                        }
                                        return;
                                }
                            }
                        }, true);
                        G.d0(0.0f, -bm.M(38.0f));
                        if (hs9Var.I) {
                            G.u = false;
                            G.v = true;
                            G.s = (short) 0;
                        }
                        G.c0();
                        return;
                    }
                    return;
                }
                return;
            case 1:
                dr9 dr9Var = hs9Var.O;
                if (dr9Var != null && (wl0Var = hs9Var.a) != null) {
                    kr9 kr9Var = dr9Var.a;
                    kr9Var.k4 = wl0Var;
                    kr9Var.q3.i(0);
                    return;
                }
                return;
            default:
                dr9 dr9Var2 = hs9Var.O;
                if (dr9Var2 != null && (wl0Var2 = hs9Var.a) != null) {
                    kr9 kr9Var2 = dr9Var2.a;
                    if (kr9.E3(wl0Var2.b)) {
                        yp9 yp9Var = kr9Var2.S3;
                        if (yp9Var != null) {
                            yp9Var.d();
                        }
                        ArrayList<TL_iv.PageBlock> j3 = kr9.j3(wl0Var2.b);
                        TL_iv.PageBlock pageBlock = wl0Var2.b;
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
                        wl0Var2.b = pageblockslideshow;
                        yp9 yp9Var2 = kr9Var2.S3;
                        if (yp9Var2 != null) {
                            yp9Var2.h();
                        }
                        View J1 = kr9Var2.J1(wl0Var2);
                        if (J1 instanceof hs9) {
                            hs9 hs9Var2 = (hs9) J1;
                            ValueAnimator valueAnimator = hs9Var2.j0;
                            if (valueAnimator != null) {
                                valueAnimator.cancel();
                                hs9Var2.j0 = null;
                            }
                            if (hs9Var2.getParent() != null) {
                                hs9Var2.getParent().requestDisallowInterceptTouchEvent(false);
                            }
                            VelocityTracker velocityTracker = hs9Var2.i0;
                            if (velocityTracker != null) {
                                velocityTracker.recycle();
                                hs9Var2.i0 = null;
                            }
                            hs9Var2.a0 = 0;
                            hs9Var2.b0 = 0.0f;
                            hs9Var2.q(true);
                            hs9Var2.requestLayout();
                            hs9Var2.invalidate();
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
