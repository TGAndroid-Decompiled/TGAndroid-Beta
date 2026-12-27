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
public final class gm3 extends FrameLayout {
    public int a;
    public boolean b;
    public boolean c;
    public int d;
    public int e;
    public VelocityTracker f;
    public boolean h;
    public final im3 n;

    public gm3(im3 im3Var, Context context) {
        super(context);
        this.n = im3Var;
    }

    public final boolean a() {
        throw new UnsupportedOperationException("Method not decompiled: defpackage.gm3.a():boolean");
    }

    public final boolean b(MotionEvent motionEvent, boolean z) {
        int i;
        a aVar;
        im3 im3Var = this.n;
        hm3[] hm3VarArr = im3Var.f;
        ScrollSlidingTextTabStrip scrollSlidingTextTabStrip = im3Var.e;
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
        aVar = ((e) im3Var).actionBar;
        aVar.setEnabled(false);
        im3Var.e.setEnabled(false);
        hm3 hm3Var = hm3VarArr[1];
        hm3Var.f = i3;
        hm3Var.setVisibility(0);
        im3Var.r = z;
        im3Var.z0(true);
        if (z) {
            hm3VarArr[1].setTranslationX(hm3VarArr[0].getMeasuredWidth());
            return true;
        }
        hm3VarArr[1].setTranslationX(-hm3VarArr[0].getMeasuredWidth());
        return true;
    }

    @Override
    public final void dispatchDraw(Canvas canvas) {
        yw5 yw5Var;
        yw5 yw5Var2;
        a aVar;
        a aVar2;
        super.dispatchDraw(canvas);
        im3 im3Var = this.n;
        yw5Var = ((e) im3Var).parentLayout;
        if (yw5Var != null) {
            yw5Var2 = ((e) im3Var).parentLayout;
            aVar = ((e) im3Var).actionBar;
            int measuredHeight = aVar.getMeasuredHeight();
            aVar2 = ((e) im3Var).actionBar;
            ((ActionBarLayout) yw5Var2).o(canvas, 255, measuredHeight + ((int) aVar2.getTranslationY()));
        }
    }

    @Override
    public final void onDraw(Canvas canvas) {
        a aVar;
        a aVar2;
        im3 im3Var = this.n;
        Paint paint = im3Var.d;
        paint.setColor(ord.v0(null, ord.X5, false));
        aVar = ((e) im3Var).actionBar;
        aVar2 = ((e) im3Var).actionBar;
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
        im3 im3Var = this.n;
        hm3[] hm3VarArr = im3Var.f;
        aVar = ((e) im3Var).actionBar;
        measureChildWithMargins(aVar, i, 0, i2, 0);
        aVar2 = ((e) im3Var).actionBar;
        int measuredHeight = aVar2.getMeasuredHeight();
        this.h = true;
        for (int i3 = 0; i3 < hm3VarArr.length; i3++) {
            hm3 hm3Var = hm3VarArr[i3];
            if (hm3Var != null) {
                oo9 oo9Var = hm3Var.d;
                if (oo9Var != null) {
                    hm3VarArr[i3].d.setPadding(0, measuredHeight - ((ViewGroup.MarginLayoutParams) oo9Var.getLayoutParams()).topMargin, 0, 0);
                }
                tda tdaVar = hm3VarArr[i3].e;
                if (tdaVar != null) {
                    tdaVar.setPadding(0, measuredHeight, 0, 0);
                }
            }
        }
        zp3 zp3Var = im3Var.a;
        zp3Var.t4 = measuredHeight;
        zp3Var.j3(true);
        this.h = false;
        int childCount = getChildCount();
        for (int i4 = 0; i4 < childCount; i4++) {
            View childAt = getChildAt(i4);
            if (childAt != null && childAt.getVisibility() != 8) {
                aVar3 = ((e) im3Var).actionBar;
                if (childAt != aVar3) {
                    measureChildWithMargins(childAt, i, 0, i2, 0);
                }
            }
        }
    }

