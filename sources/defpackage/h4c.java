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
public final class h4c extends FrameLayout implements tqb {
    public boolean E;
    public gd0 F;
    public float G;
    public boolean H;
    public ValueAnimator I;
    public int J;
    public int K;
    public ValueAnimator L;
    public int M;
    public final int a;
    public final wqb b;
    public lfa c;
    public final n86 d;
    public final io e;
    public final zc f;
    public final ImageView h;
    public boolean n;
    public final mn r;
    public boolean s;
    public int w;
    public long x;
    public boolean y;

    public h4c(int i, wqb wqbVar, Context context) {
        super(context);
        this.r = new mn(360L, this, r53.h);
        this.s = false;
        this.y = false;
        this.E = false;
        this.J = brb.U8;
        this.M = 0;
        this.a = i;
        this.b = wqbVar;
        setClipChildren(false);
        setClipToPadding(false);
        n86 n86Var = new n86(context, wqbVar);
        this.d = n86Var;
        n86Var.setTextSize(1, 14.0f);
        n86Var.setTypeface(hm.o());
        addView(n86Var, dve.d(-2, -2.0f, 19, 11.0f, 0.0f, 11.0f, 0.0f));
        s1f.a(n86Var);
        ImageView imageView = new ImageView(context);
        this.h = imageView;
        addView(imageView, dve.e(34, 34, 17));
        io ioVar = new io(false, false, false);
        this.e = ioVar;
        ioVar.w(hm.L(11.0f));
        ioVar.x(hm.o());
        ioVar.N = hm.q.x;
        ioVar.b = 17;
        zc zcVar = new zc(this, context, wqbVar);
        this.f = zcVar;
        addView(zcVar, dve.d(-2, -2.0f, 21, 4.66f, 0.0f, 11.0f, 0.0f));
        s1f.a(zcVar);
        h();
    }

    private int getMeasuringWidth() {
        int i;
        io ioVar = this.e;
        int max = (int) Math.max(hm.L(16.66f), ioVar.d + hm.L(10.0f));
        int measuredWidth = this.d.getMeasuredWidth() + hm.L(11.0f);
        if (ioVar.d > 0.0f) {
            i = hm.L(4.66f) + max;
        } else {
            i = 0;
        }
        return hm.L(11.0f) + measuredWidth + i + this.M;
    }

    public int getTextColor() {
        float f;
        int i = brb.z6;
        wqb wqbVar = this.b;
        int v0 = brb.v0(i, wqbVar);
        int v02 = brb.v0(brb.Fi, wqbVar);
        if (this.y) {
            f = 1.0f;
        } else {
            f = this.G;
        }
        return co2.f(f, v0, v02);
    }

    private void setLayout(boolean z) {
        if (this.E == z) {
            return;
        }
        this.E = z;
    }

