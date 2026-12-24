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
public final class mq8 extends i6b {
    public int a0;
    public boolean b0;
    public boolean c0;
    public int d0;
    public int e0;
    public VelocityTracker f0;
    public boolean g0;
    public final oq8 h0;

    public mq8(oq8 oq8Var, Context context) {
        super(context, null);
        this.h0 = oq8Var;
    }

    public final boolean R() {
        throw new UnsupportedOperationException("Method not decompiled: defpackage.mq8.R():boolean");
    }

    public final boolean S(MotionEvent motionEvent, boolean z) {
        int i;
        a aVar;
        oq8 oq8Var = this.h0;
        nq8[] nq8VarArr = oq8Var.n;
        ScrollSlidingTextTabStrip scrollSlidingTextTabStrip = oq8Var.h;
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
        this.c0 = false;
        this.b0 = true;
        this.d0 = (int) motionEvent.getX();
        aVar = ((e) oq8Var).actionBar;
        aVar.setEnabled(false);
        oq8Var.h.setEnabled(false);
        nq8 nq8Var = nq8VarArr[1];
        nq8Var.e = i3;
        nq8Var.setVisibility(0);
        oq8Var.w = z;
        oq8Var.w0(true);
        if (z) {
            nq8VarArr[1].setTranslationX(nq8VarArr[0].getMeasuredWidth());
            return true;
        }
        nq8VarArr[1].setTranslationX(-nq8VarArr[0].getMeasuredWidth());
        return true;
    }

    @Override
    public final void dispatchDraw(Canvas canvas) {
        a aVar;
        a aVar2;
        super.dispatchDraw(canvas);
        oq8 oq8Var = this.h0;
        aVar = ((e) oq8Var).actionBar;
        int measuredHeight = aVar.getMeasuredHeight();
        aVar2 = ((e) oq8Var).actionBar;
        float translationY = measuredHeight + ((int) aVar2.getTranslationY());
        canvas.drawLine(0.0f, translationY, getWidth(), translationY, l8c.h0);
    }

    @Override
    public final void onDraw(Canvas canvas) {
        a aVar;
        a aVar2;
        oq8 oq8Var = this.h0;
        Paint paint = oq8Var.f;
        paint.setColor(l8c.v0(null, l8c.U6, false));
        aVar = ((e) oq8Var).actionBar;
        aVar2 = ((e) oq8Var).actionBar;
        canvas.drawRect(0.0f, aVar2.getTranslationY() + aVar.getMeasuredHeight(), getMeasuredWidth(), getMeasuredHeight(), paint);
    }

    @Override
    public final boolean onInterceptTouchEvent(MotionEvent motionEvent) {
        if (!R() && !this.h0.h.L && !onTouchEvent(motionEvent)) {
            return false;
        }
        return true;
    }

    @Override
    public final void onLayout(boolean r11, int r12, int r13, int r14, int r15) {
        throw new UnsupportedOperationException("Method not decompiled: defpackage.mq8.onLayout(boolean, int, int, int, int):void");
    }

    @Override
    public final void onMeasure(int r15, int r16) {
        throw new UnsupportedOperationException("Method not decompiled: defpackage.mq8.onMeasure(int, int):void");
    }

