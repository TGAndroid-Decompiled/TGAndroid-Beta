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
public final class ds0 extends View implements e8c {
    public final l4a H;
    public boolean I;
    public int J;
    public vj9 K;
    public int L;
    public int M;
    public final RectF a;
    public final Paint b;
    public final TextPaint c;
    public final as0 d;
    public final vj9 e;
    public boolean f;
    public float h;
    public String n;
    public StaticLayout r;
    public float s;
    public boolean w;
    public boolean x;
    public boolean y;

    public ds0(Context context) {
        super(context);
        this.a = new RectF();
        this.b = new Paint(1);
        TextPaint textPaint = new TextPaint(1);
        this.c = textPaint;
        as0 as0Var = new as0(this);
        this.d = as0Var;
        vj9 vj9Var = new vj9(2131623945, cn.M(20.0f), cn.M(20.0f));
        this.e = vj9Var;
        this.n = xo6.M0(2131752834, null);
        this.I = true;
        updateColors();
        as0Var.n = true;
        as0Var.h = false;
        as0Var.a(false, 0.0f);
        as0Var.setCallback(this);
        textPaint.setTypeface(cn.o());
        as0Var.a.setStrokeCap(Paint.Cap.ROUND);
        as0Var.l = true;
        int M = cn.M(16.0f);
        int v0 = l8c.v0(null, l8c.zi, false);
        this.J = v0;
        l4a h0 = l8c.h0(M, M, M, M, 0, v0, v0);
        this.H = h0;
        h0.setCallback(this);
        vj9Var.setCallback(this);
        vj9Var.N(this);
        setContentDescription(xo6.M0(2131754913, "AccDescrBotMenu"));
    }

    @Override
    public final void addColorKeys(HashSet hashSet) {
        hashSet.add(Integer.valueOf(l8c.Of));
        hashSet.add(Integer.valueOf(l8c.Qf));
        hashSet.add(Integer.valueOf(l8c.zi));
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
            float interpolation = m93.f.getInterpolation(this.h);
            if (z && interpolation > 0.0f) {
                this.c.setAlpha((int) (255.0f * interpolation));
            }
            if (this.I) {
                this.a.set(0.0f, 0.0f, xyb.f(this.s, cn.M(4.0f), interpolation, cn.M(40.0f)), getMeasuredHeight());
                canvas.drawRoundRect(this.a, cn.M(16.0f), cn.M(16.0f), this.b);
                int v0 = l8c.v0(null, l8c.zi, false);
                if (v0 != this.J) {
                    l4a l4aVar = this.H;
                    this.J = v0;
                    l8c.G1(l4aVar, v0, true);
                }
                l4a l4aVar2 = this.H;
                RectF rectF = this.a;
                l4aVar2.setBounds((int) rectF.left, (int) rectF.top, (int) rectF.right, (int) rectF.bottom);
                this.H.draw(canvas);
            }
            if (this.x) {
                canvas.save();
                canvas.translate(cn.M(9.5f), cn.M(6.0f));
                vj9 vj9Var = this.e;
                vj9Var.setBounds(0, 0, vj9Var.b, vj9Var.c);
                vj9Var.draw(canvas);
                canvas.restore();
                if (vj9Var.m0) {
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
            CharSequence m = u24.m(this.n, textPaint.getFontMetricsInt(), false, null, 0);
            int i3 = (int) (cn.q.x * 0.6f);
            StaticLayout c = ekb.c(m, textPaint, i3, Layout.Alignment.ALIGN_NORMAL, 0.0f, TextUtils.TruncateAt.END, i3, 1, true);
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
            M = dg9.w(4.0f, (int) this.s, M);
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
                vj9 vj9Var = this.e;
                vj9Var.stop();
                vj9Var.h = true;
                if (z) {
                    i = vj9Var.e[0];
                }
                vj9Var.L(i);
                vj9Var.start();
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
            this.b.setColor(l8c.v0(null, l8c.Of, false));
            int v0 = l8c.v0(null, l8c.Qf, false);
            as0 as0Var = this.d;
            as0Var.k = v0;
            as0Var.j = v0;
            vj9 vj9Var = this.e;
            if (vj9Var != null && (vj9Var != this.K || v0 != this.L)) {
                this.K = vj9Var;
                this.L = v0;
                vj9Var.setColorFilter(new PorterDuffColorFilter(v0, PorterDuff.Mode.SRC_IN));
            }
            int alpha = textPaint.getAlpha();
            textPaint.setColor(v0);
            if (alpha != 255) {
                textPaint.setAlpha(alpha);
            }
            invalidate();
        } catch (Exception e) {
            tk4.g(e, true);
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
