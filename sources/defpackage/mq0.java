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
public final class mq0 extends View implements fwb {
    public final pg0 E;
    public boolean F;
    public int G;
    public ia9 H;
    public int I;
    public int J;
    public final RectF a;
    public final Paint b;
    public final TextPaint c;
    public final jq0 d;
    public final ia9 e;
    public boolean f;
    public float h;
    public String n;
    public StaticLayout r;
    public float s;
    public boolean w;
    public boolean x;
    public boolean y;

    public mq0(Context context) {
        super(context);
        this.a = new RectF();
        this.b = new Paint(1);
        TextPaint textPaint = new TextPaint(1);
        this.c = textPaint;
        jq0 jq0Var = new jq0(this);
        this.d = jq0Var;
        ia9 ia9Var = new ia9(2131623945, bm.M(20.0f), bm.M(20.0f));
        this.e = ia9Var;
        this.n = kh6.M0(2131752865, null);
        this.F = true;
        updateColors();
        jq0Var.n = true;
        jq0Var.h = false;
        jq0Var.a(false, 0.0f);
        jq0Var.setCallback(this);
        textPaint.setTypeface(bm.o());
        jq0Var.a.setStrokeCap(Paint.Cap.ROUND);
        jq0Var.l = true;
        int M = bm.M(16.0f);
        int x0 = nwb.x0(null, nwb.Fi, false);
        this.G = x0;
        pg0 i0 = nwb.i0(M, M, M, M, 0, x0, x0);
        this.E = i0;
        i0.setCallback(this);
        ia9Var.setCallback(this);
        ia9Var.N(this);
        setContentDescription(kh6.M0(2131754913, "AccDescrBotMenu"));
    }

    @Override
    public final void addColorKeys(HashSet hashSet) {
        hashSet.add(Integer.valueOf(nwb.Uf));
        hashSet.add(Integer.valueOf(nwb.Wf));
        hashSet.add(Integer.valueOf(nwb.Fi));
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
            float interpolation = t63.f.getInterpolation(this.h);
            if (z && interpolation > 0.0f) {
                this.c.setAlpha((int) (255.0f * interpolation));
            }
            if (this.F) {
                this.a.set(0.0f, 0.0f, op9.v(this.s, bm.M(4.0f), interpolation, bm.M(40.0f)), getMeasuredHeight());
                canvas.drawRoundRect(this.a, bm.M(16.0f), bm.M(16.0f), this.b);
                int x0 = nwb.x0(null, nwb.Fi, false);
                if (x0 != this.G) {
                    pg0 pg0Var = this.E;
                    this.G = x0;
                    nwb.H1(pg0Var, x0, true);
                }
                pg0 pg0Var2 = this.E;
                RectF rectF = this.a;
                pg0Var2.setBounds((int) rectF.left, (int) rectF.top, (int) rectF.right, (int) rectF.bottom);
                this.E.draw(canvas);
            }
            if (this.x) {
                canvas.save();
                canvas.translate(bm.M(9.5f), bm.M(6.0f));
                ia9 ia9Var = this.e;
                ia9Var.setBounds(0, 0, ia9Var.b, ia9Var.c);
                ia9Var.draw(canvas);
                canvas.restore();
                if (ia9Var.l0) {
                    invalidate();
                }
            } else {
                canvas.save();
                canvas.translate(bm.M(8.0f), bm.M(4.0f));
                this.d.draw(canvas);
                canvas.restore();
            }
            if (interpolation > 0.0f) {
                canvas.save();
                canvas.translate(bm.M(34.0f), (getMeasuredHeight() - this.r.getHeight()) / 2.0f);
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
            textPaint.setTextSize(bm.M(15.0f));
            this.J = size;
            CharSequence m = dy3.m(this.n, textPaint.getFontMetricsInt(), false, null, 0);
            int i3 = (int) (bm.q.x * 0.6f);
            StaticLayout c = z8b.c(m, textPaint, i3, Layout.Alignment.ALIGN_NORMAL, 0.0f, TextUtils.TruncateAt.END, i3, 1, true);
            this.r = c;
            if (c.getLineCount() > 0) {
                f = this.r.getLineWidth(0);
            } else {
                f = 0.0f;
            }
            this.s = f;
        }
        int M = bm.M(40.0f);
        if (this.f) {
            M = op9.w(4.0f, (int) this.s, M);
        }
        super.onMeasure(View.MeasureSpec.makeMeasureSpec(M, 1073741824), View.MeasureSpec.makeMeasureSpec(bm.M(32.0f), 1073741824));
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
                ia9 ia9Var = this.e;
                ia9Var.stop();
                ia9Var.h = true;
                if (z) {
                    i = ia9Var.e[0];
                }
                ia9Var.L(i);
                ia9Var.start();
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
            this.b.setColor(nwb.x0(null, nwb.Uf, false));
            int x0 = nwb.x0(null, nwb.Wf, false);
            jq0 jq0Var = this.d;
            jq0Var.k = x0;
            jq0Var.j = x0;
            ia9 ia9Var = this.e;
            if (ia9Var != null && (ia9Var != this.H || x0 != this.I)) {
                this.H = ia9Var;
                this.I = x0;
                ia9Var.setColorFilter(new PorterDuffColorFilter(x0, PorterDuff.Mode.SRC_IN));
            }
            int alpha = textPaint.getAlpha();
            textPaint.setColor(x0);
            if (alpha != 255) {
                textPaint.setAlpha(alpha);
            }
            invalidate();
        } catch (Exception e) {
            mf4.g(e, true);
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
