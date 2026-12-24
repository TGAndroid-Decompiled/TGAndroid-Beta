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
public final class hmc extends FrameLayout implements e8c {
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
    public do6 U;
    public boolean V;
    public boolean W;
    public final int a;
    public int a0;
    public final h8c b;
    public float b0;
    public rva c;
    public boolean c0;
    public final h7 d;
    public ValueAnimator d0;
    public final FrameLayout.LayoutParams e;
    public final jp f;
    public final fb1 h;
    public final yg0 n;
    public amc r;
    public final le0 s;
    public final TextView w;
    public final ImageView x;
    public boolean y;

    public hmc(int i, h8c h8cVar, Context context) {
        super(context);
        this.H = false;
        this.I = false;
        this.J = l8c.O8;
        this.P = 1.0f;
        this.R = 0L;
        this.S = false;
        this.T = false;
        this.a = i;
        this.b = h8cVar;
        h7 h7Var = new h7(this, context);
        this.d = h7Var;
        h7Var.setWillNotDraw(false);
        h7Var.setOrientation(1);
        addView(h7Var, mgf.d(-1, -1.0f, 119, 1.0f, 0.0f, 0.0f, 0.0f));
        anf.a(h7Var);
        jp jpVar = new jp(false, false, false);
        this.f = jpVar;
        jpVar.w(cn.M(11.0f));
        jpVar.x(cn.o());
        jpVar.u(l8c.u0(l8c.Q8, h8cVar));
        jpVar.N = cn.q.x;
        jpVar.b = 17;
        fb1 fb1Var = new fb1(this, context, h8cVar);
        this.h = fb1Var;
        fb1Var.setWillNotDraw(false);
        fb1Var.setPadding(0, cn.M(4.0f), 0, 0);
        h7Var.addView(fb1Var, mgf.r(-1, -2, 17));
        yg0 yg0Var = new yg0(context);
        this.n = yg0Var;
        FrameLayout.LayoutParams e = mgf.e(34, 34, 17);
        this.e = e;
        fb1Var.addView(yg0Var, e);
        this.s = new le0((h8c) null);
        TextView textView = new TextView(context);
        this.w = textView;
        int u0 = l8c.u0(l8c.t6, h8cVar);
        int i2 = l8c.xi;
        textView.setTextColor(or2.f(this.b0, u0, l8c.u0(i2, h8cVar)));
        textView.setTextSize(1, 10.0f);
        textView.setGravity(17);
        textView.setTypeface(cn.o());
        textView.setMaxLines(3);
        textView.setEllipsize(TextUtils.TruncateAt.END);
        h7Var.addView(textView, mgf.t(-1, -2, 17, 4, 0, 4, 0));
        h7Var.setPadding(0, 0, 0, cn.M(4.0f));
        ImageView imageView = new ImageView(context);
        this.x = imageView;
        ShapeDrawable Z = l8c.Z(cn.M(2.33f), l8c.u0(i2, h8cVar));
        j9c M = n9c.M(i2);
        imageView.setBackground(Z);
        n9c.j(imageView, Z, M, null, h8cVar);
        addView(imageView, mgf.d(6, -1.0f, 115, -3.0f, 3.0f, 0.0f, 3.0f));
        imageView.setTranslationX(-cn.M(3.0f));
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
        this.n.setRoundRadius(cn.M(f));
        if (z) {
            f2 = 7.0f;
        } else {
            f2 = 4.0f;
        }
        this.h.setPadding(0, cn.M(f2), 0, 0);
        if (z) {
            M = cn.M(28.0f);
        } else {
            M = cn.M(30.0f);
        }
        FrameLayout.LayoutParams layoutParams = this.e;
        layoutParams.width = M;
        if (z) {
            M2 = cn.M(28.0f);
        } else {
            M2 = cn.M(30.0f);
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
        yg0 yg0Var = this.n;
        if (i == 1) {
            this.T = true;
            yg0Var.c();
            yg0Var.setAnimatedEmojiDrawable(null);
            yg0Var.setImageResource(2131232159);
            yg0Var.setScaleX(0.66f);
            yg0Var.setScaleY(0.66f);
        } else if (tL_forumTopic.icon_emoji_id != 0) {
            yg0Var.c();
            yg0Var.setAnimatedEmojiDrawable(rn.m(hwc.w0, tL_forumTopic.icon_emoji_id, null, 3));
            yg0Var.setScaleX(1.0f);
            yg0Var.setScaleY(1.0f);
        } else {
            yg0Var.setAnimatedEmojiDrawable(null);
            yg0Var.setImageDrawable(px4.e(tL_forumTopic));
            yg0Var.setScaleX(1.0f);
            yg0Var.setScaleY(1.0f);
        }
        setSelected(z);
        g();
        boolean s2 = pq7.v1(this.a).s2(j, tL_forumTopic.id, null);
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
        d(i2, s2, z3, z4, z2);
        boolean z5 = tL_forumTopic.pinned;
        if (this.I != z5) {
            this.I = z5;
        }
        h();
    }

    @Override
    public final void addColorKeys(HashSet hashSet) {
        hashSet.add(Integer.valueOf(l8c.t6));
    }

    public final void b(boolean z, boolean z2) {
        setLayout(z);
        this.T = true;
        this.S = true;
        String M0 = xo6.M0(2131747882, null);
        TextView textView = this.w;
        textView.setText(M0);
        textView.setVisibility(0);
        yg0 yg0Var = this.n;
        yg0Var.c();
        yg0Var.setAnimatedEmojiDrawable(null);
        yg0Var.setImageResource(2131231073);
        yg0Var.setScaleX(1.0f);
        yg0Var.setScaleY(1.0f);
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
        String M0 = xo6.M0(i, null);
        TextView textView = this.w;
        textView.setText(M0);
        if (z) {
            i2 = 8;
        } else {
            i2 = 0;
        }
        textView.setVisibility(i2);
        yg0 yg0Var = this.n;
        yg0Var.c();
        yg0Var.setAnimatedEmojiDrawable(null);
        if (z) {
            amc amcVar = new amc(getContext());
            amcVar.b.setColor(l8c.u0(l8c.xi, this.b));
            yg0Var.setImageDrawable(amcVar);
            this.r = amcVar;
        } else {
            yg0Var.setImageResource(2131232503);
            this.r = null;
        }
        yg0Var.setScaleX(1.0f);
        yg0Var.setScaleY(1.0f);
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
        jp jpVar = this.f;
        if (z3) {
            this.J = l8c.T5;
            SpannableStringBuilder spannableStringBuilder = this.L;
            if (spannableStringBuilder == null) {
                spannableStringBuilder = new SpannableStringBuilder("❤️");
                pr2 pr2Var = new pr2(2131231977, 0);
                pr2Var.L = 0.8f;
                pr2Var.M = 0.8f;
                pr2Var.K = 0.5f;
                pr2Var.r = -cn.M(3.0f);
                pr2Var.s = 0.0f;
                spannableStringBuilder.setSpan(pr2Var, 0, spannableStringBuilder.length(), 33);
                this.L = spannableStringBuilder;
            }
            jpVar.t(spannableStringBuilder, z4, true);
        } else if (z2) {
            if (z) {
                i3 = l8c.P8;
            } else {
                i3 = l8c.O8;
            }
            this.J = i3;
            SpannableStringBuilder spannableStringBuilder2 = this.K;
            if (spannableStringBuilder2 == null) {
                spannableStringBuilder2 = new SpannableStringBuilder("@");
                pr2 pr2Var2 = new pr2(2131231978, 0);
                pr2Var2.L = 0.8f;
                pr2Var2.M = 0.8f;
                pr2Var2.K = 0.5f;
                pr2Var2.r = -cn.M(3.0f);
                pr2Var2.s = 0.0f;
                spannableStringBuilder2.setSpan(pr2Var2, 0, 1, 33);
                this.K = spannableStringBuilder2;
            }
            jpVar.t(spannableStringBuilder2, z4, true);
        } else if (i > 0) {
            if (z) {
                i2 = l8c.P8;
            } else {
                i2 = l8c.O8;
            }
            this.J = i2;
            jpVar.t(xo6.E(i, ','), z4, true);
        } else {
            this.J = l8c.P8;
            jpVar.t("", z4, true);
        }
        if (z4 && (this.M < i || ((!this.N && z2) || (!this.O && z3)))) {
            ValueAnimator valueAnimator = this.Q;
            if (valueAnimator != null) {
                valueAnimator.cancel();
                this.Q = null;
            }
            ValueAnimator ofFloat = ValueAnimator.ofFloat(0.0f, 1.0f);
            this.Q = ofFloat;
            ofFloat.addUpdateListener(new fmc(this, (byte) 1));
            this.Q.addListener(new qib(this, (byte) 19));
            y50.p(2.0f, this.Q);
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
        int M = cn.M(38.0f);
        TextView textView = this.w;
        go6 go6Var = new go6(M, textView);
        go6Var.e = 0.75f;
        spannableStringBuilder.setSpan(go6Var, 0, 1, 33);
        textView.setText(spannableStringBuilder);
        textView.setVisibility(0);
        yg0 yg0Var = this.n;
        yg0Var.c();
        yg0Var.setAnimatedEmojiDrawable(null);
        do6 do6Var = this.U;
        if (do6Var == null) {
            h8c h8cVar = this.b;
            do6 do6Var2 = new do6(h8cVar);
            this.U = do6Var2;
            do6Var2.k(38.0f);
            this.U.setCallback(yg0Var);
            int u0 = l8c.u0(l8c.t6, h8cVar);
            this.U.h(l8c.q1(0.15f, u0), l8c.q1(0.5f, u0), l8c.q1(0.6f, u0), l8c.q1(0.15f, u0));
            do6Var = this.U;
            do6Var.n = false;
        }
        yg0Var.setImageDrawable(do6Var);
        yg0Var.setScaleX(1.0f);
        yg0Var.setScaleY(1.0f);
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
        long n = km3.n(tL_forumTopic.from_id);
        if (n == this.R) {
            z2 = true;
        } else {
            z2 = false;
        }
        this.R = n;
        String k = km3.k(hwc.w0, n);
        TextView textView = this.w;
        textView.setText(k);
        textView.setVisibility(0);
        int i = (n > 0L ? 1 : (n == 0L ? 0 : -1));
        yg0 yg0Var = this.n;
        le0 le0Var = this.s;
        int i2 = this.a;
        if (i >= 0) {
            TLRPC.User a2 = pq7.v1(i2).a2(Long.valueOf(n));
            le0Var.q(a2);
            yg0Var.g(a2, le0Var);
        } else {
            TLRPC.Chat N0 = pq7.v1(i2).N0(Long.valueOf(-n));
            le0Var.p(N0);
            yg0Var.g(N0, le0Var);
        }
        yg0Var.setScaleX(1.0f);
        yg0Var.setScaleY(1.0f);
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
        int i = l8c.t6;
        h8c h8cVar = this.b;
        int u0 = l8c.u0(i, h8cVar);
        int u02 = l8c.u0(l8c.xi, h8cVar);
        if (this.S) {
            f = 1.0f;
        } else {
            f = this.b0;
        }
        int f2 = or2.f(f, u0, u02);
        this.V = true;
        this.a0 = f2;
        boolean z = this.T;
        this.W = z;
        yg0 yg0Var = this.n;
        if (!z) {
            yg0Var.setColorFilter(null);
        } else {
            yg0Var.setColorFilter(new PorterDuffColorFilter(f2, PorterDuff.Mode.SRC_IN));
        }
        yg0Var.setEmojiColorFilter(new PorterDuffColorFilter(f2, PorterDuff.Mode.SRC_IN));
        yg0Var.invalidate();
    }

    public final void h() {
        int i;
        float f = 1.0f;
        float f2 = (1.0f - this.b0) * (-cn.M(3.0f));
        ImageView imageView = this.x;
        imageView.setTranslationX(f2);
        if (this.b0 <= 0.0f) {
            i = 8;
        } else {
            i = 0;
        }
        imageView.setVisibility(i);
        int i2 = l8c.t6;
        h8c h8cVar = this.b;
        int u0 = l8c.u0(i2, h8cVar);
        int u02 = l8c.u0(l8c.xi, h8cVar);
        if (!this.S) {
            f = this.b0;
        }
        this.w.setTextColor(or2.f(f, u0, u02));
    }

    @Override
    public final void onMeasure(int i, int i2) {
        super.onMeasure(View.MeasureSpec.makeMeasureSpec(cn.M(64.0f), 1073741824), i2);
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
        ofFloat.addUpdateListener(new fmc(this, (byte) 0));
        this.d0.addListener(new kua((byte) 10, this, z));
        this.d0.setInterpolator(m93.h);
        this.d0.setDuration(320L);
        this.d0.start();
    }

    @Override
    public final void updateColors() {
        float f;
        try {
            TextView textView = this.w;
            float f2 = 1.0f;
            h8c h8cVar = this.b;
            if (textView != null) {
                int u0 = l8c.u0(l8c.t6, h8cVar);
                int u02 = l8c.u0(l8c.xi, h8cVar);
                if (this.S) {
                    f = 1.0f;
                } else {
                    f = this.b0;
                }
                textView.setTextColor(or2.f(f, u0, u02));
            }
            yg0 yg0Var = this.n;
            if (yg0Var != null) {
                int u03 = l8c.u0(l8c.t6, h8cVar);
                int u04 = l8c.u0(l8c.xi, h8cVar);
                if (!this.S) {
                    f2 = this.b0;
                }
                int f3 = or2.f(f2, u03, u04);
                if (!this.V || f3 != this.a0 || this.T != this.W) {
                    g();
                }
            }
            amc amcVar = this.r;
            if (amcVar != null) {
                amcVar.b.setColor(l8c.u0(l8c.xi, h8cVar));
                if (yg0Var != null) {
                    yg0Var.invalidate();
                }
            }
            if (this.U != null) {
                int u05 = l8c.u0(l8c.t6, h8cVar);
                this.U.h(l8c.q1(0.15f, u05), l8c.q1(0.5f, u05), l8c.q1(0.6f, u05), l8c.q1(0.15f, u05));
                this.U.n = false;
            }
        } catch (Exception e) {
            tk4.g(e, true);
        }
    }
}
