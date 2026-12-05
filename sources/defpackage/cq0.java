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
public final class cq0 extends View implements evb {
    public final fg0 E;
    public boolean F;
    public int G;
    public u89 H;
    public int I;
    public int J;
    public final RectF a;
    public final Paint b;
    public final TextPaint c;
    public final zp0 d;
    public final u89 e;
    public boolean f;
    public float h;
    public String n;
    public StaticLayout r;
    public float s;
    public boolean w;
    public boolean x;
    public boolean y;

    public cq0(Context context) {
        super(context);
        this.a = new RectF();
        this.b = new Paint(1);
        TextPaint textPaint = new TextPaint(1);
        this.c = textPaint;
        zp0 zp0Var = new zp0(this);
        this.d = zp0Var;
        u89 u89Var = new u89(2131623945, pl.M(20.0f), pl.M(20.0f));
        this.e = u89Var;
        this.n = ag6.M0(2131752864, null);
        this.F = true;
        updateColors();
        zp0Var.n = true;
        zp0Var.h = false;
        zp0Var.a(false, 0.0f);
        zp0Var.setCallback(this);
        textPaint.setTypeface(pl.o());
        zp0Var.a.setStrokeCap(Paint.Cap.ROUND);
        zp0Var.l = true;
        int M = pl.M(16.0f);
        int w0 = lvb.w0(null, lvb.Hi, false);
        this.G = w0;
        fg0 i0 = lvb.i0(M, M, M, M, 0, w0, w0);
        this.E = i0;
        i0.setCallback(this);
        u89Var.setCallback(this);
        u89Var.N(this);
        setContentDescription(ag6.M0(2131754913, "AccDescrBotMenu"));
    }

    @Override
    public final void addColorKeys(HashSet hashSet) {
        hashSet.add(Integer.valueOf(lvb.Uf));
        hashSet.add(Integer.valueOf(lvb.Wf));
        hashSet.add(Integer.valueOf(lvb.Hi));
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
            float interpolation = j63.f.getInterpolation(this.h);
            if (z && interpolation > 0.0f) {
                this.c.setAlpha((int) (255.0f * interpolation));
            }
            if (this.F) {
                this.a.set(0.0f, 0.0f, io9.u(this.s, pl.M(4.0f), interpolation, pl.M(40.0f)), getMeasuredHeight());
                canvas.drawRoundRect(this.a, pl.M(16.0f), pl.M(16.0f), this.b);
                int w0 = lvb.w0(null, lvb.Hi, false);
                if (w0 != this.G) {
                    fg0 fg0Var = this.E;
                    this.G = w0;
                    lvb.F1(fg0Var, w0, true);
                }
                fg0 fg0Var2 = this.E;
                RectF rectF = this.a;
                fg0Var2.setBounds((int) rectF.left, (int) rectF.top, (int) rectF.right, (int) rectF.bottom);
                this.E.draw(canvas);
            }
            if (this.x) {
                canvas.save();
                canvas.translate(pl.M(9.5f), pl.M(6.0f));
                u89 u89Var = this.e;
                u89Var.setBounds(0, 0, u89Var.b, u89Var.c);
                u89Var.draw(canvas);
                canvas.restore();
                if (u89Var.l0) {
                    invalidate();
                }
            } else {
                canvas.save();
                canvas.translate(pl.M(8.0f), pl.M(4.0f));
                this.d.draw(canvas);
                canvas.restore();
            }
            if (interpolation > 0.0f) {
                canvas.save();
                canvas.translate(pl.M(34.0f), (getMeasuredHeight() - this.r.getHeight()) / 2.0f);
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
            textPaint.setTextSize(pl.M(15.0f));
            this.J = size;
            CharSequence m = ux3.m(this.n, textPaint.getFontMetricsInt(), false, null, 0);
            int i3 = (int) (pl.q.x * 0.6f);
            StaticLayout c = u7b.c(m, textPaint, i3, Layout.Alignment.ALIGN_NORMAL, 0.0f, TextUtils.TruncateAt.END, i3, 1, true);
            this.r = c;
            if (c.getLineCount() > 0) {
                f = this.r.getLineWidth(0);
            } else {
                f = 0.0f;
            }
            this.s = f;
        }
        int M = pl.M(40.0f);
        if (this.f) {
            M = io9.v(4.0f, (int) this.s, M);
        }
        super.onMeasure(View.MeasureSpec.makeMeasureSpec(M, 1073741824), View.MeasureSpec.makeMeasureSpec(pl.M(32.0f), 1073741824));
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
                u89 u89Var = this.e;
                u89Var.stop();
                u89Var.h = true;
                if (z) {
                    i = u89Var.e[0];
                }
                u89Var.L(i);
                u89Var.start();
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
            this.b.setColor(lvb.w0(null, lvb.Uf, false));
            int w0 = lvb.w0(null, lvb.Wf, false);
            zp0 zp0Var = this.d;
            zp0Var.k = w0;
            zp0Var.j = w0;
            u89 u89Var = this.e;
            if (u89Var != null && (u89Var != this.H || w0 != this.I)) {
                this.H = u89Var;
                this.I = w0;
                u89Var.setColorFilter(new PorterDuffColorFilter(w0, PorterDuff.Mode.SRC_IN));
            }
            int alpha = textPaint.getAlpha();
            textPaint.setColor(w0);
            if (alpha != 255) {
                textPaint.setAlpha(alpha);
            }
            invalidate();
        } catch (Exception e) {
            ef4.g(e, true);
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
