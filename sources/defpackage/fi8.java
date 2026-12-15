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
public final class fi8 extends mwa {
    public int U;
    public boolean V;
    public boolean W;
    public int a0;
    public int b0;
    public VelocityTracker c0;
    public boolean d0;
    public final hi8 e0;

    public fi8(hi8 hi8Var, Context context) {
        super(context, null);
        this.e0 = hi8Var;
    }

    public final boolean R() {
        throw new UnsupportedOperationException("Method not decompiled: defpackage.fi8.R():boolean");
    }

    public final boolean S(MotionEvent motionEvent, boolean z) {
        int i;
        a aVar;
        hi8 hi8Var = this.e0;
        gi8[] gi8VarArr = hi8Var.n;
        ScrollSlidingTextTabStrip scrollSlidingTextTabStrip = hi8Var.h;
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
        this.W = false;
        this.V = true;
        this.a0 = (int) motionEvent.getX();
        aVar = ((e) hi8Var).actionBar;
        aVar.setEnabled(false);
        hi8Var.h.setEnabled(false);
        gi8 gi8Var = gi8VarArr[1];
        gi8Var.e = i3;
        gi8Var.setVisibility(0);
        hi8Var.w = z;
        hi8Var.p0(true);
        if (z) {
            gi8VarArr[1].setTranslationX(gi8VarArr[0].getMeasuredWidth());
            return true;
        }
        gi8VarArr[1].setTranslationX(-gi8VarArr[0].getMeasuredWidth());
        return true;
    }

    @Override
    public final void dispatchDraw(Canvas canvas) {
        a aVar;
        a aVar2;
        super.dispatchDraw(canvas);
        hi8 hi8Var = this.e0;
        aVar = ((e) hi8Var).actionBar;
        int measuredHeight = aVar.getMeasuredHeight();
        aVar2 = ((e) hi8Var).actionBar;
        float translationY = measuredHeight + ((int) aVar2.getTranslationY());
        canvas.drawLine(0.0f, translationY, getWidth(), translationY, cyb.h0);
    }

    @Override
    public final void onDraw(Canvas canvas) {
        a aVar;
        a aVar2;
        hi8 hi8Var = this.e0;
        Paint paint = hi8Var.f;
        paint.setColor(cyb.v0(null, cyb.U6, false));
        aVar = ((e) hi8Var).actionBar;
        aVar2 = ((e) hi8Var).actionBar;
        canvas.drawRect(0.0f, aVar2.getTranslationY() + aVar.getMeasuredHeight(), getMeasuredWidth(), getMeasuredHeight(), paint);
    }

    @Override
    public final boolean onInterceptTouchEvent(MotionEvent motionEvent) {
        if (!R() && !this.e0.h.I && !onTouchEvent(motionEvent)) {
            return false;
        }
        return true;
    }

    @Override
    public final void onLayout(boolean r11, int r12, int r13, int r14, int r15) {
        throw new UnsupportedOperationException("Method not decompiled: defpackage.fi8.onLayout(boolean, int, int, int, int):void");
    }

    @Override
    public final void onMeasure(int r15, int r16) {
        throw new UnsupportedOperationException("Method not decompiled: defpackage.fi8.onMeasure(int, int):void");
    }

