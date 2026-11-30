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
public final class ep0 extends View implements qrb {
    public final hf0 E;
    public boolean F;
    public int G;
    public p59 H;
    public int I;
    public int J;
    public final RectF a;
    public final Paint b;
    public final TextPaint c;
    public final bp0 d;
    public final p59 e;
    public boolean f;
    public float h;
    public String n;
    public StaticLayout r;
    public float s;
    public boolean w;
    public boolean x;
    public boolean y;

    public ep0(Context context) {
        super(context);
        this.a = new RectF();
        this.b = new Paint(1);
        TextPaint textPaint = new TextPaint(1);
        this.c = textPaint;
        bp0 bp0Var = new bp0(this);
        this.d = bp0Var;
        p59 p59Var = new p59(2131623945, hl.M(20.0f), hl.M(20.0f));
        this.e = p59Var;
        this.n = xd6.M0(2131752864, null);
        this.F = true;
        updateColors();
        bp0Var.n = true;
        bp0Var.h = false;
        bp0Var.a(false, 0.0f);
        bp0Var.setCallback(this);
        textPaint.setTypeface(hl.o());
        bp0Var.a.setStrokeCap(Paint.Cap.ROUND);
        bp0Var.l = true;
        int M = hl.M(16.0f);
        int w0 = xrb.w0(null, xrb.Hi, false);
        this.G = w0;
        hf0 i0 = xrb.i0(M, M, M, M, 0, w0, w0);
        this.E = i0;
        i0.setCallback(this);
        p59Var.setCallback(this);
        p59Var.M(this);
        setContentDescription(xd6.M0(2131754913, "AccDescrBotMenu"));
    }

    @Override
    public final void addColorKeys(HashSet hashSet) {
        hashSet.add(Integer.valueOf(xrb.Uf));
        hashSet.add(Integer.valueOf(xrb.Wf));
        hashSet.add(Integer.valueOf(xrb.Hi));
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
            float interpolation = v43.f.getInterpolation(this.h);
            if (z && interpolation > 0.0f) {
                this.c.setAlpha((int) (255.0f * interpolation));
            }
            if (this.F) {
                this.a.set(0.0f, 0.0f, jl9.u(this.s, hl.M(4.0f), interpolation, hl.M(40.0f)), getMeasuredHeight());
                canvas.drawRoundRect(this.a, hl.M(16.0f), hl.M(16.0f), this.b);
                int w0 = xrb.w0(null, xrb.Hi, false);
                if (w0 != this.G) {
                    hf0 hf0Var = this.E;
                    this.G = w0;
                    xrb.F1(hf0Var, w0, true);
                }
                hf0 hf0Var2 = this.E;
                RectF rectF = this.a;
                hf0Var2.setBounds((int) rectF.left, (int) rectF.top, (int) rectF.right, (int) rectF.bottom);
                this.E.draw(canvas);
            }
            if (this.x) {
                canvas.save();
                canvas.translate(hl.M(9.5f), hl.M(6.0f));
                p59 p59Var = this.e;
                p59Var.setBounds(0, 0, p59Var.b, p59Var.c);
                p59Var.draw(canvas);
                canvas.restore();
                if (p59Var.l0) {
                    invalidate();
                }
            } else {
                canvas.save();
                canvas.translate(hl.M(8.0f), hl.M(4.0f));
                this.d.draw(canvas);
                canvas.restore();
            }
            if (interpolation > 0.0f) {
                canvas.save();
                canvas.translate(hl.M(34.0f), (getMeasuredHeight() - this.r.getHeight()) / 2.0f);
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
            textPaint.setTextSize(hl.M(15.0f));
            this.J = size;
            CharSequence m = bw3.m(this.n, textPaint.getFontMetricsInt(), false, null, 0);
            int i3 = (int) (hl.q.x * 0.6f);
            StaticLayout c = i4b.c(m, textPaint, i3, Layout.Alignment.ALIGN_NORMAL, 0.0f, TextUtils.TruncateAt.END, i3, 1, true);
            this.r = c;
            if (c.getLineCount() > 0) {
                f = this.r.getLineWidth(0);
            } else {
                f = 0.0f;
            }
            this.s = f;
        }
        int M = hl.M(40.0f);
        if (this.f) {
            M = jl9.v(4.0f, (int) this.s, M);
        }
        super.onMeasure(View.MeasureSpec.makeMeasureSpec(M, 1073741824), View.MeasureSpec.makeMeasureSpec(hl.M(32.0f), 1073741824));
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
                p59 p59Var = this.e;
                p59Var.stop();
                p59Var.h = true;
                if (z) {
                    i = p59Var.e[0];
                }
                p59Var.K(i);
                p59Var.start();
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
            this.b.setColor(xrb.w0(null, xrb.Uf, false));
            int w0 = xrb.w0(null, xrb.Wf, false);
            bp0 bp0Var = this.d;
            bp0Var.k = w0;
            bp0Var.j = w0;
            p59 p59Var = this.e;
            if (p59Var != null && (p59Var != this.H || w0 != this.I)) {
                this.H = p59Var;
                this.I = w0;
                p59Var.setColorFilter(new PorterDuffColorFilter(w0, PorterDuff.Mode.SRC_IN));
            }
            int alpha = textPaint.getAlpha();
            textPaint.setColor(w0);
            if (alpha != 255) {
                textPaint.setAlpha(alpha);
            }
            invalidate();
        } catch (Exception e) {
            ed4.g(e, true);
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
