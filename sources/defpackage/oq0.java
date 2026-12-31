package defpackage;

import android.animation.ObjectAnimator;
import android.graphics.Paint;
import android.view.MotionEvent;
import android.view.View;
import android.view.animation.OvershootInterpolator;
import android.widget.FrameLayout;
public abstract class oq0 extends FrameLayout {
    public ObjectAnimator a;
    public n59 b;
    public pv c;
    public Paint d;
    public float e;
    public boolean f;
    public float h;
    public boolean n;
    public cn0 r;

    public final void a() {
        ObjectAnimator objectAnimator = this.a;
        if (objectAnimator != null) {
            objectAnimator.removeAllListeners();
            this.a.cancel();
            this.a = null;
        }
    }

    public final void b() {
        pv pvVar = this.c;
        cn0 cn0Var = this.r;
        if (cn0Var != null) {
            cn0Var.setBounds(0, ((int) this.h) - pm.M(25.0f), getMeasuredWidth(), pm.M(5.0f) + getMeasuredHeight());
            pvVar.invalidateOutline();
            pvVar.invalidate();
        }
    }

    public final void c() {
        if (!this.f) {
            this.f = true;
            a();
            pv pvVar = this.c;
            ObjectAnimator ofFloat = ObjectAnimator.ofFloat(pvVar, FrameLayout.TRANSLATION_Y, pvVar.getTranslationY(), (getMeasuredHeight() - this.h) + pm.M(40.0f));
            this.a = ofFloat;
            ofFloat.addListener(new g0(this, (byte) 26));
            this.a.setDuration(150L);
            this.a.setInterpolator(t43.f);
            this.a.start();
            sq0 sq0Var = ((sx1) this).w.p0;
            if (sq0Var != null) {
                sq0Var.setOpened(false);
            }
        }
    }

    public final void d(boolean z) {
        if (this.f) {
            return;
        }
        pv pvVar = this.c;
        ObjectAnimator ofFloat = ObjectAnimator.ofFloat(pvVar, FrameLayout.TRANSLATION_Y, pvVar.getTranslationY(), 0.0f);
        this.a = ofFloat;
        if (z) {
            ofFloat.setDuration(320L);
            this.a.setInterpolator(new OvershootInterpolator(0.8f));
        } else {
            ofFloat.setDuration(150L);
            this.a.setInterpolator(t43.f);
        }
        this.a.start();
    }

    @Override
    public final boolean dispatchTouchEvent(MotionEvent motionEvent) {
        if (motionEvent.getAction() == 0 && motionEvent.getY() < this.h - pm.M(24.0f)) {
            return false;
        }
        return super.dispatchTouchEvent(motionEvent);
    }

    public rb9 getListView() {
        return this.c;
    }

    @Override
    public int getNestedScrollAxes() {
        return this.b.b();
    }

    @Override
    public final void onMeasure(int i, int i2) {
        pv pvVar = this.c;
        super.onMeasure(i, i2);
        if (this.n && !this.f) {
            pvVar.setTranslationY(pm.M(16.0f) + (pvVar.getMeasuredHeight() - pvVar.getPaddingTop()));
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
        pv pvVar = this.c;
        if (!this.f) {
            a();
            float translationY = pvVar.getTranslationY();
            float f = 0.0f;
            if (translationY > 0.0f && i2 > 0) {
                float f2 = translationY - i2;
                iArr[1] = i2;
                if (f2 >= 0.0f) {
                    f = f2;
                }
                pvVar.setTranslationY(f);
                invalidate();
            }
        }
    }

    @Override
    public final void onNestedScroll(View view, int i, int i2, int i3, int i4) {
        pv pvVar = this.c;
        if (!this.f) {
            a();
            if (i4 != 0) {
                float translationY = pvVar.getTranslationY() - i4;
                if (translationY < 0.0f) {
                    translationY = 0.0f;
                }
                pvVar.setTranslationY(translationY);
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
        if (this.c.getTranslationY() > pm.M(16.0f)) {
            c();
        } else {
            d(false);
        }
    }

    public void setBackgroundDrawable(cn0 cn0Var) {
        this.r = cn0Var;
        cn0Var.s(pm.M(22.0f));
        this.r.r(pm.M(5.0f));
        pv pvVar = this.c;
        wm0 wm0Var = cn0Var.W;
        if (wm0Var == null) {
            wm0Var = new wm0(cn0Var, (byte) 0);
            cn0Var.W = wm0Var;
        }
        pvVar.setOutlineProvider(wm0Var);
    }
}
