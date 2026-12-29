package defpackage;

import android.animation.AnimatorSet;
import android.animation.ObjectAnimator;
import android.content.Context;
import android.graphics.Canvas;
import android.graphics.Paint;
import android.util.Property;
import android.util.SparseIntArray;
import android.view.MotionEvent;
import android.view.VelocityTracker;
import android.view.View;
import android.view.ViewGroup;
import android.widget.FrameLayout;
import org.telegram.ui.ActionBar.ActionBarLayout;
import org.telegram.ui.ActionBar.a;
import org.telegram.ui.ActionBar.e;
import org.telegram.ui.Components.ScrollSlidingTextTabStrip;
public final class jj3 extends FrameLayout {
    public int a;
    public boolean b;
    public boolean c;
    public int d;
    public int e;
    public VelocityTracker f;
    public boolean h;
    public final lj3 n;

    public jj3(lj3 lj3Var, Context context) {
        super(context);
        this.n = lj3Var;
    }

    public final boolean a() {
        throw new UnsupportedOperationException("Method not decompiled: defpackage.jj3.a():boolean");
    }

    public final boolean b(MotionEvent motionEvent, boolean z) {
        int i;
        a aVar;
        lj3 lj3Var = this.n;
        kj3[] kj3VarArr = lj3Var.f;
        ScrollSlidingTextTabStrip scrollSlidingTextTabStrip = lj3Var.e;
        SparseIntArray sparseIntArray = scrollSlidingTextTabStrip.S;
        int i2 = scrollSlidingTextTabStrip.n;
        if (z) {
            i = 1;
        } else {
            i = -1;
        }
        int i3 = sparseIntArray.get(i2 + i, -1);
        if (i3 < 0) {
            return false;
        }
        getParent().requestDisallowInterceptTouchEvent(true);
        this.c = false;
        this.b = true;
        this.d = (int) motionEvent.getX();
        aVar = ((e) lj3Var).actionBar;
        aVar.setEnabled(false);
        lj3Var.e.setEnabled(false);
        kj3 kj3Var = kj3VarArr[1];
        kj3Var.f = i3;
        kj3Var.setVisibility(0);
        lj3Var.r = z;
        lj3Var.z0(true);
        if (z) {
            kj3VarArr[1].setTranslationX(kj3VarArr[0].getMeasuredWidth());
            return true;
        }
        kj3VarArr[1].setTranslationX(-kj3VarArr[0].getMeasuredWidth());
        return true;
    }

    @Override
    public final void dispatchDraw(Canvas canvas) {
        lr5 lr5Var;
        lr5 lr5Var2;
        a aVar;
        a aVar2;
        super.dispatchDraw(canvas);
        lj3 lj3Var = this.n;
        lr5Var = ((e) lj3Var).parentLayout;
        if (lr5Var != null) {
            lr5Var2 = ((e) lj3Var).parentLayout;
            aVar = ((e) lj3Var).actionBar;
            int measuredHeight = aVar.getMeasuredHeight();
            aVar2 = ((e) lj3Var).actionBar;
            ((ActionBarLayout) lr5Var2).o(canvas, 255, measuredHeight + ((int) aVar2.getTranslationY()));
        }
    }

    @Override
    public final void onDraw(Canvas canvas) {
        a aVar;
        a aVar2;
        lj3 lj3Var = this.n;
        Paint paint = lj3Var.d;
        paint.setColor(yle.v0(null, yle.X5, false));
        aVar = ((e) lj3Var).actionBar;
        aVar2 = ((e) lj3Var).actionBar;
        canvas.drawRect(0.0f, aVar2.getTranslationY() + aVar.getMeasuredHeight(), getMeasuredWidth(), getMeasuredHeight(), paint);
    }

    @Override
    public final boolean onInterceptTouchEvent(MotionEvent motionEvent) {
        if (!a() && !this.n.e.L && !onTouchEvent(motionEvent)) {
            return false;
        }
        return true;
    }

