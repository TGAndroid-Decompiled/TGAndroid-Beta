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
    public ed0 F;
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
    public final oa6 d;
    public final un e;
    public final po4 f;
    public final ImageView h;
    public boolean n;
    public final um r;
    public boolean s;
    public int w;
    public long x;
    public boolean y;

    public e7c(int i, stb stbVar, Context context) {
        super(context);
        this.r = new um(360L, this, k63.h);
        this.s = false;
        this.y = false;
        this.E = false;
        this.J = wtb.U8;
        this.M = 0;
        this.a = i;
        this.b = stbVar;
        setClipChildren(false);
        setClipToPadding(false);
        oa6 oa6Var = new oa6(context, stbVar);
        this.d = oa6Var;
        oa6Var.setTextSize(1, 14.0f);
        oa6Var.setTypeface(pl.o());
        addView(oa6Var, sye.d(-2, -2.0f, 19, 11.0f, 0.0f, 11.0f, 0.0f));
        d5f.a(oa6Var);
        ImageView imageView = new ImageView(context);
        this.h = imageView;
        addView(imageView, sye.e(34, 34, 17));
        un unVar = new un(false, false, false);
        this.e = unVar;
        unVar.w(pl.M(11.0f));
        unVar.x(pl.o());
        unVar.N = pl.q.x;
        unVar.b = 17;
        po4 po4Var = new po4(this, context, stbVar);
        this.f = po4Var;
        addView(po4Var, sye.d(-2, -2.0f, 21, 4.66f, 0.0f, 11.0f, 0.0f));
        d5f.a(po4Var);
        h();
    }

    private int getMeasuringWidth() {
        int i;
        un unVar = this.e;
        int max = (int) Math.max(pl.M(16.66f), unVar.d + pl.M(10.0f));
        int measuredWidth = this.d.getMeasuredWidth() + pl.M(11.0f);
        if (unVar.d > 0.0f) {
            i = pl.M(4.66f) + max;
        } else {
            i = 0;
        }
        return pl.M(11.0f) + measuredWidth + i + this.M;
    }

    public int getTextColor() {
        float f;
        int i = wtb.z6;
        stb stbVar = this.b;
        int v0 = wtb.v0(i, stbVar);
        int v02 = wtb.v0(wtb.Fi, stbVar);
        if (this.y) {
            f = 1.0f;
        } else {
            f = this.G;
        }
        return mo2.f(f, v0, v02);
    }

    private void setLayout(boolean z) {
        if (this.E == z) {
            return;
        }
        this.E = z;
    }

    @Override
    public final void addColorKeys(HashSet hashSet) {
        hashSet.add(Integer.valueOf(wtb.z6));
        hashSet.add(Integer.valueOf(wtb.Fi));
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
        oa6 oa6Var = this.d;
        oa6Var.setVisibility(0);
        SpannableStringBuilder spannableStringBuilder = new SpannableStringBuilder();
        if (tL_forumTopic.id == 1) {
            spannableStringBuilder.append((CharSequence) "#");
            if (tL_forumTopic.hidden) {
                str = "\u200b";
            } else {
                str = " ";
            }
            spannableStringBuilder.append((CharSequence) str);
            no2 no2Var = new no2(2131232152, 0);
            no2Var.I = 0.66f;
            no2Var.J = 0.66f;
            spannableStringBuilder.setSpan(no2Var, 0, 1, 18);
        } else if (tL_forumTopic.icon_emoji_id != 0) {
            spannableStringBuilder.append((CharSequence) "x ");
            spannableStringBuilder.setSpan(new pm(tL_forumTopic.icon_emoji_id, oa6Var.getPaint().getFontMetricsInt()), 0, 1, 33);
        }
        if (!tL_forumTopic.hidden) {
            spannableStringBuilder.append((CharSequence) tL_forumTopic.title);
        }
        oa6Var.setText(spannableStringBuilder);
        setSelected(z);
        h();
        e(tL_forumTopic.unread_count, ah7.s1(this.a).p2(j, this.x, null), z2);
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
        oa6 oa6Var = this.d;
        oa6Var.setVisibility(0);
        SpannableStringBuilder spannableStringBuilder = new SpannableStringBuilder("e\u200b");
        spannableStringBuilder.setSpan(new no2(2131231911, 0), 0, 1, 33);
        oa6Var.setText(spannableStringBuilder);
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
            b7cVar.b.setColor(wtb.v0(wtb.Fi, this.b));
            imageView.setImageDrawable(b7cVar);
            i2 = 2131753049;
        } else {
            i2 = 2131754274;
        }
        String M0 = qf6.M0(i2, null);
        oa6 oa6Var = this.d;
        oa6Var.setText(M0);
        if (!z) {
            i3 = 0;
        }
        oa6Var.setVisibility(i3);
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
        un unVar = this.e;
        if (i > 0) {
            if (z) {
                i2 = wtb.V8;
            } else {
                i2 = wtb.U8;
            }
            this.J = i2;
            unVar.t(qf6.E(i, ','), z2, true);
        } else {
            this.J = wtb.V8;
            unVar.t("", z2, true);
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
            a10.o(2.0f, this.L);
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
        oa6 oa6Var = this.d;
        oa6Var.setVisibility(0);
        SpannableStringBuilder spannableStringBuilder = new SpannableStringBuilder("x");
        ze6 ze6Var = new ze6(pl.M(42.0f), oa6Var);
        ze6Var.e = 0.95f;
        spannableStringBuilder.setSpan(ze6Var, 0, 1, 33);
        oa6Var.setText(spannableStringBuilder);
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
        long n = vh3.n(tL_forumTopic.from_id);
        if (this.x == n) {
            z2 = true;
        } else {
            z2 = false;
        }
        this.x = n;
        this.h.setVisibility(8);
        oa6 oa6Var = this.d;
        oa6Var.setVisibility(0);
        ed0 ed0Var = this.F;
        int i = this.a;
        if (ed0Var == null) {
            ed0 ed0Var2 = new ed0(18.0f, i, oa6Var);
            this.F = ed0Var2;
            ed0Var2.w = false;
        }
        SpannableStringBuilder spannableStringBuilder = new SpannableStringBuilder();
        TLObject b2 = ah7.s1(i).b2(n);
        if (b2 != null) {
            spannableStringBuilder.append((CharSequence) "x  ");
            ed0 ed0Var3 = this.F;
            pc0 pc0Var = ed0Var3.c;
            pc0Var.o(b2);
            ed0Var3.b.U(b2, pc0Var, null);
            spannableStringBuilder.setSpan(this.F, 0, 1, 33);
        }
        spannableStringBuilder.append((CharSequence) vh3.k(ygc.t0, n));
        oa6Var.setText(TextUtils.ellipsize(spannableStringBuilder, oa6Var.getPaint(), pl.M(150.0f), TextUtils.TruncateAt.END));
        setSelected(z);
        e(tL_forumTopic.unread_count, ah7.s1(i).p2(j, n, null), z2);
        if (this.s) {
            this.s = false;
        }
    }

    public long getTopicId() {
        return this.x;
    }

    public final void h() {
        int textColor = getTextColor();
        oa6 oa6Var = this.d;
        oa6Var.setTextColor(textColor);
        oa6Var.setEmojiColor(textColor);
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
        int M = pl.M(11.0f);
        int i7 = i6 / 2;
        oa6 oa6Var = this.d;
        oa6Var.layout(M, i7 - (oa6Var.getMeasuredHeight() / 2), oa6Var.getMeasuredWidth() + pl.M(11.0f), (oa6Var.getMeasuredHeight() / 2) + i7);
        int i8 = (this.e.d > 0.0f ? 1 : (this.e.d == 0.0f ? 0 : -1));
        po4 po4Var = this.f;
        if (i8 > 0) {
            po4Var.layout(((i5 - pl.M(11.0f)) - this.M) - po4Var.getMeasuredWidth(), i7 - (po4Var.getMeasuredHeight() / 2), (i5 - pl.M(11.0f)) - this.M, (po4Var.getMeasuredHeight() / 2) + i7);
        } else {
            int M2 = pl.M(11.0f);
            int M3 = pl.M(4.66f);
            int measuredWidth2 = oa6Var.getMeasuredWidth() + pl.M(11.0f);
            po4Var.layout(M3 + oa6Var.getMeasuredWidth() + M2, i7 - (po4Var.getMeasuredHeight() / 2), po4Var.getMeasuredWidth() + pl.M(4.66f) + measuredWidth2, (po4Var.getMeasuredHeight() / 2) + i7);
        }
        if (this.w != 0 && po4Var.getLeft() != this.w) {
            po4Var.setTranslationX((-po4Var.getLeft()) + this.w);
            po4Var.animate().translationX(0.0f).setDuration(320L).setInterpolator(k63.h).start();
        }
        this.w = po4Var.getLeft();
    }

    @Override
    public final void onMeasure(int i, int i2) {
        this.d.measure(i, i2);
        super.onMeasure(View.MeasureSpec.makeMeasureSpec(getMeasuringWidth(), 1073741824), View.MeasureSpec.makeMeasureSpec(pl.M(36.0f), 1073741824));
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
        this.I.setInterpolator(k63.h);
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
                ((b7c) imageView.getDrawable()).b.setColor(wtb.v0(wtb.Fi, this.b));
                imageView.invalidate();
            }
        } catch (Exception e) {
            ve4.g(e, true);
        }
    }
}
