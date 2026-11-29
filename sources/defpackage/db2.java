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
public final class db2 extends FrameLayout implements tqb {
    public float E;
    public boolean F;
    public float G;
    public float H;
    public float I;
    public int J;
    public final Rect K;
    public final RectF L;
    public rm0 M;
    public float N;
    public float O;
    public int P;
    public float Q;
    public boolean R;
    public a6d a;
    public final tb b;
    public final FrameLayout c;
    public final zd d;
    public boolean e;
    public bo3 f;
    public h11 h;
    public h11 n;
    public jm0 r;
    public jm0 s;
    private final Path w;
    public int x;
    public float y;

    public db2(Context context) {
        super(context);
        this.e = true;
        this.w = new Path();
        this.K = new Rect();
        this.L = new RectF();
        this.P = 255;
        this.Q = 1.0f;
        FrameLayout frameLayout = new FrameLayout(context);
        this.c = frameLayout;
        addView(frameLayout, dve.e(-1, -2, 80));
        zd zdVar = new zd((byte) 13, context, this);
        this.d = zdVar;
        addView(zdVar, dve.e(-1, -2, 80));
        this.b = new tb((byte) 8, context, this);
    }

    public final void a(boolean z) {
        e();
        int round = Math.round(this.y) + hm.L(9.0f) + this.J;
        if (this.x == round && !z) {
            return;
        }
        this.x = round;
        int L = hm.L(29.0f);
        RectF rectF = this.L;
        rectF.set(0.0f, getMeasuredHeight() - this.E, getMeasuredWidth(), getMeasuredHeight());
        this.w.rewind();
        float f = L;
        this.w.addRoundRect(rectF, new float[]{f, f, f, f, 0.0f, 0.0f, 0.0f, 0.0f}, Path.Direction.CW);
        this.w.close();
        invalidate();
    }

    public final void b() {
        int i;
        int measuredHeight;
        rm0 rm0Var = this.M;
        if (rm0Var != null && (i = rm0Var.getBounds().top) != (measuredHeight = getMeasuredHeight() - Math.round(this.N))) {
            this.M.setBounds(0, measuredHeight, getMeasuredWidth(), getMeasuredHeight());
            this.b.invalidate(0, Math.max(0, Math.min(i, measuredHeight)), getMeasuredWidth(), getMeasuredHeight());
            invalidate(0, Math.max(0, Math.min(i, measuredHeight)), getMeasuredWidth(), getMeasuredHeight());
        }
    }

    public final void c() {
        int i;
        t5d t5dVar = ((d6d) this.a).r;
        if (t5dVar != null) {
            i = t5dVar.a.f(2).d;
        } else {
            i = 0;
        }
        float c = ((d6d) this.a).c();
        zd zdVar = this.d;
        int childCount = zdVar.getChildCount();
        for (int i2 = 0; i2 < childCount; i2++) {
            View childAt = zdVar.getChildAt(i2);
            if (childAt instanceof ar5) {
                ar5 ar5Var = (ar5) childAt;
                ar5Var.a(i);
                ar5Var.b(c);
            }
        }
    }

    public final void d() {
        boolean z;
        int i;
        WindowInsets rootWindowInsets;
        int i2;
        this.y = ((d6d) this.a).d();
        this.E = ((d6d) this.a).c();
        int i3 = 0;
        boolean z2 = true;
        if (((d6d) this.a).s != 1) {
            z = true;
        } else {
            z = false;
        }
        this.F = z;
        zd zdVar = this.d;
        if (zdVar.getVisibility() != 0) {
            z2 = false;
        }
        boolean z3 = this.F;
        if (z2 != z3) {
            if (z3) {
                i2 = 0;
            } else {
                i2 = 8;
            }
            zdVar.setVisibility(i2);
        }
        FrameLayout.LayoutParams layoutParams = (FrameLayout.LayoutParams) zdVar.getLayoutParams();
        int i4 = layoutParams.height;
        int i5 = ((d6d) this.a).x;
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
            this.s.u(hm.L(29.0f), hm.L(29.0f), i3, i, true);
        }
    }

    @Override
    public final void dispatchDraw(android.graphics.Canvas r39) {
        throw new UnsupportedOperationException("Method not decompiled: defpackage.db2.dispatchDraw(android.graphics.Canvas):void");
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
        this.c.setTranslationY((-this.y) - hm.L(9.0f));
        zd zdVar = this.d;
        zdVar.setTranslationY(zdVar.getMeasuredHeight() - this.E);
    }

    public View getFadeView() {
        return this.b;
    }

    public FrameLayout getInAppKeyboardBubbleContainer() {
        return this.d;
    }

    public float getInputBubbleBottom() {
        return (getMeasuredHeight() - this.y) - hm.L(9.0f);
    }

    public float getInputBubbleHeight() {
        return this.I;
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
        jm0 jm0Var;
        boolean z;
        int action = motionEvent.getAction();
        if (action == 0) {
            int x = (int) motionEvent.getX();
            int y = (int) motionEvent.getY();
            jm0 jm0Var2 = this.r;
            if ((jm0Var2 != null && jm0Var2.c == 255 && jm0Var2.getBounds().contains(x, y)) || ((jm0Var = this.s) != null && jm0Var.getBounds().contains(x, y))) {
                z = true;
            } else {
                z = false;
            }
            this.R = z;
        }
        if (action == 1 || action == 3) {
            this.R = false;
        }
        return this.R;
    }

    public void setBackgroundWithFadeDrawable(rm0 rm0Var) {
        this.M = rm0Var;
    }

    public void setBlurredBottomHeight(float f) {
        if (this.N != f) {
            this.N = f;
            b();
        }
    }

    public void setInputBubbleAlpha(int i) {
        this.P = i;
        jm0 jm0Var = this.r;
        if (jm0Var != null) {
            jm0Var.setAlpha((int) (i * this.Q));
        }
    }

    public void setInputBubbleExtraAlpha(float f) {
        if (this.Q != f) {
            this.Q = f;
            jm0 jm0Var = this.r;
            if (jm0Var != null) {
                jm0Var.setAlpha((int) (this.P * f));
            }
            invalidate();
        }
    }

    public void setInputBubbleHeight(float f) {
        this.I = f;
        this.J = Math.round(f);
        a(false);
    }

    public void setInputBubbleTranslationY(float f) {
        this.O = f;
        invalidate();
    }

    public void setInputIslandBubbleDrawable(jm0 jm0Var) {
        this.r = jm0Var;
        jm0Var.r(hm.L(7.0f));
        this.r.s(hm.L(22.0f));
    }

    public void setUnderKeyboardBackgroundDrawable(jm0 jm0Var) {
        this.s = jm0Var;
        jm0Var.U = true;
        jm0Var.t(hm.L(29.0f), hm.L(29.0f), 0.0f, 0.0f);
        this.s.v(hm.L(32.0f));
        jm0 jm0Var2 = this.s;
        jm0Var2.S.g = 0.4f;
        jm0Var2.o();
    }

    public void setWindowInsetsProvider(a6d a6dVar) {
        this.a = a6dVar;
    }

    @Override
    public final void updateColors() {
        jm0 jm0Var = this.r;
        if (jm0Var != null) {
            jm0Var.updateColors();
        }
        jm0 jm0Var2 = this.s;
        if (jm0Var2 != null) {
            jm0Var2.updateColors();
        }
        invalidate();
    }

    @Override
    public final void addColorKeys(HashSet hashSet) {
    }
}
