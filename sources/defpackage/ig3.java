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
import android.widget.FrameLayout;
import org.telegram.ui.ActionBar.ActionBarLayout;
import org.telegram.ui.ActionBar.a;
import org.telegram.ui.ActionBar.e;
import org.telegram.ui.Components.ScrollSlidingTextTabStrip;
public final class ig3 extends FrameLayout {
    public int a;
    public boolean b;
    public boolean c;
    public int d;
    public int e;
    public VelocityTracker f;
    public boolean h;
    public final kg3 n;

    public ig3(kg3 kg3Var, Context context) {
        super(context);
        this.n = kg3Var;
    }

    public final boolean a() {
        throw new UnsupportedOperationException("Method not decompiled: defpackage.ig3.a():boolean");
    }

    public final boolean b(MotionEvent motionEvent, boolean z) {
        int i;
        a aVar;
        kg3 kg3Var = this.n;
        jg3[] jg3VarArr = kg3Var.f;
        ScrollSlidingTextTabStrip scrollSlidingTextTabStrip = kg3Var.e;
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
        this.c = false;
        this.b = true;
        this.d = (int) motionEvent.getX();
        aVar = ((e) kg3Var).actionBar;
        aVar.setEnabled(false);
        kg3Var.e.setEnabled(false);
        jg3 jg3Var = jg3VarArr[1];
        jg3Var.f = i3;
        jg3Var.setVisibility(0);
        kg3Var.r = z;
        kg3Var.p0(true);
        if (z) {
            jg3VarArr[1].setTranslationX(jg3VarArr[0].getMeasuredWidth());
            return true;
        }
        jg3VarArr[1].setTranslationX(-jg3VarArr[0].getMeasuredWidth());
        return true;
    }

    @Override
    public final void dispatchDraw(Canvas canvas) {
        vl5 vl5Var;
        vl5 vl5Var2;
        a aVar;
        a aVar2;
        super.dispatchDraw(canvas);
        kg3 kg3Var = this.n;
        vl5Var = ((e) kg3Var).parentLayout;
        if (vl5Var != null) {
            vl5Var2 = ((e) kg3Var).parentLayout;
            aVar = ((e) kg3Var).actionBar;
            int measuredHeight = aVar.getMeasuredHeight();
            aVar2 = ((e) kg3Var).actionBar;
            ((ActionBarLayout) vl5Var2).o(canvas, measuredHeight + ((int) aVar2.getTranslationY()));
        }
    }

    @Override
    public final void onDraw(Canvas canvas) {
        a aVar;
        a aVar2;
        kg3 kg3Var = this.n;
        Paint paint = kg3Var.d;
        paint.setColor(pqb.w0(null, pqb.d6, false));
        aVar = ((e) kg3Var).actionBar;
        aVar2 = ((e) kg3Var).actionBar;
        canvas.drawRect(0.0f, aVar2.getTranslationY() + aVar.getMeasuredHeight(), getMeasuredWidth(), getMeasuredHeight(), paint);
    }

