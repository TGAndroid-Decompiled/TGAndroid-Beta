package defpackage;

import android.content.Context;
import android.graphics.Canvas;
import android.graphics.Path;
import android.graphics.Rect;
import android.graphics.RectF;
import android.os.Build;
import android.view.MotionEvent;
import android.view.RoundedCorner;
import android.view.View;
import android.view.WindowInsets;
import android.widget.FrameLayout;
import java.util.HashSet;
public final class ma2 extends FrameLayout implements tue {
    public float H;
    public boolean I;
    public float J;
    public float K;
    public float L;
    public int M;
    public final Rect N;
    public final RectF O;
    public ln0 P;
    public float Q;
    public float R;
    public int S;
    public float T;
    public boolean U;
    public wbg a;
    public final wb b;
    public final FrameLayout c;
    public final ke d;
    public boolean e;
    public qo3 f;
    public o11 h;
    public o11 n;
    public cn0 r;
    public cn0 s;
    private final Path w;
    public int x;
    public float y;

    public ma2(Context context) {
        super(context);
        this.e = true;
        this.w = new Path();
        this.N = new Rect();
        this.O = new RectF();
        this.S = 255;
        this.T = 1.0f;
        FrameLayout frameLayout = new FrameLayout(context);
        this.c = frameLayout;
        addView(frameLayout, g2i.e(-1, -2, 80));
        ke keVar = new ke((byte) 14, context, this);
        this.d = keVar;
        addView(keVar, g2i.e(-1, -2, 80));
        this.b = new wb((byte) 9, context, this);
    }

    public final void a(boolean z) {
        e();
        int round = Math.round(this.y) + pm.M(9.0f) + this.M;
        if (this.x == round && !z) {
            return;
        }
        this.x = round;
        int M = pm.M(29.0f);
        RectF rectF = this.O;
        rectF.set(0.0f, getMeasuredHeight() - this.H, getMeasuredWidth(), getMeasuredHeight());
        this.w.rewind();
        float f = M;
        this.w.addRoundRect(rectF, new float[]{f, f, f, f, 0.0f, 0.0f, 0.0f, 0.0f}, Path.Direction.CW);
        this.w.close();
        invalidate();
    }

    public final void b() {
        int i;
        int measuredHeight;
        ln0 ln0Var = this.P;
        if (ln0Var != null && (i = ln0Var.getBounds().top) != (measuredHeight = getMeasuredHeight() - Math.round(this.Q))) {
            this.P.setBounds(0, measuredHeight, getMeasuredWidth(), getMeasuredHeight());
            this.b.invalidate(0, Math.max(0, Math.min(i, measuredHeight)), getMeasuredWidth(), getMeasuredHeight());
            invalidate(0, Math.max(0, Math.min(i, measuredHeight)), getMeasuredWidth(), getMeasuredHeight());
        }
    }

    public final void c() {
        int i;
        qbg qbgVar = ((ybg) this.a).r;
        if (qbgVar != null) {
            i = qbgVar.a.f(2).d;
        } else {
            i = 0;
        }
        float c = ((ybg) this.a).c();
        ke keVar = this.d;
        int childCount = keVar.getChildCount();
        for (int i2 = 0; i2 < childCount; i2++) {
            View childAt = keVar.getChildAt(i2);
            if (childAt instanceof ls5) {
                ls5 ls5Var = (ls5) childAt;
                ls5Var.b(i);
                ls5Var.c(c);
            }
        }
    }

    public final void d() {
        boolean z;
        int i;
        WindowInsets rootWindowInsets;
        int i2;
        this.y = ((ybg) this.a).d();
        this.H = ((ybg) this.a).c();
        int i3 = 0;
        boolean z2 = true;
        if (((ybg) this.a).s != 1) {
            z = true;
        } else {
            z = false;
        }
        this.I = z;
        ke keVar = this.d;
        if (keVar.getVisibility() != 0) {
            z2 = false;
        }
        boolean z3 = this.I;
        if (z2 != z3) {
            if (z3) {
                i2 = 0;
            } else {
                i2 = 8;
            }
            keVar.setVisibility(i2);
        }
        FrameLayout.LayoutParams layoutParams = (FrameLayout.LayoutParams) keVar.getLayoutParams();
        int i4 = layoutParams.height;
        int i5 = ((ybg) this.a).x;
        if (i4 != i5) {
            layoutParams.height = i5;
            requestLayout();
        }
        a(false);
        c();
        if (this.s != null) {
            if (Build.VERSION.SDK_INT >= 31 && (rootWindowInsets = getRootWindowInsets()) != null) {
                RoundedCorner roundedCorner = rootWindowInsets.getRoundedCorner(3);
                RoundedCorner roundedCorner2 = rootWindowInsets.getRoundedCorner(2);
                if (roundedCorner == null) {
                    i = 0;
                } else {
                    i = roundedCorner.getRadius();
                }
                if (roundedCorner2 != null) {
                    i3 = roundedCorner2.getRadius();
                }
            } else {
                i = 0;
            }
            this.s.u(pm.M(29.0f), pm.M(29.0f), i3, i, true);
        }
    }

