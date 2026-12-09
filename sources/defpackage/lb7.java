package defpackage;

import android.animation.AnimatorSet;
import android.animation.ObjectAnimator;
import android.animation.ValueAnimator;
import android.graphics.Rect;
import android.os.Build;
import android.text.style.URLSpan;
import android.util.LongSparseArray;
import android.util.Property;
import android.view.View;
import android.view.ViewGroup;
import android.widget.FrameLayout;
import androidx.recyclerview.widget.RecyclerView;
import java.util.ArrayList;
import org.telegram.tgnet.TLRPC;
import org.telegram.ui.ActionBar.ActionBarPopupWindow$ActionBarPopupWindowLayout;
import org.telegram.ui.ActionBar.a;
public final class lb7 extends FrameLayout {
    public static final int e0 = 0;
    public final c8 E;
    public final qb7 F;
    public final FrameLayout G;
    public final qb7 H;
    public final qb7 I;
    public final int J;
    public final j37 K;
    public boolean L;
    public int M;
    public int N;
    public boolean O;
    public boolean P;
    public AnimatorSet Q;
    public final Rect R;
    public int S;
    public float T;
    public int U;
    public boolean V;
    public boolean W;
    public final int a;
    public int a0;
    public final ha1 b;
    public int b0;
    public final ya7 c;
    public boolean c0;
    public final avb d;
    public final rb7 d0;
    public final fb7 e;
    public final cv f;
    public final hb7 h;
    public final is n;
    public ra7 r;
    public final ActionBarPopupWindow$ActionBarPopupWindowLayout s;
    public final eb7 w;
    public final eb7 x;
    public final c8 y;

    public lb7(defpackage.rb7 r40, android.content.Context r41, int r42) {
        throw new UnsupportedOperationException("Method not decompiled: defpackage.lb7.<init>(rb7, android.content.Context, int):void");
    }

    public final pa7 a(pa7 pa7Var) {
        ka7 ka7Var;
        ta7 ta7Var = this.d0.d;
        ra7 ra7Var = ta7Var.a;
        if (ra7Var != null) {
            LongSparseArray longSparseArray = ra7Var.d;
            if (longSparseArray != null && longSparseArray.size() > 0 && (ka7Var = (ka7) ta7Var.a.d.valueAt(0)) != null) {
                if (ka7Var.i) {
                    if (pa7Var != null) {
                        return pa7Var;
                    }
                    zv1 zv1Var = ta7Var.d;
                    if (zv1Var != null) {
                        return zv1Var.a;
                    }
                }
                return ka7Var.h;
            }
            return (pa7) ta7Var.a.e.get(0);
        }
        return null;
    }

    public final View b() {
        View childAt;
        pa7 a = a(null);
        if (a != null) {
            int i = 0;
            while (true) {
                cv cvVar = this.f;
                if (i >= cvVar.getChildCount()) {
                    break;
                }
                childAt = cvVar.getChildAt(i);
                cq5 cq5Var = (cq5) childAt;
                if (cq5Var.getMessageObject() == null || (cq5Var.getMessageObject() != a && cq5Var.getMessageObject().f1() != a.f1())) {
                    i++;
                }
            }
            return childAt;
        }
        return null;
    }

    public final ka7 c(pa7 pa7Var) {
        if (pa7Var.d1() != 0) {
            ka7 ka7Var = (ka7) this.r.d.get(pa7Var.d1());
            if (ka7Var == null || (ka7Var.d.size() > 1 && ka7Var.d(pa7Var) != null)) {
                return ka7Var;
            }
            return null;
        }
        return null;
    }

    public final boolean d(vd2 vd2Var) {
        pa7 a;
        if (vd2Var != null && vd2Var.getMessageObject() != null && (a = a(null)) != null) {
            if (vd2Var.getMessageObject() == a || vd2Var.getMessageObject().f1() == a.f1()) {
                return true;
            }
            return false;
        }
        return false;
    }