    @Override
    public final void onMeasure(int i, int i2) {
        a aVar;
        a aVar2;
        a aVar3;
        setMeasuredDimension(View.MeasureSpec.getSize(i), View.MeasureSpec.getSize(i2));
        lj3 lj3Var = this.n;
        kj3[] kj3VarArr = lj3Var.f;
        aVar = ((e) lj3Var).actionBar;
        measureChildWithMargins(aVar, i, 0, i2, 0);
        aVar2 = ((e) lj3Var).actionBar;
        int measuredHeight = aVar2.getMeasuredHeight();
        this.h = true;
        for (int i3 = 0; i3 < kj3VarArr.length; i3++) {
            kj3 kj3Var = kj3VarArr[i3];
            if (kj3Var != null) {
                ch9 ch9Var = kj3Var.d;
                if (ch9Var != null) {
                    kj3VarArr[i3].d.setPadding(0, measuredHeight - ((ViewGroup.MarginLayoutParams) ch9Var.getLayoutParams()).topMargin, 0, 0);
                }
                le8 le8Var = kj3VarArr[i3].e;
                if (le8Var != null) {
                    le8Var.setPadding(0, measuredHeight, 0, 0);
                }
            }
        }
        an3 an3Var = lj3Var.a;
        an3Var.t4 = measuredHeight;
        an3Var.j3(true);
        this.h = false;
        int childCount = getChildCount();
        for (int i4 = 0; i4 < childCount; i4++) {
            View childAt = getChildAt(i4);
            if (childAt != null && childAt.getVisibility() != 8) {
                aVar3 = ((e) lj3Var).actionBar;
                if (childAt != aVar3) {
                    measureChildWithMargins(childAt, i, 0, i2, 0);
                }
            }
        }
    }

