package defpackage;

import android.animation.ObjectAnimator;
import android.graphics.Paint;
import android.view.MotionEvent;
import android.view.View;
import android.view.animation.OvershootInterpolator;
import android.widget.FrameLayout;
public abstract class lp0 extends FrameLayout {
    public ObjectAnimator a;
    public c59 b;
    public eu c;
    public Paint d;
    public float e;
    public boolean f;
    public float h;
    public boolean n;
    public ul0 r;

    public final void a() {
        ObjectAnimator objectAnimator = this.a;
        if (objectAnimator != null) {
            objectAnimator.removeAllListeners();
            this.a.cancel();
            this.a = null;
        }
    }

    public final void b() {
        eu euVar = this.c;
        ul0 ul0Var = this.r;
        if (ul0Var != null) {
            ul0Var.setBounds(0, ((int) this.h) - gl.M(25.0f), getMeasuredWidth(), gl.M(5.0f) + getMeasuredHeight());
            euVar.invalidateOutline();
            euVar.invalidate();
        }
    }

    public final void c() {
        if (!this.f) {
            this.f = true;
            a();
            eu euVar = this.c;
            ObjectAnimator ofFloat = ObjectAnimator.ofFloat(euVar, FrameLayout.TRANSLATION_Y, euVar.getTranslationY(), (getMeasuredHeight() - this.h) + gl.M(40.0f));
            this.a = ofFloat;
            ofFloat.addListener(new h0(this, (byte) 25));
            this.a.setDuration(150L);
            this.a.setInterpolator(q53.f);
            this.a.start();
            pp0 pp0Var = ((fy1) this).w.m0;
            if (pp0Var != null) {
                pp0Var.setOpened(false);
            }
        }
    }

    public final void d(boolean z) {
        if (this.f) {
            return;
        }
        eu euVar = this.c;
        ObjectAnimator ofFloat = ObjectAnimator.ofFloat(euVar, FrameLayout.TRANSLATION_Y, euVar.getTranslationY(), 0.0f);
        this.a = ofFloat;
        if (z) {
            ofFloat.setDuration(320L);
            this.a.setInterpolator(new OvershootInterpolator(0.8f));
        } else {
            ofFloat.setDuration(150L);
            this.a.setInterpolator(q53.f);
        }
        this.a.start();
    }

    @Override
    public final boolean dispatchTouchEvent(MotionEvent motionEvent) {
        if (motionEvent.getAction() == 0 && motionEvent.getY() < this.h - gl.M(24.0f)) {
            return false;
        }
        return super.dispatchTouchEvent(motionEvent);
    }

    public tb9 getListView() {
        return this.c;
    }

    @Override
    public int getNestedScrollAxes() {
        return this.b.b();
    }

    @Override
    public final void onMeasure(int i, int i2) {
        eu euVar = this.c;
        super.onMeasure(i, i2);
        if (this.n && !this.f) {
            euVar.setTranslationY(gl.M(16.0f) + (euVar.getMeasuredHeight() - euVar.getPaddingTop()));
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
        eu euVar = this.c;
        if (!this.f) {
            a();
            float translationY = euVar.getTranslationY();
            float f = 0.0f;
            if (translationY > 0.0f && i2 > 0) {
                float f2 = translationY - i2;
                iArr[1] = i2;
                if (f2 >= 0.0f) {
                    f = f2;
                }
                euVar.setTranslationY(f);
                invalidate();
            }
        }
    }

    @Override
    public final void onNestedScroll(View view, int i, int i2, int i3, int i4) {
        eu euVar = this.c;
        if (!this.f) {
            a();
            if (i4 != 0) {
                float translationY = euVar.getTranslationY() - i4;
                if (translationY < 0.0f) {
                    translationY = 0.0f;
                }
                euVar.setTranslationY(translationY);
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
        if (this.c.getTranslationY() > gl.M(16.0f)) {
            c();
        } else {
            d(false);
        }
    }

    public void setBackgroundDrawable(ul0 ul0Var) {
        this.r = ul0Var;
        ul0Var.s(gl.M(22.0f));
        this.r.r(gl.M(5.0f));
        eu euVar = this.c;
        ol0 ol0Var = ul0Var.T;
        if (ol0Var == null) {
            ol0Var = new ol0(ul0Var, (byte) 0);
            ul0Var.T = ol0Var;
        }
        euVar.setOutlineProvider(ol0Var);
    }
}
