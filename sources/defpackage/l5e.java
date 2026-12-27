package defpackage;

import android.animation.ValueAnimator;
import android.content.Context;
import android.graphics.PorterDuff;
import android.graphics.PorterDuffColorFilter;
import android.graphics.drawable.ShapeDrawable;
import android.text.SpannableStringBuilder;
import android.text.TextUtils;
import android.view.View;
import android.widget.FrameLayout;
import android.widget.ImageView;
import android.widget.TextView;
import java.util.HashSet;
import org.telegram.tgnet.TLRPC;
public final class l5e extends FrameLayout implements hrd {
    public boolean H;
    public boolean I;
    public int J;
    public SpannableStringBuilder K;
    public SpannableStringBuilder L;
    public int M;
    public boolean N;
    public boolean O;
    public float P;
    public ValueAnimator Q;
    public long R;
    public boolean S;
    public boolean T;
    public wn6 U;
    public boolean V;
    public boolean W;
    public final int a;
    public int a0;
    public final krd b;
    public float b0;
    public jva c;
    public boolean c0;
    public final h7 d;
    public ValueAnimator d0;
    public final FrameLayout.LayoutParams e;
    public final hp f;
    public final za1 h;
    public final vg0 n;
    public e5e r;
    public final je0 s;
    public final TextView w;
    public final ImageView x;
    public boolean y;

    public l5e(int i, krd krdVar, Context context) {
        super(context);
        this.H = false;
        this.I = false;
        this.J = ord.O8;
        this.P = 1.0f;
        this.R = 0L;
        this.S = false;
        this.T = false;
        this.a = i;
        this.b = krdVar;
        h7 h7Var = new h7(this, context);
        this.d = h7Var;
        h7Var.setWillNotDraw(false);
        h7Var.setOrientation(1);
        addView(h7Var, tzg.d(-1, -1.0f, 119, 1.0f, 0.0f, 0.0f, 0.0f));
        m6h.a(h7Var);
        hp hpVar = new hp(false, false, false);
        this.f = hpVar;
        hpVar.w(an.M(11.0f));
        hpVar.x(an.o());
        hpVar.u(ord.u0(ord.Q8, krdVar));
        hpVar.N = an.q.x;
        hpVar.b = 17;
        za1 za1Var = new za1(this, context, krdVar);
        this.h = za1Var;
        za1Var.setWillNotDraw(false);
        za1Var.setPadding(0, an.M(4.0f), 0, 0);
        h7Var.addView(za1Var, tzg.r(-1, -2, 17));
        vg0 vg0Var = new vg0(context);
        this.n = vg0Var;
        FrameLayout.LayoutParams e = tzg.e(34, 34, 17);
        this.e = e;
        za1Var.addView(vg0Var, e);
        this.s = new je0((krd) null);
        TextView textView = new TextView(context);
        this.w = textView;
        int u0 = ord.u0(ord.t6, krdVar);
        int i2 = ord.xi;
        textView.setTextColor(gr2.f(this.b0, u0, ord.u0(i2, krdVar)));
        textView.setTextSize(1, 10.0f);
        textView.setGravity(17);
        textView.setTypeface(an.o());
        textView.setMaxLines(3);
        textView.setEllipsize(TextUtils.TruncateAt.END);
        h7Var.addView(textView, tzg.t(-1, -2, 17, 4, 0, 4, 0));
        h7Var.setPadding(0, 0, 0, an.M(4.0f));
        ImageView imageView = new ImageView(context);
        this.x = imageView;
        ShapeDrawable Z = ord.Z(an.M(2.33f), ord.u0(i2, krdVar));
        msd M = qsd.M(i2);
        imageView.setBackground(Z);
        qsd.j(imageView, Z, M, null, krdVar);
        addView(imageView, tzg.d(6, -1.0f, 115, -3.0f, 3.0f, 0.0f, 3.0f));
        imageView.setTranslationX(-an.M(3.0f));
        imageView.setVisibility(8);
    }

    private void setLayout(boolean z) {
        float f;
        float f2;
        int M;
        int M2;
        if (this.H == z) {
            return;
        }
        this.H = z;
        if (z) {
            f = 36.0f;
        } else {
            f = 3.0f;
        }
        this.n.setRoundRadius(an.M(f));
        if (z) {
            f2 = 7.0f;
        } else {
            f2 = 4.0f;
        }
        this.h.setPadding(0, an.M(f2), 0, 0);
        if (z) {
            M = an.M(28.0f);
        } else {
            M = an.M(30.0f);
        }
        FrameLayout.LayoutParams layoutParams = this.e;
        layoutParams.width = M;
        if (z) {
            M2 = an.M(28.0f);
        } else {
            M2 = an.M(30.0f);
        }
        layoutParams.height = M2;
    }

