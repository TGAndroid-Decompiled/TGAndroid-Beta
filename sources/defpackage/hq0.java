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
public final class hq0 extends View implements kvb {
    public final kg0 E;
    public boolean F;
    public int G;
    public d99 H;
    public int I;
    public int J;
    public final RectF a;
    public final Paint b;
    public final TextPaint c;
    public final eq0 d;
    public final d99 e;
    public boolean f;
    public float h;
    public String n;
    public StaticLayout r;
    public float s;
    public boolean w;
    public boolean x;
    public boolean y;

    public hq0(Context context) {
        super(context);
        this.a = new RectF();
        this.b = new Paint(1);
        TextPaint textPaint = new TextPaint(1);
        this.c = textPaint;
        eq0 eq0Var = new eq0(this);
        this.d = eq0Var;
        d99 d99Var = new d99(2131623945, ul.M(20.0f), ul.M(20.0f));
        this.e = d99Var;
        this.n = fg6.M0(2131752865, null);
        this.F = true;
        updateColors();
        eq0Var.n = true;
        eq0Var.h = false;
        eq0Var.a(false, 0.0f);
        eq0Var.setCallback(this);
        textPaint.setTypeface(ul.o());
        eq0Var.a.setStrokeCap(Paint.Cap.ROUND);
        eq0Var.l = true;
        int M = ul.M(16.0f);
        int x0 = svb.x0(null, svb.Fi, false);
        this.G = x0;
        kg0 i0 = svb.i0(M, M, M, M, 0, x0, x0);
        this.E = i0;
        i0.setCallback(this);
        d99Var.setCallback(this);
        d99Var.N(this);
        setContentDescription(fg6.M0(2131754913, "AccDescrBotMenu"));
    }

    @Override
    public final void addColorKeys(HashSet hashSet) {
        hashSet.add(Integer.valueOf(svb.Uf));
        hashSet.add(Integer.valueOf(svb.Wf));
        hashSet.add(Integer.valueOf(svb.Fi));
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
            float interpolation = n63.f.getInterpolation(this.h);
            if (z && interpolation > 0.0f) {
                this.c.setAlpha((int) (255.0f * interpolation));
            }
            if (this.F) {
                this.a.set(0.0f, 0.0f, to9.v(this.s, ul.M(4.0f), interpolation, ul.M(40.0f)), getMeasuredHeight());
                canvas.drawRoundRect(this.a, ul.M(16.0f), ul.M(16.0f), this.b);
                int x0 = svb.x0(null, svb.Fi, false);
                if (x0 != this.G) {
                    kg0 kg0Var = this.E;
                    this.G = x0;
                    svb.H1(kg0Var, x0, true);
                }
                kg0 kg0Var2 = this.E;
                RectF rectF = this.a;
                kg0Var2.setBounds((int) rectF.left, (int) rectF.top, (int) rectF.right, (int) rectF.bottom);
                this.E.draw(canvas);
            }
            if (this.x) {
                canvas.save();
                canvas.translate(ul.M(9.5f), ul.M(6.0f));
                d99 d99Var = this.e;
                d99Var.setBounds(0, 0, d99Var.b, d99Var.c);
                d99Var.draw(canvas);
                canvas.restore();
                if (d99Var.l0) {
                    invalidate();
                }
            } else {
                canvas.save();
                canvas.translate(ul.M(8.0f), ul.M(4.0f));
                this.d.draw(canvas);
                canvas.restore();
            }
            if (interpolation > 0.0f) {
                canvas.save();
                canvas.translate(ul.M(34.0f), (getMeasuredHeight() - this.r.getHeight()) / 2.0f);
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
            textPaint.setTextSize(ul.M(15.0f));
            this.J = size;
            CharSequence m = yx3.m(this.n, textPaint.getFontMetricsInt(), false, null, 0);
            int i3 = (int) (ul.q.x * 0.6f);
            StaticLayout c = d8b.c(m, textPaint, i3, Layout.Alignment.ALIGN_NORMAL, 0.0f, TextUtils.TruncateAt.END, i3, 1, true);
            this.r = c;
            if (c.getLineCount() > 0) {
                f = this.r.getLineWidth(0);
            } else {
                f = 0.0f;
            }
            this.s = f;
        }
        int M = ul.M(40.0f);
        if (this.f) {
            M = to9.w(4.0f, (int) this.s, M);
        }
        super.onMeasure(View.MeasureSpec.makeMeasureSpec(M, 1073741824), View.MeasureSpec.makeMeasureSpec(ul.M(32.0f), 1073741824));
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
                d99 d99Var = this.e;
                d99Var.stop();
                d99Var.h = true;
                if (z) {
                    i = d99Var.e[0];
                }
                d99Var.L(i);
                d99Var.start();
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
            this.b.setColor(svb.x0(null, svb.Uf, false));
            int x0 = svb.x0(null, svb.Wf, false);
            eq0 eq0Var = this.d;
            eq0Var.k = x0;
            eq0Var.j = x0;
            d99 d99Var = this.e;
            if (d99Var != null && (d99Var != this.H || x0 != this.I)) {
                this.H = d99Var;
                this.I = x0;
                d99Var.setColorFilter(new PorterDuffColorFilter(x0, PorterDuff.Mode.SRC_IN));
            }
            int alpha = textPaint.getAlpha();
            textPaint.setColor(x0);
            if (alpha != 255) {
                textPaint.setAlpha(alpha);
            }
            invalidate();
        } catch (Exception e) {
            if4.g(e, true);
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
