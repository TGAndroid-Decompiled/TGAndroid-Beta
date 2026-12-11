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
public final class bh8 extends bva {
    public int T;
    public boolean U;
    public boolean V;
    public int W;
    public int a0;
    public VelocityTracker b0;
    public boolean c0;
    public final dh8 d0;

    public bh8(dh8 dh8Var, Context context) {
        super(context, null);
        this.d0 = dh8Var;
    }

    public final boolean R() {
        throw new UnsupportedOperationException("Method not decompiled: defpackage.bh8.R():boolean");
    }

    public final boolean S(MotionEvent motionEvent, boolean z) {
        int i;
        a aVar;
        dh8 dh8Var = this.d0;
        ch8[] ch8VarArr = dh8Var.n;
        ScrollSlidingTextTabStrip scrollSlidingTextTabStrip = dh8Var.h;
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
        aVar = ((e) dh8Var).actionBar;
        aVar.setEnabled(false);
        dh8Var.h.setEnabled(false);
        ch8 ch8Var = ch8VarArr[1];
        ch8Var.e = i3;
        ch8Var.setVisibility(0);
        dh8Var.w = z;
        dh8Var.p0(true);
        if (z) {
            ch8VarArr[1].setTranslationX(ch8VarArr[0].getMeasuredWidth());
            return true;
        }
        ch8VarArr[1].setTranslationX(-ch8VarArr[0].getMeasuredWidth());
        return true;
    }

    @Override
    public final void dispatchDraw(Canvas canvas) {
        a aVar;
        a aVar2;
        super.dispatchDraw(canvas);
        dh8 dh8Var = this.d0;
        aVar = ((e) dh8Var).actionBar;
        int measuredHeight = aVar.getMeasuredHeight();
        aVar2 = ((e) dh8Var).actionBar;
        float translationY = measuredHeight + ((int) aVar2.getTranslationY());
        canvas.drawLine(0.0f, translationY, getWidth(), translationY, jwb.j0);
    }

    @Override
    public final void onDraw(Canvas canvas) {
        a aVar;
        a aVar2;
        dh8 dh8Var = this.d0;
        Paint paint = dh8Var.f;
        paint.setColor(jwb.x0(null, jwb.a7, false));
        aVar = ((e) dh8Var).actionBar;
        aVar2 = ((e) dh8Var).actionBar;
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
        throw new UnsupportedOperationException("Method not decompiled: defpackage.bh8.onLayout(boolean, int, int, int, int):void");
    }

    @Override
    public final void onMeasure(int r15, int r16) {
        throw new UnsupportedOperationException("Method not decompiled: defpackage.bh8.onMeasure(int, int):void");
    }