    public final void a(long j, TLRPC.TL_forumTopic tL_forumTopic, boolean z) {
        boolean z2;
        boolean z3;
        boolean z4;
        setLayout(false);
        long j2 = this.R;
        long j3 = tL_forumTopic.id;
        if (j2 == j3) {
            z2 = true;
        } else {
            z2 = false;
        }
        this.T = false;
        this.R = j3;
        this.S = false;
        String str = tL_forumTopic.title;
        TextView textView = this.w;
        textView.setText(str);
        textView.setVisibility(0);
        int i = tL_forumTopic.id;
        vg0 vg0Var = this.n;
        if (i == 1) {
            this.T = true;
            vg0Var.c();
            vg0Var.setAnimatedEmojiDrawable(null);
            vg0Var.setImageResource(2131232159);
            vg0Var.setScaleX(0.66f);
            vg0Var.setScaleY(0.66f);
        } else if (tL_forumTopic.icon_emoji_id != 0) {
            vg0Var.c();
            vg0Var.setAnimatedEmojiDrawable(pn.m(mfe.w0, tL_forumTopic.icon_emoji_id, null, 3));
            vg0Var.setScaleX(1.0f);
            vg0Var.setScaleY(1.0f);
        } else {
            vg0Var.setAnimatedEmojiDrawable(null);
            vg0Var.setImageDrawable(jx4.e(tL_forumTopic));
            vg0Var.setScaleX(1.0f);
            vg0Var.setScaleY(1.0f);
        }
        setSelected(z);
        g();
        boolean t2 = kq7.w1(this.a).t2(j, tL_forumTopic.id, null);
        int i2 = tL_forumTopic.unread_count;
        if (tL_forumTopic.unread_mentions_count > 0) {
            z3 = true;
        } else {
            z3 = false;
        }
        if (tL_forumTopic.unread_reactions_count > 0) {
            z4 = true;
        } else {
            z4 = false;
        }
        d(i2, t2, z3, z4, z2);
        boolean z5 = tL_forumTopic.pinned;
        if (this.I != z5) {
            this.I = z5;
        }
        h();
    }

    @Override
    public final void addColorKeys(HashSet hashSet) {
        hashSet.add(Integer.valueOf(ord.t6));
    }

    public final void b(boolean z, boolean z2) {
        setLayout(z);
        this.T = true;
        this.S = true;
        String M0 = qo6.M0(2131747885, null);
        TextView textView = this.w;
        textView.setText(M0);
        textView.setVisibility(0);
        vg0 vg0Var = this.n;
        vg0Var.c();
        vg0Var.setAnimatedEmojiDrawable(null);
        vg0Var.setImageResource(2131231073);
        vg0Var.setScaleX(1.0f);
        vg0Var.setScaleY(1.0f);
        setSelected(z2);
        g();
        h();
        d(0, true, false, false, false);
        if (this.I) {
            this.I = false;
        }
    }

    public final void c(boolean z, boolean z2, boolean z3) {
        int i;
        int i2;
        setLayout(z2);
        this.R = -1L;
        this.T = true;
        this.S = false;
        if (z) {
            i = 2131753019;
        } else {
            i = 2131754241;
        }
        String M0 = qo6.M0(i, null);
        TextView textView = this.w;
        textView.setText(M0);
        if (z) {
            i2 = 8;
        } else {
            i2 = 0;
        }
        textView.setVisibility(i2);
        vg0 vg0Var = this.n;
        vg0Var.c();
        vg0Var.setAnimatedEmojiDrawable(null);
        if (z) {
            e5e e5eVar = new e5e(getContext());
            e5eVar.b.setColor(ord.u0(ord.xi, this.b));
            vg0Var.setImageDrawable(e5eVar);
            this.r = e5eVar;
        } else {
            vg0Var.setImageResource(2131232503);
            this.r = null;
        }
        vg0Var.setScaleX(1.0f);
        vg0Var.setScaleY(1.0f);
        setSelected(z3);
        g();
        h();
        d(0, true, false, false, false);
        if (this.I) {
            this.I = false;
        }
    }

