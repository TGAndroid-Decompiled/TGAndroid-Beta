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
public final class dr0 extends View implements c6c {
    public final w2a H;
    public boolean I;
    public int J;
    public bi9 K;
    public int L;
    public int M;
    public final RectF a;
    public final Paint b;
    public final TextPaint c;
    public final ar0 d;
    public final bi9 e;
    public boolean f;
    public float h;
    public String n;
    public StaticLayout r;
    public float s;
    public boolean w;
    public boolean x;
    public boolean y;

    public dr0(Context context) {
        super(context);
        this.a = new RectF();
        this.b = new Paint(1);
        TextPaint textPaint = new TextPaint(1);
        this.c = textPaint;
        ar0 ar0Var = new ar0(this);
        this.d = ar0Var;
        bi9 bi9Var = new bi9(2131623945, cm.M(20.0f), cm.M(20.0f));
        this.e = bi9Var;
        this.n = on6.M0(2131752866, null);
        this.I = true;
        updateColors();
        ar0Var.n = true;
        ar0Var.h = false;
        ar0Var.a(false, 0.0f);
        ar0Var.setCallback(this);
        textPaint.setTypeface(cm.o());
        ar0Var.a.setStrokeCap(Paint.Cap.ROUND);
        ar0Var.l = true;
        int M = cm.M(16.0f);
        int v0 = j6c.v0(null, j6c.zi, false);
        this.J = v0;
        w2a g0 = j6c.g0(M, M, M, M, 0, v0, v0);
        this.H = g0;
        g0.setCallback(this);
        bi9Var.setCallback(this);
        bi9Var.N(this);
        setContentDescription(on6.M0(2131754913, "AccDescrBotMenu"));
    }

    @Override
    public final void addColorKeys(HashSet hashSet) {
        hashSet.add(Integer.valueOf(j6c.Of));
        hashSet.add(Integer.valueOf(j6c.Qf));
        hashSet.add(Integer.valueOf(j6c.zi));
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
            float interpolation = i83.f.getInterpolation(this.h);
            if (z && interpolation > 0.0f) {
                this.c.setAlpha((int) (255.0f * interpolation));
            }
            if (this.I) {
                this.a.set(0.0f, 0.0f, cyb.e(this.s, cm.M(4.0f), interpolation, cm.M(40.0f)), getMeasuredHeight());
                canvas.drawRoundRect(this.a, cm.M(16.0f), cm.M(16.0f), this.b);
                int v0 = j6c.v0(null, j6c.zi, false);
                if (v0 != this.J) {
                    w2a w2aVar = this.H;
                    this.J = v0;
                    j6c.F1(w2aVar, v0, true);
                }
                w2a w2aVar2 = this.H;
                RectF rectF = this.a;
                w2aVar2.setBounds((int) rectF.left, (int) rectF.top, (int) rectF.right, (int) rectF.bottom);
                this.H.draw(canvas);
            }
            if (this.x) {
                canvas.save();
                canvas.translate(cm.M(9.5f), cm.M(6.0f));
                bi9 bi9Var = this.e;
                bi9Var.setBounds(0, 0, bi9Var.b, bi9Var.c);
                bi9Var.draw(canvas);
                canvas.restore();
                if (bi9Var.m0) {
                    invalidate();
                }
            } else {
                canvas.save();
                canvas.translate(cm.M(8.0f), cm.M(4.0f));
                this.d.draw(canvas);
                canvas.restore();
            }
            if (interpolation > 0.0f) {
                canvas.save();
                canvas.translate(cm.M(34.0f), (getMeasuredHeight() - this.r.getHeight()) / 2.0f);
                this.r.draw(canvas);
                canvas.restore();
            }
        }
        super.dispatchDraw(canvas);
    }

    @Override
    public final void drawableStateChanged() {
        super.drawableStateChanged();
        this.H.setState(getDrawableState());
    }

    @Override
    public final void jumpDrawablesToCurrentState() {
        super.jumpDrawablesToCurrentState();
        this.H.jumpToCurrentState();
    }

    @Override
    public final void onMeasure(int i, int i2) {
        float f;
        int size = (View.MeasureSpec.getSize(i2) + View.MeasureSpec.getSize(i)) << 16;
        if (this.M != size || this.r == null) {
            this.d.setBounds(0, 0, getMeasuredWidth(), getMeasuredHeight());
            TextPaint textPaint = this.c;
            textPaint.setTextSize(cm.M(15.0f));
            this.M = size;
            CharSequence m = m14.m(this.n, textPaint.getFontMetricsInt(), false, null, 0);
            int i3 = (int) (cm.q.x * 0.6f);
            StaticLayout c = gib.c(m, textPaint, i3, Layout.Alignment.ALIGN_NORMAL, 0.0f, TextUtils.TruncateAt.END, i3, 1, true);
            this.r = c;
            if (c.getLineCount() > 0) {
                f = this.r.getLineWidth(0);
            } else {
                f = 0.0f;
            }
            this.s = f;
        }
        int M = cm.M(40.0f);
        if (this.f) {
            M = le9.w(4.0f, (int) this.s, M);
        }
        super.onMeasure(View.MeasureSpec.makeMeasureSpec(M, 1073741824), View.MeasureSpec.makeMeasureSpec(cm.M(32.0f), 1073741824));
    }

    public void setDrawBackgroundDrawable(boolean z) {
        this.I = z;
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
                bi9 bi9Var = this.e;
                bi9Var.stop();
                bi9Var.h = true;
                if (z) {
                    i = bi9Var.e[0];
                }
                bi9Var.L(i);
                bi9Var.start();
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
            this.b.setColor(j6c.v0(null, j6c.Of, false));
            int v0 = j6c.v0(null, j6c.Qf, false);
            ar0 ar0Var = this.d;
            ar0Var.k = v0;
            ar0Var.j = v0;
            bi9 bi9Var = this.e;
            if (bi9Var != null && (bi9Var != this.K || v0 != this.L)) {
                this.K = bi9Var;
                this.L = v0;
                bi9Var.setColorFilter(new PorterDuffColorFilter(v0, PorterDuff.Mode.SRC_IN));
            }
            int alpha = textPaint.getAlpha();
            textPaint.setColor(v0);
            if (alpha != 255) {
                textPaint.setAlpha(alpha);
            }
            invalidate();
        } catch (Exception e) {
            pj4.g(e, true);
        }
    }

    @Override
    public final boolean verifyDrawable(Drawable drawable) {
        if (!super.verifyDrawable(drawable) && this.H != drawable) {
            return false;
        }
        return true;
    }
}
