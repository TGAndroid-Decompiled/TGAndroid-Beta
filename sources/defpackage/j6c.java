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
public final class j6c extends FrameLayout implements vsb {
    public boolean E;
    public qc0 F;
    public float G;
    public boolean H;
    public ValueAnimator I;
    public int J;
    public int K;
    public ValueAnimator L;
    public int M;
    public final int a;
    public final ysb b;
    public pha c;
    public final t96 d;
    public final gn e;
    public final vn4 f;
    public final ImageView h;
    public boolean n;
    public final lm r;
    public boolean s;
    public int w;
    public long x;
    public boolean y;

    public j6c(int i, ysb ysbVar, Context context) {
        super(context);
        this.r = new lm(360L, this, q53.h);
        this.s = false;
        this.y = false;
        this.E = false;
        this.J = ctb.U8;
        this.M = 0;
        this.a = i;
        this.b = ysbVar;
        setClipChildren(false);
        setClipToPadding(false);
        t96 t96Var = new t96(context, ysbVar);
        this.d = t96Var;
        t96Var.setTextSize(1, 14.0f);
        t96Var.setTypeface(gl.o());
        addView(t96Var, uxe.d(-2, -2.0f, 19, 11.0f, 0.0f, 11.0f, 0.0f));
        f4f.a(t96Var);
        ImageView imageView = new ImageView(context);
        this.h = imageView;
        addView(imageView, uxe.e(34, 34, 17));
        gn gnVar = new gn(false, false, false);
        this.e = gnVar;
        gnVar.w(gl.M(11.0f));
        gnVar.x(gl.o());
        gnVar.N = gl.q.x;
        gnVar.b = 17;
        vn4 vn4Var = new vn4(this, context, ysbVar);
        this.f = vn4Var;
        addView(vn4Var, uxe.d(-2, -2.0f, 21, 4.66f, 0.0f, 11.0f, 0.0f));
        f4f.a(vn4Var);
        h();
    }

    private int getMeasuringWidth() {
        int i;
        gn gnVar = this.e;
        int max = (int) Math.max(gl.M(16.66f), gnVar.d + gl.M(10.0f));
        int measuredWidth = this.d.getMeasuredWidth() + gl.M(11.0f);
        if (gnVar.d > 0.0f) {
            i = gl.M(4.66f) + max;
        } else {
            i = 0;
        }
        return gl.M(11.0f) + measuredWidth + i + this.M;
    }

    public int getTextColor() {
        float f;
        int i = ctb.z6;
        ysb ysbVar = this.b;
        int v0 = ctb.v0(i, ysbVar);
        int v02 = ctb.v0(ctb.Fi, ysbVar);
        if (this.y) {
            f = 1.0f;
        } else {
            f = this.G;
        }
        return yn2.f(f, v0, v02);
    }

    private void setLayout(boolean z) {
        if (this.E == z) {
            return;
        }
        this.E = z;
    }

