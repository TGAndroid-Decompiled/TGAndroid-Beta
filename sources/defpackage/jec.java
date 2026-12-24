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
public final class jec extends FrameLayout implements h0c {
    public boolean E;
    public boolean F;
    public int G;
    public SpannableStringBuilder H;
    public SpannableStringBuilder I;
    public int J;
    public boolean K;
    public boolean L;
    public float M;
    public ValueAnimator N;
    public long O;
    public boolean P;
    public boolean Q;
    public ci6 R;
    public boolean S;
    public boolean T;
    public int U;
    public float V;
    public boolean W;
    public final int a;
    public ValueAnimator a0;
    public final k0c b;
    public boa c;
    public final h7 d;
    public final FrameLayout.LayoutParams e;
    public final io f;
    public final m91 h;
    public final mf0 n;
    public cec r;
    public final ad0 s;
    public final TextView w;
    public final ImageView x;
    public boolean y;

    public jec(int i, k0c k0cVar, Context context) {
        super(context);
        this.E = false;
        this.F = false;
        this.G = p0c.O8;
        this.M = 1.0f;
        this.O = 0L;
        this.P = false;
        this.Q = false;
        this.a = i;
        this.b = k0cVar;
        h7 h7Var = new h7(this, context);
        this.d = h7Var;
        h7Var.setWillNotDraw(false);
        h7Var.setOrientation(1);
        addView(h7Var, o6f.d(-1, -1.0f, 119, 1.0f, 0.0f, 0.0f, 0.0f));
        cdf.a(h7Var);
        io ioVar = new io(false, false, false);
        this.f = ioVar;
        ioVar.w(bm.M(11.0f));
        ioVar.x(bm.o());
        ioVar.u(p0c.u0(p0c.Q8, k0cVar));
        ioVar.N = bm.q.x;
        ioVar.b = 17;
        m91 m91Var = new m91(this, context, k0cVar);
        this.h = m91Var;
        m91Var.setWillNotDraw(false);
        m91Var.setPadding(0, bm.M(4.0f), 0, 0);
        h7Var.addView(m91Var, o6f.r(-1, -2, 17));
        mf0 mf0Var = new mf0(context);
        this.n = mf0Var;
        FrameLayout.LayoutParams e = o6f.e(34, 34, 17);
        this.e = e;
        m91Var.addView(mf0Var, e);
        this.s = new ad0((k0c) null);
        TextView textView = new TextView(context);
        this.w = textView;
        int u0 = p0c.u0(p0c.t6, k0cVar);
        int i2 = p0c.xi;
        textView.setTextColor(fp2.f(this.V, u0, p0c.u0(i2, k0cVar)));
        textView.setTextSize(1, 10.0f);
        textView.setGravity(17);
        textView.setTypeface(bm.o());
        textView.setMaxLines(3);
        textView.setEllipsize(TextUtils.TruncateAt.END);
        h7Var.addView(textView, o6f.t(-1, -2, 17, 4, 0, 4, 0));
        h7Var.setPadding(0, 0, 0, bm.M(4.0f));
        ImageView imageView = new ImageView(context);
        this.x = imageView;
        ShapeDrawable Z = p0c.Z(bm.M(2.33f), p0c.u0(i2, k0cVar));
        n1c M = r1c.M(i2);
        imageView.setBackground(Z);
        r1c.j(imageView, Z, M, null, k0cVar);
        addView(imageView, o6f.d(6, -1.0f, 115, -3.0f, 3.0f, 0.0f, 3.0f));
        imageView.setTranslationX(-bm.M(3.0f));
        imageView.setVisibility(8);
    }

    private void setLayout(boolean z) {
        float f;
        float f2;
        int M;
        int M2;
        if (this.E == z) {
            return;
        }
        this.E = z;
        if (z) {
            f = 36.0f;
        } else {
            f = 3.0f;
        }
        this.n.setRoundRadius(bm.M(f));
        if (z) {
            f2 = 7.0f;
        } else {
            f2 = 4.0f;
        }
        this.h.setPadding(0, bm.M(f2), 0, 0);
        if (z) {
            M = bm.M(28.0f);
        } else {
            M = bm.M(30.0f);
        }
        FrameLayout.LayoutParams layoutParams = this.e;
        layoutParams.width = M;
        if (z) {
            M2 = bm.M(28.0f);
        } else {
            M2 = bm.M(30.0f);
        }
        layoutParams.height = M2;
    }

