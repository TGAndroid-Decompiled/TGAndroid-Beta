package defpackage;

import android.animation.ValueAnimator;
import android.content.Context;
import android.graphics.Canvas;
import android.text.SpannableStringBuilder;
import android.text.TextUtils;
import android.view.View;
import android.widget.FrameLayout;
import android.widget.ImageView;
import java.util.HashSet;
import org.telegram.tgnet.TLObject;
import org.telegram.tgnet.TLRPC;
public final class fec extends FrameLayout implements h0c {
    public boolean E;
    public pd0 F;
    public float G;
    public boolean H;
    public ValueAnimator I;
    public int J;
    public int K;
    public ValueAnimator L;
    public int M;
    public final int a;
    public final k0c b;
    public boa c;
    public final ud6 d;
    public final io e;
    public final es1 f;
    public final ImageView h;
    public boolean n;
    public final gn r;
    public boolean s;
    public int w;
    public long x;
    public boolean y;

    public fec(int i, k0c k0cVar, Context context) {
        super(context);
        this.r = new gn(360L, this, a73.h);
        this.s = false;
        this.y = false;
        this.E = false;
        this.J = p0c.O8;
        this.M = 0;
        this.a = i;
        this.b = k0cVar;
        setClipChildren(false);
        setClipToPadding(false);
        ud6 ud6Var = new ud6(context, k0cVar);
        this.d = ud6Var;
        ud6Var.setTextSize(1, 14.0f);
        ud6Var.setTypeface(bm.o());
        addView(ud6Var, o6f.d(-2, -2.0f, 19, 11.0f, 0.0f, 11.0f, 0.0f));
        cdf.a(ud6Var);
        ImageView imageView = new ImageView(context);
        this.h = imageView;
        addView(imageView, o6f.e(34, 34, 17));
        io ioVar = new io(false, false, false);
        this.e = ioVar;
        ioVar.w(bm.M(11.0f));
        ioVar.x(bm.o());
        ioVar.N = bm.q.x;
        ioVar.b = 17;
        es1 es1Var = new es1(this, context, k0cVar);
        this.f = es1Var;
        addView(es1Var, o6f.d(-2, -2.0f, 21, 4.66f, 0.0f, 11.0f, 0.0f));
        cdf.a(es1Var);
        h();
    }

    private int getMeasuringWidth() {
        int i;
        io ioVar = this.e;
        int max = (int) Math.max(bm.M(16.66f), ioVar.d + bm.M(10.0f));
        int measuredWidth = this.d.getMeasuredWidth() + bm.M(11.0f);
        if (ioVar.d > 0.0f) {
            i = bm.M(4.66f) + max;
        } else {
            i = 0;
        }
        return bm.M(11.0f) + measuredWidth + i + this.M;
    }

    public int getTextColor() {
        float f;
        int i = p0c.t6;
        k0c k0cVar = this.b;
        int u0 = p0c.u0(i, k0cVar);
        int u02 = p0c.u0(p0c.xi, k0cVar);
        if (this.y) {
            f = 1.0f;
        } else {
            f = this.G;
        }
        return fp2.f(f, u0, u02);
    }

    private void setLayout(boolean z) {
        if (this.E == z) {
            return;
        }
        this.E = z;
    }

    @Override
    public final void addColorKeys(HashSet hashSet) {
        hashSet.add(Integer.valueOf(p0c.t6));
        hashSet.add(Integer.valueOf(p0c.xi));
    }

    public final void b(long j, TLRPC.TL_forumTopic tL_forumTopic, boolean z) {
        boolean z2;
        String str;
        setLayout(false);
        long j2 = this.x;
        long j3 = tL_forumTopic.id;
        if (j2 == j3) {
            z2 = true;
        } else {
            z2 = false;
        }
        this.x = j3;
        this.h.setVisibility(8);
        ud6 ud6Var = this.d;
        ud6Var.setVisibility(0);
        SpannableStringBuilder spannableStringBuilder = new SpannableStringBuilder();
        if (tL_forumTopic.id == 1) {
            spannableStringBuilder.append((CharSequence) "#");
            if (tL_forumTopic.hidden) {
                str = "\u200b";
            } else {
                str = " ";
            }
            spannableStringBuilder.append((CharSequence) str);
            gp2 gp2Var = new gp2(2131232158, 0);
            gp2Var.I = 0.66f;
            gp2Var.J = 0.66f;
            spannableStringBuilder.setSpan(gp2Var, 0, 1, 18);
        } else if (tL_forumTopic.icon_emoji_id != 0) {
            spannableStringBuilder.append((CharSequence) "x ");
            spannableStringBuilder.setSpan(new bn(tL_forumTopic.icon_emoji_id, ud6Var.getPaint().getFontMetricsInt()), 0, 1, 33);
        }
        if (!tL_forumTopic.hidden) {
            spannableStringBuilder.append((CharSequence) tL_forumTopic.title);
        }
        ud6Var.setText(spannableStringBuilder);
        setSelected(z);
        h();
        e(tL_forumTopic.unread_count, pk7.u1(this.a).r2(j, this.x, null), z2);
        boolean z3 = tL_forumTopic.pinned;
        if (this.s != z3) {
            this.s = z3;
        }
    }

