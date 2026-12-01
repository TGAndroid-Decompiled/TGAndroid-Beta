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
public final class pp0 extends View implements vsb {
    public final rf0 E;
    public boolean F;
    public int G;
    public r69 H;
    public int I;
    public int J;
    public final RectF a;
    public final Paint b;
    public final TextPaint c;
    public final mp0 d;
    public final r69 e;
    public boolean f;
    public float h;
    public String n;
    public StaticLayout r;
    public float s;
    public boolean w;
    public boolean x;
    public boolean y;

    public pp0(Context context) {
        super(context);
        this.a = new RectF();
        this.b = new Paint(1);
        TextPaint textPaint = new TextPaint(1);
        this.c = textPaint;
        mp0 mp0Var = new mp0(this);
        this.d = mp0Var;
        r69 r69Var = new r69(2131623945, gl.M(20.0f), gl.M(20.0f));
        this.e = r69Var;
        this.n = ve6.M0(2131752864, null);
        this.F = true;
        updateColors();
        mp0Var.n = true;
        mp0Var.h = false;
        mp0Var.a(false, 0.0f);
        mp0Var.setCallback(this);
        textPaint.setTypeface(gl.o());
        mp0Var.a.setStrokeCap(Paint.Cap.ROUND);
        mp0Var.l = true;
        int M = gl.M(16.0f);
        int w0 = ctb.w0(null, ctb.Hi, false);
        this.G = w0;
        rf0 i0 = ctb.i0(M, M, M, M, 0, w0, w0);
        this.E = i0;
        i0.setCallback(this);
        r69Var.setCallback(this);
        r69Var.M(this);
        setContentDescription(ve6.M0(2131754913, "AccDescrBotMenu"));
    }

    @Override
    public final void addColorKeys(HashSet hashSet) {
        hashSet.add(Integer.valueOf(ctb.Uf));
        hashSet.add(Integer.valueOf(ctb.Wf));
        hashSet.add(Integer.valueOf(ctb.Hi));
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
            float interpolation = q53.f.getInterpolation(this.h);
            if (z && interpolation > 0.0f) {
                this.c.setAlpha((int) (255.0f * interpolation));
            }
            if (this.F) {
                this.a.set(0.0f, 0.0f, mm9.u(this.s, gl.M(4.0f), interpolation, gl.M(40.0f)), getMeasuredHeight());
                canvas.drawRoundRect(this.a, gl.M(16.0f), gl.M(16.0f), this.b);
                int w0 = ctb.w0(null, ctb.Hi, false);
                if (w0 != this.G) {
                    rf0 rf0Var = this.E;
                    this.G = w0;
                    ctb.F1(rf0Var, w0, true);
                }
                rf0 rf0Var2 = this.E;
                RectF rectF = this.a;
                rf0Var2.setBounds((int) rectF.left, (int) rectF.top, (int) rectF.right, (int) rectF.bottom);
                this.E.draw(canvas);
            }
            if (this.x) {
                canvas.save();
                canvas.translate(gl.M(9.5f), gl.M(6.0f));
                r69 r69Var = this.e;
                r69Var.setBounds(0, 0, r69Var.b, r69Var.c);
                r69Var.draw(canvas);
                canvas.restore();
                if (r69Var.l0) {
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
            CharSequence m = zw3.m(this.n, textPaint.getFontMetricsInt(), false, null, 0);
            int i3 = (int) (gl.q.x * 0.6f);
            StaticLayout c = m5b.c(m, textPaint, i3, Layout.Alignment.ALIGN_NORMAL, 0.0f, TextUtils.TruncateAt.END, i3, 1, true);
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
            M = mm9.v(4.0f, (int) this.s, M);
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
                r69 r69Var = this.e;
                r69Var.stop();
                r69Var.h = true;
                if (z) {
                    i = r69Var.e[0];
                }
                r69Var.K(i);
                r69Var.start();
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
            this.b.setColor(ctb.w0(null, ctb.Uf, false));
            int w0 = ctb.w0(null, ctb.Wf, false);
            mp0 mp0Var = this.d;
            mp0Var.k = w0;
            mp0Var.j = w0;
            r69 r69Var = this.e;
            if (r69Var != null && (r69Var != this.H || w0 != this.I)) {
                this.H = r69Var;
                this.I = w0;
                r69Var.setColorFilter(new PorterDuffColorFilter(w0, PorterDuff.Mode.SRC_IN));
            }
            int alpha = textPaint.getAlpha();
            textPaint.setColor(w0);
            if (alpha != 255) {
                textPaint.setAlpha(alpha);
            }
            invalidate();
        } catch (Exception e) {
            ae4.g(e, true);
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