    @Override
    public final void dispatchDraw(android.graphics.Canvas r39) {
        throw new UnsupportedOperationException("Method not decompiled: defpackage.ma2.dispatchDraw(android.graphics.Canvas):void");
    }

    @Override
    public final boolean drawChild(Canvas canvas, View view, long j) {
        boolean z;
        if (view == this.d) {
            z = true;
        } else {
            z = false;
        }
        if (z) {
            canvas.save();
            canvas.clipPath(this.s.m());
        }
        boolean drawChild = super.drawChild(canvas, view, j);
        if (z) {
            canvas.restore();
        }
        return drawChild;
    }

    public final void e() {
        this.c.setTranslationY((-this.y) - pm.M(9.0f));
        ke keVar = this.d;
        keVar.setTranslationY(keVar.getMeasuredHeight() - this.H);
    }

    public View getFadeView() {
        return this.b;
    }

    public FrameLayout getInAppKeyboardBubbleContainer() {
        return this.d;
    }

    public float getInputBubbleBottom() {
        return (getMeasuredHeight() - this.y) - pm.M(9.0f);
    }

    public float getInputBubbleHeight() {
        return this.L;
    }

    public float getInputBubbleTop() {
        return getInputBubbleBottom() - getInputBubbleHeight();
    }

    public FrameLayout getInputIslandBubbleContainer() {
        return this.c;
    }

    @Override
    public final void onLayout(boolean z, int i, int i2, int i3, int i4) {
        super.onLayout(z, i, i2, i3, i4);
        e();
        c();
    }

    @Override
    public final void onMeasure(int i, int i2) {
        super.onMeasure(i, i2);
        a(true);
        b();
        e();
        c();
    }

    @Override
    public final boolean onTouchEvent(MotionEvent motionEvent) {
        cn0 cn0Var;
        boolean z;
        int action = motionEvent.getAction();
        if (action == 0) {
            int x = (int) motionEvent.getX();
            int y = (int) motionEvent.getY();
            cn0 cn0Var2 = this.r;
            if ((cn0Var2 != null && cn0Var2.c == 255 && cn0Var2.getBounds().contains(x, y)) || ((cn0Var = this.s) != null && cn0Var.getBounds().contains(x, y))) {
                z = true;
            } else {
                z = false;
            }
            this.U = z;
        }
        if (action == 1 || action == 3) {
            this.U = false;
        }
        return this.U;
    }

    public void setBackgroundWithFadeDrawable(ln0 ln0Var) {
        this.P = ln0Var;
    }

    public void setBlurredBottomHeight(float f) {
        if (this.Q != f) {
            this.Q = f;
            b();
        }
    }

    public void setInputBubbleAlpha(int i) {
        this.S = i;
        cn0 cn0Var = this.r;
        if (cn0Var != null) {
            cn0Var.setAlpha((int) (i * this.T));
        }
    }

    public void setInputBubbleExtraAlpha(float f) {
        if (this.T != f) {
            this.T = f;
            cn0 cn0Var = this.r;
            if (cn0Var != null) {
                cn0Var.setAlpha((int) (this.S * f));
            }
            invalidate();
        }
    }

    public void setInputBubbleHeight(float f) {
        this.L = f;
        this.M = Math.round(f);
        a(false);
    }

    public void setInputBubbleTranslationY(float f) {
        this.R = f;
        invalidate();
    }

    public void setInputIslandBubbleDrawable(cn0 cn0Var) {
        this.r = cn0Var;
        cn0Var.r(pm.M(7.0f));
        this.r.s(pm.M(22.0f));
    }

    public void setUnderKeyboardBackgroundDrawable(cn0 cn0Var) {
        this.s = cn0Var;
        cn0Var.X = true;
        cn0Var.t(pm.M(29.0f), pm.M(29.0f), 0.0f, 0.0f);
        this.s.v(pm.M(32.0f));
        cn0 cn0Var2 = this.s;
        cn0Var2.V.g = 0.4f;
        cn0Var2.o();
    }

    public void setWindowInsetsProvider(wbg wbgVar) {
        this.a = wbgVar;
    }

    @Override
    public final void updateColors() {
        cn0 cn0Var = this.r;
        if (cn0Var != null) {
            cn0Var.updateColors();
        }
        cn0 cn0Var2 = this.s;
        if (cn0Var2 != null) {
            cn0Var2.updateColors();
        }
        invalidate();
    }

    @Override
    public final void addColorKeys(HashSet hashSet) {
    }
}