    public final void e(float f, int i) {
        boolean z = this.d0.w;
        ActionBarPopupWindow$ActionBarPopupWindowLayout actionBarPopupWindow$ActionBarPopupWindowLayout = this.s;
        ha1 ha1Var = this.b;
        ya7 ya7Var = this.c;
        if (z) {
            ya7Var.setTranslationY(0.0f);
            ha1Var.invalidateOutline();
            ha1Var.setTranslationY(0.0f);
            actionBarPopupWindow$ActionBarPopupWindowLayout.setTranslationY(0.0f);
        } else {
            ya7Var.setTranslationY(i);
            ha1Var.invalidateOutline();
            ha1Var.setTranslationY(f);
            actionBarPopupWindow$ActionBarPopupWindowLayout.setTranslationY((f + ha1Var.getMeasuredHeight()) - bm.M(2.0f));
        }
        float x = ha1Var.getX();
        avb avbVar = this.d;
        avbVar.setTranslationX(x);
        avbVar.setTranslationY(ha1Var.getY());
    }

    public final void f() {
        rb7 rb7Var = this.d0;
        new m41(rb7Var, rb7Var.G).I(2131624012, kh6.M0(2131746103, null), kh6.M0(2131746102, null)).j();
    }

    public final void g(boolean z, boolean z2) {
        float f;
        int i;
        float f2;
        int i2;
        float f3;
        int i3;
        float f4;
        float f5;
        float f6;
        int i4 = 0;
        if (this.d0.b) {
            z = false;
        }
        if (!z2 || this.P != z) {
            this.P = z;
            AnimatorSet animatorSet = this.Q;
            if (animatorSet != null) {
                animatorSet.cancel();
                this.Q = null;
            }
            c8 c8Var = this.E;
            c8 c8Var2 = this.y;
            eb7 eb7Var = this.x;
            eb7 eb7Var2 = this.w;
            float f7 = 0.0f;
            if (z2) {
                this.Q = new AnimatorSet();
                ArrayList arrayList = new ArrayList();
                Property property = View.ALPHA;
                if (eb7Var2 != null) {
                    eb7Var2.setVisibility(0);
                    if (!z) {
                        f6 = 1.0f;
                    } else {
                        f6 = 0.0f;
                    }
                    arrayList.add(ObjectAnimator.ofFloat(eb7Var2, property, f6));
                }
                if (eb7Var != null) {
                    eb7Var.setVisibility(0);
                    if (z) {
                        f5 = 1.0f;
                    } else {
                        f5 = 0.0f;
                    }
                    arrayList.add(ObjectAnimator.ofFloat(eb7Var, property, f5));
                }
                if (c8Var2 != null) {
                    c8Var2.setVisibility(0);
                    if (!z) {
                        f4 = 1.0f;
                    } else {
                        f4 = 0.0f;
                    }
                    arrayList.add(ObjectAnimator.ofFloat(c8Var2, property, f4));
                }
                if (c8Var != null) {
                    c8Var.setVisibility(0);
                    if (z) {
                        f7 = 1.0f;
                    }
                    arrayList.add(ObjectAnimator.ofFloat(c8Var, property, f7));
                }
                this.Q.playTogether(arrayList);
                this.Q.setDuration(360L);
                this.Q.setInterpolator(t63.h);
                this.Q.addListener(new si4((byte) 14, this, z));
                this.Q.start();
                return;
            }
            if (eb7Var2 != null) {
                if (!z) {
                    f3 = 1.0f;
                } else {
                    f3 = 0.0f;
                }
                eb7Var2.setAlpha(f3);
                if (!z) {
                    i3 = 0;
                } else {
                    i3 = 4;
                }
                eb7Var2.setVisibility(i3);
            }
            if (eb7Var != null) {
                if (z) {
                    f2 = 1.0f;
                } else {
                    f2 = 0.0f;
                }
                eb7Var.setAlpha(f2);
                if (z) {
                    i2 = 0;
                } else {
                    i2 = 4;
                }
                eb7Var.setVisibility(i2);
            }
            if (c8Var2 != null) {
                if (!z) {
                    f = 1.0f;
                } else {
                    f = 0.0f;
                }
                c8Var2.setAlpha(f);
                if (!z) {
                    i = 0;
                } else {
                    i = 4;
                }
                c8Var2.setVisibility(i);
            }
            if (c8Var != null) {
                if (z) {
                    f7 = 1.0f;
                }
                c8Var.setAlpha(f7);
                if (!z) {
                    i4 = 4;
                }
                c8Var.setVisibility(i4);
            }
        }
    }

