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
import org.telegram.ui.ActionBar.ActionBarLayout;
import org.telegram.ui.ActionBar.a;
import org.telegram.ui.ActionBar.e;
import org.telegram.ui.Components.ScrollSlidingTextTabStrip;
public final class pb8 extends jpa {
    public int g0;
    public boolean h0;
    public boolean i0;
    public int j0;
    public int k0;
    public VelocityTracker l0;
    public boolean m0;
    public final rb8 n0;

    public pb8(rb8 rb8Var, Context context) {
        super(context, null);
        this.n0 = rb8Var;
    }

    public final boolean X() {
        throw new UnsupportedOperationException("Method not decompiled: defpackage.pb8.X():boolean");
    }

    public final boolean Y(MotionEvent motionEvent, boolean z) {
        int i;
        a aVar;
        rb8 rb8Var = this.n0;
        qb8[] qb8VarArr = rb8Var.n;
        ScrollSlidingTextTabStrip scrollSlidingTextTabStrip = rb8Var.h;
        SparseIntArray sparseIntArray = scrollSlidingTextTabStrip.P;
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
        this.i0 = false;
        this.h0 = true;
        this.j0 = (int) motionEvent.getX();
        aVar = ((e) rb8Var).actionBar;
        aVar.setEnabled(false);
        rb8Var.h.setEnabled(false);
        qb8 qb8Var = qb8VarArr[1];
        qb8Var.b = i3;
        qb8Var.setVisibility(0);
        rb8Var.w = z;
        rb8Var.m0(true);
        if (z) {
            qb8VarArr[1].setTranslationX(qb8VarArr[0].getMeasuredWidth());
            return true;
        }
        qb8VarArr[1].setTranslationX(-qb8VarArr[0].getMeasuredWidth());
        return true;
    }

    @Override
    public final void dispatchDraw(Canvas canvas) {
        a aVar;
        a aVar2;
        super.dispatchDraw(canvas);
        rb8 rb8Var = this.n0;
        aVar = ((e) rb8Var).actionBar;
        int measuredHeight = aVar.getMeasuredHeight();
        aVar2 = ((e) rb8Var).actionBar;
        float translationY = measuredHeight + ((int) aVar2.getTranslationY());
        canvas.drawLine(0.0f, translationY, getWidth(), translationY, pqb.j0);
    }

    @Override
    public final void onDraw(Canvas canvas) {
        a aVar;
        a aVar2;
        rb8 rb8Var = this.n0;
        Paint paint = rb8Var.f;
        paint.setColor(pqb.w0(null, pqb.a7, false));
        aVar = ((e) rb8Var).actionBar;
        aVar2 = ((e) rb8Var).actionBar;
        canvas.drawRect(0.0f, aVar2.getTranslationY() + aVar.getMeasuredHeight(), getMeasuredWidth(), getMeasuredHeight(), paint);
    }

    @Override
    public final boolean onInterceptTouchEvent(MotionEvent motionEvent) {
        if (!X() && !this.n0.h.I && !onTouchEvent(motionEvent)) {
            return false;
        }
        return true;
    }

    @Override
    public final void onLayout(boolean r11, int r12, int r13, int r14, int r15) {
        throw new UnsupportedOperationException("Method not decompiled: defpackage.pb8.onLayout(boolean, int, int, int, int):void");
    }

    @Override
    public final void onMeasure(int r15, int r16) {
        throw new UnsupportedOperationException("Method not decompiled: defpackage.pb8.onMeasure(int, int):void");
    }

