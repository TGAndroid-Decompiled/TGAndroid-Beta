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
public final class c9c extends FrameLayout implements kvb {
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
    public lf6 R;
    public boolean S;
    public boolean T;
    public int U;
    public float V;
    public boolean W;
    public final int a;
    public ValueAnimator a0;
    public final nvb b;
    public yja c;
    public final h7 d;
    public final FrameLayout.LayoutParams e;
    public final zn f;
    public final g91 h;
    public final gf0 n;
    public v8c r;
    public final uc0 s;
    public final TextView w;
    public final ImageView x;
    public boolean y;

    public c9c(int i, nvb nvbVar, Context context) {
        super(context);
        this.E = false;
        this.F = false;
        this.G = svb.U8;
        this.M = 1.0f;
        this.O = 0L;
        this.P = false;
        this.Q = false;
        this.a = i;
        this.b = nvbVar;
        h7 h7Var = new h7(this, context);
        this.d = h7Var;
        h7Var.setWillNotDraw(false);
        h7Var.setOrientation(1);
        addView(h7Var, n0f.d(-1, -1.0f, 119, 1.0f, 0.0f, 0.0f, 0.0f));
        b7f.a(h7Var);
        zn znVar = new zn(false, false, false);
        this.f = znVar;
        znVar.w(ul.M(11.0f));
        znVar.x(ul.o());
        znVar.u(svb.w0(svb.W8, nvbVar));
        znVar.N = ul.q.x;
        znVar.b = 17;
        g91 g91Var = new g91(this, context, nvbVar);
        this.h = g91Var;
        g91Var.setWillNotDraw(false);
        g91Var.setPadding(0, ul.M(4.0f), 0, 0);
        h7Var.addView(g91Var, n0f.r(-1, -2, 17));
        gf0 gf0Var = new gf0(context);
        this.n = gf0Var;
        FrameLayout.LayoutParams e = n0f.e(34, 34, 17);
        this.e = e;
        g91Var.addView(gf0Var, e);
        this.s = new uc0((nvb) null);
        TextView textView = new TextView(context);
        this.w = textView;
        int w0 = svb.w0(svb.z6, nvbVar);
        int i2 = svb.Di;
        textView.setTextColor(qo2.f(this.V, w0, svb.w0(i2, nvbVar)));
        textView.setTextSize(1, 10.0f);
        textView.setGravity(17);
        textView.setTypeface(ul.o());
        textView.setMaxLines(3);
        textView.setEllipsize(TextUtils.TruncateAt.END);
        h7Var.addView(textView, n0f.t(-1, -2, 17, 4, 0, 4, 0));
        h7Var.setPadding(0, 0, 0, ul.M(4.0f));
        ImageView imageView = new ImageView(context);
        this.x = imageView;
        ShapeDrawable b0 = svb.b0(ul.M(2.33f), svb.w0(i2, nvbVar));
        mwb M = qwb.M(i2);
        imageView.setBackground(b0);
        qwb.j(imageView, b0, M, null, nvbVar);
        addView(imageView, n0f.d(6, -1.0f, 115, -3.0f, 3.0f, 0.0f, 3.0f));
        imageView.setTranslationX(-ul.M(3.0f));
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
        this.n.setRoundRadius(ul.M(f));
        if (z) {
            f2 = 7.0f;
        } else {
            f2 = 4.0f;
        }
        this.h.setPadding(0, ul.M(f2), 0, 0);
        if (z) {
            M = ul.M(28.0f);
        } else {
            M = ul.M(30.0f);
        }
        FrameLayout.LayoutParams layoutParams = this.e;
        layoutParams.width = M;
        if (z) {
            M2 = ul.M(28.0f);
        } else {
            M2 = ul.M(30.0f);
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
        gf0 gf0Var = this.n;
        if (i == 1) {
            this.Q = true;
            gf0Var.c();
            gf0Var.setAnimatedEmojiDrawable(null);
            gf0Var.setImageResource(2131232152);
            gf0Var.setScaleX(0.66f);
            gf0Var.setScaleY(0.66f);
        } else if (tL_forumTopic.icon_emoji_id != 0) {
            gf0Var.c();
            gf0Var.setAnimatedEmojiDrawable(jm.m(uic.t0, tL_forumTopic.icon_emoji_id, null, 3));
            gf0Var.setScaleX(1.0f);
            gf0Var.setScaleY(1.0f);
        } else {
            gf0Var.setAnimatedEmojiDrawable(null);
            gf0Var.setImageDrawable(vr4.f(tL_forumTopic));
            gf0Var.setScaleX(1.0f);
            gf0Var.setScaleY(1.0f);
        }
        setSelected(z);
        g();
        boolean p2 = qh7.s1(this.a).p2(j, tL_forumTopic.id, null);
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
        hashSet.add(Integer.valueOf(svb.z6));
    }

    public final void b(boolean z, boolean z2) {
        setLayout(z);
        this.Q = true;
        this.P = true;
        String M0 = fg6.M0(2131747995, null);
        TextView textView = this.w;
        textView.setText(M0);
        textView.setVisibility(0);
        gf0 gf0Var = this.n;
        gf0Var.c();
        gf0Var.setAnimatedEmojiDrawable(null);
        gf0Var.setImageResource(2131231072);
        gf0Var.setScaleX(1.0f);
        gf0Var.setScaleY(1.0f);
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
            i = 2131753050;
        } else {
            i = 2131754273;
        }
        String M0 = fg6.M0(i, null);
        TextView textView = this.w;
        textView.setText(M0);
        if (z) {
            i2 = 8;
        } else {
            i2 = 0;
        }
        textView.setVisibility(i2);
        gf0 gf0Var = this.n;
        gf0Var.c();
        gf0Var.setAnimatedEmojiDrawable(null);
        if (z) {
            v8c v8cVar = new v8c(getContext());
            v8cVar.b.setColor(svb.w0(svb.Di, this.b));
            gf0Var.setImageDrawable(v8cVar);
            this.r = v8cVar;
        } else {
            gf0Var.setImageResource(2131232496);
            this.r = null;
        }
        gf0Var.setScaleX(1.0f);
        gf0Var.setScaleY(1.0f);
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
        zn znVar = this.f;
        if (z3) {
            this.G = svb.Z5;
            SpannableStringBuilder spannableStringBuilder = this.I;
            if (spannableStringBuilder == null) {
                spannableStringBuilder = new SpannableStringBuilder("❤️");
                ro2 ro2Var = new ro2(2131231970, 0);
                ro2Var.I = 0.8f;
                ro2Var.J = 0.8f;
                ro2Var.H = 0.5f;
                ro2Var.r = -ul.M(3.0f);
                ro2Var.s = 0.0f;
                spannableStringBuilder.setSpan(ro2Var, 0, spannableStringBuilder.length(), 33);
                this.I = spannableStringBuilder;
            }
            znVar.t(spannableStringBuilder, z4, true);
        } else if (z2) {
            if (z) {
                i3 = svb.V8;
            } else {
                i3 = svb.U8;
            }
            this.G = i3;
            SpannableStringBuilder spannableStringBuilder2 = this.H;
            if (spannableStringBuilder2 == null) {
                spannableStringBuilder2 = new SpannableStringBuilder("@");
                ro2 ro2Var2 = new ro2(2131231971, 0);
                ro2Var2.I = 0.8f;
                ro2Var2.J = 0.8f;
                ro2Var2.H = 0.5f;
                ro2Var2.r = -ul.M(3.0f);
                ro2Var2.s = 0.0f;
                spannableStringBuilder2.setSpan(ro2Var2, 0, 1, 33);
                this.H = spannableStringBuilder2;
            }
            znVar.t(spannableStringBuilder2, z4, true);
        } else if (i > 0) {
            if (z) {
                i2 = svb.V8;
            } else {
                i2 = svb.U8;
            }
            this.G = i2;
            znVar.t(fg6.E(i, ','), z4, true);
        } else {
            this.G = svb.V8;
            znVar.t("", z4, true);
        }
        if (z4 && (this.J < i || ((!this.K && z2) || (!this.L && z3)))) {
            ValueAnimator valueAnimator = this.N;
            if (valueAnimator != null) {
                valueAnimator.cancel();
                this.N = null;
            }
            ValueAnimator ofFloat = ValueAnimator.ofFloat(0.0f, 1.0f);
            this.N = ofFloat;
            ofFloat.addUpdateListener(new a9c(this, (byte) 1));
            this.N.addListener(new tcb(this, (byte) 13));
            f10.o(2.0f, this.N);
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
        int M = ul.M(38.0f);
        TextView textView = this.w;
        of6 of6Var = new of6(M, textView);
        of6Var.e = 0.75f;
        spannableStringBuilder.setSpan(of6Var, 0, 1, 33);
        textView.setText(spannableStringBuilder);
        textView.setVisibility(0);
        gf0 gf0Var = this.n;
        gf0Var.c();
        gf0Var.setAnimatedEmojiDrawable(null);
        lf6 lf6Var = this.R;
        if (lf6Var == null) {
            nvb nvbVar = this.b;
            lf6 lf6Var2 = new lf6(nvbVar);
            this.R = lf6Var2;
            lf6Var2.j(38.0f);
            this.R.setCallback(gf0Var);
            int w0 = svb.w0(svb.z6, nvbVar);
            this.R.g(svb.r1(0.15f, w0), svb.r1(0.5f, w0), svb.r1(0.6f, w0), svb.r1(0.15f, w0));
            lf6Var = this.R;
            lf6Var.n = false;
        }
        gf0Var.setImageDrawable(lf6Var);
        gf0Var.setScaleX(1.0f);
        gf0Var.setScaleY(1.0f);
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
        long n = ai3.n(tL_forumTopic.from_id);
        if (n == this.O) {
            z2 = true;
        } else {
            z2 = false;
        }
        this.O = n;
        String k = ai3.k(uic.t0, n);
        TextView textView = this.w;
        textView.setText(k);
        textView.setVisibility(0);
        int i = (n > 0L ? 1 : (n == 0L ? 0 : -1));
        gf0 gf0Var = this.n;
        uc0 uc0Var = this.s;
        int i2 = this.a;
        if (i >= 0) {
            TLRPC.User X1 = qh7.s1(i2).X1(Long.valueOf(n));
            uc0Var.q(X1);
            gf0Var.g(X1, uc0Var);
        } else {
            TLRPC.Chat M0 = qh7.s1(i2).M0(Long.valueOf(-n));
            uc0Var.p(M0);
            gf0Var.g(M0, uc0Var);
        }
        gf0Var.setScaleX(1.0f);
        gf0Var.setScaleY(1.0f);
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
        int i = svb.z6;
        nvb nvbVar = this.b;
        int w0 = svb.w0(i, nvbVar);
        int w02 = svb.w0(svb.Di, nvbVar);
        if (this.P) {
            f = 1.0f;
        } else {
            f = this.V;
        }
        int f2 = qo2.f(f, w0, w02);
        this.S = true;
        this.U = f2;
        boolean z = this.Q;
        this.T = z;
        gf0 gf0Var = this.n;
        if (!z) {
            gf0Var.setColorFilter(null);
        } else {
            gf0Var.setColorFilter(new PorterDuffColorFilter(f2, PorterDuff.Mode.SRC_IN));
        }
        gf0Var.setEmojiColorFilter(new PorterDuffColorFilter(f2, PorterDuff.Mode.SRC_IN));
        gf0Var.invalidate();
    }

    public final void h() {
        int i;
        float f = 1.0f;
        float f2 = (1.0f - this.V) * (-ul.M(3.0f));
        ImageView imageView = this.x;
        imageView.setTranslationX(f2);
        if (this.V <= 0.0f) {
            i = 8;
        } else {
            i = 0;
        }
        imageView.setVisibility(i);
        int i2 = svb.z6;
        nvb nvbVar = this.b;
        int w0 = svb.w0(i2, nvbVar);
        int w02 = svb.w0(svb.Di, nvbVar);
        if (!this.P) {
            f = this.V;
        }
        this.w.setTextColor(qo2.f(f, w0, w02));
    }

    @Override
    public final void onMeasure(int i, int i2) {
        super.onMeasure(View.MeasureSpec.makeMeasureSpec(ul.M(64.0f), 1073741824), i2);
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
        ofFloat.addUpdateListener(new a9c(this, (byte) 0));
        this.a0.addListener(new m8a((byte) 11, this, z));
        this.a0.setInterpolator(n63.h);
        this.a0.setDuration(320L);
        this.a0.start();
    }

    @Override
    public final void updateColors() {
        float f;
        try {
            TextView textView = this.w;
            float f2 = 1.0f;
            nvb nvbVar = this.b;
            if (textView != null) {
                int w0 = svb.w0(svb.z6, nvbVar);
                int w02 = svb.w0(svb.Di, nvbVar);
                if (this.P) {
                    f = 1.0f;
                } else {
                    f = this.V;
                }
                textView.setTextColor(qo2.f(f, w0, w02));
            }
            gf0 gf0Var = this.n;
            if (gf0Var != null) {
                int w03 = svb.w0(svb.z6, nvbVar);
                int w04 = svb.w0(svb.Di, nvbVar);
                if (!this.P) {
                    f2 = this.V;
                }
                int f3 = qo2.f(f2, w03, w04);
                if (!this.S || f3 != this.U || this.Q != this.T) {
                    g();
                }
            }
            v8c v8cVar = this.r;
            if (v8cVar != null) {
                v8cVar.b.setColor(svb.w0(svb.Di, nvbVar));
                if (gf0Var != null) {
                    gf0Var.invalidate();
                }
            }
            if (this.R != null) {
                int w05 = svb.w0(svb.z6, nvbVar);
                this.R.g(svb.r1(0.15f, w05), svb.r1(0.5f, w05), svb.r1(0.6f, w05), svb.r1(0.15f, w05));
                this.R.n = false;
            }
        } catch (Exception e) {
            if4.g(e, true);
        }
    }
}