    public final void c() {
        setLayout(false);
        this.x = 0L;
        this.y = true;
        this.h.setVisibility(8);
        ud6 ud6Var = this.d;
        ud6Var.setVisibility(0);
        SpannableStringBuilder spannableStringBuilder = new SpannableStringBuilder("e\u200b");
        spannableStringBuilder.setSpan(new gp2(2131231916, 0), 0, 1, 33);
        ud6Var.setText(spannableStringBuilder);
        setSelected(false);
        h();
        e(0, true, false);
        if (this.s) {
            this.s = false;
        }
    }

    public final void d(boolean z, boolean z2, boolean z3) {
        int i;
        int i2;
        setLayout(z2);
        this.x = 0L;
        this.y = false;
        int i3 = 8;
        if (z) {
            i = 0;
        } else {
            i = 8;
        }
        ImageView imageView = this.h;
        imageView.setVisibility(i);
        if (z) {
            cec cecVar = new cec(getContext());
            cecVar.b.setColor(p0c.u0(p0c.xi, this.b));
            imageView.setImageDrawable(cecVar);
            i2 = 2131753051;
        } else {
            i2 = 2131754274;
        }
        String M0 = wi6.M0(i2, null);
        ud6 ud6Var = this.d;
        ud6Var.setText(M0);
        if (!z) {
            i3 = 0;
        }
        ud6Var.setVisibility(i3);
        setSelected(z3);
        h();
        e(0, true, false);
        if (this.s) {
            this.s = false;
        }
    }

    @Override
    public final boolean drawChild(Canvas canvas, View view, long j) {
        if (view == this.d) {
            canvas.save();
            float e = this.r.e(this.n);
            if (e > 0.0f) {
                if (this.c == null) {
                    this.c = new boa(this);
                }
                canvas.translate(getWidth() / 2.0f, getHeight() / 2.0f);
                this.c.a(canvas, e);
                canvas.translate((-getWidth()) / 2.0f, (-getHeight()) / 2.0f);
            }
            boolean drawChild = super.drawChild(canvas, view, j);
            canvas.restore();
            return drawChild;
        }
        return super.drawChild(canvas, view, j);
    }

    public final void e(int i, boolean z, boolean z2) {
        int i2;
        io ioVar = this.e;
        if (i > 0) {
            if (z) {
                i2 = p0c.P8;
            } else {
                i2 = p0c.O8;
            }
            this.J = i2;
            ioVar.t(wi6.E(i, ','), z2, true);
        } else {
            this.J = p0c.P8;
            ioVar.t("", z2, true);
        }
        if (z2 && this.K < i) {
            ValueAnimator valueAnimator = this.L;
            if (valueAnimator != null) {
                valueAnimator.cancel();
                this.L = null;
            }
            ValueAnimator ofFloat = ValueAnimator.ofFloat(0.0f, 1.0f);
            this.L = ofFloat;
            ofFloat.addUpdateListener(new dec(this, (byte) 0));
            this.L.addListener(new eeb(this, (byte) 16));
            o40.p(2.0f, this.L);
            this.L.setDuration(200L);
            this.L.start();
        }
        this.K = i;
        this.f.invalidate();
        if (getMeasuringWidth() != getMeasuredWidth()) {
            requestLayout();
        }
    }

    public final void f() {
        setLayout(false);
        this.x = -1L;
        this.h.setVisibility(8);
        ud6 ud6Var = this.d;
        ud6Var.setVisibility(0);
        SpannableStringBuilder spannableStringBuilder = new SpannableStringBuilder("x");
        fi6 fi6Var = new fi6(bm.M(42.0f), ud6Var);
        fi6Var.e = 0.95f;
        spannableStringBuilder.setSpan(fi6Var, 0, 1, 33);
        ud6Var.setText(spannableStringBuilder);
        setSelected(false);
        h();
        e(0, true, false);
        if (this.s) {
            this.s = false;
        }
    }

