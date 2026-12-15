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
public final class fbc extends FrameLayout implements oxb {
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
    public final rxb b;
    public xla c;
    public final dd6 d;
    public final io e;
    public final ls1 f;
    public final ImageView h;
    public boolean n;
    public final gn r;
    public boolean s;
    public int w;
    public long x;
    public boolean y;

    public fbc(int i, rxb rxbVar, Context context) {
        super(context);
        this.r = new gn(360L, this, f73.h);
        this.s = false;
        this.y = false;
        this.E = false;
        this.J = vxb.O8;
        this.M = 0;
        this.a = i;
        this.b = rxbVar;
        setClipChildren(false);
        setClipToPadding(false);
        dd6 dd6Var = new dd6(context, rxbVar);
        this.d = dd6Var;
        dd6Var.setTextSize(1, 14.0f);
        dd6Var.setTypeface(bm.o());
        addView(dd6Var, x2f.d(-2, -2.0f, 19, 11.0f, 0.0f, 11.0f, 0.0f));
        h9f.a(dd6Var);
        ImageView imageView = new ImageView(context);
        this.h = imageView;
        addView(imageView, x2f.e(34, 34, 17));
        io ioVar = new io(false, false, false);
        this.e = ioVar;
        ioVar.w(bm.M(11.0f));
        ioVar.x(bm.o());
        ioVar.N = bm.q.x;
        ioVar.b = 17;
        ls1 ls1Var = new ls1(this, context, rxbVar);
        this.f = ls1Var;
        addView(ls1Var, x2f.d(-2, -2.0f, 21, 4.66f, 0.0f, 11.0f, 0.0f));
        h9f.a(ls1Var);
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
        int i = vxb.t6;
        rxb rxbVar = this.b;
        int u0 = vxb.u0(i, rxbVar);
        int u02 = vxb.u0(vxb.xi, rxbVar);
        if (this.y) {
            f = 1.0f;
        } else {
            f = this.G;
        }
        return hp2.f(f, u0, u02);
    }

    private void setLayout(boolean z) {
        if (this.E == z) {
            return;
        }
        this.E = z;
    }

