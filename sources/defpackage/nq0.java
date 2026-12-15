package defpackage;

import android.content.Context;
import android.graphics.Canvas;
import android.graphics.Paint;
import android.graphics.PorterDuff;
import android.graphics.PorterDuffColorFilter;
import android.graphics.RectF;
import android.graphics.drawable.Drawable;
import android.text.Layout;
import android.text.StaticLayout;
import android.text.TextPaint;
import android.text.TextUtils;
import android.view.View;
import java.util.HashSet;
public final class nq0 extends View implements xxb {
    public final xv9 E;
    public boolean F;
    public int G;
    public eb9 H;
    public int I;
    public int J;
    public final RectF a;
    public final Paint b;
    public final TextPaint c;
    public final kq0 d;
    public final eb9 e;
    public boolean f;
    public float h;
    public String n;
    public StaticLayout r;
    public float s;
    public boolean w;
    public boolean x;
    public boolean y;

    public nq0(Context context) {
        super(context);
        this.a = new RectF();
        this.b = new Paint(1);
        TextPaint textPaint = new TextPaint(1);
        this.c = textPaint;
        kq0 kq0Var = new kq0(this);
        this.d = kq0Var;
        eb9 eb9Var = new eb9(2131623945, bm.M(20.0f), bm.M(20.0f));
        this.e = eb9Var;
        this.n = ii6.M0(2131752866, null);
        this.F = true;
        updateColors();
        kq0Var.n = true;
        kq0Var.h = false;
        kq0Var.a(false, 0.0f);
        kq0Var.setCallback(this);
        textPaint.setTypeface(bm.o());
        kq0Var.a.setStrokeCap(Paint.Cap.ROUND);
        kq0Var.l = true;
        int M = bm.M(16.0f);
        int v0 = eyb.v0(null, eyb.zi, false);
        this.G = v0;
        xv9 g0 = eyb.g0(M, M, M, M, 0, v0, v0);
        this.E = g0;
        g0.setCallback(this);
        eb9Var.setCallback(this);
        eb9Var.N(this);
        setContentDescription(ii6.M0(2131754913, "AccDescrBotMenu"));
    }

    @Override
    public final void addColorKeys(HashSet hashSet) {
        hashSet.add(Integer.valueOf(eyb.Of));
        hashSet.add(Integer.valueOf(eyb.Qf));
        hashSet.add(Integer.valueOf(eyb.zi));
    }

    @Override
    public final void dispatchDraw(Canvas canvas) {
        boolean z;
        if (this.r != null) {
            boolean z2 = this.f;
            float f = this.h;
            if (z2) {
                if (f != 1.0f) {
                    float f2 = f + 0.10666667f;
                    this.h = f2;
                    if (f2 > 1.0f) {
                        this.h = 1.0f;
                    } else {
                        invalidate();
                    }
                    z = true;
                }
                z = false;
            } else {
                if (f != 0.0f) {
                    float f3 = f - 0.10666667f;
                    this.h = f3;
                    if (f3 < 0.0f) {
                        this.h = 0.0f;
                    } else {
                        invalidate();
                    }
                    z = true;
                }
                z = false;
            }
            float interpolation = f73.f.getInterpolation(this.h);
            if (z && interpolation > 0.0f) {
                this.c.setAlpha((int) (255.0f * interpolation));
            }
            if (this.F) {
                this.a.set(0.0f, 0.0f, qs9.u(this.s, bm.M(4.0f), interpolation, bm.M(40.0f)), getMeasuredHeight());
                canvas.drawRoundRect(this.a, bm.M(16.0f), bm.M(16.0f), this.b);
                int v0 = eyb.v0(null, eyb.zi, false);
                if (v0 != this.G) {
                    xv9 xv9Var = this.E;
                    this.G = v0;
                    eyb.F1(xv9Var, v0, true);
                }
                xv9 xv9Var2 = this.E;
                RectF rectF = this.a;
                xv9Var2.setBounds((int) rectF.left, (int) rectF.top, (int) rectF.right, (int) rectF.bottom);
                this.E.draw(canvas);
            }
            if (this.x) {
                canvas.save();
                canvas.translate(bm.M(9.5f), bm.M(6.0f));
                eb9 eb9Var = this.e;
                eb9Var.setBounds(0, 0, eb9Var.b, eb9Var.c);
                eb9Var.draw(canvas);
                canvas.restore();
                if (eb9Var.l0) {
                    invalidate();
                }
            } else {
                canvas.save();
                canvas.translate(bm.M(8.0f), bm.M(4.0f));
                this.d.draw(canvas);
                canvas.restore();
            }
            if (interpolation > 0.0f) {
                canvas.save();
                canvas.translate(bm.M(34.0f), (getMeasuredHeight() - this.r.getHeight()) / 2.0f);
                this.r.draw(canvas);
                canvas.restore();
            }
        }
        super.dispatchDraw(canvas);
    }

