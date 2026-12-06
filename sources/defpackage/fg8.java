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
public final class fg8 extends kua {
    public int T;
    public boolean U;
    public boolean V;
    public int W;
    public int a0;
    public VelocityTracker b0;
    public boolean c0;
    public final hg8 d0;

    public fg8(hg8 hg8Var, Context context) {
        super(context, null);
        this.d0 = hg8Var;
    }

    public final boolean R() {
        throw new UnsupportedOperationException("Method not decompiled: defpackage.fg8.R():boolean");
    }

    public final boolean S(MotionEvent motionEvent, boolean z) {
        int i;
        a aVar;
        hg8 hg8Var = this.d0;
        gg8[] gg8VarArr = hg8Var.n;
        ScrollSlidingTextTabStrip scrollSlidingTextTabStrip = hg8Var.h;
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
        this.V = false;
        this.U = true;
        this.W = (int) motionEvent.getX();
        aVar = ((e) hg8Var).actionBar;
        aVar.setEnabled(false);
        hg8Var.h.setEnabled(false);
        gg8 gg8Var = gg8VarArr[1];
        gg8Var.e = i3;
        gg8Var.setVisibility(0);
        hg8Var.w = z;
        hg8Var.o0(true);
        if (z) {
            gg8VarArr[1].setTranslationX(gg8VarArr[0].getMeasuredWidth());
            return true;
        }
        gg8VarArr[1].setTranslationX(-gg8VarArr[0].getMeasuredWidth());
        return true;
    }

    @Override
    public final void dispatchDraw(Canvas canvas) {
        a aVar;
        a aVar2;
        super.dispatchDraw(canvas);
        hg8 hg8Var = this.d0;
        aVar = ((e) hg8Var).actionBar;
        int measuredHeight = aVar.getMeasuredHeight();
        aVar2 = ((e) hg8Var).actionBar;
        float translationY = measuredHeight + ((int) aVar2.getTranslationY());
        canvas.drawLine(0.0f, translationY, getWidth(), translationY, svb.j0);
    }

    @Override
    public final void onDraw(Canvas canvas) {
        a aVar;
        a aVar2;
        hg8 hg8Var = this.d0;
        Paint paint = hg8Var.f;
        paint.setColor(svb.x0(null, svb.a7, false));
        aVar = ((e) hg8Var).actionBar;
        aVar2 = ((e) hg8Var).actionBar;
        canvas.drawRect(0.0f, aVar2.getTranslationY() + aVar.getMeasuredHeight(), getMeasuredWidth(), getMeasuredHeight(), paint);
    }

    @Override
    public final boolean onInterceptTouchEvent(MotionEvent motionEvent) {
        if (!R() && !this.d0.h.I && !onTouchEvent(motionEvent)) {
            return false;
        }
        return true;
    }

    @Override
    public final void onLayout(boolean r11, int r12, int r13, int r14, int r15) {
        throw new UnsupportedOperationException("Method not decompiled: defpackage.fg8.onLayout(boolean, int, int, int, int):void");
    }

    @Override
    public final void onMeasure(int r15, int r16) {
        throw new UnsupportedOperationException("Method not decompiled: defpackage.fg8.onMeasure(int, int):void");
    }