    public final void a(long j, TLRPC.TL_forumTopic tL_forumTopic, boolean z) {
        boolean z2;
        boolean z3;
        boolean z4;
        setLayout(false);
        long j2 = this.O;
        long j3 = tL_forumTopic.id;
        if (j2 == j3) {
            z2 = true;
        } else {
            z2 = false;
        }
        this.Q = false;
        this.O = j3;
        this.P = false;
        String str = tL_forumTopic.title;
        TextView textView = this.w;
        textView.setText(str);
        textView.setVisibility(0);
        int i = tL_forumTopic.id;
        mf0 mf0Var = this.n;
        if (i == 1) {
            this.Q = true;
            mf0Var.c();
            mf0Var.setAnimatedEmojiDrawable(null);
            mf0Var.setImageResource(2131232158);
            mf0Var.setScaleX(0.66f);
            mf0Var.setScaleY(0.66f);
        } else if (tL_forumTopic.icon_emoji_id != 0) {
            mf0Var.c();
            mf0Var.setAnimatedEmojiDrawable(qm.m(znc.t0, tL_forumTopic.icon_emoji_id, null, 3));
            mf0Var.setScaleX(1.0f);
            mf0Var.setScaleY(1.0f);
        } else {
            mf0Var.setAnimatedEmojiDrawable(null);
            mf0Var.setImageDrawable(ps4.e(tL_forumTopic));
            mf0Var.setScaleX(1.0f);
            mf0Var.setScaleY(1.0f);
        }
        setSelected(z);
        g();
        boolean r2 = pk7.u1(this.a).r2(j, tL_forumTopic.id, null);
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
        d(i2, r2, z3, z4, z2);
        boolean z5 = tL_forumTopic.pinned;
        if (this.F != z5) {
            this.F = z5;
        }
        h();
    }

    @Override
    public final void addColorKeys(HashSet hashSet) {
        hashSet.add(Integer.valueOf(p0c.t6));
    }

    public final void b(boolean z, boolean z2) {
        setLayout(z);
        this.Q = true;
        this.P = true;
        String M0 = wi6.M0(2131747913, null);
        TextView textView = this.w;
        textView.setText(M0);
        textView.setVisibility(0);
        mf0 mf0Var = this.n;
        mf0Var.c();
        mf0Var.setAnimatedEmojiDrawable(null);
        mf0Var.setImageResource(2131231072);
        mf0Var.setScaleX(1.0f);
        mf0Var.setScaleY(1.0f);
        setSelected(z2);
        g();
        h();
        d(0, true, false, false, false);
        if (this.F) {
            this.F = false;
        }
    }

    public final void c(boolean z, boolean z2, boolean z3) {
        int i;
        int i2;
        setLayout(z2);
        this.O = -1L;
        this.Q = true;
        this.P = false;
        if (z) {
            i = 2131753051;
        } else {
            i = 2131754273;
        }
        String M0 = wi6.M0(i, null);
        TextView textView = this.w;
        textView.setText(M0);
        if (z) {
            i2 = 8;
        } else {
            i2 = 0;
        }
        textView.setVisibility(i2);
        mf0 mf0Var = this.n;
        mf0Var.c();
        mf0Var.setAnimatedEmojiDrawable(null);
        if (z) {
            cec cecVar = new cec(getContext());
            cecVar.b.setColor(p0c.u0(p0c.xi, this.b));
            mf0Var.setImageDrawable(cecVar);
            this.r = cecVar;
        } else {
            mf0Var.setImageResource(2131232502);
            this.r = null;
        }
        mf0Var.setScaleX(1.0f);
        mf0Var.setScaleY(1.0f);
        setSelected(z3);
        g();
        h();
        d(0, true, false, false, false);
        if (this.F) {
            this.F = false;
        }
    }