    @Override
    public final boolean onInterceptTouchEvent(MotionEvent motionEvent) {
        if (!a() && !this.n.e.I && !onTouchEvent(motionEvent)) {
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
        kg3 kg3Var = this.n;
        jg3[] jg3VarArr = kg3Var.f;
        aVar = ((e) kg3Var).actionBar;
        measureChildWithMargins(aVar, i, 0, i2, 0);
        aVar2 = ((e) kg3Var).actionBar;
        int measuredHeight = aVar2.getMeasuredHeight();
        this.h = true;
        for (int i3 = 0; i3 < jg3VarArr.length; i3++) {
            jg3 jg3Var = jg3VarArr[i3];
            if (jg3Var != null) {
                l99 l99Var = jg3Var.d;
                if (l99Var != null) {
                    l99Var.setPadding(0, measuredHeight, 0, 0);
                }
                ry9 ry9Var = jg3VarArr[i3].e;
                if (ry9Var != null) {
                    ry9Var.setPadding(0, measuredHeight, 0, 0);
                }
            }
        }
        this.h = false;
        int childCount = getChildCount();
        for (int i4 = 0; i4 < childCount; i4++) {
            View childAt = getChildAt(i4);
            if (childAt != null && childAt.getVisibility() != 8) {
                aVar3 = ((e) kg3Var).actionBar;
                if (childAt != aVar3) {
                    measureChildWithMargins(childAt, i, 0, i2, 0);
                }
            }
        }
    }

    @Override
    public final boolean onTouchEvent(MotionEvent motionEvent) {
        vl5 vl5Var;
        float f;
        float f2;
        a aVar;
        boolean z;
        float measuredWidth;
        jg3 jg3Var;
        jg3 jg3Var2;
        int measuredWidth2;
        jg3 jg3Var3;
        jg3 jg3Var4;
        boolean z2;
        boolean z3;
        int i;
        kg3 kg3Var = this.n;
        jg3[] jg3VarArr = kg3Var.f;
        vl5Var = ((e) kg3Var).parentLayout;
        boolean z4 = false;
        if (((ActionBarLayout) vl5Var).h() || a()) {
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
            if (this.b && (!kg3Var.r ? x < 0 : x > 0)) {
                if (x < 0) {
                    z3 = true;
                } else {
                    z3 = false;
                }
                if (!b(motionEvent, z3)) {
                    this.c = true;
                    this.b = false;
                    jg3VarArr[0].setTranslationX(0.0f);
                    jg3 jg3Var5 = jg3VarArr[1];
                    if (kg3Var.r) {
                        i = jg3VarArr[0].getMeasuredWidth();
                    } else {
                        i = -jg3VarArr[0].getMeasuredWidth();
                    }
                    jg3Var5.setTranslationX(i);
                    kg3Var.e.i(0.0f, jg3VarArr[1].f);
                }
            }
            if (this.c && !this.b) {
                if (Math.abs(x) >= gl.a1(true, 0.3f) && Math.abs(x) > abs) {
                    if (x < 0) {
                        z4 = true;
                    }
                    b(motionEvent, z4);
                }
            } else if (this.b) {
                jg3VarArr[0].setTranslationX(x);
                if (kg3Var.r) {
                    jg3VarArr[1].setTranslationX(jg3VarArr[0].getMeasuredWidth() + x);
                } else {
                    jg3VarArr[1].setTranslationX(x - jg3VarArr[0].getMeasuredWidth());
                }
                kg3Var.e.i(Math.abs(x) / jg3VarArr[0].getMeasuredWidth(), jg3VarArr[1].f);
            }
        } else if (motionEvent == null || (motionEvent.getPointerId(0) == this.a && (motionEvent.getAction() == 3 || motionEvent.getAction() == 1 || motionEvent.getAction() == 6))) {
            this.f.computeCurrentVelocity(1000, kg3Var.w);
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
                float x2 = jg3VarArr[0].getX();
                kg3Var.h = new AnimatorSet();
                if (Math.abs(x2) < jg3VarArr[0].getMeasuredWidth() / 3.0f && (Math.abs(f) < 3500.0f || Math.abs(f) < Math.abs(f2))) {
                    z = true;
                } else {
                    z = false;
                }
                kg3Var.s = z;
                Property property = View.TRANSLATION_X;
                if (z) {
                    measuredWidth = Math.abs(x2);
                    boolean z5 = kg3Var.r;
                    AnimatorSet animatorSet = kg3Var.h;
                    if (z5) {
                        animatorSet.playTogether(ObjectAnimator.ofFloat(jg3VarArr[0], property, 0.0f), ObjectAnimator.ofFloat(jg3VarArr[1], property, jg3Var4.getMeasuredWidth()));
                    } else {
                        animatorSet.playTogether(ObjectAnimator.ofFloat(jg3VarArr[0], property, 0.0f), ObjectAnimator.ofFloat(jg3VarArr[1], property, -jg3Var3.getMeasuredWidth()));
                    }
                } else {
                    measuredWidth = jg3VarArr[0].getMeasuredWidth() - Math.abs(x2);
                    boolean z6 = kg3Var.r;
                    AnimatorSet animatorSet2 = kg3Var.h;
                    if (z6) {
                        animatorSet2.playTogether(ObjectAnimator.ofFloat(jg3VarArr[0], property, -jg3Var2.getMeasuredWidth()), ObjectAnimator.ofFloat(jg3VarArr[1], property, 0.0f));
                    } else {
                        animatorSet2.playTogether(ObjectAnimator.ofFloat(jg3VarArr[0], property, jg3Var.getMeasuredWidth()), ObjectAnimator.ofFloat(jg3VarArr[1], property, 0.0f));
                    }
                }
                kg3Var.h.setInterpolator(kg3.y);
                int measuredWidth3 = getMeasuredWidth();
                float f3 = measuredWidth3 / 2;
                float J = (gl.J(Math.min(1.0f, (measuredWidth * 1.0f) / measuredWidth3)) * f3) + f3;
                float abs2 = Math.abs(f);
                if (abs2 > 0.0f) {
                    measuredWidth2 = Math.round(Math.abs(J / abs2) * 1000.0f) << 2;
                } else {
                    measuredWidth2 = (int) (((measuredWidth / getMeasuredWidth()) + 1.0f) * 100.0f);
                }
                kg3Var.h.setDuration(Math.max(150, Math.min(measuredWidth2, 600)));
                kg3Var.h.addListener(new ln2(this, (byte) 5));
                kg3Var.h.start();
                kg3Var.n = true;
                this.b = false;
            } else {
                this.c = false;
                aVar = ((e) kg3Var).actionBar;
                aVar.setEnabled(true);
                kg3Var.e.setEnabled(true);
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
