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
public final class nq0 extends View implements zxb {
    public final zv9 E;
    public boolean F;
    public int G;
    public gb9 H;
    public int I;
    public int J;
    public final RectF a;
    public final Paint b;
    public final TextPaint c;
    public final kq0 d;
    public final gb9 e;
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
        gb9 gb9Var = new gb9(2131623945, bm.M(20.0f), bm.M(20.0f));
        this.e = gb9Var;
        this.n = ki6.M0(2131752866, null);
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
        int v0 = gyb.v0(null, gyb.zi, false);
        this.G = v0;
        zv9 g0 = gyb.g0(M, M, M, M, 0, v0, v0);
        this.E = g0;
        g0.setCallback(this);
        gb9Var.setCallback(this);
        gb9Var.N(this);
        setContentDescription(ki6.M0(2131754913, "AccDescrBotMenu"));
    }

    @Override
    public final void addColorKeys(HashSet hashSet) {
        hashSet.add(Integer.valueOf(gyb.Of));
        hashSet.add(Integer.valueOf(gyb.Qf));
        hashSet.add(Integer.valueOf(gyb.zi));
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
                this.a.set(0.0f, 0.0f, ss9.u(this.s, bm.M(4.0f), interpolation, bm.M(40.0f)), getMeasuredHeight());
                canvas.drawRoundRect(this.a, bm.M(16.0f), bm.M(16.0f), this.b);
                int v0 = gyb.v0(null, gyb.zi, false);
                if (v0 != this.G) {
                    zv9 zv9Var = this.E;
                    this.G = v0;
                    gyb.F1(zv9Var, v0, true);
                }
                zv9 zv9Var2 = this.E;
                RectF rectF = this.a;
                zv9Var2.setBounds((int) rectF.left, (int) rectF.top, (int) rectF.right, (int) rectF.bottom);
                this.E.draw(canvas);
            }
            if (this.x) {
                canvas.save();
                canvas.translate(bm.M(9.5f), bm.M(6.0f));
                gb9 gb9Var = this.e;
                gb9Var.setBounds(0, 0, gb9Var.b, gb9Var.c);
                gb9Var.draw(canvas);
                canvas.restore();
                if (gb9Var.l0) {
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
            StaticLayout c = nab.c(m, textPaint, i3, Layout.Alignment.ALIGN_NORMAL, 0.0f, TextUtils.TruncateAt.END, i3, 1, true);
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
            M = ss9.v(4.0f, (int) this.s, M);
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
                gb9 gb9Var = this.e;
                gb9Var.stop();
                gb9Var.h = true;
                if (z) {
                    i = gb9Var.e[0];
                }
                gb9Var.L(i);
                gb9Var.start();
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
            this.b.setColor(gyb.v0(null, gyb.Of, false));
            int v0 = gyb.v0(null, gyb.Qf, false);
            kq0 kq0Var = this.d;
            kq0Var.k = v0;
            kq0Var.j = v0;
            gb9 gb9Var = this.e;
            if (gb9Var != null && (gb9Var != this.H || v0 != this.I)) {
                this.H = gb9Var;
                this.I = v0;
                gb9Var.setColorFilter(new PorterDuffColorFilter(v0, PorterDuff.Mode.SRC_IN));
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
