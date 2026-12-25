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
public final class lm3 extends FrameLayout {
    public int a;
    public boolean b;
    public boolean c;
    public int d;
    public int e;
    public VelocityTracker f;
    public boolean h;
    public final nm3 n;

    public lm3(nm3 nm3Var, Context context) {
        super(context);
        this.n = nm3Var;
    }

    public final boolean a() {
        throw new UnsupportedOperationException("Method not decompiled: defpackage.lm3.a():boolean");
    }

    public final boolean b(MotionEvent motionEvent, boolean z) {
        int i;
        a aVar;
        nm3 nm3Var = this.n;
        mm3[] mm3VarArr = nm3Var.f;
        ScrollSlidingTextTabStrip scrollSlidingTextTabStrip = nm3Var.e;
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
        aVar = ((e) nm3Var).actionBar;
        aVar.setEnabled(false);
        nm3Var.e.setEnabled(false);
        mm3 mm3Var = mm3VarArr[1];
        mm3Var.f = i3;
        mm3Var.setVisibility(0);
        nm3Var.r = z;
        nm3Var.z0(true);
        if (z) {
            mm3VarArr[1].setTranslationX(mm3VarArr[0].getMeasuredWidth());
            return true;
        }
        mm3VarArr[1].setTranslationX(-mm3VarArr[0].getMeasuredWidth());
        return true;
    }

    @Override
    public final void dispatchDraw(Canvas canvas) {
        dx5 dx5Var;
        dx5 dx5Var2;
        a aVar;
        a aVar2;
        super.dispatchDraw(canvas);
        nm3 nm3Var = this.n;
        dx5Var = ((e) nm3Var).parentLayout;
        if (dx5Var != null) {
            dx5Var2 = ((e) nm3Var).parentLayout;
            aVar = ((e) nm3Var).actionBar;
            int measuredHeight = aVar.getMeasuredHeight();
            aVar2 = ((e) nm3Var).actionBar;
            ((ActionBarLayout) dx5Var2).o(canvas, 255, measuredHeight + ((int) aVar2.getTranslationY()));
        }
    }

    @Override
    public final void onDraw(Canvas canvas) {
        a aVar;
        a aVar2;
        nm3 nm3Var = this.n;
        Paint paint = nm3Var.d;
        paint.setColor(d7c.v0(null, d7c.X5, false));
        aVar = ((e) nm3Var).actionBar;
        aVar2 = ((e) nm3Var).actionBar;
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
        nm3 nm3Var = this.n;
        mm3[] mm3VarArr = nm3Var.f;
        aVar = ((e) nm3Var).actionBar;
        measureChildWithMargins(aVar, i, 0, i2, 0);
        aVar2 = ((e) nm3Var).actionBar;
        int measuredHeight = aVar2.getMeasuredHeight();
        this.h = true;
        for (int i3 = 0; i3 < mm3VarArr.length; i3++) {
            mm3 mm3Var = mm3VarArr[i3];
            if (mm3Var != null) {
                un9 un9Var = mm3Var.d;
                if (un9Var != null) {
                    mm3VarArr[i3].d.setPadding(0, measuredHeight - ((ViewGroup.MarginLayoutParams) un9Var.getLayoutParams()).topMargin, 0, 0);
                }
                bda bdaVar = mm3VarArr[i3].e;
                if (bdaVar != null) {
                    bdaVar.setPadding(0, measuredHeight, 0, 0);
                }
            }
        }
        eq3 eq3Var = nm3Var.a;
        eq3Var.t4 = measuredHeight;
        eq3Var.j3(true);
        this.h = false;
        int childCount = getChildCount();
        for (int i4 = 0; i4 < childCount; i4++) {
            View childAt = getChildAt(i4);
            if (childAt != null && childAt.getVisibility() != 8) {
                aVar3 = ((e) nm3Var).actionBar;
                if (childAt != aVar3) {
                    measureChildWithMargins(childAt, i, 0, i2, 0);
                }
            }
        }
    }

