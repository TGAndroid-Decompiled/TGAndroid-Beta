package defpackage;

import android.animation.ValueAnimator;
import android.view.VelocityTracker;
import android.view.View;
import java.util.ArrayList;
import java.util.List;
import org.telegram.tgnet.tl.TL_iv;
public final class as9 implements View.OnClickListener {
    public final byte a;
    public final ds9 b;

    public as9(ds9 ds9Var, byte b) {
        this.a = b;
        this.b = ds9Var;
    }

    @Override
    public final void onClick(View view) {
        int i;
        int i2;
        wl0 wl0Var;
        wl0 wl0Var2;
        TL_iv.pageBlockSlideshow pageblockslideshow;
        byte b = this.a;
        final ds9 ds9Var = this.b;
        switch (b) {
            case 0:
                ArrayList arrayList = ds9Var.F;
                int indexOf = arrayList.indexOf(view);
                if (ds9Var.O != null && ds9Var.a != null) {
                    List o = ds9Var.o();
                    if (indexOf >= 0 && indexOf < o.size() && indexOf < arrayList.size()) {
                        final r67 r67Var = (r67) o.get(indexOf);
                        q06 G = ds9Var.O.a.q3.G((View) arrayList.get(indexOf));
                        if (r67Var.n) {
                            i = 2131232387;
                            i2 = 2131751389;
                        } else {
                            i = 2131232386;
                            i2 = 2131751113;
                        }
                        G.b(i, fi6.M0(i2, null), new Runnable() {
                            @Override
                            public final void run() {
                                wl0 wl0Var3;
                                wl0 wl0Var4;
                                byte b2 = r3;
                                r67 r67Var2 = r67Var;
                                ds9 ds9Var2 = ds9Var;
                                switch (b2) {
                                    case 0:
                                        zq9 zq9Var = ds9Var2.O;
                                        if (zq9Var != null && (wl0Var3 = ds9Var2.a) != null) {
                                            gr9 gr9Var = zq9Var.a;
                                            tp9 tp9Var = gr9Var.S3;
                                            if (tp9Var != null) {
                                                tp9Var.d();
                                            }
                                            r67Var2.n = !r67Var2.n;
                                            TL_iv.PageBlock Q3 = gr9.Q3(wl0Var3, r67Var2);
                                            if (Q3 instanceof TL_iv.pageBlockPhoto) {
                                                ((TL_iv.pageBlockPhoto) Q3).spoiler = r67Var2.n;
                                            } else if (Q3 instanceof TL_iv.pageBlockVideo) {
                                                ((TL_iv.pageBlockVideo) Q3).spoiler = r67Var2.n;
                                            }
                                            gr9Var.v4(wl0Var3);
                                            tp9 tp9Var2 = gr9Var.S3;
                                            if (tp9Var2 != null) {
                                                tp9Var2.h();
                                            }
                                            gr9Var.q3.onContentChanged();
                                            return;
                                        }
                                        return;
                                    default:
                                        zq9 zq9Var2 = ds9Var2.O;
                                        if (zq9Var2 != null && (wl0Var4 = ds9Var2.a) != null) {
                                            zq9Var2.a.u2(wl0Var4, r67Var2);
                                            return;
                                        }
                                        return;
                                }
                            }
                        }, false);
                        G.b(2131232118, fi6.M0(2131751557, null), new Runnable() {
                            @Override
                            public final void run() {
                                wl0 wl0Var3;
                                wl0 wl0Var4;
                                byte b2 = r3;
                                r67 r67Var2 = r67Var;
                                ds9 ds9Var2 = ds9Var;
                                switch (b2) {
                                    case 0:
                                        zq9 zq9Var = ds9Var2.O;
                                        if (zq9Var != null && (wl0Var3 = ds9Var2.a) != null) {
                                            gr9 gr9Var = zq9Var.a;
                                            tp9 tp9Var = gr9Var.S3;
                                            if (tp9Var != null) {
                                                tp9Var.d();
                                            }
                                            r67Var2.n = !r67Var2.n;
                                            TL_iv.PageBlock Q3 = gr9.Q3(wl0Var3, r67Var2);
                                            if (Q3 instanceof TL_iv.pageBlockPhoto) {
                                                ((TL_iv.pageBlockPhoto) Q3).spoiler = r67Var2.n;
                                            } else if (Q3 instanceof TL_iv.pageBlockVideo) {
                                                ((TL_iv.pageBlockVideo) Q3).spoiler = r67Var2.n;
                                            }
                                            gr9Var.v4(wl0Var3);
                                            tp9 tp9Var2 = gr9Var.S3;
                                            if (tp9Var2 != null) {
                                                tp9Var2.h();
                                            }
                                            gr9Var.q3.onContentChanged();
                                            return;
                                        }
                                        return;
                                    default:
                                        zq9 zq9Var2 = ds9Var2.O;
                                        if (zq9Var2 != null && (wl0Var4 = ds9Var2.a) != null) {
                                            zq9Var2.a.u2(wl0Var4, r67Var2);
                                            return;
                                        }
                                        return;
                                }
                            }
                        }, true);
                        G.d0(0.0f, -bm.M(38.0f));
                        if (ds9Var.I) {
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
                zq9 zq9Var = ds9Var.O;
                if (zq9Var != null && (wl0Var = ds9Var.a) != null) {
                    gr9 gr9Var = zq9Var.a;
                    gr9Var.k4 = wl0Var;
                    gr9Var.q3.i(0);
                    return;
                }
                return;
            default:
                zq9 zq9Var2 = ds9Var.O;
                if (zq9Var2 != null && (wl0Var2 = ds9Var.a) != null) {
                    gr9 gr9Var2 = zq9Var2.a;
                    if (gr9.E3(wl0Var2.b)) {
                        tp9 tp9Var = gr9Var2.S3;
                        if (tp9Var != null) {
                            tp9Var.d();
                        }
                        ArrayList<TL_iv.PageBlock> j3 = gr9.j3(wl0Var2.b);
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
                        tp9 tp9Var2 = gr9Var2.S3;
                        if (tp9Var2 != null) {
                            tp9Var2.h();
                        }
                        View J1 = gr9Var2.J1(wl0Var2);
                        if (J1 instanceof ds9) {
                            ds9 ds9Var2 = (ds9) J1;
                            ValueAnimator valueAnimator = ds9Var2.j0;
                            if (valueAnimator != null) {
                                valueAnimator.cancel();
                                ds9Var2.j0 = null;
                            }
                            if (ds9Var2.getParent() != null) {
                                ds9Var2.getParent().requestDisallowInterceptTouchEvent(false);
                            }
                            VelocityTracker velocityTracker = ds9Var2.i0;
                            if (velocityTracker != null) {
                                velocityTracker.recycle();
                                ds9Var2.i0 = null;
                            }
                            ds9Var2.a0 = 0;
                            ds9Var2.b0 = 0.0f;
                            ds9Var2.q(true);
                            ds9Var2.requestLayout();
                            ds9Var2.invalidate();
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
