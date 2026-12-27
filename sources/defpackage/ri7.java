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
public final class ri7 extends FrameLayout {
    public static final int h0 = 0;
    public final c8 H;
    public final wi7 I;
    public final FrameLayout J;
    public final wi7 K;
    public final wi7 L;
    public final int M;
    public final ta7 N;
    public boolean O;
    public int P;
    public int Q;
    public boolean R;
    public boolean S;
    public AnimatorSet T;
    public final Rect U;
    public int V;
    public float W;
    public final int a;
    public int a0;
    public final ub1 b;
    public boolean b0;
    public final di7 c;
    public boolean c0;
    public final bqd d;
    public int d0;
    public final li7 e;
    public int e0;
    public final cw f;
    public boolean f0;
    public final xi7 g0;
    public final ni7 h;
    public final jt n;
    public xh7 r;
    public final ActionBarPopupWindow$ActionBarPopupWindowLayout s;
    public final ki7 w;
    public final ki7 x;
    public final c8 y;

    public ri7(defpackage.xi7 r36, android.content.Context r37, int r38) {
        throw new UnsupportedOperationException("Method not decompiled: defpackage.ri7.<init>(xi7, android.content.Context, int):void");
    }

    public final vh7 a(vh7 vh7Var) {
        qh7 qh7Var;
        zh7 zh7Var = this.g0.d;
        xh7 xh7Var = zh7Var.a;
        if (xh7Var != null) {
            LongSparseArray longSparseArray = xh7Var.d;
            if (longSparseArray != null && longSparseArray.size() > 0 && (qh7Var = (qh7) zh7Var.a.d.valueAt(0)) != null) {
                if (qh7Var.i) {
                    if (vh7Var != null) {
                        return vh7Var;
                    }
                    gx1 gx1Var = zh7Var.d;
                    if (gx1Var != null) {
                        return gx1Var.a;
                    }
                }
                return qh7Var.h;
            }
            return (vh7) zh7Var.a.e.get(0);
        }
        return null;
    }

    public final View b() {
        View childAt;
        vh7 a = a(null);
        if (a != null) {
            int i = 0;
            while (true) {
                cw cwVar = this.f;
                if (i >= cwVar.getChildCount()) {
                    break;
                }
                childAt = cwVar.getChildAt(i);
                rw5 rw5Var = (rw5) childAt;
                if (rw5Var.getMessageObject() == null || (rw5Var.getMessageObject() != a && rw5Var.getMessageObject().i1() != a.i1())) {
                    i++;
                }
            }
            return childAt;
        }
        return null;
    }

    public final qh7 c(vh7 vh7Var) {
        if (vh7Var.g1() != 0) {
            qh7 qh7Var = (qh7) this.r.d.get(vh7Var.g1());
            if (qh7Var == null || (qh7Var.d.size() > 1 && qh7Var.e(vh7Var) != null)) {
                return qh7Var;
            }
            return null;
        }
        return null;
    }

    public final boolean d(wf2 wf2Var) {
        vh7 a;
        if (wf2Var != null && wf2Var.getMessageObject() != null && (a = a(null)) != null) {
            if (wf2Var.getMessageObject() == a || wf2Var.getMessageObject().i1() == a.i1()) {
                return true;
            }
            return false;
        }
        return false;
    }

    public final void e(float f, int i) {
        boolean z = this.g0.w;
        ActionBarPopupWindow$ActionBarPopupWindowLayout actionBarPopupWindow$ActionBarPopupWindowLayout = this.s;
        ub1 ub1Var = this.b;
        di7 di7Var = this.c;
        if (z) {
            di7Var.setTranslationY(0.0f);
            ub1Var.invalidateOutline();
            ub1Var.setTranslationY(0.0f);
            actionBarPopupWindow$ActionBarPopupWindowLayout.setTranslationY(0.0f);
        } else {
            di7Var.setTranslationY(i);
            ub1Var.invalidateOutline();
            ub1Var.setTranslationY(f);
            actionBarPopupWindow$ActionBarPopupWindowLayout.setTranslationY((f + ub1Var.getMeasuredHeight()) - an.M(2.0f));
        }
        float x = ub1Var.getX();
        bqd bqdVar = this.d;
        bqdVar.setTranslationX(x);
        bqdVar.setTranslationY(ub1Var.getY());
    }