    @Override
    public final boolean onTouchEvent(MotionEvent motionEvent) {
        fp5 fp5Var;
        float f;
        float f2;
        a aVar;
        boolean z;
        float measuredWidth;
        gg8 gg8Var;
        gg8 gg8Var2;
        int measuredWidth2;
        gg8 gg8Var3;
        gg8 gg8Var4;
        boolean z2;
        boolean z3;
        int i;
        hg8 hg8Var = this.d0;
        gg8[] gg8VarArr = hg8Var.n;
        fp5Var = ((e) hg8Var).parentLayout;
        boolean z4 = false;
        if (((ActionBarLayout) fp5Var).h() || R()) {
            return false;
        }
        if (motionEvent != null) {
            VelocityTracker velocityTracker = this.b0;
            if (velocityTracker == null) {
                velocityTracker = VelocityTracker.obtain();
                this.b0 = velocityTracker;
            }
            velocityTracker.addMovement(motionEvent);
        }
        if (motionEvent != null && motionEvent.getAction() == 0 && !this.U && !this.V) {
            this.T = motionEvent.getPointerId(0);
            this.V = true;
            this.W = (int) motionEvent.getX();
            this.a0 = (int) motionEvent.getY();
            this.b0.clear();
        } else if (motionEvent != null && motionEvent.getAction() == 2 && motionEvent.getPointerId(0) == this.T) {
            int x = (int) (motionEvent.getX() - this.W);
            int abs = Math.abs(((int) motionEvent.getY()) - this.a0);
            if (this.U && (!hg8Var.w ? x < 0 : x > 0)) {
                if (x < 0) {
                    z3 = true;
                } else {
                    z3 = false;
                }
                if (!S(motionEvent, z3)) {
                    this.V = true;
                    this.U = false;
                    gg8VarArr[0].setTranslationX(0.0f);
                    gg8 gg8Var5 = gg8VarArr[1];
                    if (hg8Var.w) {
                        i = gg8VarArr[0].getMeasuredWidth();
                    } else {
                        i = -gg8VarArr[0].getMeasuredWidth();
                    }
                    gg8Var5.setTranslationX(i);
                    hg8Var.h.i(0.0f, gg8VarArr[1].e);
                }
            }
            if (this.V && !this.U) {
                if (Math.abs(x) >= ul.b1(true, 0.3f) && Math.abs(x) > abs) {
                    if (x < 0) {
                        z4 = true;
                    }
                    S(motionEvent, z4);
                }
            } else if (this.U) {
                gg8VarArr[0].setTranslationX(x);
                if (hg8Var.w) {
                    gg8VarArr[1].setTranslationX(gg8VarArr[0].getMeasuredWidth() + x);
                } else {
                    gg8VarArr[1].setTranslationX(x - gg8VarArr[0].getMeasuredWidth());
                }
                hg8Var.h.i(Math.abs(x) / gg8VarArr[0].getMeasuredWidth(), gg8VarArr[1].e);
            }
        } else if (motionEvent == null || (motionEvent.getPointerId(0) == this.T && (motionEvent.getAction() == 3 || motionEvent.getAction() == 1 || motionEvent.getAction() == 6))) {
            this.b0.computeCurrentVelocity(1000, hg8Var.y);
            if (motionEvent != null && motionEvent.getAction() != 3) {
                f = this.b0.getXVelocity();
                f2 = this.b0.getYVelocity();
                if (!this.U && Math.abs(f) >= 3000.0f && Math.abs(f) > Math.abs(f2)) {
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
            if (this.U) {
                float x2 = gg8VarArr[0].getX();
                hg8Var.r = new AnimatorSet();
                if (Math.abs(x2) < gg8VarArr[0].getMeasuredWidth() / 3.0f && (Math.abs(f) < 3500.0f || Math.abs(f) < Math.abs(f2))) {
                    z = true;
                } else {
                    z = false;
                }
                hg8Var.x = z;
                Property property = View.TRANSLATION_X;
                if (z) {
                    measuredWidth = Math.abs(x2);
                    boolean z5 = hg8Var.w;
                    AnimatorSet animatorSet = hg8Var.r;
                    if (z5) {
                        animatorSet.playTogether(ObjectAnimator.ofFloat(gg8VarArr[0], property, 0.0f), ObjectAnimator.ofFloat(gg8VarArr[1], property, gg8Var4.getMeasuredWidth()));
                    } else {
                        animatorSet.playTogether(ObjectAnimator.ofFloat(gg8VarArr[0], property, 0.0f), ObjectAnimator.ofFloat(gg8VarArr[1], property, -gg8Var3.getMeasuredWidth()));
                    }
                } else {
                    measuredWidth = gg8VarArr[0].getMeasuredWidth() - Math.abs(x2);
                    boolean z6 = hg8Var.w;
                    AnimatorSet animatorSet2 = hg8Var.r;
                    if (z6) {
                        animatorSet2.playTogether(ObjectAnimator.ofFloat(gg8VarArr[0], property, -gg8Var2.getMeasuredWidth()), ObjectAnimator.ofFloat(gg8VarArr[1], property, 0.0f));
                    } else {
                        animatorSet2.playTogether(ObjectAnimator.ofFloat(gg8VarArr[0], property, gg8Var.getMeasuredWidth()), ObjectAnimator.ofFloat(gg8VarArr[1], property, 0.0f));
                    }
                }
                hg8Var.r.setInterpolator(hg8.E);
                int measuredWidth3 = getMeasuredWidth();
                float f3 = measuredWidth3 / 2;
                float J = (ul.J(Math.min(1.0f, (measuredWidth * 1.0f) / measuredWidth3)) * f3) + f3;
                float abs2 = Math.abs(f);
                if (abs2 > 0.0f) {
                    measuredWidth2 = Math.round(Math.abs(J / abs2) * 1000.0f) << 2;
                } else {
                    measuredWidth2 = (int) (((measuredWidth / getMeasuredWidth()) + 1.0f) * 100.0f);
                }
                hg8Var.r.setDuration(Math.max(150, Math.min(measuredWidth2, 600)));
                hg8Var.r.addListener(new m58(this, (byte) 8));
                hg8Var.r.start();
                hg8Var.s = true;
                this.U = false;
            } else {
                this.V = false;
                aVar = ((e) hg8Var).actionBar;
                aVar.setEnabled(true);
                hg8Var.h.setEnabled(true);
            }
            VelocityTracker velocityTracker2 = this.b0;
            if (velocityTracker2 != null) {
                velocityTracker2.recycle();
                this.b0 = null;
            }
        }
        return this.U;
    }

    @Override
    public final void requestLayout() {
        if (this.c0) {
            return;
        }
        super.requestLayout();
    }
}
