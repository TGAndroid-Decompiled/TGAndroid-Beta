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
public final class e7c extends FrameLayout implements ptb {
    public boolean E;
    public dd0 F;
    public float G;
    public boolean H;
    public ValueAnimator I;
    public int J;
    public int K;
    public ValueAnimator L;
    public int M;
    public final int a;
    public final stb b;
    public gia c;
    public final na6 d;
    public final tn e;
    public final oo4 f;
    public final ImageView h;
    public boolean n;
    public final tm r;
    public boolean s;
    public int w;
    public long x;
    public boolean y;

    public e7c(int i, stb stbVar, Context context) {
        super(context);
        this.r = new tm(360L, this, j63.h);
        this.s = false;
        this.y = false;
        this.E = false;
        this.J = xtb.U8;
        this.M = 0;
        this.a = i;
        this.b = stbVar;
        setClipChildren(false);
        setClipToPadding(false);
        na6 na6Var = new na6(context, stbVar);
        this.d = na6Var;
        na6Var.setTextSize(1, 14.0f);
        na6Var.setTypeface(ol.o());
        addView(na6Var, tye.d(-2, -2.0f, 19, 11.0f, 0.0f, 11.0f, 0.0f));
        e5f.a(na6Var);
        ImageView imageView = new ImageView(context);
        this.h = imageView;
        addView(imageView, tye.e(34, 34, 17));
        tn tnVar = new tn(false, false, false);
        this.e = tnVar;
        tnVar.w(ol.M(11.0f));
        tnVar.x(ol.o());
        tnVar.N = ol.q.x;
        tnVar.b = 17;
        oo4 oo4Var = new oo4(this, context, stbVar);
        this.f = oo4Var;
        addView(oo4Var, tye.d(-2, -2.0f, 21, 4.66f, 0.0f, 11.0f, 0.0f));
        e5f.a(oo4Var);
        h();
    }

    private int getMeasuringWidth() {
        int i;
        tn tnVar = this.e;
        int max = (int) Math.max(ol.M(16.66f), tnVar.d + ol.M(10.0f));
        int measuredWidth = this.d.getMeasuredWidth() + ol.M(11.0f);
        if (tnVar.d > 0.0f) {
            i = ol.M(4.66f) + max;
        } else {
            i = 0;
        }
        return ol.M(11.0f) + measuredWidth + i + this.M;
    }

    public int getTextColor() {
        float f;
        int i = xtb.z6;
        stb stbVar = this.b;
        int v0 = xtb.v0(i, stbVar);
        int v02 = xtb.v0(xtb.Fi, stbVar);
        if (this.y) {
            f = 1.0f;
        } else {
            f = this.G;
        }
        return lo2.f(f, v0, v02);
    }

    private void setLayout(boolean z) {
        if (this.E == z) {
            return;
        }
        this.E = z;
    }

