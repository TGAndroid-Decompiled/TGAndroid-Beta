package defpackage;

import android.animation.ObjectAnimator;
import android.graphics.Paint;
import android.view.MotionEvent;
import android.view.View;
import android.view.animation.OvershootInterpolator;
import android.widget.FrameLayout;
public abstract class ur0 extends FrameLayout {
    public ObjectAnimator a;
    public ai9 b;
    public cw c;
    public Paint d;
    public float e;
    public boolean f;
    public float h;
    public boolean n;
    public eo0 r;

    public final void a() {
        ObjectAnimator objectAnimator = this.a;
        if (objectAnimator != null) {
            objectAnimator.removeAllListeners();
            this.a.cancel();
            this.a = null;
        }
    }

    public final void b() {
        cw cwVar = this.c;
        eo0 eo0Var = this.r;
        if (eo0Var != null) {
            eo0Var.setBounds(0, ((int) this.h) - an.M(25.0f), getMeasuredWidth(), an.M(5.0f) + getMeasuredHeight());
            cwVar.invalidateOutline();
            cwVar.invalidate();
        }
    }

    public final void c() {
        if (!this.f) {
            this.f = true;
            a();
            cw cwVar = this.c;
            ObjectAnimator ofFloat = ObjectAnimator.ofFloat(cwVar, FrameLayout.TRANSLATION_Y, cwVar.getTranslationY(), (getMeasuredHeight() - this.h) + an.M(40.0f));
            this.a = ofFloat;
            ofFloat.addListener(new g0(this, (byte) 27));
            this.a.setDuration(150L);
            this.a.setInterpolator(d93.f);
            this.a.start();
            yr0 yr0Var = ((n02) this).w.p0;
            if (yr0Var != null) {
                yr0Var.setOpened(false);
            }
        }
    }

    public final void d(boolean z) {
        if (this.f) {
            return;
        }
        cw cwVar = this.c;
        ObjectAnimator ofFloat = ObjectAnimator.ofFloat(cwVar, FrameLayout.TRANSLATION_Y, cwVar.getTranslationY(), 0.0f);
        this.a = ofFloat;
        if (z) {
            ofFloat.setDuration(320L);
            this.a.setInterpolator(new OvershootInterpolator(0.8f));
        } else {
            ofFloat.setDuration(150L);
            this.a.setInterpolator(d93.f);
        }
        this.a.start();
    }

    @Override
    public final boolean dispatchTouchEvent(MotionEvent motionEvent) {
        if (motionEvent.getAction() == 0 && motionEvent.getY() < this.h - an.M(24.0f)) {
            return false;
        }
        return super.dispatchTouchEvent(motionEvent);
    }

    public oo9 getListView() {
        return this.c;
    }

    @Override
    public int getNestedScrollAxes() {
        return this.b.b();
    }

    @Override
    public final void onMeasure(int i, int i2) {
        cw cwVar = this.c;
        super.onMeasure(i, i2);
        if (this.n && !this.f) {
            cwVar.setTranslationY(an.M(16.0f) + (cwVar.getMeasuredHeight() - cwVar.getPaddingTop()));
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
        cw cwVar = this.c;
        if (!this.f) {
            a();
            float translationY = cwVar.getTranslationY();
            float f = 0.0f;
            if (translationY > 0.0f && i2 > 0) {
                float f2 = translationY - i2;
                iArr[1] = i2;
                if (f2 >= 0.0f) {
                    f = f2;
                }
                cwVar.setTranslationY(f);
                invalidate();
            }
        }
    }

    @Override
    public final void onNestedScroll(View view, int i, int i2, int i3, int i4) {
        cw cwVar = this.c;
        if (!this.f) {
            a();
            if (i4 != 0) {
                float translationY = cwVar.getTranslationY() - i4;
                if (translationY < 0.0f) {
                    translationY = 0.0f;
                }
                cwVar.setTranslationY(translationY);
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
        if (this.c.getTranslationY() > an.M(16.0f)) {
            c();
        } else {
            d(false);
        }
    }

    public void setBackgroundDrawable(eo0 eo0Var) {
        this.r = eo0Var;
        eo0Var.s(an.M(22.0f));
        this.r.r(an.M(5.0f));
        cw cwVar = this.c;
        yn0 yn0Var = eo0Var.W;
        if (yn0Var == null) {
            yn0Var = new yn0(eo0Var, (byte) 0);
            eo0Var.W = yn0Var;
        }
        cwVar.setOutlineProvider(yn0Var);
    }
}