    @Override
    public final void drawableStateChanged() {
        super.drawableStateChanged();
        this.E.setState(getDrawableState());
    }

    @Override
    public final void jumpDrawablesToCurrentState() {
        super.jumpDrawablesToCurrentState();
        this.E.jumpToCurrentState();
    }

    @Override
    public final void onMeasure(int i, int i2) {
        float f;
        int size = (View.MeasureSpec.getSize(i2) + View.MeasureSpec.getSize(i)) << 16;
        if (this.J != size || this.r == null) {
            this.d.setBounds(0, 0, getMeasuredWidth(), getMeasuredHeight());
            TextPaint textPaint = this.c;
            textPaint.setTextSize(bm.M(15.0f));
            this.J = size;
            CharSequence m = ry3.m(this.n, textPaint.getFontMetricsInt(), false, null, 0);
            int i3 = (int) (bm.q.x * 0.6f);
            StaticLayout c = lab.c(m, textPaint, i3, Layout.Alignment.ALIGN_NORMAL, 0.0f, TextUtils.TruncateAt.END, i3, 1, true);
            this.r = c;
            if (c.getLineCount() > 0) {
                f = this.r.getLineWidth(0);
            } else {
                f = 0.0f;
            }
            this.s = f;
        }
        int M = bm.M(40.0f);
        if (this.f) {
            M = qs9.v(4.0f, (int) this.s, M);
        }
        super.onMeasure(View.MeasureSpec.makeMeasureSpec(M, 1073741824), View.MeasureSpec.makeMeasureSpec(bm.M(32.0f), 1073741824));
    }

    public void setDrawBackgroundDrawable(boolean z) {
        this.F = z;
        invalidate();
    }

    public void setOpened(boolean z) {
        float f;
        if (this.w != z) {
            this.w = z;
        }
        int i = 1;
        if (this.x) {
            if (this.y != z) {
                eb9 eb9Var = this.e;
                eb9Var.stop();
                eb9Var.h = true;
                if (z) {
                    i = eb9Var.e[0];
                }
                eb9Var.L(i);
                eb9Var.start();
                this.y = z;
                return;
            }
            return;
        }
        if (z) {
            f = 1.0f;
        } else {
            f = 0.0f;
        }
        this.d.a(true, f);
    }

    public void setWebView(boolean z) {
        this.x = z;
        invalidate();
    }

    @Override
    public final void updateColors() {
        TextPaint textPaint = this.c;
        try {
            this.b.setColor(eyb.v0(null, eyb.Of, false));
            int v0 = eyb.v0(null, eyb.Qf, false);
            kq0 kq0Var = this.d;
            kq0Var.k = v0;
            kq0Var.j = v0;
            eb9 eb9Var = this.e;
            if (eb9Var != null && (eb9Var != this.H || v0 != this.I)) {
                this.H = eb9Var;
                this.I = v0;
                eb9Var.setColorFilter(new PorterDuffColorFilter(v0, PorterDuff.Mode.SRC_IN));
            }
            int alpha = textPaint.getAlpha();
            textPaint.setColor(v0);
            if (alpha != 255) {
                textPaint.setAlpha(alpha);
            }
            invalidate();
        } catch (Exception e) {
            cg4.g(e, true);
        }
    }

    @Override
    public final boolean verifyDrawable(Drawable drawable) {
        if (!super.verifyDrawable(drawable) && this.E != drawable) {
            return false;
        }
        return true;
    }
}
