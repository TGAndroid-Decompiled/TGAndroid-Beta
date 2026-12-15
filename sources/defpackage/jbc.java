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
public final class jbc extends FrameLayout implements oxb {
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
    public lh6 R;
    public boolean S;
    public boolean T;
    public int U;
    public float V;
    public boolean W;
    public final int a;
    public ValueAnimator a0;
    public final rxb b;
    public xla c;
    public final h7 d;
    public final FrameLayout.LayoutParams e;
    public final io f;
    public final p91 h;
    public final mf0 n;
    public cbc r;
    public final ad0 s;
    public final TextView w;
    public final ImageView x;
    public boolean y;

    public jbc(int i, rxb rxbVar, Context context) {
        super(context);
        this.E = false;
        this.F = false;
        this.G = vxb.O8;
        this.M = 1.0f;
        this.O = 0L;
        this.P = false;
        this.Q = false;
        this.a = i;
        this.b = rxbVar;
        h7 h7Var = new h7(this, context);
        this.d = h7Var;
        h7Var.setWillNotDraw(false);
        h7Var.setOrientation(1);
        addView(h7Var, x2f.d(-1, -1.0f, 119, 1.0f, 0.0f, 0.0f, 0.0f));
        h9f.a(h7Var);
        io ioVar = new io(false, false, false);
        this.f = ioVar;
        ioVar.w(bm.M(11.0f));
        ioVar.x(bm.o());
        ioVar.u(vxb.u0(vxb.Q8, rxbVar));
        ioVar.N = bm.q.x;
        ioVar.b = 17;
        p91 p91Var = new p91(this, context, rxbVar);
        this.h = p91Var;
        p91Var.setWillNotDraw(false);
        p91Var.setPadding(0, bm.M(4.0f), 0, 0);
        h7Var.addView(p91Var, x2f.r(-1, -2, 17));
        mf0 mf0Var = new mf0(context);
        this.n = mf0Var;
        FrameLayout.LayoutParams e = x2f.e(34, 34, 17);
        this.e = e;
        p91Var.addView(mf0Var, e);
        this.s = new ad0((rxb) null);
        TextView textView = new TextView(context);
        this.w = textView;
        int u0 = vxb.u0(vxb.t6, rxbVar);
        int i2 = vxb.xi;
        textView.setTextColor(hp2.f(this.V, u0, vxb.u0(i2, rxbVar)));
        textView.setTextSize(1, 10.0f);
        textView.setGravity(17);
        textView.setTypeface(bm.o());
        textView.setMaxLines(3);
        textView.setEllipsize(TextUtils.TruncateAt.END);
        h7Var.addView(textView, x2f.t(-1, -2, 17, 4, 0, 4, 0));
        h7Var.setPadding(0, 0, 0, bm.M(4.0f));
        ImageView imageView = new ImageView(context);
        this.x = imageView;
        ShapeDrawable Y = vxb.Y(bm.M(2.33f), vxb.u0(i2, rxbVar));
        tyb M = xyb.M(i2);
        imageView.setBackground(Y);
        xyb.j(imageView, Y, M, null, rxbVar);
        addView(imageView, x2f.d(6, -1.0f, 115, -3.0f, 3.0f, 0.0f, 3.0f));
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
            mf0Var.setImageResource(2131232154);
            mf0Var.setScaleX(0.66f);
            mf0Var.setScaleY(0.66f);
        } else if (tL_forumTopic.icon_emoji_id != 0) {
            mf0Var.c();
            mf0Var.setAnimatedEmojiDrawable(qm.m(wkc.t0, tL_forumTopic.icon_emoji_id, null, 3));
            mf0Var.setScaleX(1.0f);
            mf0Var.setScaleY(1.0f);
        } else {
            mf0Var.setAnimatedEmojiDrawable(null);
            mf0Var.setImageDrawable(ms4.e(tL_forumTopic));
            mf0Var.setScaleX(1.0f);
            mf0Var.setScaleY(1.0f);
        }
        setSelected(z);
        g();
        boolean p2 = ij7.s1(this.a).p2(j, tL_forumTopic.id, null);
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
        d(i2, p2, z3, z4, z2);
        boolean z5 = tL_forumTopic.pinned;
        if (this.F != z5) {
            this.F = z5;
        }
        h();
    }

    @Override
    public final void addColorKeys(HashSet hashSet) {
        hashSet.add(Integer.valueOf(vxb.t6));
    }

    public final void b(boolean z, boolean z2) {
        setLayout(z);
        this.Q = true;
        this.P = true;
        String M0 = fi6.M0(2131747962, null);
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
        String M0 = fi6.M0(i, null);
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
            cbc cbcVar = new cbc(getContext());
            cbcVar.b.setColor(vxb.u0(vxb.xi, this.b));
            mf0Var.setImageDrawable(cbcVar);
            this.r = cbcVar;
        } else {
            mf0Var.setImageResource(2131232498);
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
            this.G = vxb.T5;
            SpannableStringBuilder spannableStringBuilder = this.I;
            if (spannableStringBuilder == null) {
                spannableStringBuilder = new SpannableStringBuilder("❤️");
                ip2 ip2Var = new ip2(2131231972, 0);
                ip2Var.I = 0.8f;
                ip2Var.J = 0.8f;
                ip2Var.H = 0.5f;
                ip2Var.r = -bm.M(3.0f);
                ip2Var.s = 0.0f;
                spannableStringBuilder.setSpan(ip2Var, 0, spannableStringBuilder.length(), 33);
                this.I = spannableStringBuilder;
            }
            ioVar.t(spannableStringBuilder, z4, true);
        } else if (z2) {
            if (z) {
                i3 = vxb.P8;
            } else {
                i3 = vxb.O8;
            }
            this.G = i3;
            SpannableStringBuilder spannableStringBuilder2 = this.H;
            if (spannableStringBuilder2 == null) {
                spannableStringBuilder2 = new SpannableStringBuilder("@");
                ip2 ip2Var2 = new ip2(2131231973, 0);
                ip2Var2.I = 0.8f;
                ip2Var2.J = 0.8f;
                ip2Var2.H = 0.5f;
                ip2Var2.r = -bm.M(3.0f);
                ip2Var2.s = 0.0f;
                spannableStringBuilder2.setSpan(ip2Var2, 0, 1, 33);
                this.H = spannableStringBuilder2;
            }
            ioVar.t(spannableStringBuilder2, z4, true);
        } else if (i > 0) {
            if (z) {
                i2 = vxb.P8;
            } else {
                i2 = vxb.O8;
            }
            this.G = i2;
            ioVar.t(fi6.E(i, ','), z4, true);
        } else {
            this.G = vxb.P8;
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
            ofFloat.addUpdateListener(new hbc(this, (byte) 1));
            this.N.addListener(new ecb(this, (byte) 17));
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
        oh6 oh6Var = new oh6(M, textView);
        oh6Var.e = 0.75f;
        spannableStringBuilder.setSpan(oh6Var, 0, 1, 33);
        textView.setText(spannableStringBuilder);
        textView.setVisibility(0);
        mf0 mf0Var = this.n;
        mf0Var.c();
        mf0Var.setAnimatedEmojiDrawable(null);
        lh6 lh6Var = this.R;
        if (lh6Var == null) {
            rxb rxbVar = this.b;
            lh6 lh6Var2 = new lh6(rxbVar);
            this.R = lh6Var2;
            lh6Var2.k(38.0f);
            this.R.setCallback(mf0Var);
            int u0 = vxb.u0(vxb.t6, rxbVar);
            this.R.h(vxb.p1(0.15f, u0), vxb.p1(0.5f, u0), vxb.p1(0.6f, u0), vxb.p1(0.15f, u0));
            lh6Var = this.R;
            lh6Var.n = false;
        }
        mf0Var.setImageDrawable(lh6Var);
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
        long n = ri3.n(tL_forumTopic.from_id);
        if (n == this.O) {
            z2 = true;
        } else {
            z2 = false;
        }
        this.O = n;
        String k = ri3.k(wkc.t0, n);
        TextView textView = this.w;
        textView.setText(k);
        textView.setVisibility(0);
        int i = (n > 0L ? 1 : (n == 0L ? 0 : -1));
        mf0 mf0Var = this.n;
        ad0 ad0Var = this.s;
        int i2 = this.a;
        if (i >= 0) {
            TLRPC.User X1 = ij7.s1(i2).X1(Long.valueOf(n));
            ad0Var.q(X1);
            mf0Var.g(X1, ad0Var);
        } else {
            TLRPC.Chat M0 = ij7.s1(i2).M0(Long.valueOf(-n));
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
        int i = vxb.t6;
        rxb rxbVar = this.b;
        int u0 = vxb.u0(i, rxbVar);
        int u02 = vxb.u0(vxb.xi, rxbVar);
        if (this.P) {
            f = 1.0f;
        } else {
            f = this.V;
        }
        int f2 = hp2.f(f, u0, u02);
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
        int i2 = vxb.t6;
        rxb rxbVar = this.b;
        int u0 = vxb.u0(i2, rxbVar);
        int u02 = vxb.u0(vxb.xi, rxbVar);
        if (!this.P) {
            f = this.V;
        }
        this.w.setTextColor(hp2.f(f, u0, u02));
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
        ofFloat.addUpdateListener(new hbc(this, (byte) 0));
        this.a0.addListener(new eaa((byte) 11, this, z));
        this.a0.setInterpolator(f73.h);
        this.a0.setDuration(320L);
        this.a0.start();
    }

    @Override
    public final void updateColors() {
        float f;
        try {
            TextView textView = this.w;
            float f2 = 1.0f;
            rxb rxbVar = this.b;
            if (textView != null) {
                int u0 = vxb.u0(vxb.t6, rxbVar);
                int u02 = vxb.u0(vxb.xi, rxbVar);
                if (this.P) {
                    f = 1.0f;
                } else {
                    f = this.V;
                }
                textView.setTextColor(hp2.f(f, u0, u02));
            }
            mf0 mf0Var = this.n;
            if (mf0Var != null) {
                int u03 = vxb.u0(vxb.t6, rxbVar);
                int u04 = vxb.u0(vxb.xi, rxbVar);
                if (!this.P) {
                    f2 = this.V;
                }
                int f3 = hp2.f(f2, u03, u04);
                if (!this.S || f3 != this.U || this.Q != this.T) {
                    g();
                }
            }
            cbc cbcVar = this.r;
            if (cbcVar != null) {
                cbcVar.b.setColor(vxb.u0(vxb.xi, rxbVar));
                if (mf0Var != null) {
                    mf0Var.invalidate();
                }
            }
            if (this.R != null) {
                int u05 = vxb.u0(vxb.t6, rxbVar);
                this.R.h(vxb.p1(0.15f, u05), vxb.p1(0.5f, u05), vxb.p1(0.6f, u05), vxb.p1(0.15f, u05));
                this.R.n = false;
            }
        } catch (Exception e) {
            zf4.g(e, true);
        }
    }
}
