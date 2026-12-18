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
public final class dkc extends FrameLayout implements c6c {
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
    public um6 U;
    public boolean V;
    public boolean W;
    public final int a;
    public int a0;
    public final f6c b;
    public float b0;
    public bua c;
    public boolean c0;
    public final h7 d;
    public ValueAnimator d0;
    public final FrameLayout.LayoutParams e;
    public final jo f;
    public final ga1 h;
    public final xf0 n;
    public wjc r;
    public final ld0 s;
    public final TextView w;
    public final ImageView x;
    public boolean y;

    public dkc(int i, f6c f6cVar, Context context) {
        super(context);
        this.H = false;
        this.I = false;
        this.J = j6c.O8;
        this.P = 1.0f;
        this.R = 0L;
        this.S = false;
        this.T = false;
        this.a = i;
        this.b = f6cVar;
        h7 h7Var = new h7(this, context);
        this.d = h7Var;
        h7Var.setWillNotDraw(false);
        h7Var.setOrientation(1);
        addView(h7Var, zdf.d(-1, -1.0f, 119, 1.0f, 0.0f, 0.0f, 0.0f));
        nkf.a(h7Var);
        jo joVar = new jo(false, false, false);
        this.f = joVar;
        joVar.w(cm.M(11.0f));
        joVar.x(cm.o());
        joVar.u(j6c.u0(j6c.Q8, f6cVar));
        joVar.N = cm.q.x;
        joVar.b = 17;
        ga1 ga1Var = new ga1(this, context, f6cVar);
        this.h = ga1Var;
        ga1Var.setWillNotDraw(false);
        ga1Var.setPadding(0, cm.M(4.0f), 0, 0);
        h7Var.addView(ga1Var, zdf.r(-1, -2, 17));
        xf0 xf0Var = new xf0(context);
        this.n = xf0Var;
        FrameLayout.LayoutParams e = zdf.e(34, 34, 17);
        this.e = e;
        ga1Var.addView(xf0Var, e);
        this.s = new ld0((f6c) null);
        TextView textView = new TextView(context);
        this.w = textView;
        int u0 = j6c.u0(j6c.t6, f6cVar);
        int i2 = j6c.xi;
        textView.setTextColor(lq2.f(this.b0, u0, j6c.u0(i2, f6cVar)));
        textView.setTextSize(1, 10.0f);
        textView.setGravity(17);
        textView.setTypeface(cm.o());
        textView.setMaxLines(3);
        textView.setEllipsize(TextUtils.TruncateAt.END);
        h7Var.addView(textView, zdf.t(-1, -2, 17, 4, 0, 4, 0));
        h7Var.setPadding(0, 0, 0, cm.M(4.0f));
        ImageView imageView = new ImageView(context);
        this.x = imageView;
        ShapeDrawable Y = j6c.Y(cm.M(2.33f), j6c.u0(i2, f6cVar));
        i7c M = m7c.M(i2);
        imageView.setBackground(Y);
        m7c.j(imageView, Y, M, null, f6cVar);
        addView(imageView, zdf.d(6, -1.0f, 115, -3.0f, 3.0f, 0.0f, 3.0f));
        imageView.setTranslationX(-cm.M(3.0f));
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
        this.n.setRoundRadius(cm.M(f));
        if (z) {
            f2 = 7.0f;
        } else {
            f2 = 4.0f;
        }
        this.h.setPadding(0, cm.M(f2), 0, 0);
        if (z) {
            M = cm.M(28.0f);
        } else {
            M = cm.M(30.0f);
        }
        FrameLayout.LayoutParams layoutParams = this.e;
        layoutParams.width = M;
        if (z) {
            M2 = cm.M(28.0f);
        } else {
            M2 = cm.M(30.0f);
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
        xf0 xf0Var = this.n;
        if (i == 1) {
            this.T = true;
            xf0Var.c();
            xf0Var.setAnimatedEmojiDrawable(null);
            xf0Var.setImageResource(2131232158);
            xf0Var.setScaleX(0.66f);
            xf0Var.setScaleY(0.66f);
        } else if (tL_forumTopic.icon_emoji_id != 0) {
            xf0Var.c();
            xf0Var.setAnimatedEmojiDrawable(rm.m(ztc.w0, tL_forumTopic.icon_emoji_id, null, 3));
            xf0Var.setScaleX(1.0f);
            xf0Var.setScaleY(1.0f);
        } else {
            xf0Var.setAnimatedEmojiDrawable(null);
            xf0Var.setImageDrawable(lw4.e(tL_forumTopic));
            xf0Var.setScaleX(1.0f);
            xf0Var.setScaleY(1.0f);
        }
        setSelected(z);
        g();
        boolean p2 = ep7.s1(this.a).p2(j, tL_forumTopic.id, null);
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
        if (this.I != z5) {
            this.I = z5;
        }
        h();
    }

    @Override
    public final void addColorKeys(HashSet hashSet) {
        hashSet.add(Integer.valueOf(j6c.t6));
    }

    public final void b(boolean z, boolean z2) {
        setLayout(z);
        this.T = true;
        this.S = true;
        String M0 = on6.M0(2131747926, null);
        TextView textView = this.w;
        textView.setText(M0);
        textView.setVisibility(0);
        xf0 xf0Var = this.n;
        xf0Var.c();
        xf0Var.setAnimatedEmojiDrawable(null);
        xf0Var.setImageResource(2131231072);
        xf0Var.setScaleX(1.0f);
        xf0Var.setScaleY(1.0f);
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
            i = 2131753051;
        } else {
            i = 2131754273;
        }
        String M0 = on6.M0(i, null);
        TextView textView = this.w;
        textView.setText(M0);
        if (z) {
            i2 = 8;
        } else {
            i2 = 0;
        }
        textView.setVisibility(i2);
        xf0 xf0Var = this.n;
        xf0Var.c();
        xf0Var.setAnimatedEmojiDrawable(null);
        if (z) {
            wjc wjcVar = new wjc(getContext());
            wjcVar.b.setColor(j6c.u0(j6c.xi, this.b));
            xf0Var.setImageDrawable(wjcVar);
            this.r = wjcVar;
        } else {
            xf0Var.setImageResource(2131232502);
            this.r = null;
        }
        xf0Var.setScaleX(1.0f);
        xf0Var.setScaleY(1.0f);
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
        jo joVar = this.f;
        if (z3) {
            this.J = j6c.T5;
            SpannableStringBuilder spannableStringBuilder = this.L;
            if (spannableStringBuilder == null) {
                spannableStringBuilder = new SpannableStringBuilder("❤️");
                mq2 mq2Var = new mq2(2131231976, 0);
                mq2Var.L = 0.8f;
                mq2Var.M = 0.8f;
                mq2Var.K = 0.5f;
                mq2Var.r = -cm.M(3.0f);
                mq2Var.s = 0.0f;
                spannableStringBuilder.setSpan(mq2Var, 0, spannableStringBuilder.length(), 33);
                this.L = spannableStringBuilder;
            }
            joVar.t(spannableStringBuilder, z4, true);
        } else if (z2) {
            if (z) {
                i3 = j6c.P8;
            } else {
                i3 = j6c.O8;
            }
            this.J = i3;
            SpannableStringBuilder spannableStringBuilder2 = this.K;
            if (spannableStringBuilder2 == null) {
                spannableStringBuilder2 = new SpannableStringBuilder("@");
                mq2 mq2Var2 = new mq2(2131231977, 0);
                mq2Var2.L = 0.8f;
                mq2Var2.M = 0.8f;
                mq2Var2.K = 0.5f;
                mq2Var2.r = -cm.M(3.0f);
                mq2Var2.s = 0.0f;
                spannableStringBuilder2.setSpan(mq2Var2, 0, 1, 33);
                this.K = spannableStringBuilder2;
            }
            joVar.t(spannableStringBuilder2, z4, true);
        } else if (i > 0) {
            if (z) {
                i2 = j6c.P8;
            } else {
                i2 = j6c.O8;
            }
            this.J = i2;
            joVar.t(on6.E(i, ','), z4, true);
        } else {
            this.J = j6c.P8;
            joVar.t("", z4, true);
        }
        if (z4 && (this.M < i || ((!this.N && z2) || (!this.O && z3)))) {
            ValueAnimator valueAnimator = this.Q;
            if (valueAnimator != null) {
                valueAnimator.cancel();
                this.Q = null;
            }
            ValueAnimator ofFloat = ValueAnimator.ofFloat(0.0f, 1.0f);
            this.Q = ofFloat;
            ofFloat.addUpdateListener(new bkc(this, (byte) 1));
            this.Q.addListener(new ckb(this, (byte) 17));
            y40.p(2.0f, this.Q);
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
        int M = cm.M(38.0f);
        TextView textView = this.w;
        xm6 xm6Var = new xm6(M, textView);
        xm6Var.e = 0.75f;
        spannableStringBuilder.setSpan(xm6Var, 0, 1, 33);
        textView.setText(spannableStringBuilder);
        textView.setVisibility(0);
        xf0 xf0Var = this.n;
        xf0Var.c();
        xf0Var.setAnimatedEmojiDrawable(null);
        um6 um6Var = this.U;
        if (um6Var == null) {
            f6c f6cVar = this.b;
            um6 um6Var2 = new um6(f6cVar);
            this.U = um6Var2;
            um6Var2.k(38.0f);
            this.U.setCallback(xf0Var);
            int u0 = j6c.u0(j6c.t6, f6cVar);
            this.U.h(j6c.p1(0.15f, u0), j6c.p1(0.5f, u0), j6c.p1(0.6f, u0), j6c.p1(0.15f, u0));
            um6Var = this.U;
            um6Var.n = false;
        }
        xf0Var.setImageDrawable(um6Var);
        xf0Var.setScaleX(1.0f);
        xf0Var.setScaleY(1.0f);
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
        long n = gl3.n(tL_forumTopic.from_id);
        if (n == this.R) {
            z2 = true;
        } else {
            z2 = false;
        }
        this.R = n;
        String k = gl3.k(ztc.w0, n);
        TextView textView = this.w;
        textView.setText(k);
        textView.setVisibility(0);
        int i = (n > 0L ? 1 : (n == 0L ? 0 : -1));
        xf0 xf0Var = this.n;
        ld0 ld0Var = this.s;
        int i2 = this.a;
        if (i >= 0) {
            TLRPC.User X1 = ep7.s1(i2).X1(Long.valueOf(n));
            ld0Var.q(X1);
            xf0Var.g(X1, ld0Var);
        } else {
            TLRPC.Chat M0 = ep7.s1(i2).M0(Long.valueOf(-n));
            ld0Var.p(M0);
            xf0Var.g(M0, ld0Var);
        }
        xf0Var.setScaleX(1.0f);
        xf0Var.setScaleY(1.0f);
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
        int i = j6c.t6;
        f6c f6cVar = this.b;
        int u0 = j6c.u0(i, f6cVar);
        int u02 = j6c.u0(j6c.xi, f6cVar);
        if (this.S) {
            f = 1.0f;
        } else {
            f = this.b0;
        }
        int f2 = lq2.f(f, u0, u02);
        this.V = true;
        this.a0 = f2;
        boolean z = this.T;
        this.W = z;
        xf0 xf0Var = this.n;
        if (!z) {
            xf0Var.setColorFilter(null);
        } else {
            xf0Var.setColorFilter(new PorterDuffColorFilter(f2, PorterDuff.Mode.SRC_IN));
        }
        xf0Var.setEmojiColorFilter(new PorterDuffColorFilter(f2, PorterDuff.Mode.SRC_IN));
        xf0Var.invalidate();
    }

    public final void h() {
        int i;
        float f = 1.0f;
        float f2 = (1.0f - this.b0) * (-cm.M(3.0f));
        ImageView imageView = this.x;
        imageView.setTranslationX(f2);
        if (this.b0 <= 0.0f) {
            i = 8;
        } else {
            i = 0;
        }
        imageView.setVisibility(i);
        int i2 = j6c.t6;
        f6c f6cVar = this.b;
        int u0 = j6c.u0(i2, f6cVar);
        int u02 = j6c.u0(j6c.xi, f6cVar);
        if (!this.S) {
            f = this.b0;
        }
        this.w.setTextColor(lq2.f(f, u0, u02));
    }

    @Override
    public final void onMeasure(int i, int i2) {
        super.onMeasure(View.MeasureSpec.makeMeasureSpec(cm.M(64.0f), 1073741824), i2);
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
        ofFloat.addUpdateListener(new bkc(this, (byte) 0));
        this.d0.addListener(new tsa((byte) 10, this, z));
        this.d0.setInterpolator(i83.h);
        this.d0.setDuration(320L);
        this.d0.start();
    }

    @Override
    public final void updateColors() {
        float f;
        try {
            TextView textView = this.w;
            float f2 = 1.0f;
            f6c f6cVar = this.b;
            if (textView != null) {
                int u0 = j6c.u0(j6c.t6, f6cVar);
                int u02 = j6c.u0(j6c.xi, f6cVar);
                if (this.S) {
                    f = 1.0f;
                } else {
                    f = this.b0;
                }
                textView.setTextColor(lq2.f(f, u0, u02));
            }
            xf0 xf0Var = this.n;
            if (xf0Var != null) {
                int u03 = j6c.u0(j6c.t6, f6cVar);
                int u04 = j6c.u0(j6c.xi, f6cVar);
                if (!this.S) {
                    f2 = this.b0;
                }
                int f3 = lq2.f(f2, u03, u04);
                if (!this.V || f3 != this.a0 || this.T != this.W) {
                    g();
                }
            }
            wjc wjcVar = this.r;
            if (wjcVar != null) {
                wjcVar.b.setColor(j6c.u0(j6c.xi, f6cVar));
                if (xf0Var != null) {
                    xf0Var.invalidate();
                }
            }
            if (this.U != null) {
                int u05 = j6c.u0(j6c.t6, f6cVar);
                this.U.h(j6c.p1(0.15f, u05), j6c.p1(0.5f, u05), j6c.p1(0.6f, u05), j6c.p1(0.15f, u05));
                this.U.n = false;
            }
        } catch (Exception e) {
            pj4.g(e, true);
        }
    }
}
