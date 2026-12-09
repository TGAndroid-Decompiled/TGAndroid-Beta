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
public final class s9c extends FrameLayout implements fwb {
    public boolean E;
    public od0 F;
    public float G;
    public boolean H;
    public ValueAnimator I;
    public int J;
    public int K;
    public ValueAnimator L;
    public int M;
    public final int a;
    public final iwb b;
    public tka c;
    public final ic6 d;
    public final ho e;
    public final ep4 f;
    public final ImageView h;
    public boolean n;
    public final gn r;
    public boolean s;
    public int w;
    public long x;
    public boolean y;

    public s9c(int i, iwb iwbVar, Context context) {
        super(context);
        this.r = new gn(360L, this, t63.h);
        this.s = false;
        this.y = false;
        this.E = false;
        this.J = nwb.U8;
        this.M = 0;
        this.a = i;
        this.b = iwbVar;
        setClipChildren(false);
        setClipToPadding(false);
        ic6 ic6Var = new ic6(context, iwbVar);
        this.d = ic6Var;
        ic6Var.setTextSize(1, 14.0f);
        ic6Var.setTypeface(bm.o());
        addView(ic6Var, k1f.d(-2, -2.0f, 19, 11.0f, 0.0f, 11.0f, 0.0f));
        w7f.a(ic6Var);
        ImageView imageView = new ImageView(context);
        this.h = imageView;
        addView(imageView, k1f.e(34, 34, 17));
        ho hoVar = new ho(false, false, false);
        this.e = hoVar;
        hoVar.w(bm.M(11.0f));
        hoVar.x(bm.o());
        hoVar.N = bm.q.x;
        hoVar.b = 17;
        ep4 ep4Var = new ep4(this, context, iwbVar);
        this.f = ep4Var;
        addView(ep4Var, k1f.d(-2, -2.0f, 21, 4.66f, 0.0f, 11.0f, 0.0f));
        w7f.a(ep4Var);
        h();
    }

    private int getMeasuringWidth() {
        int i;
        ho hoVar = this.e;
        int max = (int) Math.max(bm.M(16.66f), hoVar.d + bm.M(10.0f));
        int measuredWidth = this.d.getMeasuredWidth() + bm.M(11.0f);
        if (hoVar.d > 0.0f) {
            i = bm.M(4.66f) + max;
        } else {
            i = 0;
        }
        return bm.M(11.0f) + measuredWidth + i + this.M;
    }

    public int getTextColor() {
        float f;
        int i = nwb.z6;
        iwb iwbVar = this.b;
        int w0 = nwb.w0(i, iwbVar);
        int w02 = nwb.w0(nwb.Di, iwbVar);
        if (this.y) {
            f = 1.0f;
        } else {
            f = this.G;
        }
        return vo2.f(f, w0, w02);
    }

    private void setLayout(boolean z) {
        if (this.E == z) {
            return;
        }
        this.E = z;
    }

