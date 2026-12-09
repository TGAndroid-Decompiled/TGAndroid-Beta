package defpackage;

import android.animation.ValueAnimator;
import android.view.VelocityTracker;
import android.view.View;
import java.util.ArrayList;
import java.util.List;
import org.telegram.tgnet.tl.TL_iv;
public final class dr9 implements View.OnClickListener {
    public final byte a;
    public final gr9 b;

    public dr9(gr9 gr9Var, byte b) {
        this.a = b;
        this.b = gr9Var;
    }

    @Override
    public final void onClick(View view) {
        int i;
        int i2;
        vl0 vl0Var;
        vl0 vl0Var2;
        TL_iv.pageBlockSlideshow pageblockslideshow;
        byte b = this.a;
        final gr9 gr9Var = this.b;
        switch (b) {
            case 0:
                ArrayList arrayList = gr9Var.F;
                int indexOf = arrayList.indexOf(view);
                if (gr9Var.O != null && gr9Var.a != null) {
                    List o = gr9Var.o();
                    if (indexOf >= 0 && indexOf < o.size() && indexOf < arrayList.size()) {
                        final i67 i67Var = (i67) o.get(indexOf);
                        wz5 D = gr9Var.O.a.q3.D((View) arrayList.get(indexOf));
                        if (i67Var.n) {
                            i = 2131232387;
                            i2 = 2131751388;
                        } else {
                            i = 2131232386;
                            i2 = 2131751112;
                        }
                        D.b(i, kh6.M0(i2, null), new Runnable() {
                            @Override
                            public final void run() {
                                vl0 vl0Var3;
                                vl0 vl0Var4;
                                byte b2 = r3;
                                i67 i67Var2 = i67Var;
                                gr9 gr9Var2 = gr9Var;
                                switch (b2) {
                                    case 0:
                                        cq9 cq9Var = gr9Var2.O;
                                        if (cq9Var != null && (vl0Var3 = gr9Var2.a) != null) {
                                            jq9 jq9Var = cq9Var.a;
                                            wo9 wo9Var = jq9Var.S3;
                                            if (wo9Var != null) {
                                                wo9Var.d();
                                            }
                                            i67Var2.n = !i67Var2.n;
                                            TL_iv.PageBlock Q3 = jq9.Q3(vl0Var3, i67Var2);
                                            if (Q3 instanceof TL_iv.pageBlockPhoto) {
                                                ((TL_iv.pageBlockPhoto) Q3).spoiler = i67Var2.n;
                                            } else if (Q3 instanceof TL_iv.pageBlockVideo) {
                                                ((TL_iv.pageBlockVideo) Q3).spoiler = i67Var2.n;
                                            }
                                            jq9Var.v4(vl0Var3);
                                            wo9 wo9Var2 = jq9Var.S3;
                                            if (wo9Var2 != null) {
                                                wo9Var2.h();
                                            }
                                            jq9Var.q3.onContentChanged();
                                            return;
                                        }
                                        return;
                                    default:
                                        cq9 cq9Var2 = gr9Var2.O;
                                        if (cq9Var2 != null && (vl0Var4 = gr9Var2.a) != null) {
                                            cq9Var2.a.u2(vl0Var4, i67Var2);
                                            return;
                                        }
                                        return;
                                }
                            }
                        }, false);
                        D.b(2131232118, kh6.M0(2131751556, null), new Runnable() {
                            @Override
                            public final void run() {
                                vl0 vl0Var3;
                                vl0 vl0Var4;
                                byte b2 = r3;
                                i67 i67Var2 = i67Var;
                                gr9 gr9Var2 = gr9Var;
                                switch (b2) {
                                    case 0:
                                        cq9 cq9Var = gr9Var2.O;
                                        if (cq9Var != null && (vl0Var3 = gr9Var2.a) != null) {
                                            jq9 jq9Var = cq9Var.a;
                                            wo9 wo9Var = jq9Var.S3;
                                            if (wo9Var != null) {
                                                wo9Var.d();
                                            }
                                            i67Var2.n = !i67Var2.n;
                                            TL_iv.PageBlock Q3 = jq9.Q3(vl0Var3, i67Var2);
                                            if (Q3 instanceof TL_iv.pageBlockPhoto) {
                                                ((TL_iv.pageBlockPhoto) Q3).spoiler = i67Var2.n;
                                            } else if (Q3 instanceof TL_iv.pageBlockVideo) {
                                                ((TL_iv.pageBlockVideo) Q3).spoiler = i67Var2.n;
                                            }
                                            jq9Var.v4(vl0Var3);
                                            wo9 wo9Var2 = jq9Var.S3;
                                            if (wo9Var2 != null) {
                                                wo9Var2.h();
                                            }
                                            jq9Var.q3.onContentChanged();
                                            return;
                                        }
                                        return;
                                    default:
                                        cq9 cq9Var2 = gr9Var2.O;
                                        if (cq9Var2 != null && (vl0Var4 = gr9Var2.a) != null) {
                                            cq9Var2.a.u2(vl0Var4, i67Var2);
                                            return;
                                        }
                                        return;
                                }
                            }
                        }, true);
                        D.d0(0.0f, -bm.M(38.0f));
                        if (gr9Var.I) {
                            D.u = false;
                            D.v = true;
                            D.s = (short) 0;
                        }
                        D.c0();
                        return;
                    }
                    return;
                }
                return;
            case 1:
                cq9 cq9Var = gr9Var.O;
                if (cq9Var != null && (vl0Var = gr9Var.a) != null) {
                    jq9 jq9Var = cq9Var.a;
                    jq9Var.k4 = vl0Var;
                    jq9Var.q3.e(0);
                    return;
                }
                return;
            default:
                cq9 cq9Var2 = gr9Var.O;
                if (cq9Var2 != null && (vl0Var2 = gr9Var.a) != null) {
                    jq9 jq9Var2 = cq9Var2.a;
                    if (jq9.E3(vl0Var2.b)) {
                        wo9 wo9Var = jq9Var2.S3;
                        if (wo9Var != null) {
                            wo9Var.d();
                        }
                        ArrayList<TL_iv.PageBlock> j3 = jq9.j3(vl0Var2.b);
                        TL_iv.PageBlock pageBlock = vl0Var2.b;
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
                        vl0Var2.b = pageblockslideshow;
                        wo9 wo9Var2 = jq9Var2.S3;
                        if (wo9Var2 != null) {
                            wo9Var2.h();
                        }
                        View J1 = jq9Var2.J1(vl0Var2);
                        if (J1 instanceof gr9) {
                            gr9 gr9Var2 = (gr9) J1;
                            ValueAnimator valueAnimator = gr9Var2.j0;
                            if (valueAnimator != null) {
                                valueAnimator.cancel();
                                gr9Var2.j0 = null;
                            }
                            if (gr9Var2.getParent() != null) {
                                gr9Var2.getParent().requestDisallowInterceptTouchEvent(false);
                            }
                            VelocityTracker velocityTracker = gr9Var2.i0;
                            if (velocityTracker != null) {
                                velocityTracker.recycle();
                                gr9Var2.i0 = null;
                            }
                            gr9Var2.a0 = 0;
                            gr9Var2.b0 = 0.0f;
                            gr9Var2.q(true);
                            gr9Var2.requestLayout();
                            gr9Var2.invalidate();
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