    @Override
    public final void addColorKeys(HashSet hashSet) {
        hashSet.add(Integer.valueOf(vxb.t6));
        hashSet.add(Integer.valueOf(vxb.xi));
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
        dd6 dd6Var = this.d;
        dd6Var.setVisibility(0);
        SpannableStringBuilder spannableStringBuilder = new SpannableStringBuilder();
        if (tL_forumTopic.id == 1) {
            spannableStringBuilder.append((CharSequence) "#");
            if (tL_forumTopic.hidden) {
                str = "\u200b";
            } else {
                str = " ";
            }
            spannableStringBuilder.append((CharSequence) str);
            ip2 ip2Var = new ip2(2131232154, 0);
            ip2Var.I = 0.66f;
            ip2Var.J = 0.66f;
            spannableStringBuilder.setSpan(ip2Var, 0, 1, 18);
        } else if (tL_forumTopic.icon_emoji_id != 0) {
            spannableStringBuilder.append((CharSequence) "x ");
            spannableStringBuilder.setSpan(new bn(tL_forumTopic.icon_emoji_id, dd6Var.getPaint().getFontMetricsInt()), 0, 1, 33);
        }
        if (!tL_forumTopic.hidden) {
            spannableStringBuilder.append((CharSequence) tL_forumTopic.title);
        }
        dd6Var.setText(spannableStringBuilder);
        setSelected(z);
        h();
        e(tL_forumTopic.unread_count, ij7.s1(this.a).p2(j, this.x, null), z2);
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
        dd6 dd6Var = this.d;
        dd6Var.setVisibility(0);
        SpannableStringBuilder spannableStringBuilder = new SpannableStringBuilder("e\u200b");
        spannableStringBuilder.setSpan(new ip2(2131231912, 0), 0, 1, 33);
        dd6Var.setText(spannableStringBuilder);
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
            cbc cbcVar = new cbc(getContext());
            cbcVar.b.setColor(vxb.u0(vxb.xi, this.b));
            imageView.setImageDrawable(cbcVar);
            i2 = 2131753051;
        } else {
            i2 = 2131754274;
        }
        String M0 = fi6.M0(i2, null);
        dd6 dd6Var = this.d;
        dd6Var.setText(M0);
        if (!z) {
            i3 = 0;
        }
        dd6Var.setVisibility(i3);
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
            float d = this.r.d(this.n);
            if (d > 0.0f) {
                if (this.c == null) {
                    this.c = new xla(this);
                }
                canvas.translate(getWidth() / 2.0f, getHeight() / 2.0f);
                this.c.a(canvas, d);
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
                i2 = vxb.P8;
            } else {
                i2 = vxb.O8;
            }
            this.J = i2;
            ioVar.t(fi6.E(i, ','), z2, true);
        } else {
            this.J = vxb.P8;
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
            ofFloat.addUpdateListener(new dbc(this, (byte) 0));
            this.L.addListener(new ecb(this, (byte) 16));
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
        dd6 dd6Var = this.d;
        dd6Var.setVisibility(0);
        SpannableStringBuilder spannableStringBuilder = new SpannableStringBuilder("x");
        oh6 oh6Var = new oh6(bm.M(42.0f), dd6Var);
        oh6Var.e = 0.95f;
        spannableStringBuilder.setSpan(oh6Var, 0, 1, 33);
        dd6Var.setText(spannableStringBuilder);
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
        long n = ri3.n(tL_forumTopic.from_id);
        if (this.x == n) {
            z2 = true;
        } else {
            z2 = false;
        }
        this.x = n;
        this.h.setVisibility(8);
        dd6 dd6Var = this.d;
        dd6Var.setVisibility(0);
        pd0 pd0Var = this.F;
        int i = this.a;
        if (pd0Var == null) {
            pd0 pd0Var2 = new pd0(18.0f, i, dd6Var);
            this.F = pd0Var2;
            pd0Var2.w = false;
        }
        SpannableStringBuilder spannableStringBuilder = new SpannableStringBuilder();
        TLObject b2 = ij7.s1(i).b2(n);
        if (b2 != null) {
            spannableStringBuilder.append((CharSequence) "x  ");
            pd0 pd0Var3 = this.F;
            ad0 ad0Var = pd0Var3.c;
            ad0Var.o(b2);
            pd0Var3.b.U(b2, ad0Var, null);
            spannableStringBuilder.setSpan(this.F, 0, 1, 33);
        }
        spannableStringBuilder.append((CharSequence) ri3.k(wkc.t0, n));
        dd6Var.setText(TextUtils.ellipsize(spannableStringBuilder, dd6Var.getPaint(), bm.M(150.0f), TextUtils.TruncateAt.END));
        setSelected(z);
        e(tL_forumTopic.unread_count, ij7.s1(i).p2(j, n, null), z2);
        if (this.s) {
            this.s = false;
        }
    }

    public long getTopicId() {
        return this.x;
    }

    public final void h() {
        int textColor = getTextColor();
        dd6 dd6Var = this.d;
        dd6Var.setTextColor(textColor);
        dd6Var.setEmojiColor(textColor);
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
        dd6 dd6Var = this.d;
        dd6Var.layout(M, i7 - (dd6Var.getMeasuredHeight() / 2), dd6Var.getMeasuredWidth() + bm.M(11.0f), (dd6Var.getMeasuredHeight() / 2) + i7);
        int i8 = (this.e.d > 0.0f ? 1 : (this.e.d == 0.0f ? 0 : -1));
        ls1 ls1Var = this.f;
        if (i8 > 0) {
            ls1Var.layout(((i5 - bm.M(11.0f)) - this.M) - ls1Var.getMeasuredWidth(), i7 - (ls1Var.getMeasuredHeight() / 2), (i5 - bm.M(11.0f)) - this.M, (ls1Var.getMeasuredHeight() / 2) + i7);
        } else {
            int M2 = bm.M(11.0f);
            int M3 = bm.M(4.66f);
            int measuredWidth2 = dd6Var.getMeasuredWidth() + bm.M(11.0f);
            ls1Var.layout(M3 + dd6Var.getMeasuredWidth() + M2, i7 - (ls1Var.getMeasuredHeight() / 2), ls1Var.getMeasuredWidth() + bm.M(4.66f) + measuredWidth2, (ls1Var.getMeasuredHeight() / 2) + i7);
        }
        if (this.w != 0 && ls1Var.getLeft() != this.w) {
            ls1Var.setTranslationX((-ls1Var.getLeft()) + this.w);
            ls1Var.animate().translationX(0.0f).setDuration(320L).setInterpolator(f73.h).start();
        }
        this.w = ls1Var.getLeft();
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
        ofFloat.addUpdateListener(new dbc(this, (byte) 1));
        this.I.addListener(new eaa((byte) 10, this, z));
        this.I.setInterpolator(f73.h);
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
            if (imageView != null && (imageView.getDrawable() instanceof cbc)) {
                ((cbc) imageView.getDrawable()).b.setColor(vxb.u0(vxb.xi, this.b));
                imageView.invalidate();
            }
        } catch (Exception e) {
            zf4.g(e, true);
        }
    }
}
