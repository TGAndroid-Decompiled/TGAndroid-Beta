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
public final class pe8 extends osa {
    public int q0;
    public boolean r0;
    public boolean s0;
    public int t0;
    public int u0;
    public VelocityTracker v0;
    public boolean w0;
    public final re8 x0;

    public pe8(re8 re8Var, Context context) {
        super(context, null);
        this.x0 = re8Var;
    }

    public final boolean Z() {
        throw new UnsupportedOperationException("Method not decompiled: defpackage.pe8.Z():boolean");
    }

    public final boolean a0(MotionEvent motionEvent, boolean z) {
        int i;
        a aVar;
        re8 re8Var = this.x0;
        qe8[] qe8VarArr = re8Var.n;
        ScrollSlidingTextTabStrip scrollSlidingTextTabStrip = re8Var.h;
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
        this.s0 = false;
        this.r0 = true;
        this.t0 = (int) motionEvent.getX();
        aVar = ((e) re8Var).actionBar;
        aVar.setEnabled(false);
        re8Var.h.setEnabled(false);
        qe8 qe8Var = qe8VarArr[1];
        qe8Var.e = i3;
        qe8Var.setVisibility(0);
        re8Var.w = z;
        re8Var.o0(true);
        if (z) {
            qe8VarArr[1].setTranslationX(qe8VarArr[0].getMeasuredWidth());
            return true;
        }
        qe8VarArr[1].setTranslationX(-qe8VarArr[0].getMeasuredWidth());
        return true;
    }

    @Override
    public final void dispatchDraw(Canvas canvas) {
        a aVar;
        a aVar2;
        super.dispatchDraw(canvas);
        re8 re8Var = this.x0;
        aVar = ((e) re8Var).actionBar;
        int measuredHeight = aVar.getMeasuredHeight();
        aVar2 = ((e) re8Var).actionBar;
        float translationY = measuredHeight + ((int) aVar2.getTranslationY());
        canvas.drawLine(0.0f, translationY, getWidth(), translationY, wtb.j0);
    }

    @Override
    public final void onDraw(Canvas canvas) {
        a aVar;
        a aVar2;
        re8 re8Var = this.x0;
        Paint paint = re8Var.f;
        paint.setColor(wtb.w0(null, wtb.a7, false));
        aVar = ((e) re8Var).actionBar;
        aVar2 = ((e) re8Var).actionBar;
        canvas.drawRect(0.0f, aVar2.getTranslationY() + aVar.getMeasuredHeight(), getMeasuredWidth(), getMeasuredHeight(), paint);
    }

    @Override
    public final boolean onInterceptTouchEvent(MotionEvent motionEvent) {
        if (!Z() && !this.x0.h.I && !onTouchEvent(motionEvent)) {
            return false;
        }
        return true;
    }

    @Override
    public final void onLayout(boolean r11, int r12, int r13, int r14, int r15) {
        throw new UnsupportedOperationException("Method not decompiled: defpackage.pe8.onLayout(boolean, int, int, int, int):void");
    }

    @Override
    public final void onMeasure(int r15, int r16) {
        throw new UnsupportedOperationException("Method not decompiled: defpackage.pe8.onMeasure(int, int):void");
    }

