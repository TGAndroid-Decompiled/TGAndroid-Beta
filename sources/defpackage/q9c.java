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
public final class q9c extends FrameLayout implements bwb {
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
    public pg6 R;
    public boolean S;
    public boolean T;
    public int U;
    public float V;
    public boolean W;
    public final int a;
    public ValueAnimator a0;
    public final ewb b;
    public nka c;
    public final h7 d;
    public final FrameLayout.LayoutParams e;
    public final ho f;
    public final m91 h;
    public final lf0 n;
    public j9c r;
    public final zc0 s;
    public final TextView w;
    public final ImageView x;
    public boolean y;

    public q9c(int i, ewb ewbVar, Context context) {
        super(context);
        this.E = false;
        this.F = false;
        this.G = jwb.U8;
        this.M = 1.0f;
        this.O = 0L;
        this.P = false;
        this.Q = false;
        this.a = i;
        this.b = ewbVar;
        h7 h7Var = new h7(this, context);
        this.d = h7Var;
        h7Var.setWillNotDraw(false);
        h7Var.setOrientation(1);
        addView(h7Var, b1f.d(-1, -1.0f, 119, 1.0f, 0.0f, 0.0f, 0.0f));
        n7f.a(h7Var);
        ho hoVar = new ho(false, false, false);
        this.f = hoVar;
        hoVar.w(am.M(11.0f));
        hoVar.x(am.o());
        hoVar.u(jwb.w0(jwb.W8, ewbVar));
        hoVar.N = am.q.x;
        hoVar.b = 17;
        m91 m91Var = new m91(this, context, ewbVar);
        this.h = m91Var;
        m91Var.setWillNotDraw(false);
        m91Var.setPadding(0, am.M(4.0f), 0, 0);
        h7Var.addView(m91Var, b1f.r(-1, -2, 17));
        lf0 lf0Var = new lf0(context);
        this.n = lf0Var;
        FrameLayout.LayoutParams e = b1f.e(34, 34, 17);
        this.e = e;
        m91Var.addView(lf0Var, e);
        this.s = new zc0((ewb) null);
        TextView textView = new TextView(context);
        this.w = textView;
        int w0 = jwb.w0(jwb.z6, ewbVar);
        int i2 = jwb.Di;
        textView.setTextColor(vo2.f(this.V, w0, jwb.w0(i2, ewbVar)));
        textView.setTextSize(1, 10.0f);
        textView.setGravity(17);
        textView.setTypeface(am.o());
        textView.setMaxLines(3);
        textView.setEllipsize(TextUtils.TruncateAt.END);
        h7Var.addView(textView, b1f.t(-1, -2, 17, 4, 0, 4, 0));
        h7Var.setPadding(0, 0, 0, am.M(4.0f));
        ImageView imageView = new ImageView(context);
        this.x = imageView;
        ShapeDrawable b0 = jwb.b0(am.M(2.33f), jwb.w0(i2, ewbVar));
        dxb M = hxb.M(i2);
        imageView.setBackground(b0);
        hxb.j(imageView, b0, M, null, ewbVar);
        addView(imageView, b1f.d(6, -1.0f, 115, -3.0f, 3.0f, 0.0f, 3.0f));
        imageView.setTranslationX(-am.M(3.0f));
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
        this.n.setRoundRadius(am.M(f));
        if (z) {
            f2 = 7.0f;
        } else {
            f2 = 4.0f;
        }
        this.h.setPadding(0, am.M(f2), 0, 0);
        if (z) {
            M = am.M(28.0f);
        } else {
            M = am.M(30.0f);
        }
        FrameLayout.LayoutParams layoutParams = this.e;
        layoutParams.width = M;
        if (z) {
            M2 = am.M(28.0f);
        } else {
            M2 = am.M(30.0f);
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
        lf0 lf0Var = this.n;
        if (i == 1) {
            this.Q = true;
            lf0Var.c();
            lf0Var.setAnimatedEmojiDrawable(null);
            lf0Var.setImageResource(2131232154);
            lf0Var.setScaleX(0.66f);
            lf0Var.setScaleY(0.66f);
        } else if (tL_forumTopic.icon_emoji_id != 0) {
            lf0Var.c();
            lf0Var.setAnimatedEmojiDrawable(pm.m(djc.t0, tL_forumTopic.icon_emoji_id, null, 3));
            lf0Var.setScaleX(1.0f);
            lf0Var.setScaleY(1.0f);
        } else {
            lf0Var.setAnimatedEmojiDrawable(null);
            lf0Var.setImageDrawable(zr4.f(tL_forumTopic));
            lf0Var.setScaleX(1.0f);
            lf0Var.setScaleY(1.0f);
        }
        setSelected(z);
        g();
        boolean p2 = li7.s1(this.a).p2(j, tL_forumTopic.id, null);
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
        hashSet.add(Integer.valueOf(jwb.z6));
    }

    public final void b(boolean z, boolean z2) {
        setLayout(z);
        this.Q = true;
        this.P = true;
        String M0 = jh6.M0(2131747978, null);
        TextView textView = this.w;
        textView.setText(M0);
        textView.setVisibility(0);
        lf0 lf0Var = this.n;
        lf0Var.c();
        lf0Var.setAnimatedEmojiDrawable(null);
        lf0Var.setImageResource(2131231072);
        lf0Var.setScaleX(1.0f);
        lf0Var.setScaleY(1.0f);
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
        String M0 = jh6.M0(i, null);
        TextView textView = this.w;
        textView.setText(M0);
        if (z) {
            i2 = 8;
        } else {
            i2 = 0;
        }
        textView.setVisibility(i2);
        lf0 lf0Var = this.n;
        lf0Var.c();
        lf0Var.setAnimatedEmojiDrawable(null);
        if (z) {
            j9c j9cVar = new j9c(getContext());
            j9cVar.b.setColor(jwb.w0(jwb.Di, this.b));
            lf0Var.setImageDrawable(j9cVar);
            this.r = j9cVar;
        } else {
            lf0Var.setImageResource(2131232498);
            this.r = null;
        }
        lf0Var.setScaleX(1.0f);
        lf0Var.setScaleY(1.0f);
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
        ho hoVar = this.f;
        if (z3) {
            this.G = jwb.Z5;
            SpannableStringBuilder spannableStringBuilder = this.I;
            if (spannableStringBuilder == null) {
                spannableStringBuilder = new SpannableStringBuilder("❤️");
                wo2 wo2Var = new wo2(2131231972, 0);
                wo2Var.I = 0.8f;
                wo2Var.J = 0.8f;
                wo2Var.H = 0.5f;
                wo2Var.r = -am.M(3.0f);
                wo2Var.s = 0.0f;
                spannableStringBuilder.setSpan(wo2Var, 0, spannableStringBuilder.length(), 33);
                this.I = spannableStringBuilder;
            }
            hoVar.t(spannableStringBuilder, z4, true);
        } else if (z2) {
            if (z) {
                i3 = jwb.V8;
            } else {
                i3 = jwb.U8;
            }
            this.G = i3;
            SpannableStringBuilder spannableStringBuilder2 = this.H;
            if (spannableStringBuilder2 == null) {
                spannableStringBuilder2 = new SpannableStringBuilder("@");
                wo2 wo2Var2 = new wo2(2131231973, 0);
                wo2Var2.I = 0.8f;
                wo2Var2.J = 0.8f;
                wo2Var2.H = 0.5f;
                wo2Var2.r = -am.M(3.0f);
                wo2Var2.s = 0.0f;
                spannableStringBuilder2.setSpan(wo2Var2, 0, 1, 33);
                this.H = spannableStringBuilder2;
            }
            hoVar.t(spannableStringBuilder2, z4, true);
        } else if (i > 0) {
            if (z) {
                i2 = jwb.V8;
            } else {
                i2 = jwb.U8;
            }
            this.G = i2;
            hoVar.t(jh6.E(i, ','), z4, true);
        } else {
            this.G = jwb.V8;
            hoVar.t("", z4, true);
        }
        if (z4 && (this.J < i || ((!this.K && z2) || (!this.L && z3)))) {
            ValueAnimator valueAnimator = this.N;
            if (valueAnimator != null) {
                valueAnimator.cancel();
                this.N = null;
            }
            ValueAnimator ofFloat = ValueAnimator.ofFloat(0.0f, 1.0f);
            this.N = ofFloat;
            ofFloat.addUpdateListener(new o9c(this, (byte) 1));
            this.N.addListener(new ocb(this, (byte) 15));
            j10.o(2.0f, this.N);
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
        int M = am.M(38.0f);
        TextView textView = this.w;
        sg6 sg6Var = new sg6(M, textView);
        sg6Var.e = 0.75f;
        spannableStringBuilder.setSpan(sg6Var, 0, 1, 33);
        textView.setText(spannableStringBuilder);
        textView.setVisibility(0);
        lf0 lf0Var = this.n;
        lf0Var.c();
        lf0Var.setAnimatedEmojiDrawable(null);
        pg6 pg6Var = this.R;
        if (pg6Var == null) {
            ewb ewbVar = this.b;
            pg6 pg6Var2 = new pg6(ewbVar);
            this.R = pg6Var2;
            pg6Var2.j(38.0f);
            this.R.setCallback(lf0Var);
            int w0 = jwb.w0(jwb.z6, ewbVar);
            this.R.g(jwb.r1(0.15f, w0), jwb.r1(0.5f, w0), jwb.r1(0.6f, w0), jwb.r1(0.15f, w0));
            pg6Var = this.R;
            pg6Var.n = false;
        }
        lf0Var.setImageDrawable(pg6Var);
        lf0Var.setScaleX(1.0f);
        lf0Var.setScaleY(1.0f);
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
        long n = fi3.n(tL_forumTopic.from_id);
        if (n == this.O) {
            z2 = true;
        } else {
            z2 = false;
        }
        this.O = n;
        String k = fi3.k(djc.t0, n);
        TextView textView = this.w;
        textView.setText(k);
        textView.setVisibility(0);
        int i = (n > 0L ? 1 : (n == 0L ? 0 : -1));
        lf0 lf0Var = this.n;
        zc0 zc0Var = this.s;
        int i2 = this.a;
        if (i >= 0) {
            TLRPC.User X1 = li7.s1(i2).X1(Long.valueOf(n));
            zc0Var.q(X1);
            lf0Var.g(X1, zc0Var);
        } else {
            TLRPC.Chat M0 = li7.s1(i2).M0(Long.valueOf(-n));
            zc0Var.p(M0);
            lf0Var.g(M0, zc0Var);
        }
        lf0Var.setScaleX(1.0f);
        lf0Var.setScaleY(1.0f);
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
        int i = jwb.z6;
        ewb ewbVar = this.b;
        int w0 = jwb.w0(i, ewbVar);
        int w02 = jwb.w0(jwb.Di, ewbVar);
        if (this.P) {
            f = 1.0f;
        } else {
            f = this.V;
        }
        int f2 = vo2.f(f, w0, w02);
        this.S = true;
        this.U = f2;
        boolean z = this.Q;
        this.T = z;
        lf0 lf0Var = this.n;
        if (!z) {
            lf0Var.setColorFilter(null);
        } else {
            lf0Var.setColorFilter(new PorterDuffColorFilter(f2, PorterDuff.Mode.SRC_IN));
        }
        lf0Var.setEmojiColorFilter(new PorterDuffColorFilter(f2, PorterDuff.Mode.SRC_IN));
        lf0Var.invalidate();
    }

    public final void h() {
        int i;
        float f = 1.0f;
        float f2 = (1.0f - this.V) * (-am.M(3.0f));
        ImageView imageView = this.x;
        imageView.setTranslationX(f2);
        if (this.V <= 0.0f) {
            i = 8;
        } else {
            i = 0;
        }
        imageView.setVisibility(i);
        int i2 = jwb.z6;
        ewb ewbVar = this.b;
        int w0 = jwb.w0(i2, ewbVar);
        int w02 = jwb.w0(jwb.Di, ewbVar);
        if (!this.P) {
            f = this.V;
        }
        this.w.setTextColor(vo2.f(f, w0, w02));
    }

    @Override
    public final void onMeasure(int i, int i2) {
        super.onMeasure(View.MeasureSpec.makeMeasureSpec(am.M(64.0f), 1073741824), i2);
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
        ofFloat.addUpdateListener(new o9c(this, (byte) 0));
        this.a0.addListener(new z8a((byte) 11, this, z));
        this.a0.setInterpolator(r63.h);
        this.a0.setDuration(320L);
        this.a0.start();
    }

    @Override
    public final void updateColors() {
        float f;
        try {
            TextView textView = this.w;
            float f2 = 1.0f;
            ewb ewbVar = this.b;
            if (textView != null) {
                int w0 = jwb.w0(jwb.z6, ewbVar);
                int w02 = jwb.w0(jwb.Di, ewbVar);
                if (this.P) {
                    f = 1.0f;
                } else {
                    f = this.V;
                }
                textView.setTextColor(vo2.f(f, w0, w02));
            }
            lf0 lf0Var = this.n;
            if (lf0Var != null) {
                int w03 = jwb.w0(jwb.z6, ewbVar);
                int w04 = jwb.w0(jwb.Di, ewbVar);
                if (!this.P) {
                    f2 = this.V;
                }
                int f3 = vo2.f(f2, w03, w04);
                if (!this.S || f3 != this.U || this.Q != this.T) {
                    g();
                }
            }
            j9c j9cVar = this.r;
            if (j9cVar != null) {
                j9cVar.b.setColor(jwb.w0(jwb.Di, ewbVar));
                if (lf0Var != null) {
                    lf0Var.invalidate();
                }
            }
            if (this.R != null) {
                int w05 = jwb.w0(jwb.z6, ewbVar);
                this.R.g(jwb.r1(0.15f, w05), jwb.r1(0.5f, w05), jwb.r1(0.6f, w05), jwb.r1(0.15f, w05));
                this.R.n = false;
            }
        } catch (Exception e) {
            lf4.g(e, true);
        }
    }
}
