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
public final class tkc extends FrameLayout implements w6c {
    public boolean H;
    public af0 I;
    public float J;
    public boolean K;
    public ValueAnimator L;
    public int M;
    public int N;
    public ValueAnimator O;
    public int P;
    public final int a;
    public final z6c b;
    public rua c;
    public final tj6 d;
    public final jp e;
    public final dd f;
    public final ImageView h;
    public boolean n;
    public final io r;
    public boolean s;
    public int w;
    public long x;
    public boolean y;

    public tkc(int i, z6c z6cVar, Context context) {
        super(context);
        this.r = new io(360L, this, k93.h);
        this.s = false;
        this.y = false;
        this.H = false;
        this.M = d7c.O8;
        this.P = 0;
        this.a = i;
        this.b = z6cVar;
        setClipChildren(false);
        setClipToPadding(false);
        tj6 tj6Var = new tj6(context, z6cVar);
        this.d = tj6Var;
        tj6Var.setTextSize(1, 14.0f);
        tj6Var.setTypeface(cn.o());
        addView(tj6Var, eff.d(-2, -2.0f, 19, 11.0f, 0.0f, 11.0f, 0.0f));
        slf.a(tj6Var);
        ImageView imageView = new ImageView(context);
        this.h = imageView;
        addView(imageView, eff.e(34, 34, 17));
        jp jpVar = new jp(false, false, false);
        this.e = jpVar;
        jpVar.w(cn.M(11.0f));
        jpVar.x(cn.o());
        jpVar.N = cn.q.x;
        jpVar.b = 17;
        dd ddVar = new dd(this, context, z6cVar);
        this.f = ddVar;
        addView(ddVar, eff.d(-2, -2.0f, 21, 4.66f, 0.0f, 11.0f, 0.0f));
        slf.a(ddVar);
        h();
    }

    private int getMeasuringWidth() {
        int i;
        jp jpVar = this.e;
        int max = (int) Math.max(cn.M(16.66f), jpVar.d + cn.M(10.0f));
        int measuredWidth = this.d.getMeasuredWidth() + cn.M(11.0f);
        if (jpVar.d > 0.0f) {
            i = cn.M(4.66f) + max;
        } else {
            i = 0;
        }
        return cn.M(11.0f) + measuredWidth + i + this.P;
    }

    public int getTextColor() {
        float f;
        int i = d7c.t6;
        z6c z6cVar = this.b;
        int u0 = d7c.u0(i, z6cVar);
        int u02 = d7c.u0(d7c.xi, z6cVar);
        if (this.y) {
            f = 1.0f;
        } else {
            f = this.J;
        }
        return mr2.f(f, u0, u02);
    }

    private void setLayout(boolean z) {
        if (this.H == z) {
            return;
        }
        this.H = z;
    }

