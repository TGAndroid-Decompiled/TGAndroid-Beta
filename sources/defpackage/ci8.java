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
public final class ci8 extends jwa {
    public int U;
    public boolean V;
    public boolean W;
    public int a0;
    public int b0;
    public VelocityTracker c0;
    public boolean d0;
    public final ei8 e0;

    public ci8(ei8 ei8Var, Context context) {
        super(context, null);
        this.e0 = ei8Var;
    }

    public final boolean R() {
        throw new UnsupportedOperationException("Method not decompiled: defpackage.ci8.R():boolean");
    }

    public final boolean S(MotionEvent motionEvent, boolean z) {
        int i;
        a aVar;
        ei8 ei8Var = this.e0;
        di8[] di8VarArr = ei8Var.n;
        ScrollSlidingTextTabStrip scrollSlidingTextTabStrip = ei8Var.h;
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
        aVar = ((e) ei8Var).actionBar;
        aVar.setEnabled(false);
        ei8Var.h.setEnabled(false);
        di8 di8Var = di8VarArr[1];
        di8Var.e = i3;
        di8Var.setVisibility(0);
        ei8Var.w = z;
        ei8Var.p0(true);
        if (z) {
            di8VarArr[1].setTranslationX(di8VarArr[0].getMeasuredWidth());
            return true;
        }
        di8VarArr[1].setTranslationX(-di8VarArr[0].getMeasuredWidth());
        return true;
    }

    @Override
    public final void dispatchDraw(Canvas canvas) {
        a aVar;
        a aVar2;
        super.dispatchDraw(canvas);
        ei8 ei8Var = this.e0;
        aVar = ((e) ei8Var).actionBar;
        int measuredHeight = aVar.getMeasuredHeight();
        aVar2 = ((e) ei8Var).actionBar;
        float translationY = measuredHeight + ((int) aVar2.getTranslationY());
        canvas.drawLine(0.0f, translationY, getWidth(), translationY, vxb.h0);
    }

    @Override
    public final void onDraw(Canvas canvas) {
        a aVar;
        a aVar2;
        ei8 ei8Var = this.e0;
        Paint paint = ei8Var.f;
        paint.setColor(vxb.v0(null, vxb.U6, false));
        aVar = ((e) ei8Var).actionBar;
        aVar2 = ((e) ei8Var).actionBar;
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
        throw new UnsupportedOperationException("Method not decompiled: defpackage.ci8.onLayout(boolean, int, int, int, int):void");
    }

    @Override
    public final void onMeasure(int r15, int r16) {
        throw new UnsupportedOperationException("Method not decompiled: defpackage.ci8.onMeasure(int, int):void");
    }

    @Override
    public final boolean onTouchEvent(MotionEvent motionEvent) {
        dr5 dr5Var;
        float f;
        float f2;
        a aVar;
        boolean z;
        float measuredWidth;
        di8 di8Var;
        di8 di8Var2;
        int measuredWidth2;
        di8 di8Var3;
        di8 di8Var4;
        boolean z2;
        boolean z3;
        int i;
        ei8 ei8Var = this.e0;
        di8[] di8VarArr = ei8Var.n;
        dr5Var = ((e) ei8Var).parentLayout;
        boolean z4 = false;
        if (((ActionBarLayout) dr5Var).h() || R()) {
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
            if (this.V && (!ei8Var.w ? x < 0 : x > 0)) {
                if (x < 0) {
                    z3 = true;
                } else {
                    z3 = false;
                }
                if (!S(motionEvent, z3)) {
                    this.W = true;
                    this.V = false;
                    di8VarArr[0].setTranslationX(0.0f);
                    di8 di8Var5 = di8VarArr[1];
                    if (ei8Var.w) {
                        i = di8VarArr[0].getMeasuredWidth();
                    } else {
                        i = -di8VarArr[0].getMeasuredWidth();
                    }
                    di8Var5.setTranslationX(i);
                    ei8Var.h.j(0.0f, di8VarArr[1].e);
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
                di8VarArr[0].setTranslationX(x);
                if (ei8Var.w) {
                    di8VarArr[1].setTranslationX(di8VarArr[0].getMeasuredWidth() + x);
                } else {
                    di8VarArr[1].setTranslationX(x - di8VarArr[0].getMeasuredWidth());
                }
                ei8Var.h.j(Math.abs(x) / di8VarArr[0].getMeasuredWidth(), di8VarArr[1].e);
            }
        } else if (motionEvent == null || (motionEvent.getPointerId(0) == this.U && (motionEvent.getAction() == 3 || motionEvent.getAction() == 1 || motionEvent.getAction() == 6))) {
            this.c0.computeCurrentVelocity(1000, ei8Var.y);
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
                float x2 = di8VarArr[0].getX();
                ei8Var.r = new AnimatorSet();
                if (Math.abs(x2) < di8VarArr[0].getMeasuredWidth() / 3.0f && (Math.abs(f) < 3500.0f || Math.abs(f) < Math.abs(f2))) {
                    z = true;
                } else {
                    z = false;
                }
                ei8Var.x = z;
                Property property = View.TRANSLATION_X;
                if (z) {
                    measuredWidth = Math.abs(x2);
                    boolean z5 = ei8Var.w;
                    AnimatorSet animatorSet = ei8Var.r;
                    if (z5) {
                        animatorSet.playTogether(ObjectAnimator.ofFloat(di8VarArr[0], property, 0.0f), ObjectAnimator.ofFloat(di8VarArr[1], property, di8Var4.getMeasuredWidth()));
                    } else {
                        animatorSet.playTogether(ObjectAnimator.ofFloat(di8VarArr[0], property, 0.0f), ObjectAnimator.ofFloat(di8VarArr[1], property, -di8Var3.getMeasuredWidth()));
                    }
                } else {
                    measuredWidth = di8VarArr[0].getMeasuredWidth() - Math.abs(x2);
                    boolean z6 = ei8Var.w;
                    AnimatorSet animatorSet2 = ei8Var.r;
                    if (z6) {
                        animatorSet2.playTogether(ObjectAnimator.ofFloat(di8VarArr[0], property, -di8Var2.getMeasuredWidth()), ObjectAnimator.ofFloat(di8VarArr[1], property, 0.0f));
                    } else {
                        animatorSet2.playTogether(ObjectAnimator.ofFloat(di8VarArr[0], property, di8Var.getMeasuredWidth()), ObjectAnimator.ofFloat(di8VarArr[1], property, 0.0f));
                    }
                }
                ei8Var.r.setInterpolator(ei8.E);
                int measuredWidth3 = getMeasuredWidth();
                float f3 = measuredWidth3 / 2;
                float J = (bm.J(Math.min(1.0f, (measuredWidth * 1.0f) / measuredWidth3)) * f3) + f3;
                float abs2 = Math.abs(f);
                if (abs2 > 0.0f) {
                    measuredWidth2 = Math.round(Math.abs(J / abs2) * 1000.0f) << 2;
                } else {
                    measuredWidth2 = (int) (((measuredWidth / getMeasuredWidth()) + 1.0f) * 100.0f);
                }
                ei8Var.r.setDuration(Math.max(150, Math.min(measuredWidth2, 600)));
                ei8Var.r.addListener(new x38(this, (byte) 11));
                ei8Var.r.start();
                ei8Var.s = true;
                this.V = false;
            } else {
                this.W = false;
                aVar = ((e) ei8Var).actionBar;
                aVar.setEnabled(true);
                ei8Var.h.setEnabled(true);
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
