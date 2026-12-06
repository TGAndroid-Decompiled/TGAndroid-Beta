package defpackage;

import android.animation.ObjectAnimator;
import android.graphics.Paint;
import android.view.MotionEvent;
import android.view.View;
import android.view.animation.OvershootInterpolator;
import android.widget.FrameLayout;
public abstract class dq0 extends FrameLayout {
    public ObjectAnimator a;
    public n79 b;
    public xu c;
    public Paint d;
    public float e;
    public boolean f;
    public float h;
    public boolean n;
    public lm0 r;

    public final void a() {
        ObjectAnimator objectAnimator = this.a;
        if (objectAnimator != null) {
            objectAnimator.removeAllListeners();
            this.a.cancel();
            this.a = null;
        }
    }

    public final void b() {
        xu xuVar = this.c;
        lm0 lm0Var = this.r;
        if (lm0Var != null) {
            lm0Var.setBounds(0, ((int) this.h) - ul.M(25.0f), getMeasuredWidth(), ul.M(5.0f) + getMeasuredHeight());
            xuVar.invalidateOutline();
            xuVar.invalidate();
        }
    }

    public final void c() {
        if (!this.f) {
            this.f = true;
            a();
            xu xuVar = this.c;
            ObjectAnimator ofFloat = ObjectAnimator.ofFloat(xuVar, FrameLayout.TRANSLATION_Y, xuVar.getTranslationY(), (getMeasuredHeight() - this.h) + ul.M(40.0f));
            this.a = ofFloat;
            ofFloat.addListener(new h0(this, (byte) 25));
            this.a.setDuration(150L);
            this.a.setInterpolator(n63.f);
            this.a.start();
            hq0 hq0Var = ((xy1) this).w.m0;
            if (hq0Var != null) {
                hq0Var.setOpened(false);
            }
        }
    }

    public final void d(boolean z) {
        if (this.f) {
            return;
        }
        xu xuVar = this.c;
        ObjectAnimator ofFloat = ObjectAnimator.ofFloat(xuVar, FrameLayout.TRANSLATION_Y, xuVar.getTranslationY(), 0.0f);
        this.a = ofFloat;
        if (z) {
            ofFloat.setDuration(320L);
            this.a.setInterpolator(new OvershootInterpolator(0.8f));
        } else {
            ofFloat.setDuration(150L);
            this.a.setInterpolator(n63.f);
        }
        this.a.start();
    }

    @Override
    public final boolean dispatchTouchEvent(MotionEvent motionEvent) {
        if (motionEvent.getAction() == 0 && motionEvent.getY() < this.h - ul.M(24.0f)) {
            return false;
        }
        return super.dispatchTouchEvent(motionEvent);
    }

    public ce9 getListView() {
        return this.c;
    }

    @Override
    public int getNestedScrollAxes() {
        return this.b.b();
    }

    @Override
    public final void onMeasure(int i, int i2) {
        xu xuVar = this.c;
        super.onMeasure(i, i2);
        if (this.n && !this.f) {
            xuVar.setTranslationY(ul.M(16.0f) + (xuVar.getMeasuredHeight() - xuVar.getPaddingTop()));
            d(true);
            this.n = false;
        }
        b();
    }

    @Override
    public final boolean onNestedFling(View view, float f, float f2, boolean z) {
        return false;
    }

    @Override
    public final boolean onNestedPreFling(View view, float f, float f2) {
        return false;
    }

    @Override
    public final void onNestedPreScroll(View view, int i, int i2, int[] iArr) {
        xu xuVar = this.c;
        if (!this.f) {
            a();
            float translationY = xuVar.getTranslationY();
            float f = 0.0f;
            if (translationY > 0.0f && i2 > 0) {
                float f2 = translationY - i2;
                iArr[1] = i2;
                if (f2 >= 0.0f) {
                    f = f2;
                }
                xuVar.setTranslationY(f);
                invalidate();
            }
        }
    }

    @Override
    public final void onNestedScroll(View view, int i, int i2, int i3, int i4) {
        xu xuVar = this.c;
        if (!this.f) {
            a();
            if (i4 != 0) {
                float translationY = xuVar.getTranslationY() - i4;
                if (translationY < 0.0f) {
                    translationY = 0.0f;
                }
                xuVar.setTranslationY(translationY);
                invalidate();
            }
        }
    }

    @Override
    public final void onNestedScrollAccepted(View view, View view2, int i) {
        this.b.b = i;
        if (this.f) {
            return;
        }
        a();
    }

    @Override
    public final boolean onStartNestedScroll(View view, View view2, int i) {
        if (!this.f && i == 2) {
            return true;
        }
        return false;
    }

    @Override
    public final void onStopNestedScroll(View view) {
        this.b.b = 0;
        boolean z = this.f;
        if (z || z) {
            return;
        }
        if (this.c.getTranslationY() > ul.M(16.0f)) {
            c();
        } else {
            d(false);
        }
    }

    public void setBackgroundDrawable(lm0 lm0Var) {
        this.r = lm0Var;
        lm0Var.s(ul.M(22.0f));
        this.r.r(ul.M(5.0f));
        xu xuVar = this.c;
        fm0 fm0Var = lm0Var.U;
        if (fm0Var == null) {
            fm0Var = new fm0(lm0Var, (byte) 0);
            lm0Var.U = fm0Var;
        }
        xuVar.setOutlineProvider(fm0Var);
    }
}