    @Override
    public final void addColorKeys(HashSet hashSet) {
        hashSet.add(Integer.valueOf(d7c.t6));
        hashSet.add(Integer.valueOf(d7c.xi));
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
        tj6 tj6Var = this.d;
        tj6Var.setVisibility(0);
        SpannableStringBuilder spannableStringBuilder = new SpannableStringBuilder();
        if (tL_forumTopic.id == 1) {
            spannableStringBuilder.append((CharSequence) "#");
            if (tL_forumTopic.hidden) {
                str = "\u200b";
            } else {
                str = " ";
            }
            spannableStringBuilder.append((CharSequence) str);
            nr2 nr2Var = new nr2(2131232159, 0);
            nr2Var.L = 0.66f;
            nr2Var.M = 0.66f;
            spannableStringBuilder.setSpan(nr2Var, 0, 1, 18);
        } else if (tL_forumTopic.icon_emoji_id != 0) {
            spannableStringBuilder.append((CharSequence) "x ");
            spannableStringBuilder.setSpan(new co(tL_forumTopic.icon_emoji_id, tj6Var.getPaint().getFontMetricsInt()), 0, 1, 33);
        }
        if (!tL_forumTopic.hidden) {
            spannableStringBuilder.append((CharSequence) tL_forumTopic.title);
        }
        tj6Var.setText(spannableStringBuilder);
        setSelected(z);
        h();
        e(tL_forumTopic.unread_count, cq7.w1(this.a).t2(j, this.x, null), z2);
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
        tj6 tj6Var = this.d;
        tj6Var.setVisibility(0);
        SpannableStringBuilder spannableStringBuilder = new SpannableStringBuilder("e\u200b");
        spannableStringBuilder.setSpan(new nr2(2131231917, 0), 0, 1, 33);
        tj6Var.setText(spannableStringBuilder);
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
            qkc qkcVar = new qkc(getContext());
            qkcVar.b.setColor(d7c.u0(d7c.xi, this.b));
            imageView.setImageDrawable(qkcVar);
            i2 = 2131753019;
        } else {
            i2 = 2131754242;
        }
        String M0 = uo6.M0(i2, null);
        tj6 tj6Var = this.d;
        tj6Var.setText(M0);
        if (!z) {
            i3 = 0;
        }
        tj6Var.setVisibility(i3);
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
                    this.c = new rua(this);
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
        jp jpVar = this.e;
        if (i > 0) {
            if (z) {
                i2 = d7c.P8;
            } else {
                i2 = d7c.O8;
            }
            this.M = i2;
            jpVar.t(uo6.E(i, ','), z2, true);
        } else {
            this.M = d7c.P8;
            jpVar.t("", z2, true);
        }
        if (z2 && this.N < i) {
            ValueAnimator valueAnimator = this.O;
            if (valueAnimator != null) {
                valueAnimator.cancel();
                this.O = null;
            }
            ValueAnimator ofFloat = ValueAnimator.ofFloat(0.0f, 1.0f);
            this.O = ofFloat;
            ofFloat.addUpdateListener(new rkc(this, (byte) 0));
            this.O.addListener(new rhb(this, (byte) 18));
            y50.p(2.0f, this.O);
            this.O.setDuration(200L);
            this.O.start();
        }
        this.N = i;
        this.f.invalidate();
        if (getMeasuringWidth() != getMeasuredWidth()) {
            requestLayout();
        }
    }

    public final void f() {
        setLayout(false);
        this.x = -1L;
        this.h.setVisibility(8);
        tj6 tj6Var = this.d;
        tj6Var.setVisibility(0);
        SpannableStringBuilder spannableStringBuilder = new SpannableStringBuilder("x");
        do6 do6Var = new do6(cn.M(42.0f), tj6Var);
        do6Var.e = 0.95f;
        spannableStringBuilder.setSpan(do6Var, 0, 1, 33);
        tj6Var.setText(spannableStringBuilder);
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
        long n = im3.n(tL_forumTopic.from_id);
        if (this.x == n) {
            z2 = true;
        } else {
            z2 = false;
        }
        this.x = n;
        this.h.setVisibility(8);
        tj6 tj6Var = this.d;
        tj6Var.setVisibility(0);
        af0 af0Var = this.I;
        int i = this.a;
        if (af0Var == null) {
            af0 af0Var2 = new af0(18.0f, i, tj6Var);
            this.I = af0Var2;
            af0Var2.w = false;
        }
        SpannableStringBuilder spannableStringBuilder = new SpannableStringBuilder();
        TLObject f2 = cq7.w1(i).f2(n);
        if (f2 != null) {
            spannableStringBuilder.append((CharSequence) "x  ");
            af0 af0Var3 = this.I;
            le0 le0Var = af0Var3.c;
            le0Var.o(f2);
            af0Var3.b.T(f2, le0Var, null);
            spannableStringBuilder.setSpan(this.I, 0, 1, 33);
        }
        spannableStringBuilder.append((CharSequence) im3.k(yuc.w0, n));
        tj6Var.setText(TextUtils.ellipsize(spannableStringBuilder, tj6Var.getPaint(), cn.M(150.0f), TextUtils.TruncateAt.END));
        setSelected(z);
        e(tL_forumTopic.unread_count, cq7.w1(i).t2(j, n, null), z2);
        if (this.s) {
            this.s = false;
        }
    }

    public long getTopicId() {
        return this.x;
    }

    public final void h() {
        int textColor = getTextColor();
        tj6 tj6Var = this.d;
        tj6Var.setTextColor(textColor);
        tj6Var.setEmojiColor(textColor);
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
        int M = cn.M(11.0f);
        int i7 = i6 / 2;
        tj6 tj6Var = this.d;
        tj6Var.layout(M, i7 - (tj6Var.getMeasuredHeight() / 2), tj6Var.getMeasuredWidth() + cn.M(11.0f), (tj6Var.getMeasuredHeight() / 2) + i7);
        int i8 = (this.e.d > 0.0f ? 1 : (this.e.d == 0.0f ? 0 : -1));
        dd ddVar = this.f;
        if (i8 > 0) {
            ddVar.layout(((i5 - cn.M(11.0f)) - this.P) - ddVar.getMeasuredWidth(), i7 - (ddVar.getMeasuredHeight() / 2), (i5 - cn.M(11.0f)) - this.P, (ddVar.getMeasuredHeight() / 2) + i7);
        } else {
            int M2 = cn.M(11.0f);
            int M3 = cn.M(4.66f);
            int measuredWidth2 = tj6Var.getMeasuredWidth() + cn.M(11.0f);
            ddVar.layout(M3 + tj6Var.getMeasuredWidth() + M2, i7 - (ddVar.getMeasuredHeight() / 2), ddVar.getMeasuredWidth() + cn.M(4.66f) + measuredWidth2, (ddVar.getMeasuredHeight() / 2) + i7);
        }
        if (this.w != 0 && ddVar.getLeft() != this.w) {
            ddVar.setTranslationX((-ddVar.getLeft()) + this.w);
            ddVar.animate().translationX(0.0f).setDuration(320L).setInterpolator(k93.h).start();
        }
        this.w = ddVar.getLeft();
    }

    @Override
    public final void onMeasure(int i, int i2) {
        this.d.measure(i, i2);
        super.onMeasure(View.MeasureSpec.makeMeasureSpec(getMeasuringWidth(), 1073741824), View.MeasureSpec.makeMeasureSpec(cn.M(36.0f), 1073741824));
    }

    public void setReorder(boolean z) {
        this.n = z;
        invalidate();
    }

    @Override
    public void setSelected(boolean z) {
        float f;
        if (this.K == z) {
            return;
        }
        this.K = z;
        ValueAnimator valueAnimator = this.L;
        if (valueAnimator != null) {
            valueAnimator.cancel();
        }
        float f2 = this.J;
        if (z) {
            f = 1.0f;
        } else {
            f = 0.0f;
        }
        ValueAnimator ofFloat = ValueAnimator.ofFloat(f2, f);
        this.L = ofFloat;
        ofFloat.addUpdateListener(new rkc(this, (byte) 1));
        this.L.addListener(new kta((byte) 9, this, z));
        this.L.setInterpolator(k93.h);
        this.L.setDuration(320L);
        this.L.start();
    }

    @Override
    public final void updateColors() {
        try {
            if (this.d != null && this.f != null) {
                h();
            }
            ImageView imageView = this.h;
            if (imageView != null && (imageView.getDrawable() instanceof qkc)) {
                ((qkc) imageView.getDrawable()).b.setColor(d7c.u0(d7c.xi, this.b));
                imageView.invalidate();
            }
        } catch (Exception e) {
            rk4.g(e, true);
        }
    }
}
