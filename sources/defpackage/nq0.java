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
public final class nq0 extends View implements bwb {
    public final pg0 E;
    public boolean F;
    public int G;
    public z99 H;
    public int I;
    public int J;
    public final RectF a;
    public final Paint b;
    public final TextPaint c;
    public final kq0 d;
    public final z99 e;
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
        z99 z99Var = new z99(2131623945, am.M(20.0f), am.M(20.0f));
        this.e = z99Var;
        this.n = jh6.M0(2131752866, null);
        this.F = true;
        updateColors();
        kq0Var.n = true;
        kq0Var.h = false;
        kq0Var.a(false, 0.0f);
        kq0Var.setCallback(this);
        textPaint.setTypeface(am.o());
        kq0Var.a.setStrokeCap(Paint.Cap.ROUND);
        kq0Var.l = true;
        int M = am.M(16.0f);
        int x0 = jwb.x0(null, jwb.Fi, false);
        this.G = x0;
        pg0 i0 = jwb.i0(M, M, M, M, 0, x0, x0);
        this.E = i0;
        i0.setCallback(this);
        z99Var.setCallback(this);
        z99Var.N(this);
        setContentDescription(jh6.M0(2131754913, "AccDescrBotMenu"));
    }

    @Override
    public final void addColorKeys(HashSet hashSet) {
        hashSet.add(Integer.valueOf(jwb.Uf));
        hashSet.add(Integer.valueOf(jwb.Wf));
        hashSet.add(Integer.valueOf(jwb.Fi));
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
            float interpolation = r63.f.getInterpolation(this.h);
            if (z && interpolation > 0.0f) {
                this.c.setAlpha((int) (255.0f * interpolation));
            }
            if (this.F) {
                this.a.set(0.0f, 0.0f, gp9.v(this.s, am.M(4.0f), interpolation, am.M(40.0f)), getMeasuredHeight());
                canvas.drawRoundRect(this.a, am.M(16.0f), am.M(16.0f), this.b);
                int x0 = jwb.x0(null, jwb.Fi, false);
                if (x0 != this.G) {
                    pg0 pg0Var = this.E;
                    this.G = x0;
                    jwb.H1(pg0Var, x0, true);
                }
                pg0 pg0Var2 = this.E;
                RectF rectF = this.a;
                pg0Var2.setBounds((int) rectF.left, (int) rectF.top, (int) rectF.right, (int) rectF.bottom);
                this.E.draw(canvas);
            }
            if (this.x) {
                canvas.save();
                canvas.translate(am.M(9.5f), am.M(6.0f));
                z99 z99Var = this.e;
                z99Var.setBounds(0, 0, z99Var.b, z99Var.c);
                z99Var.draw(canvas);
                canvas.restore();
                if (z99Var.l0) {
                    invalidate();
                }
            } else {
                canvas.save();
                canvas.translate(am.M(8.0f), am.M(4.0f));
                this.d.draw(canvas);
                canvas.restore();
            }
            if (interpolation > 0.0f) {
                canvas.save();
                canvas.translate(am.M(34.0f), (getMeasuredHeight() - this.r.getHeight()) / 2.0f);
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
            textPaint.setTextSize(am.M(15.0f));
            this.J = size;
            CharSequence m = ay3.m(this.n, textPaint.getFontMetricsInt(), false, null, 0);
            int i3 = (int) (am.q.x * 0.6f);
            StaticLayout c = u8b.c(m, textPaint, i3, Layout.Alignment.ALIGN_NORMAL, 0.0f, TextUtils.TruncateAt.END, i3, 1, true);
            this.r = c;
            if (c.getLineCount() > 0) {
                f = this.r.getLineWidth(0);
            } else {
                f = 0.0f;
            }
            this.s = f;
        }
        int M = am.M(40.0f);
        if (this.f) {
            M = gp9.w(4.0f, (int) this.s, M);
        }
        super.onMeasure(View.MeasureSpec.makeMeasureSpec(M, 1073741824), View.MeasureSpec.makeMeasureSpec(am.M(32.0f), 1073741824));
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
                z99 z99Var = this.e;
                z99Var.stop();
                z99Var.h = true;
                if (z) {
                    i = z99Var.e[0];
                }
                z99Var.L(i);
                z99Var.start();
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
            this.b.setColor(jwb.x0(null, jwb.Uf, false));
            int x0 = jwb.x0(null, jwb.Wf, false);
            kq0 kq0Var = this.d;
            kq0Var.k = x0;
            kq0Var.j = x0;
            z99 z99Var = this.e;
            if (z99Var != null && (z99Var != this.H || x0 != this.I)) {
                this.H = z99Var;
                this.I = x0;
                z99Var.setColorFilter(new PorterDuffColorFilter(x0, PorterDuff.Mode.SRC_IN));
            }
            int alpha = textPaint.getAlpha();
            textPaint.setColor(x0);
            if (alpha != 255) {
                textPaint.setAlpha(alpha);
            }
            invalidate();
        } catch (Exception e) {
            lf4.g(e, true);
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