    @Override
    public final boolean onTouchEvent(MotionEvent motionEvent) {
        lr5 lr5Var;
        float f;
        float f2;
        a aVar;
        boolean z;
        float measuredWidth;
        kj3 kj3Var;
        kj3 kj3Var2;
        int measuredWidth2;
        kj3 kj3Var3;
        kj3 kj3Var4;
        boolean z2;
        boolean z3;
        int i;
        lj3 lj3Var = this.n;
        kj3[] kj3VarArr = lj3Var.f;
        lr5Var = ((e) lj3Var).parentLayout;
        boolean z4 = false;
        if (((ActionBarLayout) lr5Var).i() || a()) {
            return false;
        }
        if (motionEvent != null) {
            VelocityTracker velocityTracker = this.f;
            if (velocityTracker == null) {
                velocityTracker = VelocityTracker.obtain();
                this.f = velocityTracker;
            }
            velocityTracker.addMovement(motionEvent);
        }
        if (motionEvent != null && motionEvent.getAction() == 0 && !this.b && !this.c) {
            this.a = motionEvent.getPointerId(0);
            this.c = true;
            this.d = (int) motionEvent.getX();
            this.e = (int) motionEvent.getY();
            this.f.clear();
        } else if (motionEvent != null && motionEvent.getAction() == 2 && motionEvent.getPointerId(0) == this.a) {
            int x = (int) (motionEvent.getX() - this.d);
            int abs = Math.abs(((int) motionEvent.getY()) - this.e);
            if (this.b && (!lj3Var.r ? x < 0 : x > 0)) {
                if (x < 0) {
                    z3 = true;
                } else {
                    z3 = false;
                }
                if (!b(motionEvent, z3)) {
                    this.c = true;
                    this.b = false;
                    kj3VarArr[0].setTranslationX(0.0f);
                    kj3 kj3Var5 = kj3VarArr[1];
                    if (lj3Var.r) {
                        i = kj3VarArr[0].getMeasuredWidth();
                    } else {
                        i = -kj3VarArr[0].getMeasuredWidth();
                    }
                    kj3Var5.setTranslationX(i);
                    lj3Var.e.j(0.0f, kj3VarArr[1].f);
                }
            }
            if (this.c && !this.b) {
                if (Math.abs(x) >= nm.d1(true, 0.3f) && Math.abs(x) > abs) {
                    if (x < 0) {
                        z4 = true;
                    }
                    b(motionEvent, z4);
                }
            } else if (this.b) {
                kj3VarArr[0].setTranslationX(x);
                if (lj3Var.r) {
                    kj3VarArr[1].setTranslationX(kj3VarArr[0].getMeasuredWidth() + x);
                } else {
                    kj3VarArr[1].setTranslationX(x - kj3VarArr[0].getMeasuredWidth());
                }
                lj3Var.e.j(Math.abs(x) / kj3VarArr[0].getMeasuredWidth(), kj3VarArr[1].f);
            }
        } else if (motionEvent == null || (motionEvent.getPointerId(0) == this.a && (motionEvent.getAction() == 3 || motionEvent.getAction() == 1 || motionEvent.getAction() == 6))) {
            this.f.computeCurrentVelocity(1000, lj3Var.w);
            if (motionEvent != null && motionEvent.getAction() != 3) {
                f = this.f.getXVelocity();
                f2 = this.f.getYVelocity();
                if (!this.b && Math.abs(f) >= 3000.0f && Math.abs(f) > Math.abs(f2)) {
                    if (f < 0.0f) {
                        z2 = true;
                    } else {
                        z2 = false;
                    }
                    b(motionEvent, z2);
                }
            } else {
                f = 0.0f;
                f2 = 0.0f;
            }
            if (this.b) {
                float x2 = kj3VarArr[0].getX();
                lj3Var.h = new AnimatorSet();
                if (Math.abs(x2) < kj3VarArr[0].getMeasuredWidth() / 3.0f && (Math.abs(f) < 3500.0f || Math.abs(f) < Math.abs(f2))) {
                    z = true;
                } else {
                    z = false;
                }
                lj3Var.s = z;
                Property property = View.TRANSLATION_X;
                if (z) {
                    measuredWidth = Math.abs(x2);
                    boolean z5 = lj3Var.r;
                    AnimatorSet animatorSet = lj3Var.h;
                    if (z5) {
                        animatorSet.playTogether(ObjectAnimator.ofFloat(kj3VarArr[0], property, 0.0f), ObjectAnimator.ofFloat(kj3VarArr[1], property, kj3Var4.getMeasuredWidth()));
                    } else {
                        animatorSet.playTogether(ObjectAnimator.ofFloat(kj3VarArr[0], property, 0.0f), ObjectAnimator.ofFloat(kj3VarArr[1], property, -kj3Var3.getMeasuredWidth()));
                    }
                } else {
                    measuredWidth = kj3VarArr[0].getMeasuredWidth() - Math.abs(x2);
                    boolean z6 = lj3Var.r;
                    AnimatorSet animatorSet2 = lj3Var.h;
                    if (z6) {
                        animatorSet2.playTogether(ObjectAnimator.ofFloat(kj3VarArr[0], property, -kj3Var2.getMeasuredWidth()), ObjectAnimator.ofFloat(kj3VarArr[1], property, 0.0f));
                    } else {
                        animatorSet2.playTogether(ObjectAnimator.ofFloat(kj3VarArr[0], property, kj3Var.getMeasuredWidth()), ObjectAnimator.ofFloat(kj3VarArr[1], property, 0.0f));
                    }
                }
                lj3Var.h.setInterpolator(lj3.y);
                int measuredWidth3 = getMeasuredWidth();
                float f3 = measuredWidth3 / 2;
                float J = (nm.J(Math.min(1.0f, (measuredWidth * 1.0f) / measuredWidth3)) * f3) + f3;
                float abs2 = Math.abs(f);
                if (abs2 > 0.0f) {
                    measuredWidth2 = Math.round(Math.abs(J / abs2) * 1000.0f) << 2;
                } else {
                    measuredWidth2 = (int) (((measuredWidth / getMeasuredWidth()) + 1.0f) * 100.0f);
                }
                lj3Var.h.setDuration(Math.max(150, Math.min(measuredWidth2, 600)));
                lj3Var.h.addListener(new dh2(this, (byte) 9));
                lj3Var.h.start();
                lj3Var.n = true;
                this.b = false;
            } else {
                this.c = false;
                aVar = ((e) lj3Var).actionBar;
                aVar.setEnabled(true);
                lj3Var.e.setEnabled(true);
            }
            VelocityTracker velocityTracker2 = this.f;
            if (velocityTracker2 != null) {
                velocityTracker2.recycle();
                this.f = null;
            }
        }
        return this.b;
    }

    @Override
    public final void requestLayout() {
        if (this.h) {
            return;
        }
        super.requestLayout();
    }
}