    @Override
    public final void addColorKeys(HashSet hashSet) {
        hashSet.add(Integer.valueOf(ctb.z6));
        hashSet.add(Integer.valueOf(ctb.Fi));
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
        t96 t96Var = this.d;
        t96Var.setVisibility(0);
        SpannableStringBuilder spannableStringBuilder = new SpannableStringBuilder();
        if (tL_forumTopic.id == 1) {
            spannableStringBuilder.append((CharSequence) "#");
            if (tL_forumTopic.hidden) {
                str = "\u200b";
            } else {
                str = " ";
            }
            spannableStringBuilder.append((CharSequence) str);
            zn2 zn2Var = new zn2(2131232152, 0);
            zn2Var.I = 0.66f;
            zn2Var.J = 0.66f;
            spannableStringBuilder.setSpan(zn2Var, 0, 1, 18);
        } else if (tL_forumTopic.icon_emoji_id != 0) {
            spannableStringBuilder.append((CharSequence) "x ");
            spannableStringBuilder.setSpan(new gm(tL_forumTopic.icon_emoji_id, t96Var.getPaint().getFontMetricsInt()), 0, 1, 33);
        }
        if (!tL_forumTopic.hidden) {
            spannableStringBuilder.append((CharSequence) tL_forumTopic.title);
        }
        t96Var.setText(spannableStringBuilder);
        setSelected(z);
        h();
        e(tL_forumTopic.unread_count, fg7.s1(this.a).p2(j, this.x, null), z2);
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
        t96 t96Var = this.d;
        t96Var.setVisibility(0);
        SpannableStringBuilder spannableStringBuilder = new SpannableStringBuilder("e\u200b");
        spannableStringBuilder.setSpan(new zn2(2131231911, 0), 0, 1, 33);
        t96Var.setText(spannableStringBuilder);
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
            g6c g6cVar = new g6c(getContext());
            g6cVar.b.setColor(ctb.v0(ctb.Fi, this.b));
            imageView.setImageDrawable(g6cVar);
            i2 = 2131753049;
        } else {
            i2 = 2131754274;
        }
        String M0 = ve6.M0(i2, null);
        t96 t96Var = this.d;
        t96Var.setText(M0);
        if (!z) {
            i3 = 0;
        }
        t96Var.setVisibility(i3);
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
                    this.c = new pha(this);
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
        gn gnVar = this.e;
        if (i > 0) {
            if (z) {
                i2 = ctb.V8;
            } else {
                i2 = ctb.U8;
            }
            this.J = i2;
            gnVar.t(ve6.E(i, ','), z2, true);
        } else {
            this.J = ctb.V8;
            gnVar.t("", z2, true);
        }
        if (z2 && this.K < i) {
            ValueAnimator valueAnimator = this.L;
            if (valueAnimator != null) {
                valueAnimator.cancel();
                this.L = null;
            }
            ValueAnimator ofFloat = ValueAnimator.ofFloat(0.0f, 1.0f);
            this.L = ofFloat;
            ofFloat.addUpdateListener(new h6c(this, (byte) 0));
            this.L.addListener(new qeb(this, (byte) 8));
            m00.o(2.0f, this.L);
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
        t96 t96Var = this.d;
        t96Var.setVisibility(0);
        SpannableStringBuilder spannableStringBuilder = new SpannableStringBuilder("x");
        ee6 ee6Var = new ee6(gl.M(42.0f), t96Var);
        ee6Var.e = 0.95f;
        spannableStringBuilder.setSpan(ee6Var, 0, 1, 33);
        t96Var.setText(spannableStringBuilder);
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
        long n = bh3.n(tL_forumTopic.from_id);
        if (this.x == n) {
            z2 = true;
        } else {
            z2 = false;
        }
        this.x = n;
        this.h.setVisibility(8);
        t96 t96Var = this.d;
        t96Var.setVisibility(0);
        qc0 qc0Var = this.F;
        int i = this.a;
        if (qc0Var == null) {
            qc0 qc0Var2 = new qc0(18.0f, i, t96Var);
            this.F = qc0Var2;
            qc0Var2.w = false;
        }
        SpannableStringBuilder spannableStringBuilder = new SpannableStringBuilder();
        TLObject b2 = fg7.s1(i).b2(n);
        if (b2 != null) {
            spannableStringBuilder.append((CharSequence) "x  ");
            qc0 qc0Var3 = this.F;
            bc0 bc0Var = qc0Var3.c;
            bc0Var.o(b2);
            qc0Var3.b.U(b2, bc0Var, null);
            spannableStringBuilder.setSpan(this.F, 0, 1, 33);
        }
        spannableStringBuilder.append((CharSequence) bh3.k(bgc.t0, n));
        t96Var.setText(TextUtils.ellipsize(spannableStringBuilder, t96Var.getPaint(), gl.M(150.0f), TextUtils.TruncateAt.END));
        setSelected(z);
        e(tL_forumTopic.unread_count, fg7.s1(i).p2(j, n, null), z2);
        if (this.s) {
            this.s = false;
        }
    }

    public long getTopicId() {
        return this.x;
    }

    public final void h() {
        int textColor = getTextColor();
        t96 t96Var = this.d;
        t96Var.setTextColor(textColor);
        t96Var.setEmojiColor(textColor);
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
        int M = gl.M(11.0f);
        int i7 = i6 / 2;
        t96 t96Var = this.d;
        t96Var.layout(M, i7 - (t96Var.getMeasuredHeight() / 2), t96Var.getMeasuredWidth() + gl.M(11.0f), (t96Var.getMeasuredHeight() / 2) + i7);
        int i8 = (this.e.d > 0.0f ? 1 : (this.e.d == 0.0f ? 0 : -1));
        vn4 vn4Var = this.f;
        if (i8 > 0) {
            vn4Var.layout(((i5 - gl.M(11.0f)) - this.M) - vn4Var.getMeasuredWidth(), i7 - (vn4Var.getMeasuredHeight() / 2), (i5 - gl.M(11.0f)) - this.M, (vn4Var.getMeasuredHeight() / 2) + i7);
        } else {
            int M2 = gl.M(11.0f);
            int M3 = gl.M(4.66f);
            int measuredWidth2 = t96Var.getMeasuredWidth() + gl.M(11.0f);
            vn4Var.layout(M3 + t96Var.getMeasuredWidth() + M2, i7 - (vn4Var.getMeasuredHeight() / 2), vn4Var.getMeasuredWidth() + gl.M(4.66f) + measuredWidth2, (vn4Var.getMeasuredHeight() / 2) + i7);
        }
        if (this.w != 0 && vn4Var.getLeft() != this.w) {
            vn4Var.setTranslationX((-vn4Var.getLeft()) + this.w);
            vn4Var.animate().translationX(0.0f).setDuration(320L).setInterpolator(q53.h).start();
        }
        this.w = vn4Var.getLeft();
    }

    @Override
    public final void onMeasure(int i, int i2) {
        this.d.measure(i, i2);
        super.onMeasure(View.MeasureSpec.makeMeasureSpec(getMeasuringWidth(), 1073741824), View.MeasureSpec.makeMeasureSpec(gl.M(36.0f), 1073741824));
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
        ofFloat.addUpdateListener(new h6c(this, (byte) 1));
        this.I.addListener(new c6a((byte) 10, this, z));
        this.I.setInterpolator(q53.h);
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
            if (imageView != null && (imageView.getDrawable() instanceof g6c)) {
                ((g6c) imageView.getDrawable()).b.setColor(ctb.v0(ctb.Fi, this.b));
                imageView.invalidate();
            }
        } catch (Exception e) {
            ae4.g(e, true);
        }
    }
}