    public final void d(int i, boolean z, boolean z2, boolean z3, boolean z4) {
        int i2;
        int i3;
        hp hpVar = this.f;
        if (z3) {
            this.J = ord.T5;
            SpannableStringBuilder spannableStringBuilder = this.L;
            if (spannableStringBuilder == null) {
                spannableStringBuilder = new SpannableStringBuilder("❤️");
                hr2 hr2Var = new hr2(2131231977, 0);
                hr2Var.L = 0.8f;
                hr2Var.M = 0.8f;
                hr2Var.K = 0.5f;
                hr2Var.r = -an.M(3.0f);
                hr2Var.s = 0.0f;
                spannableStringBuilder.setSpan(hr2Var, 0, spannableStringBuilder.length(), 33);
                this.L = spannableStringBuilder;
            }
            hpVar.t(spannableStringBuilder, z4, true);
        } else if (z2) {
            if (z) {
                i3 = ord.P8;
            } else {
                i3 = ord.O8;
            }
            this.J = i3;
            SpannableStringBuilder spannableStringBuilder2 = this.K;
            if (spannableStringBuilder2 == null) {
                spannableStringBuilder2 = new SpannableStringBuilder("@");
                hr2 hr2Var2 = new hr2(2131231978, 0);
                hr2Var2.L = 0.8f;
                hr2Var2.M = 0.8f;
                hr2Var2.K = 0.5f;
                hr2Var2.r = -an.M(3.0f);
                hr2Var2.s = 0.0f;
                spannableStringBuilder2.setSpan(hr2Var2, 0, 1, 33);
                this.K = spannableStringBuilder2;
            }
            hpVar.t(spannableStringBuilder2, z4, true);
        } else if (i > 0) {
            if (z) {
                i2 = ord.P8;
            } else {
                i2 = ord.O8;
            }
            this.J = i2;
            hpVar.t(qo6.E(i, ','), z4, true);
        } else {
            this.J = ord.P8;
            hpVar.t("", z4, true);
        }
        if (z4 && (this.M < i || ((!this.N && z2) || (!this.O && z3)))) {
            ValueAnimator valueAnimator = this.Q;
            if (valueAnimator != null) {
                valueAnimator.cancel();
                this.Q = null;
            }
            ValueAnimator ofFloat = ValueAnimator.ofFloat(0.0f, 1.0f);
            this.Q = ofFloat;
            ofFloat.addUpdateListener(new j5e(this, (byte) 1));
            this.Q.addListener(new wcb(this, (byte) 20));
            w50.p(2.0f, this.Q);
            this.Q.setDuration(200L);
            this.Q.start();
        }
        this.M = i;
        this.N = z2;
        this.O = z3;
        this.h.invalidate();
    }

    public final void e() {
        setLayout(false);
        this.R = -1L;
        this.T = true;
        this.S = false;
        SpannableStringBuilder spannableStringBuilder = new SpannableStringBuilder("x");
        int M = an.M(38.0f);
        TextView textView = this.w;
        zn6 zn6Var = new zn6(M, textView);
        zn6Var.e = 0.75f;
        spannableStringBuilder.setSpan(zn6Var, 0, 1, 33);
        textView.setText(spannableStringBuilder);
        textView.setVisibility(0);
        vg0 vg0Var = this.n;
        vg0Var.c();
        vg0Var.setAnimatedEmojiDrawable(null);
        wn6 wn6Var = this.U;
        if (wn6Var == null) {
            krd krdVar = this.b;
            wn6 wn6Var2 = new wn6(krdVar);
            this.U = wn6Var2;
            wn6Var2.k(38.0f);
            this.U.setCallback(vg0Var);
            int u0 = ord.u0(ord.t6, krdVar);
            this.U.h(ord.q1(0.15f, u0), ord.q1(0.5f, u0), ord.q1(0.6f, u0), ord.q1(0.15f, u0));
            wn6Var = this.U;
            wn6Var.n = false;
        }
        vg0Var.setImageDrawable(wn6Var);
        vg0Var.setScaleX(1.0f);
        vg0Var.setScaleY(1.0f);
        setSelected(false);
        g();
        d(0, true, false, false, false);
        if (this.I) {
            this.I = false;
        }
        h();
    }

    public final void f(TLRPC.TL_forumTopic tL_forumTopic, boolean z) {
        boolean z2;
        boolean z3;
        setLayout(true);
        this.S = false;
        this.T = false;
        long n = dm3.n(tL_forumTopic.from_id);
        if (n == this.R) {
            z2 = true;
        } else {
            z2 = false;
        }
        this.R = n;
        String k = dm3.k(mfe.w0, n);
        TextView textView = this.w;
        textView.setText(k);
        textView.setVisibility(0);
        int i = (n > 0L ? 1 : (n == 0L ? 0 : -1));
        vg0 vg0Var = this.n;
        je0 je0Var = this.s;
        int i2 = this.a;
        if (i >= 0) {
            TLRPC.User b2 = kq7.w1(i2).b2(Long.valueOf(n));
            je0Var.q(b2);
            vg0Var.g(b2, je0Var);
        } else {
            TLRPC.Chat O0 = kq7.w1(i2).O0(Long.valueOf(-n));
            je0Var.p(O0);
            vg0Var.g(O0, je0Var);
        }
        vg0Var.setScaleX(1.0f);
        vg0Var.setScaleY(1.0f);
        h();
        setSelected(z);
        int i3 = tL_forumTopic.unread_count;
        if (tL_forumTopic.unread_reactions_count > 0) {
            z3 = true;
        } else {
            z3 = false;
        }
        d(i3, false, false, z3, z2);
        if (this.I) {
            this.I = false;
        }
    }

