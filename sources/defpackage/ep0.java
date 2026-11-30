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
public final class ep0 extends View implements hqb {
    public final hf0 E;
    public boolean F;
    public int G;
    public j49 H;
    public int I;
    public int J;
    public final RectF a;
    public final Paint b;
    public final TextPaint c;
    public final bp0 d;
    public final j49 e;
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
        j49 j49Var = new j49(2131623945, gl.M(20.0f), gl.M(20.0f));
        this.e = j49Var;
        this.n = sc6.M0(2131752864, null);
        this.F = true;
        updateColors();
        bp0Var.n = true;
        bp0Var.h = false;
        bp0Var.a(false, 0.0f);
        bp0Var.setCallback(this);
        textPaint.setTypeface(gl.o());
        bp0Var.a.setStrokeCap(Paint.Cap.ROUND);
        bp0Var.l = true;
        int M = gl.M(16.0f);
        int w0 = pqb.w0(null, pqb.Hi, false);
        this.G = w0;
        hf0 i0 = pqb.i0(M, M, M, M, 0, w0, w0);
        this.E = i0;
        i0.setCallback(this);
        j49Var.setCallback(this);
        j49Var.M(this);
        setContentDescription(sc6.M0(2131754913, "AccDescrBotMenu"));
    }

    @Override
    public final void addColorKeys(HashSet hashSet) {
        hashSet.add(Integer.valueOf(pqb.Uf));
        hashSet.add(Integer.valueOf(pqb.Wf));
        hashSet.add(Integer.valueOf(pqb.Hi));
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
            float interpolation = t43.f.getInterpolation(this.h);
            if (z && interpolation > 0.0f) {
                this.c.setAlpha((int) (255.0f * interpolation));
            }
            if (this.F) {
                this.a.set(0.0f, 0.0f, ck9.v(this.s, gl.M(4.0f), interpolation, gl.M(40.0f)), getMeasuredHeight());
                canvas.drawRoundRect(this.a, gl.M(16.0f), gl.M(16.0f), this.b);
                int w0 = pqb.w0(null, pqb.Hi, false);
                if (w0 != this.G) {
                    hf0 hf0Var = this.E;
                    this.G = w0;
                    pqb.F1(hf0Var, w0, true);
                }
                hf0 hf0Var2 = this.E;
                RectF rectF = this.a;
                hf0Var2.setBounds((int) rectF.left, (int) rectF.top, (int) rectF.right, (int) rectF.bottom);
                this.E.draw(canvas);
            }
            if (this.x) {
                canvas.save();
                canvas.translate(gl.M(9.5f), gl.M(6.0f));
                j49 j49Var = this.e;
                j49Var.setBounds(0, 0, j49Var.b, j49Var.c);
                j49Var.draw(canvas);
                canvas.restore();
                if (j49Var.l0) {
                    invalidate();
                }
            } else {
                canvas.save();
                canvas.translate(gl.M(8.0f), gl.M(4.0f));
                this.d.draw(canvas);
                canvas.restore();
            }
            if (interpolation > 0.0f) {
                canvas.save();
                canvas.translate(gl.M(34.0f), (getMeasuredHeight() - this.r.getHeight()) / 2.0f);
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
            textPaint.setTextSize(gl.M(15.0f));
            this.J = size;
            CharSequence m = yv3.m(this.n, textPaint.getFontMetricsInt(), false, null, 0);
            int i3 = (int) (gl.q.x * 0.6f);
            StaticLayout c = c3b.c(m, textPaint, i3, Layout.Alignment.ALIGN_NORMAL, 0.0f, TextUtils.TruncateAt.END, i3, 1, true);
            this.r = c;
            if (c.getLineCount() > 0) {
                f = this.r.getLineWidth(0);
            } else {
                f = 0.0f;
            }
            this.s = f;
        }
        int M = gl.M(40.0f);
        if (this.f) {
            M = ck9.w(4.0f, (int) this.s, M);
        }
        super.onMeasure(View.MeasureSpec.makeMeasureSpec(M, 1073741824), View.MeasureSpec.makeMeasureSpec(gl.M(32.0f), 1073741824));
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
                j49 j49Var = this.e;
                j49Var.stop();
                j49Var.h = true;
                if (z) {
                    i = j49Var.e[0];
                }
                j49Var.K(i);
                j49Var.start();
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
            this.b.setColor(pqb.w0(null, pqb.Uf, false));
            int w0 = pqb.w0(null, pqb.Wf, false);
            bp0 bp0Var = this.d;
            bp0Var.k = w0;
            bp0Var.j = w0;
            j49 j49Var = this.e;
            if (j49Var != null && (j49Var != this.H || w0 != this.I)) {
                this.H = j49Var;
                this.I = w0;
                j49Var.setColorFilter(new PorterDuffColorFilter(w0, PorterDuff.Mode.SRC_IN));
            }
            int alpha = textPaint.getAlpha();
            textPaint.setColor(w0);
            if (alpha != 255) {
                textPaint.setAlpha(alpha);
            }
            invalidate();
        } catch (Exception e) {
            yc4.g(e, true);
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