    public final void h(vd2 vd2Var) {
        URLSpan uRLSpan;
        TLRPC.WebPage webPage;
        if (this.a == 2) {
            ta7 ta7Var = this.d0.d;
            if (!ta7Var.n && (uRLSpan = ta7Var.w) != null && (webPage = ta7Var.v) != null && !(webPage instanceof TLRPC.TL_webPagePending)) {
                vd2Var.q3(uRLSpan);
                return;
            }
        }
        vd2Var.q3(null);
    }

    public final void i() {
        int i;
        int i2;
        rb7 rb7Var = this.d0;
        ta7 ta7Var = rb7Var.d;
        hb7 hb7Var = this.h;
        if (hb7Var.k()) {
            this.W = true;
            return;
        }
        for (int i3 = 0; i3 < this.r.f.size(); i3++) {
            pa7 pa7Var = (pa7) this.r.f.get(i3);
            pa7Var.M1 = true;
            pa7Var.h2 = rb7Var.a;
            boolean z = ta7Var.k;
            TLRPC.Message message = pa7Var.k;
            if (!z) {
                i = message.flags | 4;
                message.flags = i;
                pa7Var.g2 = false;
            } else {
                i = message.flags & (-5);
                message.flags = i;
                pa7Var.g2 = true;
            }
            if (this.a == 2) {
                TLRPC.WebPage webPage = ta7Var.v;
                if (webPage != null) {
                    TLRPC.MessageMedia messageMedia = message.media;
                    if (messageMedia == null || messageMedia.webpage != webPage) {
                        message.flags = i | 512;
                        message.media = new TLRPC.TL_messageMediaWebPage();
                        TLRPC.MessageMedia messageMedia2 = pa7Var.k.media;
                        messageMedia2.webpage = ta7Var.v;
                        boolean z2 = ta7Var.q;
                        messageMedia2.force_large_media = !z2;
                        messageMedia2.force_small_media = z2;
                        messageMedia2.manual = true;
                        pa7Var.y = null;
                        pa7Var.o0();
                        pa7Var.p0 = null;
                        pa7Var.q0 = null;
                        pa7Var.n0 = null;
                        pa7Var.o0 = null;
                        pa7Var.r0(true);
                        pa7Var.K(true);
                    }
                } else {
                    message.flags = i & (-513);
                    message.media = null;
                }
            }
            if (ta7Var.l) {
                pa7Var.z = null;
            } else {
                pa7Var.k0();
            }
            if (pa7Var.T3()) {
                sa7 sa7Var = (sa7) pa7Var.k.media;
                TLRPC.PollResults pollResults = sa7Var.results;
                if (ta7Var.l) {
                    i2 = 0;
                } else {
                    i2 = sa7Var.a;
                }
                pollResults.total_voters = i2;
            }
        }
        for (int i4 = 0; i4 < this.r.h.size(); i4++) {
            ((TLRPC.PollAnswerVoters) this.r.h.get(i4)).chosen = !ta7Var.k;
        }
        for (int i5 = 0; i5 < this.r.d.size(); i5++) {
            hb7Var.U((ka7) this.r.d.valueAt(i5));
        }
        this.n.m(0, this.r.f.size());
    }

