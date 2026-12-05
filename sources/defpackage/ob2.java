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
public final class ob2 extends FrameLayout implements evb {
    public float E;
    public boolean F;
    public float G;
    public float H;
    public float I;
    public int J;
    public final Rect K;
    public final RectF L;
    public pm0 M;
    public float N;
    public float O;
    public int P;
    public float Q;
    public boolean R;
    public abd a;
    public final tb b;
    public final FrameLayout c;
    public final hd d;
    public boolean e;
    public vo3 f;
    public g11 h;
    public g11 n;
    public hm0 r;
    public hm0 s;
    private final Path w;
    public int x;
    public float y;

    public ob2(Context context) {
        super(context);
        this.e = true;
        this.w = new Path();
        this.K = new Rect();
        this.L = new RectF();
        this.P = 255;
        this.Q = 1.0f;
        FrameLayout frameLayout = new FrameLayout(context);
        this.c = frameLayout;
        addView(frameLayout, j0f.e(-1, -2, 80));
        hd hdVar = new hd((byte) 13, context, this);
        this.d = hdVar;
        addView(hdVar, j0f.e(-1, -2, 80));
        this.b = new tb((byte) 8, context, this);
    }

    public final void a(boolean z) {
        e();
        int round = Math.round(this.y) + pl.M(9.0f) + this.J;
        if (this.x == round && !z) {
            return;
        }
        this.x = round;
        int M = pl.M(29.0f);
        RectF rectF = this.L;
        rectF.set(0.0f, getMeasuredHeight() - this.E, getMeasuredWidth(), getMeasuredHeight());
        this.w.rewind();
        float f = M;
        this.w.addRoundRect(rectF, new float[]{f, f, f, f, 0.0f, 0.0f, 0.0f, 0.0f}, Path.Direction.CW);
        this.w.close();
        invalidate();
    }

    public final void b() {
        int i;
        int measuredHeight;
        pm0 pm0Var = this.M;
        if (pm0Var != null && (i = pm0Var.getBounds().top) != (measuredHeight = getMeasuredHeight() - Math.round(this.N))) {
            this.M.setBounds(0, measuredHeight, getMeasuredWidth(), getMeasuredHeight());
            this.b.invalidate(0, Math.max(0, Math.min(i, measuredHeight)), getMeasuredWidth(), getMeasuredHeight());
            invalidate(0, Math.max(0, Math.min(i, measuredHeight)), getMeasuredWidth(), getMeasuredHeight());
        }
    }

    public final void c() {
        int i;
        tad tadVar = ((cbd) this.a).r;
        if (tadVar != null) {
            i = tadVar.a.f(2).d;
        } else {
            i = 0;
        }
        float c = ((cbd) this.a).c();
        hd hdVar = this.d;
        int childCount = hdVar.getChildCount();
        for (int i2 = 0; i2 < childCount; i2++) {
            View childAt = hdVar.getChildAt(i2);
            if (childAt instanceof ht5) {
                ht5 ht5Var = (ht5) childAt;
                ht5Var.a(i);
                ht5Var.b(c);
            }
        }
    }

    public final void d() {
        boolean z;
        int i;
        WindowInsets rootWindowInsets;
        int i2;
        this.y = ((cbd) this.a).d();
        this.E = ((cbd) this.a).c();
        int i3 = 0;
        boolean z2 = true;
        if (((cbd) this.a).s != 1) {
            z = true;
        } else {
            z = false;
        }
        this.F = z;
        hd hdVar = this.d;
        if (hdVar.getVisibility() != 0) {
            z2 = false;
        }
        boolean z3 = this.F;
        if (z2 != z3) {
            if (z3) {
                i2 = 0;
            } else {
                i2 = 8;
            }
            hdVar.setVisibility(i2);
        }
        FrameLayout.LayoutParams layoutParams = (FrameLayout.LayoutParams) hdVar.getLayoutParams();
        int i4 = layoutParams.height;
        int i5 = ((cbd) this.a).x;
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
            this.s.u(pl.M(29.0f), pl.M(29.0f), i3, i, true);
        }
    }

    @Override
    public final void dispatchDraw(android.graphics.Canvas r39) {
        throw new UnsupportedOperationException("Method not decompiled: defpackage.ob2.dispatchDraw(android.graphics.Canvas):void");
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
        this.c.setTranslationY((-this.y) - pl.M(9.0f));
        hd hdVar = this.d;
        hdVar.setTranslationY(hdVar.getMeasuredHeight() - this.E);
    }

    public View getFadeView() {
        return this.b;
    }

    public FrameLayout getInAppKeyboardBubbleContainer() {
        return this.d;
    }

    public float getInputBubbleBottom() {
        return (getMeasuredHeight() - this.y) - pl.M(9.0f);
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
        hm0 hm0Var;
        boolean z;
        int action = motionEvent.getAction();
        if (action == 0) {
            int x = (int) motionEvent.getX();
            int y = (int) motionEvent.getY();
            hm0 hm0Var2 = this.r;
            if ((hm0Var2 != null && hm0Var2.c == 255 && hm0Var2.getBounds().contains(x, y)) || ((hm0Var = this.s) != null && hm0Var.getBounds().contains(x, y))) {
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

    public void setBackgroundWithFadeDrawable(pm0 pm0Var) {
        this.M = pm0Var;
    }

    public void setBlurredBottomHeight(float f) {
        if (this.N != f) {
            this.N = f;
            b();
        }
    }

    public void setInputBubbleAlpha(int i) {
        this.P = i;
        hm0 hm0Var = this.r;
        if (hm0Var != null) {
            hm0Var.setAlpha((int) (i * this.Q));
        }
    }

    public void setInputBubbleExtraAlpha(float f) {
        if (this.Q != f) {
            this.Q = f;
            hm0 hm0Var = this.r;
            if (hm0Var != null) {
                hm0Var.setAlpha((int) (this.P * f));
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

    public void setInputIslandBubbleDrawable(hm0 hm0Var) {
        this.r = hm0Var;
        hm0Var.r(pl.M(7.0f));
        this.r.s(pl.M(22.0f));
    }

    public void setUnderKeyboardBackgroundDrawable(hm0 hm0Var) {
        this.s = hm0Var;
        hm0Var.U = true;
        hm0Var.t(pl.M(29.0f), pl.M(29.0f), 0.0f, 0.0f);
        this.s.v(pl.M(32.0f));
        hm0 hm0Var2 = this.s;
        hm0Var2.S.g = 0.4f;
        hm0Var2.o();
    }

    public void setWindowInsetsProvider(abd abdVar) {
        this.a = abdVar;
    }

    @Override
    public final void updateColors() {
        hm0 hm0Var = this.r;
        if (hm0Var != null) {
            hm0Var.updateColors();
        }
        hm0 hm0Var2 = this.s;
        if (hm0Var2 != null) {
            hm0Var2.updateColors();
        }
        invalidate();
    }

    @Override
    public final void addColorKeys(HashSet hashSet) {
    }
}