    @Override
    public final boolean onTouchEvent(MotionEvent motionEvent) {
        yw5 yw5Var;
        float f;
        float f2;
        a aVar;
        boolean z;
        float measuredWidth;
        hm3 hm3Var;
        hm3 hm3Var2;
        int measuredWidth2;
        hm3 hm3Var3;
        hm3 hm3Var4;
        boolean z2;
        boolean z3;
        int i;
        im3 im3Var = this.n;
        hm3[] hm3VarArr = im3Var.f;
        yw5Var = ((e) im3Var).parentLayout;
        boolean z4 = false;
        if (((ActionBarLayout) yw5Var).i() || a()) {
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
            if (this.b && (!im3Var.r ? x < 0 : x > 0)) {
                if (x < 0) {
                    z3 = true;
                } else {
                    z3 = false;
                }
                if (!b(motionEvent, z3)) {
                    this.c = true;
                    this.b = false;
                    hm3VarArr[0].setTranslationX(0.0f);
                    hm3 hm3Var5 = hm3VarArr[1];
                    if (im3Var.r) {
                        i = hm3VarArr[0].getMeasuredWidth();
                    } else {
                        i = -hm3VarArr[0].getMeasuredWidth();
                    }
                    hm3Var5.setTranslationX(i);
                    im3Var.e.j(0.0f, hm3VarArr[1].f);
                }
            }
            if (this.c && !this.b) {
                if (Math.abs(x) >= an.d1(true, 0.3f) && Math.abs(x) > abs) {
                    if (x < 0) {
                        z4 = true;
                    }
                    b(motionEvent, z4);
                }
            } else if (this.b) {
                hm3VarArr[0].setTranslationX(x);
                if (im3Var.r) {
                    hm3VarArr[1].setTranslationX(hm3VarArr[0].getMeasuredWidth() + x);
                } else {
                    hm3VarArr[1].setTranslationX(x - hm3VarArr[0].getMeasuredWidth());
                }
                im3Var.e.j(Math.abs(x) / hm3VarArr[0].getMeasuredWidth(), hm3VarArr[1].f);
            }
        } else if (motionEvent == null || (motionEvent.getPointerId(0) == this.a && (motionEvent.getAction() == 3 || motionEvent.getAction() == 1 || motionEvent.getAction() == 6))) {
            this.f.computeCurrentVelocity(1000, im3Var.w);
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
                float x2 = hm3VarArr[0].getX();
                im3Var.h = new AnimatorSet();
                if (Math.abs(x2) < hm3VarArr[0].getMeasuredWidth() / 3.0f && (Math.abs(f) < 3500.0f || Math.abs(f) < Math.abs(f2))) {
                    z = true;
                } else {
                    z = false;
                }
                im3Var.s = z;
                Property property = View.TRANSLATION_X;
                if (z) {
                    measuredWidth = Math.abs(x2);
                    boolean z5 = im3Var.r;
                    AnimatorSet animatorSet = im3Var.h;
                    if (z5) {
                        animatorSet.playTogether(ObjectAnimator.ofFloat(hm3VarArr[0], property, 0.0f), ObjectAnimator.ofFloat(hm3VarArr[1], property, hm3Var4.getMeasuredWidth()));
                    } else {
                        animatorSet.playTogether(ObjectAnimator.ofFloat(hm3VarArr[0], property, 0.0f), ObjectAnimator.ofFloat(hm3VarArr[1], property, -hm3Var3.getMeasuredWidth()));
                    }
                } else {
                    measuredWidth = hm3VarArr[0].getMeasuredWidth() - Math.abs(x2);
                    boolean z6 = im3Var.r;
                    AnimatorSet animatorSet2 = im3Var.h;
                    if (z6) {
                        animatorSet2.playTogether(ObjectAnimator.ofFloat(hm3VarArr[0], property, -hm3Var2.getMeasuredWidth()), ObjectAnimator.ofFloat(hm3VarArr[1], property, 0.0f));
                    } else {
                        animatorSet2.playTogether(ObjectAnimator.ofFloat(hm3VarArr[0], property, hm3Var.getMeasuredWidth()), ObjectAnimator.ofFloat(hm3VarArr[1], property, 0.0f));
                    }
                }
                im3Var.h.setInterpolator(im3.y);
                int measuredWidth3 = getMeasuredWidth();
                float f3 = measuredWidth3 / 2;
                float J = (an.J(Math.min(1.0f, (measuredWidth * 1.0f) / measuredWidth3)) * f3) + f3;
                float abs2 = Math.abs(f);
                if (abs2 > 0.0f) {
                    measuredWidth2 = Math.round(Math.abs(J / abs2) * 1000.0f) << 2;
                } else {
                    measuredWidth2 = (int) (((measuredWidth / getMeasuredWidth()) + 1.0f) * 100.0f);
                }
                im3Var.h.setDuration(Math.max(150, Math.min(measuredWidth2, 600)));
                im3Var.h.addListener(new qi2(this, (byte) 10));
                im3Var.h.start();
                im3Var.n = true;
                this.b = false;
            } else {
                this.c = false;
                aVar = ((e) im3Var).actionBar;
                aVar.setEnabled(true);
                im3Var.e.setEnabled(true);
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