    public final void d(int i, boolean z, boolean z2, boolean z3, boolean z4) {
        int i2;
        int i3;
        io ioVar = this.f;
        if (z3) {
            this.G = p0c.T5;
            SpannableStringBuilder spannableStringBuilder = this.I;
            if (spannableStringBuilder == null) {
                spannableStringBuilder = new SpannableStringBuilder("❤️");
                gp2 gp2Var = new gp2(2131231976, 0);
                gp2Var.I = 0.8f;
                gp2Var.J = 0.8f;
                gp2Var.H = 0.5f;
                gp2Var.r = -bm.M(3.0f);
                gp2Var.s = 0.0f;
                spannableStringBuilder.setSpan(gp2Var, 0, spannableStringBuilder.length(), 33);
                this.I = spannableStringBuilder;
            }
            ioVar.t(spannableStringBuilder, z4, true);
        } else if (z2) {
            if (z) {
                i3 = p0c.P8;
            } else {
                i3 = p0c.O8;
            }
            this.G = i3;
            SpannableStringBuilder spannableStringBuilder2 = this.H;
            if (spannableStringBuilder2 == null) {
                spannableStringBuilder2 = new SpannableStringBuilder("@");
                gp2 gp2Var2 = new gp2(2131231977, 0);
                gp2Var2.I = 0.8f;
                gp2Var2.J = 0.8f;
                gp2Var2.H = 0.5f;
                gp2Var2.r = -bm.M(3.0f);
                gp2Var2.s = 0.0f;
                spannableStringBuilder2.setSpan(gp2Var2, 0, 1, 33);
                this.H = spannableStringBuilder2;
            }
            ioVar.t(spannableStringBuilder2, z4, true);
        } else if (i > 0) {
            if (z) {
                i2 = p0c.P8;
            } else {
                i2 = p0c.O8;
            }
            this.G = i2;
            ioVar.t(wi6.E(i, ','), z4, true);
        } else {
            this.G = p0c.P8;
            ioVar.t("", z4, true);
        }
        if (z4 && (this.J < i || ((!this.K && z2) || (!this.L && z3)))) {
            ValueAnimator valueAnimator = this.N;
            if (valueAnimator != null) {
                valueAnimator.cancel();
                this.N = null;
            }
            ValueAnimator ofFloat = ValueAnimator.ofFloat(0.0f, 1.0f);
            this.N = ofFloat;
            ofFloat.addUpdateListener(new hec(this, (byte) 1));
            this.N.addListener(new eeb(this, (byte) 17));
            o40.p(2.0f, this.N);
            this.N.setDuration(200L);
            this.N.start();
        }
        this.J = i;
        this.K = z2;
        this.L = z3;
        this.h.invalidate();
    }

    public final void e() {
        setLayout(false);
        this.O = -1L;
        this.Q = true;
        this.P = false;
        SpannableStringBuilder spannableStringBuilder = new SpannableStringBuilder("x");
        int M = bm.M(38.0f);
        TextView textView = this.w;
        fi6 fi6Var = new fi6(M, textView);
        fi6Var.e = 0.75f;
        spannableStringBuilder.setSpan(fi6Var, 0, 1, 33);
        textView.setText(spannableStringBuilder);
        textView.setVisibility(0);
        mf0 mf0Var = this.n;
        mf0Var.c();
        mf0Var.setAnimatedEmojiDrawable(null);
        ci6 ci6Var = this.R;
        if (ci6Var == null) {
            k0c k0cVar = this.b;
            ci6 ci6Var2 = new ci6(k0cVar);
            this.R = ci6Var2;
            ci6Var2.k(38.0f);
            this.R.setCallback(mf0Var);
            int u0 = p0c.u0(p0c.t6, k0cVar);
            this.R.h(p0c.p1(0.15f, u0), p0c.p1(0.5f, u0), p0c.p1(0.6f, u0), p0c.p1(0.15f, u0));
            ci6Var = this.R;
            ci6Var.n = false;
        }
        mf0Var.setImageDrawable(ci6Var);
        mf0Var.setScaleX(1.0f);
        mf0Var.setScaleY(1.0f);
        setSelected(false);
        g();
        d(0, true, false, false, false);
        if (this.F) {
            this.F = false;
        }
        h();
    }

    public final void f(TLRPC.TL_forumTopic tL_forumTopic, boolean z) {
        boolean z2;
        boolean z3;
        setLayout(true);
        this.P = false;
        this.Q = false;
        long n = qi3.n(tL_forumTopic.from_id);
        if (n == this.O) {
            z2 = true;
        } else {
            z2 = false;
        }
        this.O = n;
        String k = qi3.k(znc.t0, n);
        TextView textView = this.w;
        textView.setText(k);
        textView.setVisibility(0);
        int i = (n > 0L ? 1 : (n == 0L ? 0 : -1));
        mf0 mf0Var = this.n;
        ad0 ad0Var = this.s;
        int i2 = this.a;
        if (i >= 0) {
            TLRPC.User Z1 = pk7.u1(i2).Z1(Long.valueOf(n));
            ad0Var.q(Z1);
            mf0Var.g(Z1, ad0Var);
        } else {
            TLRPC.Chat M0 = pk7.u1(i2).M0(Long.valueOf(-n));
            ad0Var.p(M0);
            mf0Var.g(M0, ad0Var);
        }
        mf0Var.setScaleX(1.0f);
        mf0Var.setScaleY(1.0f);
        h();
        setSelected(z);
        int i3 = tL_forumTopic.unread_count;
        if (tL_forumTopic.unread_reactions_count > 0) {
            z3 = true;
        } else {
            z3 = false;
        }
        d(i3, false, false, z3, z2);
        if (this.F) {
            this.F = false;
        }
    }