    @Override
    public final void addColorKeys(HashSet hashSet) {
        hashSet.add(Integer.valueOf(brb.z6));
        hashSet.add(Integer.valueOf(brb.Fi));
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
        n86 n86Var = this.d;
        n86Var.setVisibility(0);
        SpannableStringBuilder spannableStringBuilder = new SpannableStringBuilder();
        if (tL_forumTopic.id == 1) {
            spannableStringBuilder.append((CharSequence) "#");
            if (tL_forumTopic.hidden) {
                str = "\u200b";
            } else {
                str = " ";
            }
            spannableStringBuilder.append((CharSequence) str);
            do2 do2Var = new do2(2131232150, 0);
            do2Var.I = 0.66f;
            do2Var.J = 0.66f;
            spannableStringBuilder.setSpan(do2Var, 0, 1, 18);
        } else if (tL_forumTopic.icon_emoji_id != 0) {
            spannableStringBuilder.append((CharSequence) "x ");
            spannableStringBuilder.setSpan(new hn(tL_forumTopic.icon_emoji_id, n86Var.getPaint().getFontMetricsInt()), 0, 1, 33);
        }
        if (!tL_forumTopic.hidden) {
            spannableStringBuilder.append((CharSequence) tL_forumTopic.title);
        }
        n86Var.setText(spannableStringBuilder);
        setSelected(z);
        h();
        e(tL_forumTopic.unread_count, ye7.t1(this.a).q2(j, this.x, null), z2);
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
        n86 n86Var = this.d;
        n86Var.setVisibility(0);
        SpannableStringBuilder spannableStringBuilder = new SpannableStringBuilder("e\u200b");
        spannableStringBuilder.setSpan(new do2(2131231909, 0), 0, 1, 33);
        n86Var.setText(spannableStringBuilder);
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
            e4c e4cVar = new e4c(getContext());
            e4cVar.b.setColor(brb.v0(brb.Fi, this.b));
            imageView.setImageDrawable(e4cVar);
            i2 = 2131753025;
        } else {
            i2 = 2131754250;
        }
        String M0 = nd6.M0(i2, null);
        n86 n86Var = this.d;
        n86Var.setText(M0);
        if (!z) {
            i3 = 0;
        }
        n86Var.setVisibility(i3);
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
                    this.c = new lfa(this);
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
                i2 = brb.V8;
            } else {
                i2 = brb.U8;
            }
            this.J = i2;
            ioVar.t(nd6.E(i, ','), z2, true);
        } else {
            this.J = brb.V8;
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
            ofFloat.addUpdateListener(new f4c(this, (byte) 0));
            this.L.addListener(new ocb(this, (byte) 8));
            b10.o(2.0f, this.L);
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
        n86 n86Var = this.d;
        n86Var.setVisibility(0);
        SpannableStringBuilder spannableStringBuilder = new SpannableStringBuilder("x");
        xc6 xc6Var = new xc6(hm.L(42.0f), n86Var);
        xc6Var.e = 0.95f;
        spannableStringBuilder.setSpan(xc6Var, 0, 1, 33);
        n86Var.setText(spannableStringBuilder);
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
        long n = fh3.n(tL_forumTopic.from_id);
        if (this.x == n) {
            z2 = true;
        } else {
            z2 = false;
        }
        this.x = n;
        this.h.setVisibility(8);
        n86 n86Var = this.d;
        n86Var.setVisibility(0);
        gd0 gd0Var = this.F;
        int i = this.a;
        if (gd0Var == null) {
            gd0 gd0Var2 = new gd0(18.0f, i, n86Var);
            this.F = gd0Var2;
            gd0Var2.w = false;
        }
        SpannableStringBuilder spannableStringBuilder = new SpannableStringBuilder();
        TLObject c2 = ye7.t1(i).c2(n);
        if (c2 != null) {
            spannableStringBuilder.append((CharSequence) "x  ");
            gd0 gd0Var3 = this.F;
            rc0 rc0Var = gd0Var3.c;
            rc0Var.o(c2);
            gd0Var3.b.U(c2, rc0Var, null);
            spannableStringBuilder.setSpan(this.F, 0, 1, 33);
        }
        spannableStringBuilder.append((CharSequence) fh3.k(aec.t0, n));
        n86Var.setText(TextUtils.ellipsize(spannableStringBuilder, n86Var.getPaint(), hm.L(150.0f), TextUtils.TruncateAt.END));
        setSelected(z);
        e(tL_forumTopic.unread_count, ye7.t1(i).q2(j, n, null), z2);
        if (this.s) {
            this.s = false;
        }
    }

    public long getTopicId() {
        return this.x;
    }

    public final void h() {
        int textColor = getTextColor();
        n86 n86Var = this.d;
        n86Var.setTextColor(textColor);
        n86Var.setEmojiColor(textColor);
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
        int L = hm.L(11.0f);
        int i7 = i6 / 2;
        n86 n86Var = this.d;
        n86Var.layout(L, i7 - (n86Var.getMeasuredHeight() / 2), n86Var.getMeasuredWidth() + hm.L(11.0f), (n86Var.getMeasuredHeight() / 2) + i7);
        int i8 = (this.e.d > 0.0f ? 1 : (this.e.d == 0.0f ? 0 : -1));
        zc zcVar = this.f;
        if (i8 > 0) {
            zcVar.layout(((i5 - hm.L(11.0f)) - this.M) - zcVar.getMeasuredWidth(), i7 - (zcVar.getMeasuredHeight() / 2), (i5 - hm.L(11.0f)) - this.M, (zcVar.getMeasuredHeight() / 2) + i7);
        } else {
            int L2 = hm.L(11.0f);
            int L3 = hm.L(4.66f);
            int measuredWidth2 = n86Var.getMeasuredWidth() + hm.L(11.0f);
            zcVar.layout(L3 + n86Var.getMeasuredWidth() + L2, i7 - (zcVar.getMeasuredHeight() / 2), zcVar.getMeasuredWidth() + hm.L(4.66f) + measuredWidth2, (zcVar.getMeasuredHeight() / 2) + i7);
        }
        if (this.w != 0 && zcVar.getLeft() != this.w) {
            zcVar.setTranslationX((-zcVar.getLeft()) + this.w);
            zcVar.animate().translationX(0.0f).setDuration(320L).setInterpolator(r53.h).start();
        }
        this.w = zcVar.getLeft();
    }

    @Override
    public final void onMeasure(int i, int i2) {
        this.d.measure(i, i2);
        super.onMeasure(View.MeasureSpec.makeMeasureSpec(getMeasuringWidth(), 1073741824), View.MeasureSpec.makeMeasureSpec(hm.L(36.0f), 1073741824));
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
        ofFloat.addUpdateListener(new f4c(this, (byte) 1));
        this.I.addListener(new b4a((byte) 10, this, z));
        this.I.setInterpolator(r53.h);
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
            if (imageView != null && (imageView.getDrawable() instanceof e4c)) {
                ((e4c) imageView.getDrawable()).b.setColor(brb.v0(brb.Fi, this.b));
                imageView.invalidate();
            }
        } catch (Exception e) {
            fd4.g(e, true);
        }
    }
}