    @Override
    public final boolean onTouchEvent(MotionEvent motionEvent) {
        vl5 vl5Var;
        float f;
        float f2;
        a aVar;
        boolean z;
        float measuredWidth;
        qb8 qb8Var;
        qb8 qb8Var2;
        int measuredWidth2;
        qb8 qb8Var3;
        qb8 qb8Var4;
        boolean z2;
        boolean z3;
        int i;
        rb8 rb8Var = this.n0;
        qb8[] qb8VarArr = rb8Var.n;
        vl5Var = ((e) rb8Var).parentLayout;
        boolean z4 = false;
        if (((ActionBarLayout) vl5Var).h() || X()) {
            return false;
        }
        if (motionEvent != null) {
            VelocityTracker velocityTracker = this.l0;
            if (velocityTracker == null) {
                velocityTracker = VelocityTracker.obtain();
                this.l0 = velocityTracker;
            }
            velocityTracker.addMovement(motionEvent);
        }
        if (motionEvent != null && motionEvent.getAction() == 0 && !this.h0 && !this.i0) {
            this.g0 = motionEvent.getPointerId(0);
            this.i0 = true;
            this.j0 = (int) motionEvent.getX();
            this.k0 = (int) motionEvent.getY();
            this.l0.clear();
        } else if (motionEvent != null && motionEvent.getAction() == 2 && motionEvent.getPointerId(0) == this.g0) {
            int x = (int) (motionEvent.getX() - this.j0);
            int abs = Math.abs(((int) motionEvent.getY()) - this.k0);
            if (this.h0 && (!rb8Var.w ? x < 0 : x > 0)) {
                if (x < 0) {
                    z3 = true;
                } else {
                    z3 = false;
                }
                if (!Y(motionEvent, z3)) {
                    this.i0 = true;
                    this.h0 = false;
                    qb8VarArr[0].setTranslationX(0.0f);
                    qb8 qb8Var5 = qb8VarArr[1];
                    if (rb8Var.w) {
                        i = qb8VarArr[0].getMeasuredWidth();
                    } else {
                        i = -qb8VarArr[0].getMeasuredWidth();
                    }
                    qb8Var5.setTranslationX(i);
                    rb8Var.h.i(0.0f, qb8VarArr[1].b);
                }
            }
            if (this.i0 && !this.h0) {
                if (Math.abs(x) >= gl.a1(true, 0.3f) && Math.abs(x) > abs) {
                    if (x < 0) {
                        z4 = true;
                    }
                    Y(motionEvent, z4);
                }
            } else if (this.h0) {
                qb8VarArr[0].setTranslationX(x);
                if (rb8Var.w) {
                    qb8VarArr[1].setTranslationX(qb8VarArr[0].getMeasuredWidth() + x);
                } else {
                    qb8VarArr[1].setTranslationX(x - qb8VarArr[0].getMeasuredWidth());
                }
                rb8Var.h.i(Math.abs(x) / qb8VarArr[0].getMeasuredWidth(), qb8VarArr[1].b);
            }
        } else if (motionEvent == null || (motionEvent.getPointerId(0) == this.g0 && (motionEvent.getAction() == 3 || motionEvent.getAction() == 1 || motionEvent.getAction() == 6))) {
            this.l0.computeCurrentVelocity(1000, rb8Var.y);
            if (motionEvent != null && motionEvent.getAction() != 3) {
                f = this.l0.getXVelocity();
                f2 = this.l0.getYVelocity();
                if (!this.h0 && Math.abs(f) >= 3000.0f && Math.abs(f) > Math.abs(f2)) {
                    if (f < 0.0f) {
                        z2 = true;
                    } else {
                        z2 = false;
                    }
                    Y(motionEvent, z2);
                }
            } else {
                f = 0.0f;
                f2 = 0.0f;
            }
            if (this.h0) {
                float x2 = qb8VarArr[0].getX();
                rb8Var.r = new AnimatorSet();
                if (Math.abs(x2) < qb8VarArr[0].getMeasuredWidth() / 3.0f && (Math.abs(f) < 3500.0f || Math.abs(f) < Math.abs(f2))) {
                    z = true;
                } else {
                    z = false;
                }
                rb8Var.x = z;
                Property property = View.TRANSLATION_X;
                if (z) {
                    measuredWidth = Math.abs(x2);
                    boolean z5 = rb8Var.w;
                    AnimatorSet animatorSet = rb8Var.r;
                    if (z5) {
                        animatorSet.playTogether(ObjectAnimator.ofFloat(qb8VarArr[0], property, 0.0f), ObjectAnimator.ofFloat(qb8VarArr[1], property, qb8Var4.getMeasuredWidth()));
                    } else {
                        animatorSet.playTogether(ObjectAnimator.ofFloat(qb8VarArr[0], property, 0.0f), ObjectAnimator.ofFloat(qb8VarArr[1], property, -qb8Var3.getMeasuredWidth()));
                    }
                } else {
                    measuredWidth = qb8VarArr[0].getMeasuredWidth() - Math.abs(x2);
                    boolean z6 = rb8Var.w;
                    AnimatorSet animatorSet2 = rb8Var.r;
                    if (z6) {
                        animatorSet2.playTogether(ObjectAnimator.ofFloat(qb8VarArr[0], property, -qb8Var2.getMeasuredWidth()), ObjectAnimator.ofFloat(qb8VarArr[1], property, 0.0f));
                    } else {
                        animatorSet2.playTogether(ObjectAnimator.ofFloat(qb8VarArr[0], property, qb8Var.getMeasuredWidth()), ObjectAnimator.ofFloat(qb8VarArr[1], property, 0.0f));
                    }
                }
                rb8Var.r.setInterpolator(rb8.E);
                int measuredWidth3 = getMeasuredWidth();
                float f3 = measuredWidth3 / 2;
                float J = (gl.J(Math.min(1.0f, (measuredWidth * 1.0f) / measuredWidth3)) * f3) + f3;
                float abs2 = Math.abs(f);
                if (abs2 > 0.0f) {
                    measuredWidth2 = Math.round(Math.abs(J / abs2) * 1000.0f) << 2;
                } else {
                    measuredWidth2 = (int) (((measuredWidth / getMeasuredWidth()) + 1.0f) * 100.0f);
                }
                rb8Var.r.setDuration(Math.max(150, Math.min(measuredWidth2, 600)));
                rb8Var.r.addListener(new la8(this, (byte) 2));
                rb8Var.r.start();
                rb8Var.s = true;
                this.h0 = false;
            } else {
                this.i0 = false;
                aVar = ((e) rb8Var).actionBar;
                aVar.setEnabled(true);
                rb8Var.h.setEnabled(true);
            }
            VelocityTracker velocityTracker2 = this.l0;
            if (velocityTracker2 != null) {
                velocityTracker2.recycle();
                this.l0 = null;
            }
        }
        return this.h0;
    }

    @Override
    public final void requestLayout() {
        if (this.m0) {
            return;
        }
        super.requestLayout();
    }
}
