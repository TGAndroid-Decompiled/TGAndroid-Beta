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
public final class qze extends FrameLayout implements rle {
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
    public uh6 U;
    public boolean V;
    public boolean W;
    public final int a;
    public int a0;
    public final ule b;
    public float b0;
    public uma c;
    public boolean c0;
    public final f7 d;
    public ValueAnimator d0;
    public final FrameLayout.LayoutParams e;
    public final uo f;
    public final v91 h;
    public final cg0 n;
    public jze r;
    public final sd0 s;
    public final TextView w;
    public final ImageView x;
    public boolean y;

    public qze(int i, ule uleVar, Context context) {
        super(context);
        this.H = false;
        this.I = false;
        this.J = yle.O8;
        this.P = 1.0f;
        this.R = 0L;
        this.S = false;
        this.T = false;
        this.a = i;
        this.b = uleVar;
        f7 f7Var = new f7(this, context);
        this.d = f7Var;
        f7Var.setWillNotDraw(false);
        f7Var.setOrientation(1);
        addView(f7Var, euh.d(-1, -1.0f, 119, 1.0f, 0.0f, 0.0f, 0.0f));
        u0i.a(f7Var);
        uo uoVar = new uo(false, false, false);
        this.f = uoVar;
        uoVar.w(nm.M(11.0f));
        uoVar.x(nm.o());
        uoVar.u(yle.u0(yle.Q8, uleVar));
        uoVar.N = nm.q.x;
        uoVar.b = 17;
        v91 v91Var = new v91(this, context, uleVar);
        this.h = v91Var;
        v91Var.setWillNotDraw(false);
        v91Var.setPadding(0, nm.M(4.0f), 0, 0);
        f7Var.addView(v91Var, euh.r(-1, -2, 17));
        cg0 cg0Var = new cg0(context);
        this.n = cg0Var;
        FrameLayout.LayoutParams e = euh.e(34, 34, 17);
        this.e = e;
        v91Var.addView(cg0Var, e);
        this.s = new sd0((ule) null);
        TextView textView = new TextView(context);
        this.w = textView;
        int u0 = yle.u0(yle.t6, uleVar);
        int i2 = yle.xi;
        textView.setTextColor(so2.f(this.b0, u0, yle.u0(i2, uleVar)));
        textView.setTextSize(1, 10.0f);
        textView.setGravity(17);
        textView.setTypeface(nm.o());
        textView.setMaxLines(3);
        textView.setEllipsize(TextUtils.TruncateAt.END);
        f7Var.addView(textView, euh.t(-1, -2, 17, 4, 0, 4, 0));
        f7Var.setPadding(0, 0, 0, nm.M(4.0f));
        ImageView imageView = new ImageView(context);
        this.x = imageView;
        ShapeDrawable Z = yle.Z(nm.M(2.33f), yle.u0(i2, uleVar));
        wme M = ane.M(i2);
        imageView.setBackground(Z);
        ane.j(imageView, Z, M, null, uleVar);
        addView(imageView, euh.d(6, -1.0f, 115, -3.0f, 3.0f, 0.0f, 3.0f));
        imageView.setTranslationX(-nm.M(3.0f));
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
        this.n.setRoundRadius(nm.M(f));
        if (z) {
            f2 = 7.0f;
        } else {
            f2 = 4.0f;
        }
        this.h.setPadding(0, nm.M(f2), 0, 0);
        if (z) {
            M = nm.M(28.0f);
        } else {
            M = nm.M(30.0f);
        }
        FrameLayout.LayoutParams layoutParams = this.e;
        layoutParams.width = M;
        if (z) {
            M2 = nm.M(28.0f);
        } else {
            M2 = nm.M(30.0f);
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
        cg0 cg0Var = this.n;
        if (i == 1) {
            this.T = true;
            cg0Var.c();
            cg0Var.setAnimatedEmojiDrawable(null);
            cg0Var.setImageResource(2131232159);
            cg0Var.setScaleX(0.66f);
            cg0Var.setScaleY(0.66f);
        } else if (tL_forumTopic.icon_emoji_id != 0) {
            cg0Var.c();
            cg0Var.setAnimatedEmojiDrawable(cn.m(t9f.w0, tL_forumTopic.icon_emoji_id, null, 3));
            cg0Var.setScaleX(1.0f);
            cg0Var.setScaleY(1.0f);
        } else {
            cg0Var.setAnimatedEmojiDrawable(null);
            cg0Var.setImageDrawable(lt4.e(tL_forumTopic));
            cg0Var.setScaleX(1.0f);
            cg0Var.setScaleY(1.0f);
        }
        setSelected(z);
        g();
        boolean t2 = mk7.w1(this.a).t2(j, tL_forumTopic.id, null);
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
        hashSet.add(Integer.valueOf(yle.t6));
    }

    public final void b(boolean z, boolean z2) {
        setLayout(z);
        this.T = true;
        this.S = true;
        String M0 = fj6.M0(2131747852, null);
        TextView textView = this.w;
        textView.setText(M0);
        textView.setVisibility(0);
        cg0 cg0Var = this.n;
        cg0Var.c();
        cg0Var.setAnimatedEmojiDrawable(null);
        cg0Var.setImageResource(2131231073);
        cg0Var.setScaleX(1.0f);
        cg0Var.setScaleY(1.0f);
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
        String M0 = fj6.M0(i, null);
        TextView textView = this.w;
        textView.setText(M0);
        if (z) {
            i2 = 8;
        } else {
            i2 = 0;
        }
        textView.setVisibility(i2);
        cg0 cg0Var = this.n;
        cg0Var.c();
        cg0Var.setAnimatedEmojiDrawable(null);
        if (z) {
            jze jzeVar = new jze(getContext());
            jzeVar.b.setColor(yle.u0(yle.xi, this.b));
            cg0Var.setImageDrawable(jzeVar);
            this.r = jzeVar;
        } else {
            cg0Var.setImageResource(2131232503);
            this.r = null;
        }
        cg0Var.setScaleX(1.0f);
        cg0Var.setScaleY(1.0f);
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
        uo uoVar = this.f;
        if (z3) {
            this.J = yle.T5;
            SpannableStringBuilder spannableStringBuilder = this.L;
            if (spannableStringBuilder == null) {
                spannableStringBuilder = new SpannableStringBuilder("❤️");
                to2 to2Var = new to2(2131231977, 0);
                to2Var.L = 0.8f;
                to2Var.M = 0.8f;
                to2Var.K = 0.5f;
                to2Var.r = -nm.M(3.0f);
                to2Var.s = 0.0f;
                spannableStringBuilder.setSpan(to2Var, 0, spannableStringBuilder.length(), 33);
                this.L = spannableStringBuilder;
            }
            uoVar.t(spannableStringBuilder, z4, true);
        } else if (z2) {
            if (z) {
                i3 = yle.P8;
            } else {
                i3 = yle.O8;
            }
            this.J = i3;
            SpannableStringBuilder spannableStringBuilder2 = this.K;
            if (spannableStringBuilder2 == null) {
                spannableStringBuilder2 = new SpannableStringBuilder("@");
                to2 to2Var2 = new to2(2131231978, 0);
                to2Var2.L = 0.8f;
                to2Var2.M = 0.8f;
                to2Var2.K = 0.5f;
                to2Var2.r = -nm.M(3.0f);
                to2Var2.s = 0.0f;
                spannableStringBuilder2.setSpan(to2Var2, 0, 1, 33);
                this.K = spannableStringBuilder2;
            }
            uoVar.t(spannableStringBuilder2, z4, true);
        } else if (i > 0) {
            if (z) {
                i2 = yle.P8;
            } else {
                i2 = yle.O8;
            }
            this.J = i2;
            uoVar.t(fj6.E(i, ','), z4, true);
        } else {
            this.J = yle.P8;
            uoVar.t("", z4, true);
        }
        if (z4 && (this.M < i || ((!this.N && z2) || (!this.O && z3)))) {
            ValueAnimator valueAnimator = this.Q;
            if (valueAnimator != null) {
                valueAnimator.cancel();
                this.Q = null;
            }
            ValueAnimator ofFloat = ValueAnimator.ofFloat(0.0f, 1.0f);
            this.Q = ofFloat;
            ofFloat.addUpdateListener(new oze(this, (byte) 1));
            this.Q.addListener(new eza(this, (byte) 21));
            h50.p(2.0f, this.Q);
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
        int M = nm.M(38.0f);
        TextView textView = this.w;
        xh6 xh6Var = new xh6(M, textView);
        xh6Var.e = 0.75f;
        spannableStringBuilder.setSpan(xh6Var, 0, 1, 33);
        textView.setText(spannableStringBuilder);
        textView.setVisibility(0);
        cg0 cg0Var = this.n;
        cg0Var.c();
        cg0Var.setAnimatedEmojiDrawable(null);
        uh6 uh6Var = this.U;
        if (uh6Var == null) {
            ule uleVar = this.b;
            uh6 uh6Var2 = new uh6(uleVar);
            this.U = uh6Var2;
            uh6Var2.j(38.0f);
            this.U.setCallback(cg0Var);
            int u0 = yle.u0(yle.t6, uleVar);
            this.U.g(yle.q1(0.15f, u0), yle.q1(0.5f, u0), yle.q1(0.6f, u0), yle.q1(0.15f, u0));
            uh6Var = this.U;
            uh6Var.n = false;
        }
        cg0Var.setImageDrawable(uh6Var);
        cg0Var.setScaleX(1.0f);
        cg0Var.setScaleY(1.0f);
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
        long n = gj3.n(tL_forumTopic.from_id);
        if (n == this.R) {
            z2 = true;
        } else {
            z2 = false;
        }
        this.R = n;
        String k = gj3.k(t9f.w0, n);
        TextView textView = this.w;
        textView.setText(k);
        textView.setVisibility(0);
        int i = (n > 0L ? 1 : (n == 0L ? 0 : -1));
        cg0 cg0Var = this.n;
        sd0 sd0Var = this.s;
        int i2 = this.a;
        if (i >= 0) {
            k2d b2 = mk7.w1(i2).b2(Long.valueOf(n));
            sd0Var.p(b2);
            cg0Var.g(b2, sd0Var);
        } else {
            bxb O0 = mk7.w1(i2).O0(Long.valueOf(-n));
            sd0Var.o(O0);
            cg0Var.g(O0, sd0Var);
        }
        cg0Var.setScaleX(1.0f);
        cg0Var.setScaleY(1.0f);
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
        int i = yle.t6;
        ule uleVar = this.b;
        int u0 = yle.u0(i, uleVar);
        int u02 = yle.u0(yle.xi, uleVar);
        if (this.S) {
            f = 1.0f;
        } else {
            f = this.b0;
        }
        int f2 = so2.f(f, u0, u02);
        this.V = true;
        this.a0 = f2;
        boolean z = this.T;
        this.W = z;
        cg0 cg0Var = this.n;
        if (!z) {
            cg0Var.setColorFilter(null);
        } else {
            cg0Var.setColorFilter(new PorterDuffColorFilter(f2, PorterDuff.Mode.SRC_IN));
        }
        cg0Var.setEmojiColorFilter(new PorterDuffColorFilter(f2, PorterDuff.Mode.SRC_IN));
        cg0Var.invalidate();
    }

    public final void h() {
        int i;
        float f = 1.0f;
        float f2 = (1.0f - this.b0) * (-nm.M(3.0f));
        ImageView imageView = this.x;
        imageView.setTranslationX(f2);
        if (this.b0 <= 0.0f) {
            i = 8;
        } else {
            i = 0;
        }
        imageView.setVisibility(i);
        int i2 = yle.t6;
        ule uleVar = this.b;
        int u0 = yle.u0(i2, uleVar);
        int u02 = yle.u0(yle.xi, uleVar);
        if (!this.S) {
            f = this.b0;
        }
        this.w.setTextColor(so2.f(f, u0, u02));
    }

    @Override
    public final void onMeasure(int i, int i2) {
        super.onMeasure(View.MeasureSpec.makeMeasureSpec(nm.M(64.0f), 1073741824), i2);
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
        ofFloat.addUpdateListener(new oze(this, (byte) 0));
        this.d0.addListener(new uqa(this, z, (byte) 9));
        this.d0.setInterpolator(i63.h);
        this.d0.setDuration(320L);
        this.d0.start();
    }

    @Override
    public final void updateColors() {
        float f;
        try {
            TextView textView = this.w;
            float f2 = 1.0f;
            ule uleVar = this.b;
            if (textView != null) {
                int u0 = yle.u0(yle.t6, uleVar);
                int u02 = yle.u0(yle.xi, uleVar);
                if (this.S) {
                    f = 1.0f;
                } else {
                    f = this.b0;
                }
                textView.setTextColor(so2.f(f, u0, u02));
            }
            cg0 cg0Var = this.n;
            if (cg0Var != null) {
                int u03 = yle.u0(yle.t6, uleVar);
                int u04 = yle.u0(yle.xi, uleVar);
                if (!this.S) {
                    f2 = this.b0;
                }
                int f3 = so2.f(f2, u03, u04);
                if (!this.V || f3 != this.a0 || this.T != this.W) {
                    g();
                }
            }
            jze jzeVar = this.r;
            if (jzeVar != null) {
                jzeVar.b.setColor(yle.u0(yle.xi, uleVar));
                if (cg0Var != null) {
                    cg0Var.invalidate();
                }
            }
            if (this.U != null) {
                int u05 = yle.u0(yle.t6, uleVar);
                this.U.g(yle.q1(0.15f, u05), yle.q1(0.5f, u05), yle.q1(0.6f, u05), yle.q1(0.15f, u05));
                this.U.n = false;
            }
        } catch (Exception e) {
            ug4.g(e, true);
        }
    }
}
