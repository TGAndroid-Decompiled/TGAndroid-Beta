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
public final class ub2 extends FrameLayout implements rle {
    public float H;
    public boolean I;
    public float J;
    public float K;
    public float L;
    public int M;
    public final Rect N;
    public final RectF O;
    public rn0 P;
    public float Q;
    public float R;
    public int S;
    public float T;
    public boolean U;
    public h4g a;
    public final ub b;
    public final FrameLayout c;
    public final ie d;
    public boolean e;
    public gq3 f;
    public z11 h;
    public z11 n;
    public in0 r;
    public in0 s;
    private final Path w;
    public int x;
    public float y;

    public ub2(Context context) {
        super(context);
        this.e = true;
        this.w = new Path();
        this.N = new Rect();
        this.O = new RectF();
        this.S = 255;
        this.T = 1.0f;
        FrameLayout frameLayout = new FrameLayout(context);
        this.c = frameLayout;
        addView(frameLayout, euh.e(-1, -2, 80));
        ie ieVar = new ie((byte) 14, context, this);
        this.d = ieVar;
        addView(ieVar, euh.e(-1, -2, 80));
        this.b = new ub((byte) 8, context, this);
    }

    public final void a(boolean z) {
        e();
        int round = Math.round(this.y) + nm.M(9.0f) + this.M;
        if (this.x == round && !z) {
            return;
        }
        this.x = round;
        int M = nm.M(29.0f);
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
        rn0 rn0Var = this.P;
        if (rn0Var != null && (i = rn0Var.getBounds().top) != (measuredHeight = getMeasuredHeight() - Math.round(this.Q))) {
            this.P.setBounds(0, measuredHeight, getMeasuredWidth(), getMeasuredHeight());
            this.b.invalidate(0, Math.max(0, Math.min(i, measuredHeight)), getMeasuredWidth(), getMeasuredHeight());
            invalidate(0, Math.max(0, Math.min(i, measuredHeight)), getMeasuredWidth(), getMeasuredHeight());
        }
    }

    public final void c() {
        int i;
        b4g b4gVar = ((j4g) this.a).r;
        if (b4gVar != null) {
            i = b4gVar.a.f(2).d;
        } else {
            i = 0;
        }
        float c = ((j4g) this.a).c();
        ie ieVar = this.d;
        int childCount = ieVar.getChildCount();
        for (int i2 = 0; i2 < childCount; i2++) {
            View childAt = ieVar.getChildAt(i2);
            if (childAt instanceof vv5) {
                vv5 vv5Var = (vv5) childAt;
                vv5Var.a(i);
                vv5Var.c(c);
            }
        }
    }

    public final void d() {
        boolean z;
        int i;
        WindowInsets rootWindowInsets;
        int i2;
        this.y = ((j4g) this.a).d();
        this.H = ((j4g) this.a).c();
        int i3 = 0;
        boolean z2 = true;
        if (((j4g) this.a).s != 1) {
            z = true;
        } else {
            z = false;
        }
        this.I = z;
        ie ieVar = this.d;
        if (ieVar.getVisibility() != 0) {
            z2 = false;
        }
        boolean z3 = this.I;
        if (z2 != z3) {
            if (z3) {
                i2 = 0;
            } else {
                i2 = 8;
            }
            ieVar.setVisibility(i2);
        }
        FrameLayout.LayoutParams layoutParams = (FrameLayout.LayoutParams) ieVar.getLayoutParams();
        int i4 = layoutParams.height;
        int i5 = ((j4g) this.a).x;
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
            this.s.u(nm.M(29.0f), nm.M(29.0f), i3, i, true);
        }
    }

    @Override
    public final void dispatchDraw(android.graphics.Canvas r39) {
        throw new UnsupportedOperationException("Method not decompiled: defpackage.ub2.dispatchDraw(android.graphics.Canvas):void");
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
        this.c.setTranslationY((-this.y) - nm.M(9.0f));
        ie ieVar = this.d;
        ieVar.setTranslationY(ieVar.getMeasuredHeight() - this.H);
    }

    public View getFadeView() {
        return this.b;
    }

    public FrameLayout getInAppKeyboardBubbleContainer() {
        return this.d;
    }

    public float getInputBubbleBottom() {
        return (getMeasuredHeight() - this.y) - nm.M(9.0f);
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
        in0 in0Var;
        boolean z;
        int action = motionEvent.getAction();
        if (action == 0) {
            int x = (int) motionEvent.getX();
            int y = (int) motionEvent.getY();
            in0 in0Var2 = this.r;
            if ((in0Var2 != null && in0Var2.c == 255 && in0Var2.getBounds().contains(x, y)) || ((in0Var = this.s) != null && in0Var.getBounds().contains(x, y))) {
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

    public void setBackgroundWithFadeDrawable(rn0 rn0Var) {
        this.P = rn0Var;
    }

    public void setBlurredBottomHeight(float f) {
        if (this.Q != f) {
            this.Q = f;
            b();
        }
    }

    public void setInputBubbleAlpha(int i) {
        this.S = i;
        in0 in0Var = this.r;
        if (in0Var != null) {
            in0Var.setAlpha((int) (i * this.T));
        }
    }

    public void setInputBubbleExtraAlpha(float f) {
        if (this.T != f) {
            this.T = f;
            in0 in0Var = this.r;
            if (in0Var != null) {
                in0Var.setAlpha((int) (this.S * f));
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

    public void setInputIslandBubbleDrawable(in0 in0Var) {
        this.r = in0Var;
        in0Var.r(nm.M(7.0f));
        this.r.s(nm.M(22.0f));
    }

    public void setUnderKeyboardBackgroundDrawable(in0 in0Var) {
        this.s = in0Var;
        in0Var.X = true;
        in0Var.t(nm.M(29.0f), nm.M(29.0f), 0.0f, 0.0f);
        this.s.v(nm.M(32.0f));
        in0 in0Var2 = this.s;
        in0Var2.V.g = 0.4f;
        in0Var2.o();
    }

    public void setWindowInsetsProvider(h4g h4gVar) {
        this.a = h4gVar;
    }

    @Override
    public final void updateColors() {
        in0 in0Var = this.r;
        if (in0Var != null) {
            in0Var.updateColors();
        }
        in0 in0Var2 = this.s;
        if (in0Var2 != null) {
            in0Var2.updateColors();
        }
        invalidate();
    }

    @Override
    public final void addColorKeys(HashSet hashSet) {
    }
}
