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
public final class bq0 extends View implements otb {
    public final eg0 E;
    public boolean F;
    public int G;
    public k79 H;
    public int I;
    public int J;
    public final RectF a;
    public final Paint b;
    public final TextPaint c;
    public final yp0 d;
    public final k79 e;
    public boolean f;
    public float h;
    public String n;
    public StaticLayout r;
    public float s;
    public boolean w;
    public boolean x;
    public boolean y;

    public bq0(Context context) {
        super(context);
        this.a = new RectF();
        this.b = new Paint(1);
        TextPaint textPaint = new TextPaint(1);
        this.c = textPaint;
        yp0 yp0Var = new yp0(this);
        this.d = yp0Var;
        k79 k79Var = new k79(2131623945, ol.M(20.0f), ol.M(20.0f));
        this.e = k79Var;
        this.n = of6.M0(2131752864, null);
        this.F = true;
        updateColors();
        yp0Var.n = true;
        yp0Var.h = false;
        yp0Var.a(false, 0.0f);
        yp0Var.setCallback(this);
        textPaint.setTypeface(ol.o());
        yp0Var.a.setStrokeCap(Paint.Cap.ROUND);
        yp0Var.l = true;
        int M = ol.M(16.0f);
        int w0 = wtb.w0(null, wtb.Hi, false);
        this.G = w0;
        eg0 i0 = wtb.i0(M, M, M, M, 0, w0, w0);
        this.E = i0;
        i0.setCallback(this);
        k79Var.setCallback(this);
        k79Var.N(this);
        setContentDescription(of6.M0(2131754913, "AccDescrBotMenu"));
    }

    @Override
    public final void addColorKeys(HashSet hashSet) {
        hashSet.add(Integer.valueOf(wtb.Uf));
        hashSet.add(Integer.valueOf(wtb.Wf));
        hashSet.add(Integer.valueOf(wtb.Hi));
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
                this.a.set(0.0f, 0.0f, cn9.v(this.s, ol.M(4.0f), interpolation, ol.M(40.0f)), getMeasuredHeight());
                canvas.drawRoundRect(this.a, ol.M(16.0f), ol.M(16.0f), this.b);
                int w0 = wtb.w0(null, wtb.Hi, false);
                if (w0 != this.G) {
                    eg0 eg0Var = this.E;
                    this.G = w0;
                    wtb.F1(eg0Var, w0, true);
                }
                eg0 eg0Var2 = this.E;
                RectF rectF = this.a;
                eg0Var2.setBounds((int) rectF.left, (int) rectF.top, (int) rectF.right, (int) rectF.bottom);
                this.E.draw(canvas);
            }
            if (this.x) {
                canvas.save();
                canvas.translate(ol.M(9.5f), ol.M(6.0f));
                k79 k79Var = this.e;
                k79Var.setBounds(0, 0, k79Var.b, k79Var.c);
                k79Var.draw(canvas);
                canvas.restore();
                if (k79Var.l0) {
                    invalidate();
                }
            } else {
                canvas.save();
                canvas.translate(ol.M(8.0f), ol.M(4.0f));
                this.d.draw(canvas);
                canvas.restore();
            }
            if (interpolation > 0.0f) {
                canvas.save();
                canvas.translate(ol.M(34.0f), (getMeasuredHeight() - this.r.getHeight()) / 2.0f);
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
            textPaint.setTextSize(ol.M(15.0f));
            this.J = size;
            CharSequence m = sx3.m(this.n, textPaint.getFontMetricsInt(), false, null, 0);
            int i3 = (int) (ol.q.x * 0.6f);
            StaticLayout c = f6b.c(m, textPaint, i3, Layout.Alignment.ALIGN_NORMAL, 0.0f, TextUtils.TruncateAt.END, i3, 1, true);
            this.r = c;
            if (c.getLineCount() > 0) {
                f = this.r.getLineWidth(0);
            } else {
                f = 0.0f;
            }
            this.s = f;
        }
        int M = ol.M(40.0f);
        if (this.f) {
            M = cn9.w(4.0f, (int) this.s, M);
        }
        super.onMeasure(View.MeasureSpec.makeMeasureSpec(M, 1073741824), View.MeasureSpec.makeMeasureSpec(ol.M(32.0f), 1073741824));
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
                k79 k79Var = this.e;
                k79Var.stop();
                k79Var.h = true;
                if (z) {
                    i = k79Var.e[0];
                }
                k79Var.L(i);
                k79Var.start();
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
            this.b.setColor(wtb.w0(null, wtb.Uf, false));
            int w0 = wtb.w0(null, wtb.Wf, false);
            yp0 yp0Var = this.d;
            yp0Var.k = w0;
            yp0Var.j = w0;
            k79 k79Var = this.e;
            if (k79Var != null && (k79Var != this.H || w0 != this.I)) {
                this.H = k79Var;
                this.I = w0;
                k79Var.setColorFilter(new PorterDuffColorFilter(w0, PorterDuff.Mode.SRC_IN));
            }
            int alpha = textPaint.getAlpha();
            textPaint.setColor(w0);
            if (alpha != 255) {
                textPaint.setAlpha(alpha);
            }
            invalidate();
        } catch (Exception e) {
            ue4.g(e, true);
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
