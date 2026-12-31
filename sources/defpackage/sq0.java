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
public final class sq0 extends View implements tue {
    public final rq9 H;
    public boolean I;
    public int J;
    public a79 K;
    public int L;
    public int M;
    public final RectF a;
    public final Paint b;
    public final TextPaint c;
    public final pq0 d;
    public final a79 e;
    public boolean f;
    public float h;
    public String n;
    public StaticLayout r;
    public float s;
    public boolean w;
    public boolean x;
    public boolean y;

    public sq0(Context context) {
        super(context);
        this.a = new RectF();
        this.b = new Paint(1);
        TextPaint textPaint = new TextPaint(1);
        this.c = textPaint;
        pq0 pq0Var = new pq0(this);
        this.d = pq0Var;
        a79 a79Var = new a79(2131623945, pm.M(20.0f), pm.M(20.0f));
        this.e = a79Var;
        this.n = rf6.M0(2131752834, null);
        this.I = true;
        updateColors();
        pq0Var.n = true;
        pq0Var.h = false;
        pq0Var.a(false, 0.0f);
        pq0Var.setCallback(this);
        textPaint.setTypeface(pm.o());
        pq0Var.a.setStrokeCap(Paint.Cap.ROUND);
        pq0Var.l = true;
        int M = pm.M(16.0f);
        int v0 = ave.v0(null, ave.zi, false);
        this.J = v0;
        rq9 h0 = ave.h0(M, M, M, M, 0, v0, v0);
        this.H = h0;
        h0.setCallback(this);
        a79Var.setCallback(this);
        a79Var.N(this);
        setContentDescription(rf6.M0(2131754913, "AccDescrBotMenu"));
    }

    @Override
    public final void addColorKeys(HashSet hashSet) {
        hashSet.add(Integer.valueOf(ave.Of));
        hashSet.add(Integer.valueOf(ave.Qf));
        hashSet.add(Integer.valueOf(ave.zi));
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
            if (this.I) {
                this.a.set(0.0f, 0.0f, loa.w(this.s, pm.M(4.0f), interpolation, pm.M(40.0f)), getMeasuredHeight());
                canvas.drawRoundRect(this.a, pm.M(16.0f), pm.M(16.0f), this.b);
                int v0 = ave.v0(null, ave.zi, false);
                if (v0 != this.J) {
                    rq9 rq9Var = this.H;
                    this.J = v0;
                    ave.G1(rq9Var, v0, true);
                }
                rq9 rq9Var2 = this.H;
                RectF rectF = this.a;
                rq9Var2.setBounds((int) rectF.left, (int) rectF.top, (int) rectF.right, (int) rectF.bottom);
                this.H.draw(canvas);
            }
            if (this.x) {
                canvas.save();
                canvas.translate(pm.M(9.5f), pm.M(6.0f));
                a79 a79Var = this.e;
                a79Var.setBounds(0, 0, a79Var.b, a79Var.c);
                a79Var.draw(canvas);
                canvas.restore();
                if (a79Var.m0) {
                    invalidate();
                }
            } else {
                canvas.save();
                canvas.translate(pm.M(8.0f), pm.M(4.0f));
                this.d.draw(canvas);
                canvas.restore();
            }
            if (interpolation > 0.0f) {
                canvas.save();
                canvas.translate(pm.M(34.0f), (getMeasuredHeight() - this.r.getHeight()) / 2.0f);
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
            textPaint.setTextSize(pm.M(15.0f));
            this.M = size;
            CharSequence m = wx3.m(this.n, textPaint.getFontMetricsInt(), false, null, 0);
            int i3 = (int) (pm.q.x * 0.6f);
            StaticLayout c = o3b.c(m, textPaint, i3, Layout.Alignment.ALIGN_NORMAL, 0.0f, TextUtils.TruncateAt.END, i3, 1, true);
            this.r = c;
            if (c.getLineCount() > 0) {
                f = this.r.getLineWidth(0);
            } else {
                f = 0.0f;
            }
            this.s = f;
        }
        int M = pm.M(40.0f);
        if (this.f) {
            M = dd8.v(4.0f, (int) this.s, M);
        }
        super.onMeasure(View.MeasureSpec.makeMeasureSpec(M, 1073741824), View.MeasureSpec.makeMeasureSpec(pm.M(32.0f), 1073741824));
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
                a79 a79Var = this.e;
                a79Var.stop();
                a79Var.h = true;
                if (z) {
                    i = a79Var.e[0];
                }
                a79Var.L(i);
                a79Var.start();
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
            this.b.setColor(ave.v0(null, ave.Of, false));
            int v0 = ave.v0(null, ave.Qf, false);
            pq0 pq0Var = this.d;
            pq0Var.k = v0;
            pq0Var.j = v0;
            a79 a79Var = this.e;
            if (a79Var != null && (a79Var != this.K || v0 != this.L)) {
                this.K = a79Var;
                this.L = v0;
                a79Var.setColorFilter(new PorterDuffColorFilter(v0, PorterDuff.Mode.SRC_IN));
            }
            int alpha = textPaint.getAlpha();
            textPaint.setColor(v0);
            if (alpha != 255) {
                textPaint.setAlpha(alpha);
            }
            invalidate();
        } catch (Exception e) {
            qe4.g(e, true);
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
