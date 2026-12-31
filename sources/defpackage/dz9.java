package defpackage;

import android.animation.ValueAnimator;
import android.content.Context;
import android.view.MotionEvent;
import android.view.View;
import android.widget.HorizontalScrollView;
import android.widget.LinearLayout;
public abstract class dz9 extends HorizontalScrollView {
    public boolean a;
    public LinearLayout b;
    public ValueAnimator c;
    public boolean d;
    public int e;
    public ValueAnimator f;

    public dz9(Context context) {
        super(context);
        this.e = -1;
    }

    public final void a(int i) {
        if (this.e != i) {
            this.e = i;
            ValueAnimator valueAnimator = this.f;
            if (valueAnimator != null) {
                valueAnimator.cancel();
            }
            if (getScrollX() == i) {
                return;
            }
            ValueAnimator ofFloat = ValueAnimator.ofFloat(getScrollX(), i);
            this.f = ofFloat;
            ofFloat.addUpdateListener(new gv8(this, (byte) 25));
            this.f.setInterpolator(t43.h);
            this.f.setDuration(250L);
            this.f.addListener(new bt8(this, (byte) 15));
            this.f.start();
        }
    }

    public final void b(int i, int i2) {
        int measuredWidth;
        if (getChildCount() > 0) {
            int M = pm.M(50.0f);
            if (i < getScrollX() + M) {
                measuredWidth = i - M;
            } else {
                if (i2 > (getMeasuredWidth() - M) + getScrollX()) {
                    measuredWidth = (i2 - getMeasuredWidth()) + M;
                } else {
                    return;
                }
            }
            a(o3i.b(measuredWidth, 0, getChildAt(0).getMeasuredWidth() - getMeasuredWidth()));
        }
    }

    public final void c() {
        boolean z;
        boolean z2;
        en enVar;
        vm vmVar;
        a79 a79Var;
        ValueAnimator valueAnimator;
        int childCount = this.b.getChildCount();
        for (int i = 0; i < childCount; i++) {
            View childAt = this.b.getChildAt(i);
            if (childAt instanceof u04) {
                u04 u04Var = (u04) childAt;
                if (childAt.getRight() - getScrollX() > 0 && childAt.getLeft() - getScrollX() < getMeasuredWidth()) {
                    z = true;
                } else {
                    z = false;
                }
                if (this.d && ((valueAnimator = this.c) == null || !valueAnimator.isRunning())) {
                    z2 = true;
                } else {
                    z2 = false;
                }
                if (!u04Var.H && z && (a79Var = u04Var.e) != null && !a79Var.m0 && !z2) {
                    u04Var.e.P(true, 0.0f);
                    u04Var.e.start();
                }
                if (u04Var.H != z) {
                    u04Var.H = z;
                    if (z) {
                        u04Var.invalidate();
                        lq8 lq8Var = u04Var.f;
                        if (lq8Var != null) {
                            lq8Var.invalidate();
                        }
                        lq8 lq8Var2 = u04Var.f;
                        if (lq8Var2 != null && (enVar = u04Var.x) != null && (vmVar = enVar.k) != null) {
                            lq8Var2.setImageReceiver(vmVar);
                        }
                        wf0 wf0Var = u04Var.d;
                        if (wf0Var != null) {
                            wf0Var.invalidate();
                        }
                    } else {
                        u04Var.b();
                    }
                    u04Var.c();
                }
            }
        }
    }

    @Override
    public final void onLayout(boolean z, int i, int i2, int i3, int i4) {
        super.onLayout(z, i, i2, i3, i4);
        c();
    }

    @Override
    public final void onScrollChanged(int i, int i2, int i3, int i4) {
        super.onScrollChanged(i, i2, i3, i4);
        if ((Math.abs(i2 - i4) < 2 || i2 >= getMeasuredHeight() || i2 == 0) && !this.a) {
            requestDisallowInterceptTouchEvent(false);
        }
        c();
    }

    @Override
    public boolean onTouchEvent(MotionEvent motionEvent) {
        if (motionEvent.getAction() != 0 && motionEvent.getAction() != 1) {
            motionEvent.getAction();
        }
        return super.onTouchEvent(motionEvent);
    }
}
