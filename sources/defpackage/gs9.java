package defpackage;

import android.animation.ValueAnimator;
import android.view.VelocityTracker;
import android.view.View;
import java.util.ArrayList;
import java.util.List;
import org.telegram.tgnet.tl.TL_iv;
public final class gs9 implements View.OnClickListener {
    public final byte a;
    public final js9 b;

    public gs9(js9 js9Var, byte b) {
        this.a = b;
        this.b = js9Var;
    }

    @Override
    public final void onClick(View view) {
        int i;
        int i2;
        wl0 wl0Var;
        wl0 wl0Var2;
        TL_iv.pageBlockSlideshow pageblockslideshow;
        byte b = this.a;
        final js9 js9Var = this.b;
        switch (b) {
            case 0:
                ArrayList arrayList = js9Var.F;
                int indexOf = arrayList.indexOf(view);
                if (js9Var.O != null && js9Var.a != null) {
                    List o = js9Var.o();
                    if (indexOf >= 0 && indexOf < o.size() && indexOf < arrayList.size()) {
                        final x67 x67Var = (x67) o.get(indexOf);
                        v06 G = js9Var.O.a.q3.G((View) arrayList.get(indexOf));
                        if (x67Var.n) {
                            i = 2131232387;
                            i2 = 2131751389;
                        } else {
                            i = 2131232386;
                            i2 = 2131751113;
                        }
                        G.b(i, ki6.M0(i2, null), new Runnable() {
                            @Override
                            public final void run() {
                                wl0 wl0Var3;
                                wl0 wl0Var4;
                                byte b2 = r3;
                                x67 x67Var2 = x67Var;
                                js9 js9Var2 = js9Var;
                                switch (b2) {
                                    case 0:
                                        fr9 fr9Var = js9Var2.O;
                                        if (fr9Var != null && (wl0Var3 = js9Var2.a) != null) {
                                            mr9 mr9Var = fr9Var.a;
                                            aq9 aq9Var = mr9Var.S3;
                                            if (aq9Var != null) {
                                                aq9Var.d();
                                            }
                                            x67Var2.n = !x67Var2.n;
                                            TL_iv.PageBlock Q3 = mr9.Q3(wl0Var3, x67Var2);
                                            if (Q3 instanceof TL_iv.pageBlockPhoto) {
                                                ((TL_iv.pageBlockPhoto) Q3).spoiler = x67Var2.n;
                                            } else if (Q3 instanceof TL_iv.pageBlockVideo) {
                                                ((TL_iv.pageBlockVideo) Q3).spoiler = x67Var2.n;
                                            }
                                            mr9Var.v4(wl0Var3);
                                            aq9 aq9Var2 = mr9Var.S3;
                                            if (aq9Var2 != null) {
                                                aq9Var2.h();
                                            }
                                            mr9Var.q3.onContentChanged();
                                            return;
                                        }
                                        return;
                                    default:
                                        fr9 fr9Var2 = js9Var2.O;
                                        if (fr9Var2 != null && (wl0Var4 = js9Var2.a) != null) {
                                            fr9Var2.a.u2(wl0Var4, x67Var2);
                                            return;
                                        }
                                        return;
                                }
                            }
                        }, false);
                        G.b(2131232118, ki6.M0(2131751557, null), new Runnable() {
                            @Override
                            public final void run() {
                                wl0 wl0Var3;
                                wl0 wl0Var4;
                                byte b2 = r3;
                                x67 x67Var2 = x67Var;
                                js9 js9Var2 = js9Var;
                                switch (b2) {
                                    case 0:
                                        fr9 fr9Var = js9Var2.O;
                                        if (fr9Var != null && (wl0Var3 = js9Var2.a) != null) {
                                            mr9 mr9Var = fr9Var.a;
                                            aq9 aq9Var = mr9Var.S3;
                                            if (aq9Var != null) {
                                                aq9Var.d();
                                            }
                                            x67Var2.n = !x67Var2.n;
                                            TL_iv.PageBlock Q3 = mr9.Q3(wl0Var3, x67Var2);
                                            if (Q3 instanceof TL_iv.pageBlockPhoto) {
                                                ((TL_iv.pageBlockPhoto) Q3).spoiler = x67Var2.n;
                                            } else if (Q3 instanceof TL_iv.pageBlockVideo) {
                                                ((TL_iv.pageBlockVideo) Q3).spoiler = x67Var2.n;
                                            }
                                            mr9Var.v4(wl0Var3);
                                            aq9 aq9Var2 = mr9Var.S3;
                                            if (aq9Var2 != null) {
                                                aq9Var2.h();
                                            }
                                            mr9Var.q3.onContentChanged();
                                            return;
                                        }
                                        return;
                                    default:
                                        fr9 fr9Var2 = js9Var2.O;
                                        if (fr9Var2 != null && (wl0Var4 = js9Var2.a) != null) {
                                            fr9Var2.a.u2(wl0Var4, x67Var2);
                                            return;
                                        }
                                        return;
                                }
                            }
                        }, true);
                        G.d0(0.0f, -bm.M(38.0f));
                        if (js9Var.I) {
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
                fr9 fr9Var = js9Var.O;
                if (fr9Var != null && (wl0Var = js9Var.a) != null) {
                    mr9 mr9Var = fr9Var.a;
                    mr9Var.k4 = wl0Var;
                    mr9Var.q3.i(0);
                    return;
                }
                return;
            default:
                fr9 fr9Var2 = js9Var.O;
                if (fr9Var2 != null && (wl0Var2 = js9Var.a) != null) {
                    mr9 mr9Var2 = fr9Var2.a;
                    if (mr9.E3(wl0Var2.b)) {
                        aq9 aq9Var = mr9Var2.S3;
                        if (aq9Var != null) {
                            aq9Var.d();
                        }
                        ArrayList<TL_iv.PageBlock> j3 = mr9.j3(wl0Var2.b);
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
                        aq9 aq9Var2 = mr9Var2.S3;
                        if (aq9Var2 != null) {
                            aq9Var2.h();
                        }
                        View J1 = mr9Var2.J1(wl0Var2);
                        if (J1 instanceof js9) {
                            js9 js9Var2 = (js9) J1;
                            ValueAnimator valueAnimator = js9Var2.j0;
                            if (valueAnimator != null) {
                                valueAnimator.cancel();
                                js9Var2.j0 = null;
                            }
                            if (js9Var2.getParent() != null) {
                                js9Var2.getParent().requestDisallowInterceptTouchEvent(false);
                            }
                            VelocityTracker velocityTracker = js9Var2.i0;
                            if (velocityTracker != null) {
                                velocityTracker.recycle();
                                js9Var2.i0 = null;
                            }
                            js9Var2.a0 = 0;
                            js9Var2.b0 = 0.0f;
                            js9Var2.q(true);
                            js9Var2.requestLayout();
                            js9Var2.invalidate();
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