    public final void g(long j, TLRPC.TL_forumTopic tL_forumTopic, boolean z) {
        boolean z2;
        setLayout(true);
        long n = qi3.n(tL_forumTopic.from_id);
        if (this.x == n) {
            z2 = true;
        } else {
            z2 = false;
        }
        this.x = n;
        this.h.setVisibility(8);
        ud6 ud6Var = this.d;
        ud6Var.setVisibility(0);
        pd0 pd0Var = this.F;
        int i = this.a;
        if (pd0Var == null) {
            pd0 pd0Var2 = new pd0(18.0f, i, ud6Var);
            this.F = pd0Var2;
            pd0Var2.w = false;
        }
        SpannableStringBuilder spannableStringBuilder = new SpannableStringBuilder();
        TLObject d2 = pk7.u1(i).d2(n);
        if (d2 != null) {
            spannableStringBuilder.append((CharSequence) "x  ");
            pd0 pd0Var3 = this.F;
            ad0 ad0Var = pd0Var3.c;
            ad0Var.o(d2);
            pd0Var3.b.S(d2, ad0Var, null);
            spannableStringBuilder.setSpan(this.F, 0, 1, 33);
        }
        spannableStringBuilder.append((CharSequence) qi3.k(znc.t0, n));
        ud6Var.setText(TextUtils.ellipsize(spannableStringBuilder, ud6Var.getPaint(), bm.M(150.0f), TextUtils.TruncateAt.END));
        setSelected(z);
        e(tL_forumTopic.unread_count, pk7.u1(i).r2(j, n, null), z2);
        if (this.s) {
            this.s = false;
        }
    }

    public long getTopicId() {
        return this.x;
    }

    public final void h() {
        int textColor = getTextColor();
        ud6 ud6Var = this.d;
        ud6Var.setTextColor(textColor);
        ud6Var.setEmojiColor(textColor);
        this.f.invalidate();
    }

    @Override
    public final void onLayout(boolean z, int i, int i2, int i3, int i4) {
        int i5 = i3 - i;
        int i6 = i4 - i2;
        ImageView imageView = this.h;
        int measuredWidth = (i5 - imageView.getMeasuredWidth()) / 2;
        int measuredHeight = (i6 - imageView.getMeasuredHeight()) / 2;
        imageView.layout(measuredWidth, measuredHeight, imageView.getMeasuredWidth() + measuredWidth, imageView.getMeasuredHeight() + measuredHeight);
        int M = bm.M(11.0f);
        int i7 = i6 / 2;
        ud6 ud6Var = this.d;
        ud6Var.layout(M, i7 - (ud6Var.getMeasuredHeight() / 2), ud6Var.getMeasuredWidth() + bm.M(11.0f), (ud6Var.getMeasuredHeight() / 2) + i7);
        int i8 = (this.e.d > 0.0f ? 1 : (this.e.d == 0.0f ? 0 : -1));
        es1 es1Var = this.f;
        if (i8 > 0) {
            es1Var.layout(((i5 - bm.M(11.0f)) - this.M) - es1Var.getMeasuredWidth(), i7 - (es1Var.getMeasuredHeight() / 2), (i5 - bm.M(11.0f)) - this.M, (es1Var.getMeasuredHeight() / 2) + i7);
        } else {
            int M2 = bm.M(11.0f);
            int M3 = bm.M(4.66f);
            int measuredWidth2 = ud6Var.getMeasuredWidth() + bm.M(11.0f);
            es1Var.layout(M3 + ud6Var.getMeasuredWidth() + M2, i7 - (es1Var.getMeasuredHeight() / 2), es1Var.getMeasuredWidth() + bm.M(4.66f) + measuredWidth2, (es1Var.getMeasuredHeight() / 2) + i7);
        }
        if (this.w != 0 && es1Var.getLeft() != this.w) {
            es1Var.setTranslationX((-es1Var.getLeft()) + this.w);
            es1Var.animate().translationX(0.0f).setDuration(320L).setInterpolator(a73.h).start();
        }
        this.w = es1Var.getLeft();
    }

    @Override
    public final void onMeasure(int i, int i2) {
        this.d.measure(i, i2);
        super.onMeasure(View.MeasureSpec.makeMeasureSpec(getMeasuringWidth(), 1073741824), View.MeasureSpec.makeMeasureSpec(bm.M(36.0f), 1073741824));
    }

    public void setReorder(boolean z) {
        this.n = z;
        invalidate();
    }

    @Override
    public void setSelected(boolean z) {
        float f;
        if (this.H == z) {
            return;
        }
        this.H = z;
        ValueAnimator valueAnimator = this.I;
        if (valueAnimator != null) {
            valueAnimator.cancel();
        }
        float f2 = this.G;
        if (z) {
            f = 1.0f;
        } else {
            f = 0.0f;
        }
        ValueAnimator ofFloat = ValueAnimator.ofFloat(f2, f);
        this.I = ofFloat;
        ofFloat.addUpdateListener(new dec(this, (byte) 1));
        this.I.addListener(new uma((byte) 9, this, z));
        this.I.setInterpolator(a73.h);
        this.I.setDuration(320L);
        this.I.start();
    }

    @Override
    public final void updateColors() {
        try {
            if (this.d != null && this.f != null) {
                h();
            }
            ImageView imageView = this.h;
            if (imageView != null && (imageView.getDrawable() instanceof cec)) {
                ((cec) imageView.getDrawable()).b.setColor(p0c.u0(p0c.xi, this.b));
                imageView.invalidate();
            }
        } catch (Exception e) {
            zf4.g(e, true);
        }
    }
}