    public final void j() {
        final int i = this.S;
        final float f = this.T;
        rb7 rb7Var = this.d0;
        boolean z = rb7Var.w;
        ActionBarPopupWindow$ActionBarPopupWindowLayout actionBarPopupWindow$ActionBarPopupWindowLayout = this.s;
        cv cvVar = this.f;
        int i2 = 0;
        if (!z) {
            int measuredHeight = cvVar.getMeasuredHeight();
            int i3 = 0;
            for (int i4 = 0; i4 < cvVar.getChildCount(); i4++) {
                View childAt = cvVar.getChildAt(i4);
                if (RecyclerView.S(childAt) != -1) {
                    measuredHeight = Math.min(measuredHeight, childAt.getTop());
                    i3++;
                }
            }
            ra7 ra7Var = this.r;
            if (ra7Var != null && i3 != 0 && i3 <= ra7Var.f.size()) {
                int d = k10.d(4.0f, measuredHeight, 0);
                this.S = d;
                int measuredHeight2 = (cvVar.getMeasuredHeight() - this.S) + d;
                int i5 = bm.q.y;
                if (Build.VERSION.SDK_INT >= 35) {
                    i2 = bm.n;
                }
                this.S = Math.min(measuredHeight2 - ((int) ((((i5 - i2) * 0.8f) - this.a0) - bm.M(8.0f))), this.S);
            } else {
                this.S = 0;
            }
            float y = nq1.y(getMeasuredHeight() - bm.M(16.0f), (this.b.getMeasuredHeight() - this.S) + (this.a0 - bm.M(8.0f)), 2.0f, bm.M(8.0f)) - this.S;
            this.T = y;
            if (y > bm.M(8.0f)) {
                this.T = bm.M(8.0f);
            }
            actionBarPopupWindow$ActionBarPopupWindowLayout.setTranslationX(getMeasuredWidth() - actionBarPopupWindow$ActionBarPopupWindowLayout.getMeasuredWidth());
        } else {
            this.T = 0.0f;
            this.S = 0;
            actionBarPopupWindow$ActionBarPopupWindowLayout.setTranslationX(bm.M(8.0f) + cvVar.getMeasuredWidth());
        }
        if (!this.L) {
            if (this.S == i && this.T == f) {
                return;
            }
            ValueAnimator valueAnimator = rb7Var.h;
            if (valueAnimator != null) {
                valueAnimator.cancel();
            }
            ValueAnimator ofFloat = ValueAnimator.ofFloat(0.0f, 1.0f);
            rb7Var.h = ofFloat;
            ofFloat.addUpdateListener(new ValueAnimator.AnimatorUpdateListener() {
                @Override
                public final void onAnimationUpdate(ValueAnimator valueAnimator2) {
                    float floatValue = ((Float) valueAnimator2.getAnimatedValue()).floatValue();
                    float f2 = 1.0f - floatValue;
                    lb7 lb7Var = lb7.this;
                    int i6 = (int) ((lb7Var.S * floatValue) + (i * f2));
                    lb7Var.U = i6;
                    lb7Var.e((lb7Var.T * floatValue) + (f * f2), i6);
                }
            });
            rb7Var.h.setDuration(250L);
            rb7Var.h.setInterpolator(zc2.V);
            rb7Var.h.addListener(new cx4(this, (byte) 24));
            bm.g3(rb7Var.E, 50L);
            this.U = i;
            e(f, i);
            return;
        }
        float f2 = this.T;
        int i6 = this.S;
        this.U = i6;
        e(f2, i6);
    }