    @Override
    public final boolean onTouchEvent(MotionEvent motionEvent) {
        fr5 fr5Var;
        float f;
        float f2;
        a aVar;
        boolean z;
        float measuredWidth;
        gi8 gi8Var;
        gi8 gi8Var2;
        int measuredWidth2;
        gi8 gi8Var3;
        gi8 gi8Var4;
        boolean z2;
        boolean z3;
        int i;
        hi8 hi8Var = this.e0;
        gi8[] gi8VarArr = hi8Var.n;
        fr5Var = ((e) hi8Var).parentLayout;
        boolean z4 = false;
        if (((ActionBarLayout) fr5Var).h() || R()) {
            return false;
        }
        if (motionEvent != null) {
            VelocityTracker velocityTracker = this.c0;
            if (velocityTracker == null) {
                velocityTracker = VelocityTracker.obtain();
                this.c0 = velocityTracker;
            }
            velocityTracker.addMovement(motionEvent);
        }
        if (motionEvent != null && motionEvent.getAction() == 0 && !this.V && !this.W) {
            this.U = motionEvent.getPointerId(0);
            this.W = true;
            this.a0 = (int) motionEvent.getX();
            this.b0 = (int) motionEvent.getY();
            this.c0.clear();
        } else if (motionEvent != null && motionEvent.getAction() == 2 && motionEvent.getPointerId(0) == this.U) {
            int x = (int) (motionEvent.getX() - this.a0);
            int abs = Math.abs(((int) motionEvent.getY()) - this.b0);
            if (this.V && (!hi8Var.w ? x < 0 : x > 0)) {
                if (x < 0) {
                    z3 = true;
                } else {
                    z3 = false;
                }
                if (!S(motionEvent, z3)) {
                    this.W = true;
                    this.V = false;
                    gi8VarArr[0].setTranslationX(0.0f);
                    gi8 gi8Var5 = gi8VarArr[1];
                    if (hi8Var.w) {
                        i = gi8VarArr[0].getMeasuredWidth();
                    } else {
                        i = -gi8VarArr[0].getMeasuredWidth();
                    }
                    gi8Var5.setTranslationX(i);
                    hi8Var.h.j(0.0f, gi8VarArr[1].e);
                }
            }
            if (this.W && !this.V) {
                if (Math.abs(x) >= bm.c1(true, 0.3f) && Math.abs(x) > abs) {
                    if (x < 0) {
                        z4 = true;
                    }
                    S(motionEvent, z4);
                }
            } else if (this.V) {
                gi8VarArr[0].setTranslationX(x);
                if (hi8Var.w) {
                    gi8VarArr[1].setTranslationX(gi8VarArr[0].getMeasuredWidth() + x);
                } else {
                    gi8VarArr[1].setTranslationX(x - gi8VarArr[0].getMeasuredWidth());
                }
                hi8Var.h.j(Math.abs(x) / gi8VarArr[0].getMeasuredWidth(), gi8VarArr[1].e);
            }
        } else if (motionEvent == null || (motionEvent.getPointerId(0) == this.U && (motionEvent.getAction() == 3 || motionEvent.getAction() == 1 || motionEvent.getAction() == 6))) {
            this.c0.computeCurrentVelocity(1000, hi8Var.y);
            if (motionEvent != null && motionEvent.getAction() != 3) {
                f = this.c0.getXVelocity();
                f2 = this.c0.getYVelocity();
                if (!this.V && Math.abs(f) >= 3000.0f && Math.abs(f) > Math.abs(f2)) {
                    if (f < 0.0f) {
                        z2 = true;
                    } else {
                        z2 = false;
                    }
                    S(motionEvent, z2);
                }
            } else {
                f = 0.0f;
                f2 = 0.0f;
            }
            if (this.V) {
                float x2 = gi8VarArr[0].getX();
                hi8Var.r = new AnimatorSet();
                if (Math.abs(x2) < gi8VarArr[0].getMeasuredWidth() / 3.0f && (Math.abs(f) < 3500.0f || Math.abs(f) < Math.abs(f2))) {
                    z = true;
                } else {
                    z = false;
                }
                hi8Var.x = z;
                Property property = View.TRANSLATION_X;
                if (z) {
                    measuredWidth = Math.abs(x2);
                    boolean z5 = hi8Var.w;
                    AnimatorSet animatorSet = hi8Var.r;
                    if (z5) {
                        animatorSet.playTogether(ObjectAnimator.ofFloat(gi8VarArr[0], property, 0.0f), ObjectAnimator.ofFloat(gi8VarArr[1], property, gi8Var4.getMeasuredWidth()));
                    } else {
                        animatorSet.playTogether(ObjectAnimator.ofFloat(gi8VarArr[0], property, 0.0f), ObjectAnimator.ofFloat(gi8VarArr[1], property, -gi8Var3.getMeasuredWidth()));
                    }
                } else {
                    measuredWidth = gi8VarArr[0].getMeasuredWidth() - Math.abs(x2);
                    boolean z6 = hi8Var.w;
                    AnimatorSet animatorSet2 = hi8Var.r;
                    if (z6) {
                        animatorSet2.playTogether(ObjectAnimator.ofFloat(gi8VarArr[0], property, -gi8Var2.getMeasuredWidth()), ObjectAnimator.ofFloat(gi8VarArr[1], property, 0.0f));
                    } else {
                        animatorSet2.playTogether(ObjectAnimator.ofFloat(gi8VarArr[0], property, gi8Var.getMeasuredWidth()), ObjectAnimator.ofFloat(gi8VarArr[1], property, 0.0f));
                    }
                }
                hi8Var.r.setInterpolator(hi8.E);
                int measuredWidth3 = getMeasuredWidth();
                float f3 = measuredWidth3 / 2;
                float J = (bm.J(Math.min(1.0f, (measuredWidth * 1.0f) / measuredWidth3)) * f3) + f3;
                float abs2 = Math.abs(f);
                if (abs2 > 0.0f) {
                    measuredWidth2 = Math.round(Math.abs(J / abs2) * 1000.0f) << 2;
                } else {
                    measuredWidth2 = (int) (((measuredWidth / getMeasuredWidth()) + 1.0f) * 100.0f);
                }
                hi8Var.r.setDuration(Math.max(150, Math.min(measuredWidth2, 600)));
                hi8Var.r.addListener(new b48(this, (byte) 11));
                hi8Var.r.start();
                hi8Var.s = true;
                this.V = false;
            } else {
                this.W = false;
                aVar = ((e) hi8Var).actionBar;
                aVar.setEnabled(true);
                hi8Var.h.setEnabled(true);
            }
            VelocityTracker velocityTracker2 = this.c0;
            if (velocityTracker2 != null) {
                velocityTracker2.recycle();
                this.c0 = null;
            }
        }
        return this.V;
    }

    @Override
    public final void requestLayout() {
        if (this.d0) {
            return;
        }
        super.requestLayout();
    }
}
