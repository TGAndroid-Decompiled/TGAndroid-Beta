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
public final class hq8 extends b6b {
    public int a0;
    public boolean b0;
    public boolean c0;
    public int d0;
    public int e0;
    public VelocityTracker f0;
    public boolean g0;
    public final jq8 h0;

    public hq8(jq8 jq8Var, Context context) {
        super(context, null);
        this.h0 = jq8Var;
    }

    public final boolean R() {
        throw new UnsupportedOperationException("Method not decompiled: defpackage.hq8.R():boolean");
    }

    public final boolean S(MotionEvent motionEvent, boolean z) {
        int i;
        a aVar;
        jq8 jq8Var = this.h0;
        iq8[] iq8VarArr = jq8Var.n;
        ScrollSlidingTextTabStrip scrollSlidingTextTabStrip = jq8Var.h;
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
        aVar = ((e) jq8Var).actionBar;
        aVar.setEnabled(false);
        jq8Var.h.setEnabled(false);
        iq8 iq8Var = iq8VarArr[1];
        iq8Var.e = i3;
        iq8Var.setVisibility(0);
        jq8Var.w = z;
        jq8Var.w0(true);
        if (z) {
            iq8VarArr[1].setTranslationX(iq8VarArr[0].getMeasuredWidth());
            return true;
        }
        iq8VarArr[1].setTranslationX(-iq8VarArr[0].getMeasuredWidth());
        return true;
    }

    @Override
    public final void dispatchDraw(Canvas canvas) {
        a aVar;
        a aVar2;
        super.dispatchDraw(canvas);
        jq8 jq8Var = this.h0;
        aVar = ((e) jq8Var).actionBar;
        int measuredHeight = aVar.getMeasuredHeight();
        aVar2 = ((e) jq8Var).actionBar;
        float translationY = measuredHeight + ((int) aVar2.getTranslationY());
        canvas.drawLine(0.0f, translationY, getWidth(), translationY, ord.h0);
    }

    @Override
    public final void onDraw(Canvas canvas) {
        a aVar;
        a aVar2;
        jq8 jq8Var = this.h0;
        Paint paint = jq8Var.f;
        paint.setColor(ord.v0(null, ord.U6, false));
        aVar = ((e) jq8Var).actionBar;
        aVar2 = ((e) jq8Var).actionBar;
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
        throw new UnsupportedOperationException("Method not decompiled: defpackage.hq8.onLayout(boolean, int, int, int, int):void");
    }

    @Override
    public final void onMeasure(int r15, int r16) {
        throw new UnsupportedOperationException("Method not decompiled: defpackage.hq8.onMeasure(int, int):void");
    }

