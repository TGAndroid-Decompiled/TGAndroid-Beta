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
public final class eq0 extends View implements tqb {
    public final hg0 E;
    public boolean F;
    public int G;
    public q49 H;
    public int I;
    public int J;
    public final RectF a;
    public final Paint b;
    public final TextPaint c;
    public final bq0 d;
    public final q49 e;
    public boolean f;
    public float h;
    public String n;
    public StaticLayout r;
    public float s;
    public boolean w;
    public boolean x;
    public boolean y;

    public eq0(Context context) {
        super(context);
        this.a = new RectF();
        this.b = new Paint(1);
        TextPaint textPaint = new TextPaint(1);
        this.c = textPaint;
        bq0 bq0Var = new bq0(this);
        this.d = bq0Var;
        q49 q49Var = new q49(2131623945, hm.L(20.0f), hm.L(20.0f));
        this.e = q49Var;
        this.n = nd6.M0(2131752840, null);
        this.F = true;
        updateColors();
        bq0Var.n = true;
        bq0Var.h = false;
        bq0Var.a(false, 0.0f);
        bq0Var.setCallback(this);
        textPaint.setTypeface(hm.o());
        bq0Var.a.setStrokeCap(Paint.Cap.ROUND);
        bq0Var.l = true;
        int L = hm.L(16.0f);
        int w0 = brb.w0(null, brb.Hi, false);
        this.G = w0;
        hg0 i0 = brb.i0(L, L, L, L, 0, w0, w0);
        this.E = i0;
        i0.setCallback(this);
        q49Var.setCallback(this);
        q49Var.M(this);
        setContentDescription(nd6.M0(2131754913, "AccDescrBotMenu"));
    }

    @Override
    public final void addColorKeys(HashSet hashSet) {
        hashSet.add(Integer.valueOf(brb.Uf));
        hashSet.add(Integer.valueOf(brb.Wf));
        hashSet.add(Integer.valueOf(brb.Hi));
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
            float interpolation = r53.f.getInterpolation(this.h);
            if (z && interpolation > 0.0f) {
                this.c.setAlpha((int) (255.0f * interpolation));
            }
            if (this.F) {
                this.a.set(0.0f, 0.0f, mk9.v(this.s, hm.L(4.0f), interpolation, hm.L(40.0f)), getMeasuredHeight());
                canvas.drawRoundRect(this.a, hm.L(16.0f), hm.L(16.0f), this.b);
                int w0 = brb.w0(null, brb.Hi, false);
                if (w0 != this.G) {
                    hg0 hg0Var = this.E;
                    this.G = w0;
                    brb.F1(hg0Var, w0, true);
                }
                hg0 hg0Var2 = this.E;
                RectF rectF = this.a;
                hg0Var2.setBounds((int) rectF.left, (int) rectF.top, (int) rectF.right, (int) rectF.bottom);
                this.E.draw(canvas);
            }
            if (this.x) {
                canvas.save();
                canvas.translate(hm.L(9.5f), hm.L(6.0f));
                q49 q49Var = this.e;
                q49Var.setBounds(0, 0, q49Var.b, q49Var.c);
                q49Var.draw(canvas);
                canvas.restore();
                if (q49Var.l0) {
                    invalidate();
                }
            } else {
                canvas.save();
                canvas.translate(hm.L(8.0f), hm.L(4.0f));
                this.d.draw(canvas);
                canvas.restore();
            }
            if (interpolation > 0.0f) {
                canvas.save();
                canvas.translate(hm.L(34.0f), (getMeasuredHeight() - this.r.getHeight()) / 2.0f);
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
            textPaint.setTextSize(hm.L(15.0f));
            this.J = size;
            CharSequence m = uw3.m(this.n, textPaint.getFontMetricsInt(), false, null, 0);
            int i3 = (int) (hm.q.x * 0.6f);
            StaticLayout c = i3b.c(m, textPaint, i3, Layout.Alignment.ALIGN_NORMAL, 0.0f, TextUtils.TruncateAt.END, i3, 1, true);
            this.r = c;
            if (c.getLineCount() > 0) {
                f = this.r.getLineWidth(0);
            } else {
                f = 0.0f;
            }
            this.s = f;
        }
        int L = hm.L(40.0f);
        if (this.f) {
            L = mk9.w(4.0f, (int) this.s, L);
        }
        super.onMeasure(View.MeasureSpec.makeMeasureSpec(L, 1073741824), View.MeasureSpec.makeMeasureSpec(hm.L(32.0f), 1073741824));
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
                q49 q49Var = this.e;
                q49Var.stop();
                q49Var.h = true;
                if (z) {
                    i = q49Var.e[0];
                }
                q49Var.K(i);
                q49Var.start();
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
            this.b.setColor(brb.w0(null, brb.Uf, false));
            int w0 = brb.w0(null, brb.Wf, false);
            bq0 bq0Var = this.d;
            bq0Var.k = w0;
            bq0Var.j = w0;
            q49 q49Var = this.e;
            if (q49Var != null && (q49Var != this.H || w0 != this.I)) {
                this.H = q49Var;
                this.I = w0;
                q49Var.setColorFilter(new PorterDuffColorFilter(w0, PorterDuff.Mode.SRC_IN));
            }
            int alpha = textPaint.getAlpha();
            textPaint.setColor(w0);
            if (alpha != 255) {
                textPaint.setAlpha(alpha);
            }
            invalidate();
        } catch (Exception e) {
            fd4.g(e, true);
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