    @Override
    public final boolean onTouchEvent(MotionEvent motionEvent) {
        iq5 iq5Var;
        float f;
        float f2;
        a aVar;
        boolean z;
        float measuredWidth;
        ch8 ch8Var;
        ch8 ch8Var2;
        int measuredWidth2;
        ch8 ch8Var3;
        ch8 ch8Var4;
        boolean z2;
        boolean z3;
        int i;
        dh8 dh8Var = this.d0;
        ch8[] ch8VarArr = dh8Var.n;
        iq5Var = ((e) dh8Var).parentLayout;
        boolean z4 = false;
        if (((ActionBarLayout) iq5Var).h() || R()) {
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
            if (this.U && (!dh8Var.w ? x < 0 : x > 0)) {
                if (x < 0) {
                    z3 = true;
                } else {
                    z3 = false;
                }
                if (!S(motionEvent, z3)) {
                    this.V = true;
                    this.U = false;
                    ch8VarArr[0].setTranslationX(0.0f);
                    ch8 ch8Var5 = ch8VarArr[1];
                    if (dh8Var.w) {
                        i = ch8VarArr[0].getMeasuredWidth();
                    } else {
                        i = -ch8VarArr[0].getMeasuredWidth();
                    }
                    ch8Var5.setTranslationX(i);
                    dh8Var.h.j(0.0f, ch8VarArr[1].e);
                }
            }
            if (this.V && !this.U) {
                if (Math.abs(x) >= am.c1(true, 0.3f) && Math.abs(x) > abs) {
                    if (x < 0) {
                        z4 = true;
                    }
                    S(motionEvent, z4);
                }
            } else if (this.U) {
                ch8VarArr[0].setTranslationX(x);
                if (dh8Var.w) {
                    ch8VarArr[1].setTranslationX(ch8VarArr[0].getMeasuredWidth() + x);
                } else {
                    ch8VarArr[1].setTranslationX(x - ch8VarArr[0].getMeasuredWidth());
                }
                dh8Var.h.j(Math.abs(x) / ch8VarArr[0].getMeasuredWidth(), ch8VarArr[1].e);
            }
        } else if (motionEvent == null || (motionEvent.getPointerId(0) == this.T && (motionEvent.getAction() == 3 || motionEvent.getAction() == 1 || motionEvent.getAction() == 6))) {
            this.b0.computeCurrentVelocity(1000, dh8Var.y);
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
                float x2 = ch8VarArr[0].getX();
                dh8Var.r = new AnimatorSet();
                if (Math.abs(x2) < ch8VarArr[0].getMeasuredWidth() / 3.0f && (Math.abs(f) < 3500.0f || Math.abs(f) < Math.abs(f2))) {
                    z = true;
                } else {
                    z = false;
                }
                dh8Var.x = z;
                Property property = View.TRANSLATION_X;
                if (z) {
                    measuredWidth = Math.abs(x2);
                    boolean z5 = dh8Var.w;
                    AnimatorSet animatorSet = dh8Var.r;
                    if (z5) {
                        animatorSet.playTogether(ObjectAnimator.ofFloat(ch8VarArr[0], property, 0.0f), ObjectAnimator.ofFloat(ch8VarArr[1], property, ch8Var4.getMeasuredWidth()));
                    } else {
                        animatorSet.playTogether(ObjectAnimator.ofFloat(ch8VarArr[0], property, 0.0f), ObjectAnimator.ofFloat(ch8VarArr[1], property, -ch8Var3.getMeasuredWidth()));
                    }
                } else {
                    measuredWidth = ch8VarArr[0].getMeasuredWidth() - Math.abs(x2);
                    boolean z6 = dh8Var.w;
                    AnimatorSet animatorSet2 = dh8Var.r;
                    if (z6) {
                        animatorSet2.playTogether(ObjectAnimator.ofFloat(ch8VarArr[0], property, -ch8Var2.getMeasuredWidth()), ObjectAnimator.ofFloat(ch8VarArr[1], property, 0.0f));
                    } else {
                        animatorSet2.playTogether(ObjectAnimator.ofFloat(ch8VarArr[0], property, ch8Var.getMeasuredWidth()), ObjectAnimator.ofFloat(ch8VarArr[1], property, 0.0f));
                    }
                }
                dh8Var.r.setInterpolator(dh8.E);
                int measuredWidth3 = getMeasuredWidth();
                float f3 = measuredWidth3 / 2;
                float J = (am.J(Math.min(1.0f, (measuredWidth * 1.0f) / measuredWidth3)) * f3) + f3;
                float abs2 = Math.abs(f);
                if (abs2 > 0.0f) {
                    measuredWidth2 = Math.round(Math.abs(J / abs2) * 1000.0f) << 2;
                } else {
                    measuredWidth2 = (int) (((measuredWidth / getMeasuredWidth()) + 1.0f) * 100.0f);
                }
                dh8Var.r.setDuration(Math.max(150, Math.min(measuredWidth2, 600)));
                dh8Var.r.addListener(new j48(this, (byte) 10));
                dh8Var.r.start();
                dh8Var.s = true;
                this.U = false;
            } else {
                this.V = false;
                aVar = ((e) dh8Var).actionBar;
                aVar.setEnabled(true);
                dh8Var.h.setEnabled(true);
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