    public final void f() {
        xi7 xi7Var = this.g0;
        new x51(xi7Var, xi7Var.J).I(2131624012, qo6.M0(2131746001, null), qo6.M0(2131746000, null)).j();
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
        if (this.g0.b) {
            z = false;
        }
        if (!z2 || this.S != z) {
            this.S = z;
            AnimatorSet animatorSet = this.T;
            if (animatorSet != null) {
                animatorSet.cancel();
                this.T = null;
            }
            c8 c8Var = this.H;
            c8 c8Var2 = this.y;
            ki7 ki7Var = this.x;
            ki7 ki7Var2 = this.w;
            float f7 = 0.0f;
            if (z2) {
                this.T = new AnimatorSet();
                ArrayList arrayList = new ArrayList();
                Property property = View.ALPHA;
                if (ki7Var2 != null) {
                    ki7Var2.setVisibility(0);
                    if (!z) {
                        f6 = 1.0f;
                    } else {
                        f6 = 0.0f;
                    }
                    arrayList.add(ObjectAnimator.ofFloat(ki7Var2, property, f6));
                }
                if (ki7Var != null) {
                    ki7Var.setVisibility(0);
                    if (z) {
                        f5 = 1.0f;
                    } else {
                        f5 = 0.0f;
                    }
                    arrayList.add(ObjectAnimator.ofFloat(ki7Var, property, f5));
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
                this.T.playTogether(arrayList);
                this.T.setDuration(360L);
                this.T.setInterpolator(d93.h);
                this.T.addListener(new pp4((byte) 13, this, z));
                this.T.start();
                return;
            }
            if (ki7Var2 != null) {
                if (!z) {
                    f3 = 1.0f;
                } else {
                    f3 = 0.0f;
                }
                ki7Var2.setAlpha(f3);
                if (!z) {
                    i3 = 0;
                } else {
                    i3 = 4;
                }
                ki7Var2.setVisibility(i3);
            }
            if (ki7Var != null) {
                if (z) {
                    f2 = 1.0f;
                } else {
                    f2 = 0.0f;
                }
                ki7Var.setAlpha(f2);
                if (z) {
                    i2 = 0;
                } else {
                    i2 = 4;
                }
                ki7Var.setVisibility(i2);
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

    public final void h(wf2 wf2Var) {
        URLSpan uRLSpan;
        TLRPC.WebPage webPage;
        if (this.a == 2) {
            zh7 zh7Var = this.g0.d;
            if (!zh7Var.n && (uRLSpan = zh7Var.w) != null && (webPage = zh7Var.v) != null && !(webPage instanceof TLRPC.TL_webPagePending)) {
                wf2Var.G3(uRLSpan);
                return;
            }
        }
        wf2Var.G3(null);
    }

    public final void i() {
        int i;
        int i2;
        xi7 xi7Var = this.g0;
        zh7 zh7Var = xi7Var.d;
        ni7 ni7Var = this.h;
        if (ni7Var.k()) {
            this.c0 = true;
            return;
        }
        for (int i3 = 0; i3 < this.r.f.size(); i3++) {
            vh7 vh7Var = (vh7) this.r.f.get(i3);
            vh7Var.M1 = true;
            vh7Var.i2 = xi7Var.a;
            boolean z = zh7Var.k;
            TLRPC.Message message = vh7Var.k;
            if (!z) {
                i = message.flags | 4;
                message.flags = i;
                vh7Var.h2 = false;
            } else {
                i = message.flags & (-5);
                message.flags = i;
                vh7Var.h2 = true;
            }
            if (this.a == 2) {
                TLRPC.WebPage webPage = zh7Var.v;
                if (webPage != null) {
                    TLRPC.MessageMedia messageMedia = message.media;
                    if (messageMedia == null || messageMedia.webpage != webPage) {
                        message.flags = i | 512;
                        message.media = new TLRPC.TL_messageMediaWebPage();
                        TLRPC.MessageMedia messageMedia2 = vh7Var.k.media;
                        messageMedia2.webpage = zh7Var.v;
                        boolean z2 = zh7Var.q;
                        messageMedia2.force_large_media = !z2;
                        messageMedia2.force_small_media = z2;
                        messageMedia2.manual = true;
                        vh7Var.y = null;
                        vh7Var.p0();
                        vh7Var.p0 = null;
                        vh7Var.q0 = null;
                        vh7Var.n0 = null;
                        vh7Var.o0 = null;
                        vh7Var.s0(true);
                        vh7Var.L(true);
                    }
                } else {
                    message.flags = i & (-513);
                    message.media = null;
                }
            }
            if (zh7Var.l) {
                vh7Var.z = null;
            } else {
                vh7Var.l0();
            }
            if (vh7Var.e4()) {
                yh7 yh7Var = (yh7) vh7Var.k.media;
                TLRPC.PollResults pollResults = yh7Var.results;
                if (zh7Var.l) {
                    i2 = 0;
                } else {
                    i2 = yh7Var.a;
                }
                pollResults.total_voters = i2;
            }
        }
        for (int i4 = 0; i4 < this.r.h.size(); i4++) {
            ((TLRPC.PollAnswerVoters) this.r.h.get(i4)).chosen = !zh7Var.k;
        }
        for (int i5 = 0; i5 < this.r.d.size(); i5++) {
            ni7Var.U((qh7) this.r.d.valueAt(i5));
        }
        this.n.m(0, this.r.f.size());
    }

    public final void j() {
        final int i = this.V;
        final float f = this.W;
        xi7 xi7Var = this.g0;
        boolean z = xi7Var.w;
        ActionBarPopupWindow$ActionBarPopupWindowLayout actionBarPopupWindow$ActionBarPopupWindowLayout = this.s;
        cw cwVar = this.f;
        int i2 = 0;
        if (!z) {
            int measuredHeight = cwVar.getMeasuredHeight();
            int i3 = 0;
            for (int i4 = 0; i4 < cwVar.getChildCount(); i4++) {
                View childAt = cwVar.getChildAt(i4);
                if (RecyclerView.U(childAt) != -1) {
                    measuredHeight = Math.min(measuredHeight, childAt.getTop());
                    i3++;
                }
            }
            xh7 xh7Var = this.r;
            if (xh7Var != null && i3 != 0 && i3 <= xh7Var.f.size()) {
                int d = w50.d(4.0f, measuredHeight, 0);
                this.V = d;
                int measuredHeight2 = (cwVar.getMeasuredHeight() - this.V) + d;
                int i5 = an.q.y;
                if (Build.VERSION.SDK_INT >= 35) {
                    i2 = an.n;
                }
                this.V = Math.min(measuredHeight2 - ((int) ((((i5 - i2) * 0.8f) - this.d0) - an.M(8.0f))), this.V);
            } else {
                this.V = 0;
            }
            float x = xr1.x(getMeasuredHeight() - an.M(16.0f), (this.b.getMeasuredHeight() - this.V) + (this.d0 - an.M(8.0f)), 2.0f, an.M(8.0f)) - this.V;
            this.W = x;
            if (x > an.M(8.0f)) {
                this.W = an.M(8.0f);
            }
            actionBarPopupWindow$ActionBarPopupWindowLayout.setTranslationX(getMeasuredWidth() - actionBarPopupWindow$ActionBarPopupWindowLayout.getMeasuredWidth());
        } else {
            this.W = 0.0f;
            this.V = 0;
            actionBarPopupWindow$ActionBarPopupWindowLayout.setTranslationX(an.M(8.0f) + cwVar.getMeasuredWidth());
        }
        if (!this.O) {
            if (this.V == i && this.W == f) {
                return;
            }
            ValueAnimator valueAnimator = xi7Var.h;
            if (valueAnimator != null) {
                valueAnimator.cancel();
            }
            ValueAnimator ofFloat = ValueAnimator.ofFloat(0.0f, 1.0f);
            xi7Var.h = ofFloat;
            ofFloat.addUpdateListener(new ValueAnimator.AnimatorUpdateListener() {
                @Override
                public final void onAnimationUpdate(ValueAnimator valueAnimator2) {
                    float floatValue = ((Float) valueAnimator2.getAnimatedValue()).floatValue();
                    float f2 = 1.0f - floatValue;
                    ri7 ri7Var = ri7.this;
                    int i6 = (int) ((ri7Var.V * floatValue) + (i * f2));
                    ri7Var.a0 = i6;
                    ri7Var.e((ri7Var.W * floatValue) + (f * f2), i6);
                }
            });
            xi7Var.h.setDuration(250L);
            xi7Var.h.setInterpolator(ye2.V);
            xi7Var.h.addListener(new jo4(this, (byte) 27));
            an.i3(xi7Var.H, 50L);
            this.a0 = i;
            e(f, i);
            return;
        }
        float f2 = this.W;
        int i6 = this.V;
        this.a0 = i6;
        e(f2, i6);
    }

    public final void k() {
        vh7 vh7Var;
        vh7 vh7Var2;
        xi7 xi7Var = this.g0;
        zh7 zh7Var = xi7Var.d;
        if (this.a == 0) {
            li7 li7Var = this.e;
            if (li7Var.v - li7Var.u <= kq7.w1(xi7Var.x).r4.e2.f()) {
                xpd xpdVar = li7Var.W;
                if (xpdVar != null) {
                    vh7Var = ((wf2) xpdVar).getMessageObject();
                } else {
                    vh7Var = null;
                }
                vh7 a = a(vh7Var);
                if (zh7Var.d != null && li7Var.w()) {
                    zh7Var.e = li7Var.u;
                    zh7Var.f = li7Var.v;
                    if (a != null) {
                        gx1 gx1Var = zh7Var.d;
                        if (gx1Var.m || (vh7Var2 = gx1Var.a) == null || vh7Var2.i1() != a.i1()) {
                            zh7Var.d = gx1.b(zh7Var.e, zh7Var.f, a);
                            xi7Var.b();
                        }
                    }
                }
                li7Var.e(false);
            }
        }
    }

    public final void l(boolean z) {
        String str;
        int size;
        String M0;
        xi7 xi7Var = this.g0;
        TLRPC.User user = xi7Var.n;
        zh7 zh7Var = xi7Var.d;
        TLRPC.Chat chat = xi7Var.r;
        di7 di7Var = this.c;
        int i = this.a;
        if (i == 1) {
            xh7 xh7Var = zh7Var.b;
            if (xh7Var == null) {
                size = 0;
            } else {
                size = xh7Var.g.size();
            }
            di7Var.b(qo6.G(size, "PreviewForwardMessagesCount", new Object[0]), z);
            if (!zh7Var.h) {
                if (zh7Var.m) {
                    if (user != null) {
                        M0 = qo6.a0("ForwardPreviewSendersNameVisible", null, 2131750497, b03.m(0, user.first_name, user.last_name));
                    } else if (yg2.T(chat) && !chat.megagroup) {
                        M0 = qo6.M0(2131750496, null);
                    } else {
                        M0 = qo6.M0(2131750495, null);
                    }
                } else if (user != null) {
                    M0 = qo6.a0("ForwardPreviewSendersNameVisible", null, 2131750497, b03.m(0, user.first_name, user.last_name));
                } else if (yg2.T(chat) && !chat.megagroup) {
                    M0 = qo6.M0(2131750499, null);
                } else {
                    M0 = qo6.M0(2131750498, null);
                }
            } else if (!zh7Var.k) {
                if (user != null) {
                    M0 = qo6.a0("ForwardPreviewSendersNameVisible", null, 2131750497, b03.m(0, user.first_name, user.last_name));
                } else if (yg2.T(chat) && !chat.megagroup) {
                    M0 = qo6.M0(2131750496, null);
                } else {
                    M0 = qo6.M0(2131750495, null);
                }
            } else if (user != null) {
                M0 = qo6.a0("ForwardPreviewSendersNameHidden", null, 2131750500, b03.m(0, user.first_name, user.last_name));
            } else if (yg2.T(chat) && !chat.megagroup) {
                M0 = qo6.M0(2131750499, null);
            } else {
                M0 = qo6.M0(2131750498, null);
            }
            di7Var.a(M0, z);
        } else if (i == 0) {
            if (zh7Var.d != null && zh7Var.a.j) {
                di7Var.b(qo6.M0(2131746446, null), z);
                di7Var.a(qo6.M0(2131746445, null), z);
                return;
            }
            di7Var.b(qo6.M0(2131748184, null), z);
            if (zh7Var.a.j) {
                str = qo6.M0(2131748185, null);
            } else {
                str = "";
            }
            di7Var.a(str, z);
        } else if (i == 2) {
            di7Var.b(qo6.M0(2131748187, null), z);
            di7Var.a(qo6.M0(2131748188, null), z);
        }
    }

    @Override
    public final void onAttachedToWindow() {
        super.onAttachedToWindow();
        if (this.a == 0) {
            an.e0(this.f, new gi7(this, (byte) 0));
        }
    }

    @Override
    public final void onDetachedFromWindow() {
        super.onDetachedFromWindow();
        k();
        this.f0 = true;
        this.O = true;
    }

    @Override
    public final void onLayout(boolean z, int i, int i2, int i3, int i4) {
        super.onLayout(z, i, i2, i3, i4);
        j();
        this.O = false;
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
        xi7 xi7Var = this.g0;
        xi7Var.w = z;
        this.d0 = 0;
        int makeMeasureSpec = View.MeasureSpec.makeMeasureSpec(View.MeasureSpec.getSize(i2), 0);
        ActionBarPopupWindow$ActionBarPopupWindowLayout actionBarPopupWindow$ActionBarPopupWindowLayout = this.s;
        actionBarPopupWindow$ActionBarPopupWindowLayout.measure(i, makeMeasureSpec);
        int i3 = this.d0;
        int measuredHeight = actionBarPopupWindow$ActionBarPopupWindowLayout.getMeasuredHeight();
        Rect rect = this.U;
        this.d0 = Math.max(i3, measuredHeight + rect.top + rect.bottom);
        ((ViewGroup.MarginLayoutParams) this.f.getLayoutParams()).topMargin = a.getCurrentActionBarHeight();
        boolean z2 = xi7Var.w;
        ub1 ub1Var = this.b;
        if (z2) {
            ub1Var.getLayoutParams().height = -1;
            ((ViewGroup.MarginLayoutParams) ub1Var.getLayoutParams()).topMargin = an.M(8.0f);
            ((ViewGroup.MarginLayoutParams) ub1Var.getLayoutParams()).bottomMargin = an.M(8.0f);
            ub1Var.getLayoutParams().width = (int) Math.min(View.MeasureSpec.getSize(i), Math.max(an.M(340.0f), View.MeasureSpec.getSize(i) * 0.6f));
            actionBarPopupWindow$ActionBarPopupWindowLayout.getLayoutParams().height = -1;
        } else {
            ((ViewGroup.MarginLayoutParams) ub1Var.getLayoutParams()).topMargin = 0;
            ((ViewGroup.MarginLayoutParams) ub1Var.getLayoutParams()).bottomMargin = 0;
            ub1Var.getLayoutParams().height = (View.MeasureSpec.getSize(i2) - an.M(6.0f)) - this.d0;
            if (ub1Var.getLayoutParams().height < View.MeasureSpec.getSize(i2) * 0.5f) {
                ub1Var.getLayoutParams().height = (int) (View.MeasureSpec.getSize(i2) * 0.5f);
            }
            ub1Var.getLayoutParams().width = -1;
            actionBarPopupWindow$ActionBarPopupWindowLayout.getLayoutParams().height = View.MeasureSpec.getSize(i2) - ub1Var.getLayoutParams().height;
        }
        int size2 = (View.MeasureSpec.getSize(i2) + View.MeasureSpec.getSize(i)) << 16;
        if (this.e0 != size2) {
            for (int i4 = 0; i4 < this.r.f.size(); i4++) {
                vh7 vh7Var = (vh7) this.r.f.get(i4);
                if (xi7Var.w) {
                    size = ub1Var.getLayoutParams().width;
                } else {
                    size = View.MeasureSpec.getSize(i) - an.M(16.0f);
                }
                vh7Var.e2 = size;
                vh7Var.S1 = false;
                vh7Var.M1 = true;
                jt jtVar = this.n;
                if (jtVar != null) {
                    jtVar.f();
                }
            }
            this.O = true;
        }
        this.e0 = size2;
        super.onMeasure(i, i2);
    }
}