    @Override
    public final boolean onTouchEvent(MotionEvent motionEvent) {
        dx5 dx5Var;
        float f;
        float f2;
        a aVar;
        boolean z;
        float measuredWidth;
        mm3 mm3Var;
        mm3 mm3Var2;
        int measuredWidth2;
        mm3 mm3Var3;
        mm3 mm3Var4;
        boolean z2;
        boolean z3;
        int i;
        nm3 nm3Var = this.n;
        mm3[] mm3VarArr = nm3Var.f;
        dx5Var = ((e) nm3Var).parentLayout;
        boolean z4 = false;
        if (((ActionBarLayout) dx5Var).i() || a()) {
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
            if (this.b && (!nm3Var.r ? x < 0 : x > 0)) {
                if (x < 0) {
                    z3 = true;
                } else {
                    z3 = false;
                }
                if (!b(motionEvent, z3)) {
                    this.c = true;
                    this.b = false;
                    mm3VarArr[0].setTranslationX(0.0f);
                    mm3 mm3Var5 = mm3VarArr[1];
                    if (nm3Var.r) {
                        i = mm3VarArr[0].getMeasuredWidth();
                    } else {
                        i = -mm3VarArr[0].getMeasuredWidth();
                    }
                    mm3Var5.setTranslationX(i);
                    nm3Var.e.j(0.0f, mm3VarArr[1].f);
                }
            }
            if (this.c && !this.b) {
                if (Math.abs(x) >= cn.d1(true, 0.3f) && Math.abs(x) > abs) {
                    if (x < 0) {
                        z4 = true;
                    }
                    b(motionEvent, z4);
                }
            } else if (this.b) {
                mm3VarArr[0].setTranslationX(x);
                if (nm3Var.r) {
                    mm3VarArr[1].setTranslationX(mm3VarArr[0].getMeasuredWidth() + x);
                } else {
                    mm3VarArr[1].setTranslationX(x - mm3VarArr[0].getMeasuredWidth());
                }
                nm3Var.e.j(Math.abs(x) / mm3VarArr[0].getMeasuredWidth(), mm3VarArr[1].f);
            }
        } else if (motionEvent == null || (motionEvent.getPointerId(0) == this.a && (motionEvent.getAction() == 3 || motionEvent.getAction() == 1 || motionEvent.getAction() == 6))) {
            this.f.computeCurrentVelocity(1000, nm3Var.w);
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
                float x2 = mm3VarArr[0].getX();
                nm3Var.h = new AnimatorSet();
                if (Math.abs(x2) < mm3VarArr[0].getMeasuredWidth() / 3.0f && (Math.abs(f) < 3500.0f || Math.abs(f) < Math.abs(f2))) {
                    z = true;
                } else {
                    z = false;
                }
                nm3Var.s = z;
                Property property = View.TRANSLATION_X;
                if (z) {
                    measuredWidth = Math.abs(x2);
                    boolean z5 = nm3Var.r;
                    AnimatorSet animatorSet = nm3Var.h;
                    if (z5) {
                        animatorSet.playTogether(ObjectAnimator.ofFloat(mm3VarArr[0], property, 0.0f), ObjectAnimator.ofFloat(mm3VarArr[1], property, mm3Var4.getMeasuredWidth()));
                    } else {
                        animatorSet.playTogether(ObjectAnimator.ofFloat(mm3VarArr[0], property, 0.0f), ObjectAnimator.ofFloat(mm3VarArr[1], property, -mm3Var3.getMeasuredWidth()));
                    }
                } else {
                    measuredWidth = mm3VarArr[0].getMeasuredWidth() - Math.abs(x2);
                    boolean z6 = nm3Var.r;
                    AnimatorSet animatorSet2 = nm3Var.h;
                    if (z6) {
                        animatorSet2.playTogether(ObjectAnimator.ofFloat(mm3VarArr[0], property, -mm3Var2.getMeasuredWidth()), ObjectAnimator.ofFloat(mm3VarArr[1], property, 0.0f));
                    } else {
                        animatorSet2.playTogether(ObjectAnimator.ofFloat(mm3VarArr[0], property, mm3Var.getMeasuredWidth()), ObjectAnimator.ofFloat(mm3VarArr[1], property, 0.0f));
                    }
                }
                nm3Var.h.setInterpolator(nm3.y);
                int measuredWidth3 = getMeasuredWidth();
                float f3 = measuredWidth3 / 2;
                float J = (cn.J(Math.min(1.0f, (measuredWidth * 1.0f) / measuredWidth3)) * f3) + f3;
                float abs2 = Math.abs(f);
                if (abs2 > 0.0f) {
                    measuredWidth2 = Math.round(Math.abs(J / abs2) * 1000.0f) << 2;
                } else {
                    measuredWidth2 = (int) (((measuredWidth / getMeasuredWidth()) + 1.0f) * 100.0f);
                }
                nm3Var.h.setDuration(Math.max(150, Math.min(measuredWidth2, 600)));
                nm3Var.h.addListener(new xi2(this, (byte) 10));
                nm3Var.h.start();
                nm3Var.n = true;
                this.b = false;
            } else {
                this.c = false;
                aVar = ((e) nm3Var).actionBar;
                aVar.setEnabled(true);
                nm3Var.e.setEnabled(true);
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