    @Override
    public final void addColorKeys(HashSet hashSet) {
        hashSet.add(Integer.valueOf(xtb.z6));
        hashSet.add(Integer.valueOf(xtb.Fi));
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
        na6 na6Var = this.d;
        na6Var.setVisibility(0);
        SpannableStringBuilder spannableStringBuilder = new SpannableStringBuilder();
        if (tL_forumTopic.id == 1) {
            spannableStringBuilder.append((CharSequence) "#");
            if (tL_forumTopic.hidden) {
                str = "\u200b";
            } else {
                str = " ";
            }
            spannableStringBuilder.append((CharSequence) str);
            mo2 mo2Var = new mo2(2131232152, 0);
            mo2Var.I = 0.66f;
            mo2Var.J = 0.66f;
            spannableStringBuilder.setSpan(mo2Var, 0, 1, 18);
        } else if (tL_forumTopic.icon_emoji_id != 0) {
            spannableStringBuilder.append((CharSequence) "x ");
            spannableStringBuilder.setSpan(new om(tL_forumTopic.icon_emoji_id, na6Var.getPaint().getFontMetricsInt()), 0, 1, 33);
        }
        if (!tL_forumTopic.hidden) {
            spannableStringBuilder.append((CharSequence) tL_forumTopic.title);
        }
        na6Var.setText(spannableStringBuilder);
        setSelected(z);
        h();
        e(tL_forumTopic.unread_count, zg7.s1(this.a).p2(j, this.x, null), z2);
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
        na6 na6Var = this.d;
        na6Var.setVisibility(0);
        SpannableStringBuilder spannableStringBuilder = new SpannableStringBuilder("e\u200b");
        spannableStringBuilder.setSpan(new mo2(2131231911, 0), 0, 1, 33);
        na6Var.setText(spannableStringBuilder);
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
            b7c b7cVar = new b7c(getContext());
            b7cVar.b.setColor(xtb.v0(xtb.Fi, this.b));
            imageView.setImageDrawable(b7cVar);
            i2 = 2131753049;
        } else {
            i2 = 2131754274;
        }
        String M0 = pf6.M0(i2, null);
        na6 na6Var = this.d;
        na6Var.setText(M0);
        if (!z) {
            i3 = 0;
        }
        na6Var.setVisibility(i3);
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
                    this.c = new gia(this);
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
        tn tnVar = this.e;
        if (i > 0) {
            if (z) {
                i2 = xtb.V8;
            } else {
                i2 = xtb.U8;
            }
            this.J = i2;
            tnVar.t(pf6.E(i, ','), z2, true);
        } else {
            this.J = xtb.V8;
            tnVar.t("", z2, true);
        }
        if (z2 && this.K < i) {
            ValueAnimator valueAnimator = this.L;
            if (valueAnimator != null) {
                valueAnimator.cancel();
                this.L = null;
            }
            ValueAnimator ofFloat = ValueAnimator.ofFloat(0.0f, 1.0f);
            this.L = ofFloat;
            ofFloat.addUpdateListener(new c7c(this, (byte) 0));
            this.L.addListener(new kfb(this, (byte) 8));
            z00.o(2.0f, this.L);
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
        na6 na6Var = this.d;
        na6Var.setVisibility(0);
        SpannableStringBuilder spannableStringBuilder = new SpannableStringBuilder("x");
        ye6 ye6Var = new ye6(ol.M(42.0f), na6Var);
        ye6Var.e = 0.95f;
        spannableStringBuilder.setSpan(ye6Var, 0, 1, 33);
        na6Var.setText(spannableStringBuilder);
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
        long n = uh3.n(tL_forumTopic.from_id);
        if (this.x == n) {
            z2 = true;
        } else {
            z2 = false;
        }
        this.x = n;
        this.h.setVisibility(8);
        na6 na6Var = this.d;
        na6Var.setVisibility(0);
        dd0 dd0Var = this.F;
        int i = this.a;
        if (dd0Var == null) {
            dd0 dd0Var2 = new dd0(18.0f, i, na6Var);
            this.F = dd0Var2;
            dd0Var2.w = false;
        }
        SpannableStringBuilder spannableStringBuilder = new SpannableStringBuilder();
        TLObject b2 = zg7.s1(i).b2(n);
        if (b2 != null) {
            spannableStringBuilder.append((CharSequence) "x  ");
            dd0 dd0Var3 = this.F;
            oc0 oc0Var = dd0Var3.c;
            oc0Var.o(b2);
            dd0Var3.b.U(b2, oc0Var, null);
            spannableStringBuilder.setSpan(this.F, 0, 1, 33);
        }
        spannableStringBuilder.append((CharSequence) uh3.k(ygc.t0, n));
        na6Var.setText(TextUtils.ellipsize(spannableStringBuilder, na6Var.getPaint(), ol.M(150.0f), TextUtils.TruncateAt.END));
        setSelected(z);
        e(tL_forumTopic.unread_count, zg7.s1(i).p2(j, n, null), z2);
        if (this.s) {
            this.s = false;
        }
    }

    public long getTopicId() {
        return this.x;
    }

    public final void h() {
        int textColor = getTextColor();
        na6 na6Var = this.d;
        na6Var.setTextColor(textColor);
        na6Var.setEmojiColor(textColor);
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
        int M = ol.M(11.0f);
        int i7 = i6 / 2;
        na6 na6Var = this.d;
        na6Var.layout(M, i7 - (na6Var.getMeasuredHeight() / 2), na6Var.getMeasuredWidth() + ol.M(11.0f), (na6Var.getMeasuredHeight() / 2) + i7);
        int i8 = (this.e.d > 0.0f ? 1 : (this.e.d == 0.0f ? 0 : -1));
        oo4 oo4Var = this.f;
        if (i8 > 0) {
            oo4Var.layout(((i5 - ol.M(11.0f)) - this.M) - oo4Var.getMeasuredWidth(), i7 - (oo4Var.getMeasuredHeight() / 2), (i5 - ol.M(11.0f)) - this.M, (oo4Var.getMeasuredHeight() / 2) + i7);
        } else {
            int M2 = ol.M(11.0f);
            int M3 = ol.M(4.66f);
            int measuredWidth2 = na6Var.getMeasuredWidth() + ol.M(11.0f);
            oo4Var.layout(M3 + na6Var.getMeasuredWidth() + M2, i7 - (oo4Var.getMeasuredHeight() / 2), oo4Var.getMeasuredWidth() + ol.M(4.66f) + measuredWidth2, (oo4Var.getMeasuredHeight() / 2) + i7);
        }
        if (this.w != 0 && oo4Var.getLeft() != this.w) {
            oo4Var.setTranslationX((-oo4Var.getLeft()) + this.w);
            oo4Var.animate().translationX(0.0f).setDuration(320L).setInterpolator(j63.h).start();
        }
        this.w = oo4Var.getLeft();
    }

    @Override
    public final void onMeasure(int i, int i2) {
        this.d.measure(i, i2);
        super.onMeasure(View.MeasureSpec.makeMeasureSpec(getMeasuringWidth(), 1073741824), View.MeasureSpec.makeMeasureSpec(ol.M(36.0f), 1073741824));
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
        ofFloat.addUpdateListener(new c7c(this, (byte) 1));
        this.I.addListener(new t6a((byte) 10, this, z));
        this.I.setInterpolator(j63.h);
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
            if (imageView != null && (imageView.getDrawable() instanceof b7c)) {
                ((b7c) imageView.getDrawable()).b.setColor(xtb.v0(xtb.Fi, this.b));
                imageView.invalidate();
            }
        } catch (Exception e) {
            ve4.g(e, true);
        }
    }
}
