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
public final class cs0 extends View implements w6c {
    public final k3a H;
    public boolean I;
    public int J;
    public vi9 K;
    public int L;
    public int M;
    public final RectF a;
    public final Paint b;
    public final TextPaint c;
    public final zr0 d;
    public final vi9 e;
    public boolean f;
    public float h;
    public String n;
    public StaticLayout r;
    public float s;
    public boolean w;
    public boolean x;
    public boolean y;

    public cs0(Context context) {
        super(context);
        this.a = new RectF();
        this.b = new Paint(1);
        TextPaint textPaint = new TextPaint(1);
        this.c = textPaint;
        zr0 zr0Var = new zr0(this);
        this.d = zr0Var;
        vi9 vi9Var = new vi9(2131623945, cn.M(20.0f), cn.M(20.0f));
        this.e = vi9Var;
        this.n = uo6.M0(2131752834, null);
        this.I = true;
        updateColors();
        zr0Var.n = true;
        zr0Var.h = false;
        zr0Var.a(false, 0.0f);
        zr0Var.setCallback(this);
        textPaint.setTypeface(cn.o());
        zr0Var.a.setStrokeCap(Paint.Cap.ROUND);
        zr0Var.l = true;
        int M = cn.M(16.0f);
        int v0 = d7c.v0(null, d7c.zi, false);
        this.J = v0;
        k3a h0 = d7c.h0(M, M, M, M, 0, v0, v0);
        this.H = h0;
        h0.setCallback(this);
        vi9Var.setCallback(this);
        vi9Var.N(this);
        setContentDescription(uo6.M0(2131754913, "AccDescrBotMenu"));
    }

    @Override
    public final void addColorKeys(HashSet hashSet) {
        hashSet.add(Integer.valueOf(d7c.Of));
        hashSet.add(Integer.valueOf(d7c.Qf));
        hashSet.add(Integer.valueOf(d7c.zi));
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
            float interpolation = k93.f.getInterpolation(this.h);
            if (z && interpolation > 0.0f) {
                this.c.setAlpha((int) (255.0f * interpolation));
            }
            if (this.I) {
                this.a.set(0.0f, 0.0f, bxb.f(this.s, cn.M(4.0f), interpolation, cn.M(40.0f)), getMeasuredHeight());
                canvas.drawRoundRect(this.a, cn.M(16.0f), cn.M(16.0f), this.b);
                int v0 = d7c.v0(null, d7c.zi, false);
                if (v0 != this.J) {
                    k3a k3aVar = this.H;
                    this.J = v0;
                    d7c.G1(k3aVar, v0, true);
                }
                k3a k3aVar2 = this.H;
                RectF rectF = this.a;
                k3aVar2.setBounds((int) rectF.left, (int) rectF.top, (int) rectF.right, (int) rectF.bottom);
                this.H.draw(canvas);
            }
            if (this.x) {
                canvas.save();
                canvas.translate(cn.M(9.5f), cn.M(6.0f));
                vi9 vi9Var = this.e;
                vi9Var.setBounds(0, 0, vi9Var.b, vi9Var.c);
                vi9Var.draw(canvas);
                canvas.restore();
                if (vi9Var.m0) {
                    invalidate();
                }
            } else {
                canvas.save();
                canvas.translate(cn.M(8.0f), cn.M(4.0f));
                this.d.draw(canvas);
                canvas.restore();
            }
            if (interpolation > 0.0f) {
                canvas.save();
                canvas.translate(cn.M(34.0f), (getMeasuredHeight() - this.r.getHeight()) / 2.0f);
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
            textPaint.setTextSize(cn.M(15.0f));
            this.M = size;
            CharSequence m = s24.m(this.n, textPaint.getFontMetricsInt(), false, null, 0);
            int i3 = (int) (cn.q.x * 0.6f);
            StaticLayout c = fjb.c(m, textPaint, i3, Layout.Alignment.ALIGN_NORMAL, 0.0f, TextUtils.TruncateAt.END, i3, 1, true);
            this.r = c;
            if (c.getLineCount() > 0) {
                f = this.r.getLineWidth(0);
            } else {
                f = 0.0f;
            }
            this.s = f;
        }
        int M = cn.M(40.0f);
        if (this.f) {
            M = hd9.v(4.0f, (int) this.s, M);
        }
        super.onMeasure(View.MeasureSpec.makeMeasureSpec(M, 1073741824), View.MeasureSpec.makeMeasureSpec(cn.M(32.0f), 1073741824));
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
                vi9 vi9Var = this.e;
                vi9Var.stop();
                vi9Var.h = true;
                if (z) {
                    i = vi9Var.e[0];
                }
                vi9Var.L(i);
                vi9Var.start();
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
            this.b.setColor(d7c.v0(null, d7c.Of, false));
            int v0 = d7c.v0(null, d7c.Qf, false);
            zr0 zr0Var = this.d;
            zr0Var.k = v0;
            zr0Var.j = v0;
            vi9 vi9Var = this.e;
            if (vi9Var != null && (vi9Var != this.K || v0 != this.L)) {
                this.K = vi9Var;
                this.L = v0;
                vi9Var.setColorFilter(new PorterDuffColorFilter(v0, PorterDuff.Mode.SRC_IN));
            }
            int alpha = textPaint.getAlpha();
            textPaint.setColor(v0);
            if (alpha != 255) {
                textPaint.setAlpha(alpha);
            }
            invalidate();
        } catch (Exception e) {
            rk4.g(e, true);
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
