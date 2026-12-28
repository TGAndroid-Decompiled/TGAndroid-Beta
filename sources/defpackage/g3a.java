package defpackage;

import android.animation.ValueAnimator;
import android.content.Context;
import android.view.MotionEvent;
import android.view.View;
import android.widget.HorizontalScrollView;
import android.widget.LinearLayout;
public abstract class g3a extends HorizontalScrollView {
    public boolean a;
    public LinearLayout b;
    public ValueAnimator c;
    public boolean d;
    public int e;
    public ValueAnimator f;

    public g3a(Context context) {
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
            ofFloat.addUpdateListener(new py8(this, (byte) 25));
            this.f.setInterpolator(h63.h);
            this.f.setDuration(250L);
            this.f.addListener(new kw8(this, (byte) 15));
            this.f.start();
        }
    }

    public final void b(int i, int i2) {
        int measuredWidth;
        if (getChildCount() > 0) {
            int M = nm.M(50.0f);
            if (i < getScrollX() + M) {
                measuredWidth = i - M;
            } else {
                if (i2 > (getMeasuredWidth() - M) + getScrollX()) {
                    measuredWidth = (i2 - getMeasuredWidth()) + M;
                } else {
                    return;
                }
            }
            a(trh.b(measuredWidth, 0, getChildAt(0).getMeasuredWidth() - getMeasuredWidth()));
        }
    }

    public final void c() {
        boolean z;
        boolean z2;
        cn cnVar;
        tm tmVar;
        pa9 pa9Var;
        ValueAnimator valueAnimator;
        int childCount = this.b.getChildCount();
        for (int i = 0; i < childCount; i++) {
            View childAt = this.b.getChildAt(i);
            if (childAt instanceof n24) {
                n24 n24Var = (n24) childAt;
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
                if (!n24Var.H && z && (pa9Var = n24Var.e) != null && !pa9Var.m0 && !z2) {
                    n24Var.e.P(true, 0.0f);
                    n24Var.e.start();
                }
                if (n24Var.H != z) {
                    n24Var.H = z;
                    if (z) {
                        n24Var.invalidate();
                        qt8 qt8Var = n24Var.f;
                        if (qt8Var != null) {
                            qt8Var.invalidate();
                        }
                        qt8 qt8Var2 = n24Var.f;
                        if (qt8Var2 != null && (cnVar = n24Var.x) != null && (tmVar = cnVar.k) != null) {
                            qt8Var2.setImageReceiver(tmVar);
                        }
                        cg0 cg0Var = n24Var.d;
                        if (cg0Var != null) {
                            cg0Var.invalidate();
                        }
                    } else {
                        n24Var.b();
                    }
                    n24Var.c();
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
