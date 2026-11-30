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
public final class i5c extends FrameLayout implements qrb {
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
    public dd6 R;
    public boolean S;
    public boolean T;
    public int U;
    public float V;
    public boolean W;
    public final int a;
    public ValueAnimator a0;
    public final trb b;
    public lga c;
    public final f7 d;
    public final FrameLayout.LayoutParams e;
    public final hn f;
    public final c81 h;
    public final de0 n;
    public b5c r;
    public final rb0 s;
    public final TextView w;
    public final ImageView x;
    public boolean y;

    public i5c(int i, trb trbVar, Context context) {
        super(context);
        this.E = false;
        this.F = false;
        this.G = xrb.U8;
        this.M = 1.0f;
        this.O = 0L;
        this.P = false;
        this.Q = false;
        this.a = i;
        this.b = trbVar;
        f7 f7Var = new f7(this, context);
        this.d = f7Var;
        f7Var.setWillNotDraw(false);
        f7Var.setOrientation(1);
        addView(f7Var, rwe.d(-1, -1.0f, 119, 1.0f, 0.0f, 0.0f, 0.0f));
        c3f.a(f7Var);
        hn hnVar = new hn(false, false, false);
        this.f = hnVar;
        hnVar.w(hl.M(11.0f));
        hnVar.x(hl.o());
        hnVar.u(xrb.v0(xrb.W8, trbVar));
        hnVar.N = hl.q.x;
        hnVar.b = 17;
        c81 c81Var = new c81(this, context, trbVar);
        this.h = c81Var;
        c81Var.setWillNotDraw(false);
        c81Var.setPadding(0, hl.M(4.0f), 0, 0);
        f7Var.addView(c81Var, rwe.r(-1, -2, 17));
        de0 de0Var = new de0(context);
        this.n = de0Var;
        FrameLayout.LayoutParams e = rwe.e(34, 34, 17);
        this.e = e;
        c81Var.addView(de0Var, e);
        this.s = new rb0((trb) null);
        TextView textView = new TextView(context);
        this.w = textView;
        int v0 = xrb.v0(xrb.z6, trbVar);
        int i2 = xrb.Fi;
        textView.setTextColor(fn2.f(this.V, v0, xrb.v0(i2, trbVar)));
        textView.setTextSize(1, 10.0f);
        textView.setGravity(17);
        textView.setTypeface(hl.o());
        textView.setMaxLines(3);
        textView.setEllipsize(TextUtils.TruncateAt.END);
        f7Var.addView(textView, rwe.t(-1, -2, 17, 4, 0, 4, 0));
        f7Var.setPadding(0, 0, 0, hl.M(4.0f));
        ImageView imageView = new ImageView(context);
        this.x = imageView;
        ShapeDrawable b0 = xrb.b0(hl.M(2.33f), xrb.v0(i2, trbVar));
        rsb M = vsb.M(i2);
        imageView.setBackground(b0);
        vsb.j(imageView, b0, M, null, trbVar);
        addView(imageView, rwe.d(6, -1.0f, 115, -3.0f, 3.0f, 0.0f, 3.0f));
        imageView.setTranslationX(-hl.M(3.0f));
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
        this.n.setRoundRadius(hl.M(f));
        if (z) {
            f2 = 7.0f;
        } else {
            f2 = 4.0f;
        }
        this.h.setPadding(0, hl.M(f2), 0, 0);
        if (z) {
            M = hl.M(28.0f);
        } else {
            M = hl.M(30.0f);
        }
        FrameLayout.LayoutParams layoutParams = this.e;
        layoutParams.width = M;
        if (z) {
            M2 = hl.M(28.0f);
        } else {
            M2 = hl.M(30.0f);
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
        de0 de0Var = this.n;
        if (i == 1) {
            this.Q = true;
            de0Var.b();
            de0Var.setAnimatedEmojiDrawable(null);
            de0Var.setImageResource(2131232152);
            de0Var.setScaleX(0.66f);
            de0Var.setScaleY(0.66f);
        } else if (tL_forumTopic.icon_emoji_id != 0) {
            de0Var.b();
            de0Var.setAnimatedEmojiDrawable(wl.m(wec.t0, tL_forumTopic.icon_emoji_id, null, 3));
            de0Var.setScaleX(1.0f);
            de0Var.setScaleY(1.0f);
        } else {
            de0Var.setAnimatedEmojiDrawable(null);
            de0Var.setImageDrawable(up4.f(tL_forumTopic));
            de0Var.setScaleX(1.0f);
            de0Var.setScaleY(1.0f);
        }
        setSelected(z);
        g();
        boolean p2 = ef7.s1(this.a).p2(j, tL_forumTopic.id, null);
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
        hashSet.add(Integer.valueOf(xrb.z6));
    }

    public final void b(boolean z, boolean z2) {
        setLayout(z);
        this.Q = true;
        this.P = true;
        String M0 = xd6.M0(2131747997, null);
        TextView textView = this.w;
        textView.setText(M0);
        textView.setVisibility(0);
        de0 de0Var = this.n;
        de0Var.b();
        de0Var.setAnimatedEmojiDrawable(null);
        de0Var.setImageResource(2131231072);
        de0Var.setScaleX(1.0f);
        de0Var.setScaleY(1.0f);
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
            i = 2131753049;
        } else {
            i = 2131754273;
        }
        String M0 = xd6.M0(i, null);
        TextView textView = this.w;
        textView.setText(M0);
        if (z) {
            i2 = 8;
        } else {
            i2 = 0;
        }
        textView.setVisibility(i2);
        de0 de0Var = this.n;
        de0Var.b();
        de0Var.setAnimatedEmojiDrawable(null);
        if (z) {
            b5c b5cVar = new b5c(getContext());
            b5cVar.b.setColor(xrb.v0(xrb.Fi, this.b));
            de0Var.setImageDrawable(b5cVar);
            this.r = b5cVar;
        } else {
            de0Var.setImageResource(2131232491);
            this.r = null;
        }
        de0Var.setScaleX(1.0f);
        de0Var.setScaleY(1.0f);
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
        hn hnVar = this.f;
        if (z3) {
            this.G = xrb.Z5;
            SpannableStringBuilder spannableStringBuilder = this.I;
            if (spannableStringBuilder == null) {
                spannableStringBuilder = new SpannableStringBuilder("❤️");
                gn2 gn2Var = new gn2(2131231970, 0);
                gn2Var.I = 0.8f;
                gn2Var.J = 0.8f;
                gn2Var.H = 0.5f;
                gn2Var.r = -hl.M(3.0f);
                gn2Var.s = 0.0f;
                spannableStringBuilder.setSpan(gn2Var, 0, spannableStringBuilder.length(), 33);
                this.I = spannableStringBuilder;
            }
            hnVar.t(spannableStringBuilder, z4, true);
        } else if (z2) {
            if (z) {
                i3 = xrb.V8;
            } else {
                i3 = xrb.U8;
            }
            this.G = i3;
            SpannableStringBuilder spannableStringBuilder2 = this.H;
            if (spannableStringBuilder2 == null) {
                spannableStringBuilder2 = new SpannableStringBuilder("@");
                gn2 gn2Var2 = new gn2(2131231971, 0);
                gn2Var2.I = 0.8f;
                gn2Var2.J = 0.8f;
                gn2Var2.H = 0.5f;
                gn2Var2.r = -hl.M(3.0f);
                gn2Var2.s = 0.0f;
                spannableStringBuilder2.setSpan(gn2Var2, 0, 1, 33);
                this.H = spannableStringBuilder2;
            }
            hnVar.t(spannableStringBuilder2, z4, true);
        } else if (i > 0) {
            if (z) {
                i2 = xrb.V8;
            } else {
                i2 = xrb.U8;
            }
            this.G = i2;
            hnVar.t(xd6.E(i, ','), z4, true);
        } else {
            this.G = xrb.V8;
            hnVar.t("", z4, true);
        }
        if (z4 && (this.J < i || ((!this.K && z2) || (!this.L && z3)))) {
            ValueAnimator valueAnimator = this.N;
            if (valueAnimator != null) {
                valueAnimator.cancel();
                this.N = null;
            }
            ValueAnimator ofFloat = ValueAnimator.ofFloat(0.0f, 1.0f);
            this.N = ofFloat;
            ofFloat.addUpdateListener(new g5c(this, (byte) 1));
            this.N.addListener(new mqb(this, (byte) 7));
            b00.o(2.0f, this.N);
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
        int M = hl.M(38.0f);
        TextView textView = this.w;
        gd6 gd6Var = new gd6(M, textView);
        gd6Var.e = 0.75f;
        spannableStringBuilder.setSpan(gd6Var, 0, 1, 33);
        textView.setText(spannableStringBuilder);
        textView.setVisibility(0);
        de0 de0Var = this.n;
        de0Var.b();
        de0Var.setAnimatedEmojiDrawable(null);
        dd6 dd6Var = this.R;
        if (dd6Var == null) {
            trb trbVar = this.b;
            dd6 dd6Var2 = new dd6(trbVar);
            this.R = dd6Var2;
            dd6Var2.j(38.0f);
            this.R.setCallback(de0Var);
            int v0 = xrb.v0(xrb.z6, trbVar);
            this.R.g(xrb.p1(0.15f, v0), xrb.p1(0.5f, v0), xrb.p1(0.6f, v0), xrb.p1(0.15f, v0));
            dd6Var = this.R;
            dd6Var.n = false;
        }
        de0Var.setImageDrawable(dd6Var);
        de0Var.setScaleX(1.0f);
        de0Var.setScaleY(1.0f);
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
        long n = ig3.n(tL_forumTopic.from_id);
        if (n == this.O) {
            z2 = true;
        } else {
            z2 = false;
        }
        this.O = n;
        String k = ig3.k(wec.t0, n);
        TextView textView = this.w;
        textView.setText(k);
        textView.setVisibility(0);
        int i = (n > 0L ? 1 : (n == 0L ? 0 : -1));
        de0 de0Var = this.n;
        rb0 rb0Var = this.s;
        int i2 = this.a;
        if (i >= 0) {
            TLRPC.User X1 = ef7.s1(i2).X1(Long.valueOf(n));
            rb0Var.q(X1);
            de0Var.g(X1, rb0Var);
        } else {
            TLRPC.Chat M0 = ef7.s1(i2).M0(Long.valueOf(-n));
            rb0Var.p(M0);
            de0Var.g(M0, rb0Var);
        }
        de0Var.setScaleX(1.0f);
        de0Var.setScaleY(1.0f);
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
        int i = xrb.z6;
        trb trbVar = this.b;
        int v0 = xrb.v0(i, trbVar);
        int v02 = xrb.v0(xrb.Fi, trbVar);
        if (this.P) {
            f = 1.0f;
        } else {
            f = this.V;
        }
        int f2 = fn2.f(f, v0, v02);
        this.S = true;
        this.U = f2;
        boolean z = this.Q;
        this.T = z;
        de0 de0Var = this.n;
        if (!z) {
            de0Var.setColorFilter(null);
        } else {
            de0Var.setColorFilter(new PorterDuffColorFilter(f2, PorterDuff.Mode.SRC_IN));
        }
        de0Var.setEmojiColorFilter(new PorterDuffColorFilter(f2, PorterDuff.Mode.SRC_IN));
        de0Var.invalidate();
    }

    public final void h() {
        int i;
        float f = 1.0f;
        float f2 = (1.0f - this.V) * (-hl.M(3.0f));
        ImageView imageView = this.x;
        imageView.setTranslationX(f2);
        if (this.V <= 0.0f) {
            i = 8;
        } else {
            i = 0;
        }
        imageView.setVisibility(i);
        int i2 = xrb.z6;
        trb trbVar = this.b;
        int v0 = xrb.v0(i2, trbVar);
        int v02 = xrb.v0(xrb.Fi, trbVar);
        if (!this.P) {
            f = this.V;
        }
        this.w.setTextColor(fn2.f(f, v0, v02));
    }

    @Override
    public final void onMeasure(int i, int i2) {
        super.onMeasure(View.MeasureSpec.makeMeasureSpec(hl.M(64.0f), 1073741824), i2);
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
        ofFloat.addUpdateListener(new g5c(this, (byte) 0));
        this.a0.addListener(new a5a((byte) 11, this, z));
        this.a0.setInterpolator(v43.h);
        this.a0.setDuration(320L);
        this.a0.start();
    }

    @Override
    public final void updateColors() {
        float f;
        try {
            TextView textView = this.w;
            float f2 = 1.0f;
            trb trbVar = this.b;
            if (textView != null) {
                int v0 = xrb.v0(xrb.z6, trbVar);
                int v02 = xrb.v0(xrb.Fi, trbVar);
                if (this.P) {
                    f = 1.0f;
                } else {
                    f = this.V;
                }
                textView.setTextColor(fn2.f(f, v0, v02));
            }
            de0 de0Var = this.n;
            if (de0Var != null) {
                int v03 = xrb.v0(xrb.z6, trbVar);
                int v04 = xrb.v0(xrb.Fi, trbVar);
                if (!this.P) {
                    f2 = this.V;
                }
                int f3 = fn2.f(f2, v03, v04);
                if (!this.S || f3 != this.U || this.Q != this.T) {
                    g();
                }
            }
            b5c b5cVar = this.r;
            if (b5cVar != null) {
                b5cVar.b.setColor(xrb.v0(xrb.Fi, trbVar));
                if (de0Var != null) {
                    de0Var.invalidate();
                }
            }
            if (this.R != null) {
                int v05 = xrb.v0(xrb.z6, trbVar);
                this.R.g(xrb.p1(0.15f, v05), xrb.p1(0.5f, v05), xrb.p1(0.6f, v05), xrb.p1(0.15f, v05));
                this.R.n = false;
            }
        } catch (Exception e) {
            ed4.g(e, true);
        }
    }
}