    @Override
    public final boolean onTouchEvent(MotionEvent motionEvent) {
        hx5 hx5Var;
        float f;
        float f2;
        a aVar;
        boolean z;
        float measuredWidth;
        nq8 nq8Var;
        nq8 nq8Var2;
        int measuredWidth2;
        nq8 nq8Var3;
        nq8 nq8Var4;
        boolean z2;
        boolean z3;
        int i;
        oq8 oq8Var = this.h0;
        nq8[] nq8VarArr = oq8Var.n;
        hx5Var = ((e) oq8Var).parentLayout;
        boolean z4 = false;
        if (((ActionBarLayout) hx5Var).i() || R()) {
            return false;
        }
        if (motionEvent != null) {
            VelocityTracker velocityTracker = this.f0;
            if (velocityTracker == null) {
                velocityTracker = VelocityTracker.obtain();
                this.f0 = velocityTracker;
            }
            velocityTracker.addMovement(motionEvent);
        }
        if (motionEvent != null && motionEvent.getAction() == 0 && !this.b0 && !this.c0) {
            this.a0 = motionEvent.getPointerId(0);
            this.c0 = true;
            this.d0 = (int) motionEvent.getX();
            this.e0 = (int) motionEvent.getY();
            this.f0.clear();
        } else if (motionEvent != null && motionEvent.getAction() == 2 && motionEvent.getPointerId(0) == this.a0) {
            int x = (int) (motionEvent.getX() - this.d0);
            int abs = Math.abs(((int) motionEvent.getY()) - this.e0);
            if (this.b0 && (!oq8Var.w ? x < 0 : x > 0)) {
                if (x < 0) {
                    z3 = true;
                } else {
                    z3 = false;
                }
                if (!S(motionEvent, z3)) {
                    this.c0 = true;
                    this.b0 = false;
                    nq8VarArr[0].setTranslationX(0.0f);
                    nq8 nq8Var5 = nq8VarArr[1];
                    if (oq8Var.w) {
                        i = nq8VarArr[0].getMeasuredWidth();
                    } else {
                        i = -nq8VarArr[0].getMeasuredWidth();
                    }
                    nq8Var5.setTranslationX(i);
                    oq8Var.h.j(0.0f, nq8VarArr[1].e);
                }
            }
            if (this.c0 && !this.b0) {
                if (Math.abs(x) >= cn.d1(true, 0.3f) && Math.abs(x) > abs) {
                    if (x < 0) {
                        z4 = true;
                    }
                    S(motionEvent, z4);
                }
            } else if (this.b0) {
                nq8VarArr[0].setTranslationX(x);
                if (oq8Var.w) {
                    nq8VarArr[1].setTranslationX(nq8VarArr[0].getMeasuredWidth() + x);
                } else {
                    nq8VarArr[1].setTranslationX(x - nq8VarArr[0].getMeasuredWidth());
                }
                oq8Var.h.j(Math.abs(x) / nq8VarArr[0].getMeasuredWidth(), nq8VarArr[1].e);
            }
        } else if (motionEvent == null || (motionEvent.getPointerId(0) == this.a0 && (motionEvent.getAction() == 3 || motionEvent.getAction() == 1 || motionEvent.getAction() == 6))) {
            this.f0.computeCurrentVelocity(1000, oq8Var.y);
            if (motionEvent != null && motionEvent.getAction() != 3) {
                f = this.f0.getXVelocity();
                f2 = this.f0.getYVelocity();
                if (!this.b0 && Math.abs(f) >= 3000.0f && Math.abs(f) > Math.abs(f2)) {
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
            if (this.b0) {
                float x2 = nq8VarArr[0].getX();
                oq8Var.r = new AnimatorSet();
                if (Math.abs(x2) < nq8VarArr[0].getMeasuredWidth() / 3.0f && (Math.abs(f) < 3500.0f || Math.abs(f) < Math.abs(f2))) {
                    z = true;
                } else {
                    z = false;
                }
                oq8Var.x = z;
                Property property = View.TRANSLATION_X;
                if (z) {
                    measuredWidth = Math.abs(x2);
                    boolean z5 = oq8Var.w;
                    AnimatorSet animatorSet = oq8Var.r;
                    if (z5) {
                        animatorSet.playTogether(ObjectAnimator.ofFloat(nq8VarArr[0], property, 0.0f), ObjectAnimator.ofFloat(nq8VarArr[1], property, nq8Var4.getMeasuredWidth()));
                    } else {
                        animatorSet.playTogether(ObjectAnimator.ofFloat(nq8VarArr[0], property, 0.0f), ObjectAnimator.ofFloat(nq8VarArr[1], property, -nq8Var3.getMeasuredWidth()));
                    }
                } else {
                    measuredWidth = nq8VarArr[0].getMeasuredWidth() - Math.abs(x2);
                    boolean z6 = oq8Var.w;
                    AnimatorSet animatorSet2 = oq8Var.r;
                    if (z6) {
                        animatorSet2.playTogether(ObjectAnimator.ofFloat(nq8VarArr[0], property, -nq8Var2.getMeasuredWidth()), ObjectAnimator.ofFloat(nq8VarArr[1], property, 0.0f));
                    } else {
                        animatorSet2.playTogether(ObjectAnimator.ofFloat(nq8VarArr[0], property, nq8Var.getMeasuredWidth()), ObjectAnimator.ofFloat(nq8VarArr[1], property, 0.0f));
                    }
                }
                oq8Var.r.setInterpolator(oq8.H);
                int measuredWidth3 = getMeasuredWidth();
                float f3 = measuredWidth3 / 2;
                float J = (cn.J(Math.min(1.0f, (measuredWidth * 1.0f) / measuredWidth3)) * f3) + f3;
                float abs2 = Math.abs(f);
                if (abs2 > 0.0f) {
                    measuredWidth2 = Math.round(Math.abs(J / abs2) * 1000.0f) << 2;
                } else {
                    measuredWidth2 = (int) (((measuredWidth / getMeasuredWidth()) + 1.0f) * 100.0f);
                }
                oq8Var.r.setDuration(Math.max(150, Math.min(measuredWidth2, 600)));
                oq8Var.r.addListener(new o58(this, (byte) 13));
                oq8Var.r.start();
                oq8Var.s = true;
                this.b0 = false;
            } else {
                this.c0 = false;
                aVar = ((e) oq8Var).actionBar;
                aVar.setEnabled(true);
                oq8Var.h.setEnabled(true);
            }
            VelocityTracker velocityTracker2 = this.f0;
            if (velocityTracker2 != null) {
                velocityTracker2.recycle();
                this.f0 = null;
            }
        }
        return this.b0;
    }

    @Override
    public final void requestLayout() {
        if (this.g0) {
            return;
        }
        super.requestLayout();
    }
}