    public final void k() {
        pa7 pa7Var;
        pa7 pa7Var2;
        rb7 rb7Var = this.d0;
        ta7 ta7Var = rb7Var.d;
        if (this.a == 0) {
            fb7 fb7Var = this.e;
            if (fb7Var.v - fb7Var.u <= xi7.s1(rb7Var.x).n4.Y1.f()) {
                wub wubVar = fb7Var.W;
                if (wubVar != null) {
                    pa7Var = ((vd2) wubVar).getMessageObject();
                } else {
                    pa7Var = null;
                }
                pa7 a = a(pa7Var);
                if (ta7Var.d != null && fb7Var.w()) {
                    ta7Var.e = fb7Var.u;
                    ta7Var.f = fb7Var.v;
                    if (a != null) {
                        zv1 zv1Var = ta7Var.d;
                        if (zv1Var.m || (pa7Var2 = zv1Var.a) == null || pa7Var2.f1() != a.f1()) {
                            ta7Var.d = zv1.b(ta7Var.e, ta7Var.f, a);
                            rb7Var.b();
                        }
                    }
                }
                fb7Var.e(false);
            }
        }
    }

    public final void l(boolean z) {
        String str;
        int size;
        String M0;
        rb7 rb7Var = this.d0;
        TLRPC.User user = rb7Var.n;
        ta7 ta7Var = rb7Var.d;
        TLRPC.Chat chat = rb7Var.r;
        ya7 ya7Var = this.c;
        int i = this.a;
        if (i == 1) {
            ra7 ra7Var = ta7Var.b;
            if (ra7Var == null) {
                size = 0;
            } else {
                size = ra7Var.g.size();
            }
            ya7Var.b(kh6.G(size, "PreviewForwardMessagesCount", new Object[0]), z);
            if (!ta7Var.h) {
                if (ta7Var.m) {
                    if (user != null) {
                        M0 = kh6.a0("ForwardPreviewSendersNameVisible", null, 2131750532, sx2.m(0, user.first_name, user.last_name));
                    } else if (we2.T(chat) && !chat.megagroup) {
                        M0 = kh6.M0(2131750531, null);
                    } else {
                        M0 = kh6.M0(2131750530, null);
                    }
                } else if (user != null) {
                    M0 = kh6.a0("ForwardPreviewSendersNameVisible", null, 2131750532, sx2.m(0, user.first_name, user.last_name));
                } else if (we2.T(chat) && !chat.megagroup) {
                    M0 = kh6.M0(2131750534, null);
                } else {
                    M0 = kh6.M0(2131750533, null);
                }
            } else if (!ta7Var.k) {
                if (user != null) {
                    M0 = kh6.a0("ForwardPreviewSendersNameVisible", null, 2131750532, sx2.m(0, user.first_name, user.last_name));
                } else if (we2.T(chat) && !chat.megagroup) {
                    M0 = kh6.M0(2131750531, null);
                } else {
                    M0 = kh6.M0(2131750530, null);
                }
            } else if (user != null) {
                M0 = kh6.a0("ForwardPreviewSendersNameHidden", null, 2131750535, sx2.m(0, user.first_name, user.last_name));
            } else if (we2.T(chat) && !chat.megagroup) {
                M0 = kh6.M0(2131750534, null);
            } else {
                M0 = kh6.M0(2131750533, null);
            }
            ya7Var.a(M0, z);
        } else if (i == 0) {
            if (ta7Var.d != null && ta7Var.a.j) {
                ya7Var.b(kh6.M0(2131746548, null), z);
                ya7Var.a(kh6.M0(2131746547, null), z);
                return;
            }
            ya7Var.b(kh6.M0(2131748280, null), z);
            if (ta7Var.a.j) {
                str = kh6.M0(2131748281, null);
            } else {
                str = "";
            }
            ya7Var.a(str, z);
        } else if (i == 2) {
            ya7Var.b(kh6.M0(2131748283, null), z);
            ya7Var.a(kh6.M0(2131748284, null), z);
        }
    }

    @Override
    public final void onAttachedToWindow() {
        super.onAttachedToWindow();
        if (this.a == 0) {
            bm.e0(this.f, new gm3(this, (byte) 28));
        }
    }