    @Override
    public final boolean onTouchEvent(MotionEvent motionEvent) {
        qo5 qo5Var;
        float f;
        float f2;
        a aVar;
        boolean z;
        float measuredWidth;
        qe8 qe8Var;
        qe8 qe8Var2;
        int measuredWidth2;
        qe8 qe8Var3;
        qe8 qe8Var4;
        boolean z2;
        boolean z3;
        int i;
        re8 re8Var = this.x0;
        qe8[] qe8VarArr = re8Var.n;
        qo5Var = ((e) re8Var).parentLayout;
        boolean z4 = false;
        if (((ActionBarLayout) qo5Var).h() || Z()) {
            return false;
        }
        if (motionEvent != null) {
            VelocityTracker velocityTracker = this.v0;
            if (velocityTracker == null) {
                velocityTracker = VelocityTracker.obtain();
                this.v0 = velocityTracker;
            }
            velocityTracker.addMovement(motionEvent);
        }
        if (motionEvent != null && motionEvent.getAction() == 0 && !this.r0 && !this.s0) {
            this.q0 = motionEvent.getPointerId(0);
            this.s0 = true;
            this.t0 = (int) motionEvent.getX();
            this.u0 = (int) motionEvent.getY();
            this.v0.clear();
        } else if (motionEvent != null && motionEvent.getAction() == 2 && motionEvent.getPointerId(0) == this.q0) {
            int x = (int) (motionEvent.getX() - this.t0);
            int abs = Math.abs(((int) motionEvent.getY()) - this.u0);
            if (this.r0 && (!re8Var.w ? x < 0 : x > 0)) {
                if (x < 0) {
                    z3 = true;
                } else {
                    z3 = false;
                }
                if (!a0(motionEvent, z3)) {
                    this.s0 = true;
                    this.r0 = false;
                    qe8VarArr[0].setTranslationX(0.0f);
                    qe8 qe8Var5 = qe8VarArr[1];
                    if (re8Var.w) {
                        i = qe8VarArr[0].getMeasuredWidth();
                    } else {
                        i = -qe8VarArr[0].getMeasuredWidth();
                    }
                    qe8Var5.setTranslationX(i);
                    re8Var.h.i(0.0f, qe8VarArr[1].e);
                }
            }
            if (this.s0 && !this.r0) {
                if (Math.abs(x) >= ol.a1(true, 0.3f) && Math.abs(x) > abs) {
                    if (x < 0) {
                        z4 = true;
                    }
                    a0(motionEvent, z4);
                }
            } else if (this.r0) {
                qe8VarArr[0].setTranslationX(x);
                if (re8Var.w) {
                    qe8VarArr[1].setTranslationX(qe8VarArr[0].getMeasuredWidth() + x);
                } else {
                    qe8VarArr[1].setTranslationX(x - qe8VarArr[0].getMeasuredWidth());
                }
                re8Var.h.i(Math.abs(x) / qe8VarArr[0].getMeasuredWidth(), qe8VarArr[1].e);
            }
        } else if (motionEvent == null || (motionEvent.getPointerId(0) == this.q0 && (motionEvent.getAction() == 3 || motionEvent.getAction() == 1 || motionEvent.getAction() == 6))) {
            this.v0.computeCurrentVelocity(1000, re8Var.y);
            if (motionEvent != null && motionEvent.getAction() != 3) {
                f = this.v0.getXVelocity();
                f2 = this.v0.getYVelocity();
                if (!this.r0 && Math.abs(f) >= 3000.0f && Math.abs(f) > Math.abs(f2)) {
                    if (f < 0.0f) {
                        z2 = true;
                    } else {
                        z2 = false;
                    }
                    a0(motionEvent, z2);
                }
            } else {
                f = 0.0f;
                f2 = 0.0f;
            }
            if (this.r0) {
                float x2 = qe8VarArr[0].getX();
                re8Var.r = new AnimatorSet();
                if (Math.abs(x2) < qe8VarArr[0].getMeasuredWidth() / 3.0f && (Math.abs(f) < 3500.0f || Math.abs(f) < Math.abs(f2))) {
                    z = true;
                } else {
                    z = false;
                }
                re8Var.x = z;
                Property property = View.TRANSLATION_X;
                if (z) {
                    measuredWidth = Math.abs(x2);
                    boolean z5 = re8Var.w;
                    AnimatorSet animatorSet = re8Var.r;
                    if (z5) {
                        animatorSet.playTogether(ObjectAnimator.ofFloat(qe8VarArr[0], property, 0.0f), ObjectAnimator.ofFloat(qe8VarArr[1], property, qe8Var4.getMeasuredWidth()));
                    } else {
                        animatorSet.playTogether(ObjectAnimator.ofFloat(qe8VarArr[0], property, 0.0f), ObjectAnimator.ofFloat(qe8VarArr[1], property, -qe8Var3.getMeasuredWidth()));
                    }
                } else {
                    measuredWidth = qe8VarArr[0].getMeasuredWidth() - Math.abs(x2);
                    boolean z6 = re8Var.w;
                    AnimatorSet animatorSet2 = re8Var.r;
                    if (z6) {
                        animatorSet2.playTogether(ObjectAnimator.ofFloat(qe8VarArr[0], property, -qe8Var2.getMeasuredWidth()), ObjectAnimator.ofFloat(qe8VarArr[1], property, 0.0f));
                    } else {
                        animatorSet2.playTogether(ObjectAnimator.ofFloat(qe8VarArr[0], property, qe8Var.getMeasuredWidth()), ObjectAnimator.ofFloat(qe8VarArr[1], property, 0.0f));
                    }
                }
                re8Var.r.setInterpolator(re8.E);
                int measuredWidth3 = getMeasuredWidth();
                float f3 = measuredWidth3 / 2;
                float J = (ol.J(Math.min(1.0f, (measuredWidth * 1.0f) / measuredWidth3)) * f3) + f3;
                float abs2 = Math.abs(f);
                if (abs2 > 0.0f) {
                    measuredWidth2 = Math.round(Math.abs(J / abs2) * 1000.0f) << 2;
                } else {
                    measuredWidth2 = (int) (((measuredWidth / getMeasuredWidth()) + 1.0f) * 100.0f);
                }
                re8Var.r.setDuration(Math.max(150, Math.min(measuredWidth2, 600)));
                re8Var.r.addListener(new jb8(this, (byte) 4));
                re8Var.r.start();
                re8Var.s = true;
                this.r0 = false;
            } else {
                this.s0 = false;
                aVar = ((e) re8Var).actionBar;
                aVar.setEnabled(true);
                re8Var.h.setEnabled(true);
            }
            VelocityTracker velocityTracker2 = this.v0;
            if (velocityTracker2 != null) {
                velocityTracker2.recycle();
                this.v0 = null;
            }
        }
        return this.r0;
    }

    @Override
    public final void requestLayout() {
        if (this.w0) {
            return;
        }
        super.requestLayout();
    }
}