    public final void g() {
        float f;
        int i = p0c.t6;
        k0c k0cVar = this.b;
        int u0 = p0c.u0(i, k0cVar);
        int u02 = p0c.u0(p0c.xi, k0cVar);
        if (this.P) {
            f = 1.0f;
        } else {
            f = this.V;
        }
        int f2 = fp2.f(f, u0, u02);
        this.S = true;
        this.U = f2;
        boolean z = this.Q;
        this.T = z;
        mf0 mf0Var = this.n;
        if (!z) {
            mf0Var.setColorFilter(null);
        } else {
            mf0Var.setColorFilter(new PorterDuffColorFilter(f2, PorterDuff.Mode.SRC_IN));
        }
        mf0Var.setEmojiColorFilter(new PorterDuffColorFilter(f2, PorterDuff.Mode.SRC_IN));
        mf0Var.invalidate();
    }

    public final void h() {
        int i;
        float f = 1.0f;
        float f2 = (1.0f - this.V) * (-bm.M(3.0f));
        ImageView imageView = this.x;
        imageView.setTranslationX(f2);
        if (this.V <= 0.0f) {
            i = 8;
        } else {
            i = 0;
        }
        imageView.setVisibility(i);
        int i2 = p0c.t6;
        k0c k0cVar = this.b;
        int u0 = p0c.u0(i2, k0cVar);
        int u02 = p0c.u0(p0c.xi, k0cVar);
        if (!this.P) {
            f = this.V;
        }
        this.w.setTextColor(fp2.f(f, u0, u02));
    }

    @Override
    public final void onMeasure(int i, int i2) {
        super.onMeasure(View.MeasureSpec.makeMeasureSpec(bm.M(64.0f), 1073741824), i2);
    }

    public void setReorder(boolean z) {
        this.y = z;
        this.d.invalidate();
    }

    @Override
    public void setSelected(boolean z) {
        float f;
        if (this.W == z) {
            return;
        }
        this.W = z;
        ValueAnimator valueAnimator = this.a0;
        if (valueAnimator != null) {
            valueAnimator.cancel();
        }
        float f2 = this.V;
        if (z) {
            f = 1.0f;
        } else {
            f = 0.0f;
        }
        ValueAnimator ofFloat = ValueAnimator.ofFloat(f2, f);
        this.a0 = ofFloat;
        ofFloat.addUpdateListener(new hec(this, (byte) 0));
        this.a0.addListener(new uma((byte) 10, this, z));
        this.a0.setInterpolator(a73.h);
        this.a0.setDuration(320L);
        this.a0.start();
    }

    @Override
    public final void updateColors() {
        float f;
        try {
            TextView textView = this.w;
            float f2 = 1.0f;
            k0c k0cVar = this.b;
            if (textView != null) {
                int u0 = p0c.u0(p0c.t6, k0cVar);
                int u02 = p0c.u0(p0c.xi, k0cVar);
                if (this.P) {
                    f = 1.0f;
                } else {
                    f = this.V;
                }
                textView.setTextColor(fp2.f(f, u0, u02));
            }
            mf0 mf0Var = this.n;
            if (mf0Var != null) {
                int u03 = p0c.u0(p0c.t6, k0cVar);
                int u04 = p0c.u0(p0c.xi, k0cVar);
                if (!this.P) {
                    f2 = this.V;
                }
                int f3 = fp2.f(f2, u03, u04);
                if (!this.S || f3 != this.U || this.Q != this.T) {
                    g();
                }
            }
            cec cecVar = this.r;
            if (cecVar != null) {
                cecVar.b.setColor(p0c.u0(p0c.xi, k0cVar));
                if (mf0Var != null) {
                    mf0Var.invalidate();
                }
            }
            if (this.R != null) {
                int u05 = p0c.u0(p0c.t6, k0cVar);
                this.R.h(p0c.p1(0.15f, u05), p0c.p1(0.5f, u05), p0c.p1(0.6f, u05), p0c.p1(0.15f, u05));
                this.R.n = false;
            }
        } catch (Exception e) {
            zf4.g(e, true);
        }
    }
}