    @Override
    public final void addColorKeys(HashSet hashSet) {
        hashSet.add(Integer.valueOf(nwb.z6));
        hashSet.add(Integer.valueOf(nwb.Di));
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
        ic6 ic6Var = this.d;
        ic6Var.setVisibility(0);
        SpannableStringBuilder spannableStringBuilder = new SpannableStringBuilder();
        if (tL_forumTopic.id == 1) {
            spannableStringBuilder.append((CharSequence) "#");
            if (tL_forumTopic.hidden) {
                str = "\u200b";
            } else {
                str = " ";
            }
            spannableStringBuilder.append((CharSequence) str);
            wo2 wo2Var = new wo2(2131232154, 0);
            wo2Var.I = 0.66f;
            wo2Var.J = 0.66f;
            spannableStringBuilder.setSpan(wo2Var, 0, 1, 18);
        } else if (tL_forumTopic.icon_emoji_id != 0) {
            spannableStringBuilder.append((CharSequence) "x ");
            spannableStringBuilder.setSpan(new bn(tL_forumTopic.icon_emoji_id, ic6Var.getPaint().getFontMetricsInt()), 0, 1, 33);
        }
        if (!tL_forumTopic.hidden) {
            spannableStringBuilder.append((CharSequence) tL_forumTopic.title);
        }
        ic6Var.setText(spannableStringBuilder);
        setSelected(z);
        h();
        e(tL_forumTopic.unread_count, xi7.s1(this.a).p2(j, this.x, null), z2);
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
        ic6 ic6Var = this.d;
        ic6Var.setVisibility(0);
        SpannableStringBuilder spannableStringBuilder = new SpannableStringBuilder("e\u200b");
        spannableStringBuilder.setSpan(new wo2(2131231912, 0), 0, 1, 33);
        ic6Var.setText(spannableStringBuilder);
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
            p9c p9cVar = new p9c(getContext());
            p9cVar.b.setColor(nwb.w0(nwb.Di, this.b));
            imageView.setImageDrawable(p9cVar);
            i2 = 2131753050;
        } else {
            i2 = 2131754274;
        }
        String M0 = kh6.M0(i2, null);
        ic6 ic6Var = this.d;
        ic6Var.setText(M0);
        if (!z) {
            i3 = 0;
        }
        ic6Var.setVisibility(i3);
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
                    this.c = new tka(this);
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
        ho hoVar = this.e;
        if (i > 0) {
            if (z) {
                i2 = nwb.V8;
            } else {
                i2 = nwb.U8;
            }
            this.J = i2;
            hoVar.t(kh6.E(i, ','), z2, true);
        } else {
            this.J = nwb.V8;
            hoVar.t("", z2, true);
        }
        if (z2 && this.K < i) {
            ValueAnimator valueAnimator = this.L;
            if (valueAnimator != null) {
                valueAnimator.cancel();
                this.L = null;
            }
            ValueAnimator ofFloat = ValueAnimator.ofFloat(0.0f, 1.0f);
            this.L = ofFloat;
            ofFloat.addUpdateListener(new q9c(this, (byte) 0));
            this.L.addListener(new tcb(this, (byte) 14));
            k10.o(2.0f, this.L);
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
        ic6 ic6Var = this.d;
        ic6Var.setVisibility(0);
        SpannableStringBuilder spannableStringBuilder = new SpannableStringBuilder("x");
        tg6 tg6Var = new tg6(bm.M(42.0f), ic6Var);
        tg6Var.e = 0.95f;
        spannableStringBuilder.setSpan(tg6Var, 0, 1, 33);
        ic6Var.setText(spannableStringBuilder);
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
        long n = gi3.n(tL_forumTopic.from_id);
        if (this.x == n) {
            z2 = true;
        } else {
            z2 = false;
        }
        this.x = n;
        this.h.setVisibility(8);
        ic6 ic6Var = this.d;
        ic6Var.setVisibility(0);
        od0 od0Var = this.F;
        int i = this.a;
        if (od0Var == null) {
            od0 od0Var2 = new od0(18.0f, i, ic6Var);
            this.F = od0Var2;
            od0Var2.w = false;
        }
        SpannableStringBuilder spannableStringBuilder = new SpannableStringBuilder();
        TLObject b2 = xi7.s1(i).b2(n);
        if (b2 != null) {
            spannableStringBuilder.append((CharSequence) "x  ");
            od0 od0Var3 = this.F;
            zc0 zc0Var = od0Var3.c;
            zc0Var.o(b2);
            od0Var3.b.U(b2, zc0Var, null);
            spannableStringBuilder.setSpan(this.F, 0, 1, 33);
        }
        spannableStringBuilder.append((CharSequence) gi3.k(njc.t0, n));
        ic6Var.setText(TextUtils.ellipsize(spannableStringBuilder, ic6Var.getPaint(), bm.M(150.0f), TextUtils.TruncateAt.END));
        setSelected(z);
        e(tL_forumTopic.unread_count, xi7.s1(i).p2(j, n, null), z2);
        if (this.s) {
            this.s = false;
        }
    }

    public long getTopicId() {
        return this.x;
    }

    public final void h() {
        int textColor = getTextColor();
        ic6 ic6Var = this.d;
        ic6Var.setTextColor(textColor);
        ic6Var.setEmojiColor(textColor);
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
        ic6 ic6Var = this.d;
        ic6Var.layout(M, i7 - (ic6Var.getMeasuredHeight() / 2), ic6Var.getMeasuredWidth() + bm.M(11.0f), (ic6Var.getMeasuredHeight() / 2) + i7);
        int i8 = (this.e.d > 0.0f ? 1 : (this.e.d == 0.0f ? 0 : -1));
        ep4 ep4Var = this.f;
        if (i8 > 0) {
            ep4Var.layout(((i5 - bm.M(11.0f)) - this.M) - ep4Var.getMeasuredWidth(), i7 - (ep4Var.getMeasuredHeight() / 2), (i5 - bm.M(11.0f)) - this.M, (ep4Var.getMeasuredHeight() / 2) + i7);
        } else {
            int M2 = bm.M(11.0f);
            int M3 = bm.M(4.66f);
            int measuredWidth2 = ic6Var.getMeasuredWidth() + bm.M(11.0f);
            ep4Var.layout(M3 + ic6Var.getMeasuredWidth() + M2, i7 - (ep4Var.getMeasuredHeight() / 2), ep4Var.getMeasuredWidth() + bm.M(4.66f) + measuredWidth2, (ep4Var.getMeasuredHeight() / 2) + i7);
        }
        if (this.w != 0 && ep4Var.getLeft() != this.w) {
            ep4Var.setTranslationX((-ep4Var.getLeft()) + this.w);
            ep4Var.animate().translationX(0.0f).setDuration(320L).setInterpolator(t63.h).start();
        }
        this.w = ep4Var.getLeft();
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
        ofFloat.addUpdateListener(new q9c(this, (byte) 1));
        this.I.addListener(new h9a((byte) 10, this, z));
        this.I.setInterpolator(t63.h);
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
            if (imageView != null && (imageView.getDrawable() instanceof p9c)) {
                ((p9c) imageView.getDrawable()).b.setColor(nwb.w0(nwb.Di, this.b));
                imageView.invalidate();
            }
        } catch (Exception e) {
            mf4.g(e, true);
        }
    }
}