    @Override
    public final void onDetachedFromWindow() {
        super.onDetachedFromWindow();
        k();
        this.c0 = true;
        this.L = true;
    }

    @Override
    public final void onLayout(boolean z, int i, int i2, int i3, int i4) {
        super.onLayout(z, i, i2, i3, i4);
        j();
        this.L = false;
    }

    @Override
    public final void onMeasure(int i, int i2) {
        boolean z;
        int size;
        if (View.MeasureSpec.getSize(i) > View.MeasureSpec.getSize(i2)) {
            z = true;
        } else {
            z = false;
        }
        rb7 rb7Var = this.d0;
        rb7Var.w = z;
        this.a0 = 0;
        int makeMeasureSpec = View.MeasureSpec.makeMeasureSpec(View.MeasureSpec.getSize(i2), 0);
        ActionBarPopupWindow$ActionBarPopupWindowLayout actionBarPopupWindow$ActionBarPopupWindowLayout = this.s;
        actionBarPopupWindow$ActionBarPopupWindowLayout.measure(i, makeMeasureSpec);
        int i3 = this.a0;
        int measuredHeight = actionBarPopupWindow$ActionBarPopupWindowLayout.getMeasuredHeight();
        Rect rect = this.R;
        this.a0 = Math.max(i3, measuredHeight + rect.top + rect.bottom);
        ((ViewGroup.MarginLayoutParams) this.f.getLayoutParams()).topMargin = a.getCurrentActionBarHeight();
        boolean z2 = rb7Var.w;
        ha1 ha1Var = this.b;
        if (z2) {
            ha1Var.getLayoutParams().height = -1;
            ((ViewGroup.MarginLayoutParams) ha1Var.getLayoutParams()).topMargin = bm.M(8.0f);
            ((ViewGroup.MarginLayoutParams) ha1Var.getLayoutParams()).bottomMargin = bm.M(8.0f);
            ha1Var.getLayoutParams().width = (int) Math.min(View.MeasureSpec.getSize(i), Math.max(bm.M(340.0f), View.MeasureSpec.getSize(i) * 0.6f));
            actionBarPopupWindow$ActionBarPopupWindowLayout.getLayoutParams().height = -1;
        } else {
            ((ViewGroup.MarginLayoutParams) ha1Var.getLayoutParams()).topMargin = 0;
            ((ViewGroup.MarginLayoutParams) ha1Var.getLayoutParams()).bottomMargin = 0;
            ha1Var.getLayoutParams().height = (View.MeasureSpec.getSize(i2) - bm.M(6.0f)) - this.a0;
            if (ha1Var.getLayoutParams().height < View.MeasureSpec.getSize(i2) * 0.5f) {
                ha1Var.getLayoutParams().height = (int) (View.MeasureSpec.getSize(i2) * 0.5f);
            }
            ha1Var.getLayoutParams().width = -1;
            actionBarPopupWindow$ActionBarPopupWindowLayout.getLayoutParams().height = View.MeasureSpec.getSize(i2) - ha1Var.getLayoutParams().height;
        }
        int size2 = (View.MeasureSpec.getSize(i2) + View.MeasureSpec.getSize(i)) << 16;
        if (this.b0 != size2) {
            for (int i4 = 0; i4 < this.r.f.size(); i4++) {
                pa7 pa7Var = (pa7) this.r.f.get(i4);
                if (rb7Var.w) {
                    size = ha1Var.getLayoutParams().width;
                } else {
                    size = View.MeasureSpec.getSize(i) - bm.M(16.0f);
                }
                pa7Var.d2 = size;
                pa7Var.S1 = false;
                pa7Var.M1 = true;
                is isVar = this.n;
                if (isVar != null) {
                    isVar.f();
                }
            }
            this.L = true;
        }
        this.b0 = size2;
        super.onMeasure(i, i2);
    }
}