    @Override
    public final boolean onTouchEvent(MotionEvent motionEvent) {
        yw5 yw5Var;
        float f;
        float f2;
        a aVar;
        boolean z;
        float measuredWidth;
        iq8 iq8Var;
        iq8 iq8Var2;
        int measuredWidth2;
        iq8 iq8Var3;
        iq8 iq8Var4;
        boolean z2;
        boolean z3;
        int i;
        jq8 jq8Var = this.h0;
        iq8[] iq8VarArr = jq8Var.n;
        yw5Var = ((e) jq8Var).parentLayout;
        boolean z4 = false;
        if (((ActionBarLayout) yw5Var).i() || R()) {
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
            if (this.b0 && (!jq8Var.w ? x < 0 : x > 0)) {
                if (x < 0) {
                    z3 = true;
                } else {
                    z3 = false;
                }
                if (!S(motionEvent, z3)) {
                    this.c0 = true;
                    this.b0 = false;
                    iq8VarArr[0].setTranslationX(0.0f);
                    iq8 iq8Var5 = iq8VarArr[1];
                    if (jq8Var.w) {
                        i = iq8VarArr[0].getMeasuredWidth();
                    } else {
                        i = -iq8VarArr[0].getMeasuredWidth();
                    }
                    iq8Var5.setTranslationX(i);
                    jq8Var.h.j(0.0f, iq8VarArr[1].e);
                }
            }
            if (this.c0 && !this.b0) {
                if (Math.abs(x) >= an.d1(true, 0.3f) && Math.abs(x) > abs) {
                    if (x < 0) {
                        z4 = true;
                    }
                    S(motionEvent, z4);
                }
            } else if (this.b0) {
                iq8VarArr[0].setTranslationX(x);
                if (jq8Var.w) {
                    iq8VarArr[1].setTranslationX(iq8VarArr[0].getMeasuredWidth() + x);
                } else {
                    iq8VarArr[1].setTranslationX(x - iq8VarArr[0].getMeasuredWidth());
                }
                jq8Var.h.j(Math.abs(x) / iq8VarArr[0].getMeasuredWidth(), iq8VarArr[1].e);
            }
        } else if (motionEvent == null || (motionEvent.getPointerId(0) == this.a0 && (motionEvent.getAction() == 3 || motionEvent.getAction() == 1 || motionEvent.getAction() == 6))) {
            this.f0.computeCurrentVelocity(1000, jq8Var.y);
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
                float x2 = iq8VarArr[0].getX();
                jq8Var.r = new AnimatorSet();
                if (Math.abs(x2) < iq8VarArr[0].getMeasuredWidth() / 3.0f && (Math.abs(f) < 3500.0f || Math.abs(f) < Math.abs(f2))) {
                    z = true;
                } else {
                    z = false;
                }
                jq8Var.x = z;
                Property property = View.TRANSLATION_X;
                if (z) {
                    measuredWidth = Math.abs(x2);
                    boolean z5 = jq8Var.w;
                    AnimatorSet animatorSet = jq8Var.r;
                    if (z5) {
                        animatorSet.playTogether(ObjectAnimator.ofFloat(iq8VarArr[0], property, 0.0f), ObjectAnimator.ofFloat(iq8VarArr[1], property, iq8Var4.getMeasuredWidth()));
                    } else {
                        animatorSet.playTogether(ObjectAnimator.ofFloat(iq8VarArr[0], property, 0.0f), ObjectAnimator.ofFloat(iq8VarArr[1], property, -iq8Var3.getMeasuredWidth()));
                    }
                } else {
                    measuredWidth = iq8VarArr[0].getMeasuredWidth() - Math.abs(x2);
                    boolean z6 = jq8Var.w;
                    AnimatorSet animatorSet2 = jq8Var.r;
                    if (z6) {
                        animatorSet2.playTogether(ObjectAnimator.ofFloat(iq8VarArr[0], property, -iq8Var2.getMeasuredWidth()), ObjectAnimator.ofFloat(iq8VarArr[1], property, 0.0f));
                    } else {
                        animatorSet2.playTogether(ObjectAnimator.ofFloat(iq8VarArr[0], property, iq8Var.getMeasuredWidth()), ObjectAnimator.ofFloat(iq8VarArr[1], property, 0.0f));
                    }
                }
                jq8Var.r.setInterpolator(jq8.H);
                int measuredWidth3 = getMeasuredWidth();
                float f3 = measuredWidth3 / 2;
                float J = (an.J(Math.min(1.0f, (measuredWidth * 1.0f) / measuredWidth3)) * f3) + f3;
                float abs2 = Math.abs(f);
                if (abs2 > 0.0f) {
                    measuredWidth2 = Math.round(Math.abs(J / abs2) * 1000.0f) << 2;
                } else {
                    measuredWidth2 = (int) (((measuredWidth / getMeasuredWidth()) + 1.0f) * 100.0f);
                }
                jq8Var.r.setDuration(Math.max(150, Math.min(measuredWidth2, 600)));
                jq8Var.r.addListener(new j58(this, (byte) 13));
                jq8Var.r.start();
                jq8Var.s = true;
                this.b0 = false;
            } else {
                this.c0 = false;
                aVar = ((e) jq8Var).actionBar;
                aVar.setEnabled(true);
                jq8Var.h.setEnabled(true);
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
