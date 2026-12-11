package defpackage;

import android.animation.ObjectAnimator;
import android.graphics.Paint;
import android.view.MotionEvent;
import android.view.View;
import android.view.animation.OvershootInterpolator;
import android.widget.FrameLayout;
public abstract class jq0 extends FrameLayout {
    public ObjectAnimator a;
    public k89 b;
    public bv c;
    public Paint d;
    public float e;
    public boolean f;
    public float h;
    public boolean n;
    public rm0 r;

    public final void a() {
        ObjectAnimator objectAnimator = this.a;
        if (objectAnimator != null) {
            objectAnimator.removeAllListeners();
            this.a.cancel();
            this.a = null;
        }
    }

    public final void b() {
        bv bvVar = this.c;
        rm0 rm0Var = this.r;
        if (rm0Var != null) {
            rm0Var.setBounds(0, ((int) this.h) - am.M(25.0f), getMeasuredWidth(), am.M(5.0f) + getMeasuredHeight());
            bvVar.invalidateOutline();
            bvVar.invalidate();
        }
    }

    public final void c() {
        if (!this.f) {
            this.f = true;
            a();
            bv bvVar = this.c;
            ObjectAnimator ofFloat = ObjectAnimator.ofFloat(bvVar, FrameLayout.TRANSLATION_Y, bvVar.getTranslationY(), (getMeasuredHeight() - this.h) + am.M(40.0f));
            this.a = ofFloat;
            ofFloat.addListener(new h0(this, (byte) 25));
            this.a.setDuration(150L);
            this.a.setInterpolator(r63.f);
            this.a.start();
            nq0 nq0Var = ((yy1) this).w.m0;
            if (nq0Var != null) {
                nq0Var.setOpened(false);
            }
        }
    }

    public final void d(boolean z) {
        if (this.f) {
            return;
        }
        bv bvVar = this.c;
        ObjectAnimator ofFloat = ObjectAnimator.ofFloat(bvVar, FrameLayout.TRANSLATION_Y, bvVar.getTranslationY(), 0.0f);
        this.a = ofFloat;
        if (z) {
            ofFloat.setDuration(320L);
            this.a.setInterpolator(new OvershootInterpolator(0.8f));
        } else {
            ofFloat.setDuration(150L);
            this.a.setInterpolator(r63.f);
        }
        this.a.start();
    }

    @Override
    public final boolean dispatchTouchEvent(MotionEvent motionEvent) {
        if (motionEvent.getAction() == 0 && motionEvent.getY() < this.h - am.M(24.0f)) {
            return false;
        }
        return super.dispatchTouchEvent(motionEvent);
    }

    public ye9 getListView() {
        return this.c;
    }

    @Override
    public int getNestedScrollAxes() {
        return this.b.b();
    }

    @Override
    public final void onMeasure(int i, int i2) {
        bv bvVar = this.c;
        super.onMeasure(i, i2);
        if (this.n && !this.f) {
            bvVar.setTranslationY(am.M(16.0f) + (bvVar.getMeasuredHeight() - bvVar.getPaddingTop()));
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
        bv bvVar = this.c;
        if (!this.f) {
            a();
            float translationY = bvVar.getTranslationY();
            float f = 0.0f;
            if (translationY > 0.0f && i2 > 0) {
                float f2 = translationY - i2;
                iArr[1] = i2;
                if (f2 >= 0.0f) {
                    f = f2;
                }
                bvVar.setTranslationY(f);
                invalidate();
            }
        }
    }

    @Override
    public final void onNestedScroll(View view, int i, int i2, int i3, int i4) {
        bv bvVar = this.c;
        if (!this.f) {
            a();
            if (i4 != 0) {
                float translationY = bvVar.getTranslationY() - i4;
                if (translationY < 0.0f) {
                    translationY = 0.0f;
                }
                bvVar.setTranslationY(translationY);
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
        if (this.c.getTranslationY() > am.M(16.0f)) {
            c();
        } else {
            d(false);
        }
    }

    public void setBackgroundDrawable(rm0 rm0Var) {
        this.r = rm0Var;
        rm0Var.s(am.M(22.0f));
        this.r.r(am.M(5.0f));
        bv bvVar = this.c;
        lm0 lm0Var = rm0Var.U;
        if (lm0Var == null) {
            lm0Var = new lm0(rm0Var, (byte) 0);
            rm0Var.U = lm0Var;
        }
        bvVar.setOutlineProvider(lm0Var);
    }
}