    public final void g() {
        float f;
        int i = ord.t6;
        krd krdVar = this.b;
        int u0 = ord.u0(i, krdVar);
        int u02 = ord.u0(ord.xi, krdVar);
        if (this.S) {
            f = 1.0f;
        } else {
            f = this.b0;
        }
        int f2 = gr2.f(f, u0, u02);
        this.V = true;
        this.a0 = f2;
        boolean z = this.T;
        this.W = z;
        vg0 vg0Var = this.n;
        if (!z) {
            vg0Var.setColorFilter(null);
        } else {
            vg0Var.setColorFilter(new PorterDuffColorFilter(f2, PorterDuff.Mode.SRC_IN));
        }
        vg0Var.setEmojiColorFilter(new PorterDuffColorFilter(f2, PorterDuff.Mode.SRC_IN));
        vg0Var.invalidate();
    }

    public final void h() {
        int i;
        float f = 1.0f;
        float f2 = (1.0f - this.b0) * (-an.M(3.0f));
        ImageView imageView = this.x;
        imageView.setTranslationX(f2);
        if (this.b0 <= 0.0f) {
            i = 8;
        } else {
            i = 0;
        }
        imageView.setVisibility(i);
        int i2 = ord.t6;
        krd krdVar = this.b;
        int u0 = ord.u0(i2, krdVar);
        int u02 = ord.u0(ord.xi, krdVar);
        if (!this.S) {
            f = this.b0;
        }
        this.w.setTextColor(gr2.f(f, u0, u02));
    }

    @Override
    public final void onMeasure(int i, int i2) {
        super.onMeasure(View.MeasureSpec.makeMeasureSpec(an.M(64.0f), 1073741824), i2);
    }

    public void setReorder(boolean z) {
        this.y = z;
        this.d.invalidate();
    }

    @Override
    public void setSelected(boolean z) {
        float f;
        if (this.c0 == z) {
            return;
        }
        this.c0 = z;
        ValueAnimator valueAnimator = this.d0;
        if (valueAnimator != null) {
            valueAnimator.cancel();
        }
        float f2 = this.b0;
        if (z) {
            f = 1.0f;
        } else {
            f = 0.0f;
        }
        ValueAnimator ofFloat = ValueAnimator.ofFloat(f2, f);
        this.d0 = ofFloat;
        ofFloat.addUpdateListener(new j5e(this, (byte) 0));
        this.d0.addListener(new sza((byte) 9, this, z));
        this.d0.setInterpolator(d93.h);
        this.d0.setDuration(320L);
        this.d0.start();
    }

    @Override
    public final void updateColors() {
        float f;
        try {
            TextView textView = this.w;
            float f2 = 1.0f;
            krd krdVar = this.b;
            if (textView != null) {
                int u0 = ord.u0(ord.t6, krdVar);
                int u02 = ord.u0(ord.xi, krdVar);
                if (this.S) {
                    f = 1.0f;
                } else {
                    f = this.b0;
                }
                textView.setTextColor(gr2.f(f, u0, u02));
            }
            vg0 vg0Var = this.n;
            if (vg0Var != null) {
                int u03 = ord.u0(ord.t6, krdVar);
                int u04 = ord.u0(ord.xi, krdVar);
                if (!this.S) {
                    f2 = this.b0;
                }
                int f3 = gr2.f(f2, u03, u04);
                if (!this.V || f3 != this.a0 || this.T != this.W) {
                    g();
                }
            }
            e5e e5eVar = this.r;
            if (e5eVar != null) {
                e5eVar.b.setColor(ord.u0(ord.xi, krdVar));
                if (vg0Var != null) {
                    vg0Var.invalidate();
                }
            }
            if (this.U != null) {
                int u05 = ord.u0(ord.t6, krdVar);
                this.U.h(ord.q1(0.15f, u05), ord.q1(0.5f, u05), ord.q1(0.6f, u05), ord.q1(0.15f, u05));
                this.U.n = false;
            }
        } catch (Exception e) {
            mk4.g(e, true);
        }
    }
}
