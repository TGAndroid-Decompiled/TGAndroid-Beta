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
public final class ih3 extends FrameLayout {
    public int a;
    public boolean b;
    public boolean c;
    public int d;
    public int e;
    public VelocityTracker f;
    public boolean h;
    public final kh3 n;

    public ih3(kh3 kh3Var, Context context) {
        super(context);
        this.n = kh3Var;
    }

    public final boolean a() {
        throw new UnsupportedOperationException("Method not decompiled: defpackage.ih3.a():boolean");
    }

    public final boolean b(MotionEvent motionEvent, boolean z) {
        int i;
        a aVar;
        kh3 kh3Var = this.n;
        jh3[] jh3VarArr = kh3Var.f;
        ScrollSlidingTextTabStrip scrollSlidingTextTabStrip = kh3Var.e;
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
        aVar = ((e) kh3Var).actionBar;
        aVar.setEnabled(false);
        kh3Var.e.setEnabled(false);
        jh3 jh3Var = jh3VarArr[1];
        jh3Var.f = i3;
        jh3Var.setVisibility(0);
        kh3Var.r = z;
        kh3Var.r0(true);
        if (z) {
            jh3VarArr[1].setTranslationX(jh3VarArr[0].getMeasuredWidth());
            return true;
        }
        jh3VarArr[1].setTranslationX(-jh3VarArr[0].getMeasuredWidth());
        return true;
    }

    @Override
    public final void dispatchDraw(Canvas canvas) {
        qm5 qm5Var;
        qm5 qm5Var2;
        a aVar;
        a aVar2;
        super.dispatchDraw(canvas);
        kh3 kh3Var = this.n;
        qm5Var = ((e) kh3Var).parentLayout;
        if (qm5Var != null) {
            qm5Var2 = ((e) kh3Var).parentLayout;
            aVar = ((e) kh3Var).actionBar;
            int measuredHeight = aVar.getMeasuredHeight();
            aVar2 = ((e) kh3Var).actionBar;
            ((ActionBarLayout) qm5Var2).o(canvas, measuredHeight + ((int) aVar2.getTranslationY()));
        }
    }

    @Override
    public final void onDraw(Canvas canvas) {
        a aVar;
        a aVar2;
        kh3 kh3Var = this.n;
        Paint paint = kh3Var.d;
        paint.setColor(brb.w0(null, brb.d6, false));
        aVar = ((e) kh3Var).actionBar;
        aVar2 = ((e) kh3Var).actionBar;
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
        kh3 kh3Var = this.n;
        jh3[] jh3VarArr = kh3Var.f;
        aVar = ((e) kh3Var).actionBar;
        measureChildWithMargins(aVar, i, 0, i2, 0);
        aVar2 = ((e) kh3Var).actionBar;
        int measuredHeight = aVar2.getMeasuredHeight();
        this.h = true;
        for (int i3 = 0; i3 < jh3VarArr.length; i3++) {
            jh3 jh3Var = jh3VarArr[i3];
            if (jh3Var != null) {
                u99 u99Var = jh3Var.d;
                if (u99Var != null) {
                    u99Var.setPadding(0, measuredHeight, 0, 0);
                }
                az9 az9Var = jh3VarArr[i3].e;
                if (az9Var != null) {
                    az9Var.setPadding(0, measuredHeight, 0, 0);
                }
            }
        }
        this.h = false;
        int childCount = getChildCount();
        for (int i4 = 0; i4 < childCount; i4++) {
            View childAt = getChildAt(i4);
            if (childAt != null && childAt.getVisibility() != 8) {
                aVar3 = ((e) kh3Var).actionBar;
                if (childAt != aVar3) {
                    measureChildWithMargins(childAt, i, 0, i2, 0);
                }
            }
        }
    }

    @Override
    public final boolean onTouchEvent(MotionEvent motionEvent) {
        qm5 qm5Var;
        float f;
        float f2;
        a aVar;
        boolean z;
        float measuredWidth;
        jh3 jh3Var;
        jh3 jh3Var2;
        int measuredWidth2;
        jh3 jh3Var3;
        jh3 jh3Var4;
        boolean z2;
        boolean z3;
        int i;
        kh3 kh3Var = this.n;
        jh3[] jh3VarArr = kh3Var.f;
        qm5Var = ((e) kh3Var).parentLayout;
        boolean z4 = false;
        if (((ActionBarLayout) qm5Var).h() || a()) {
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
            if (this.b && (!kh3Var.r ? x < 0 : x > 0)) {
                if (x < 0) {
                    z3 = true;
                } else {
                    z3 = false;
                }
                if (!b(motionEvent, z3)) {
                    this.c = true;
                    this.b = false;
                    jh3VarArr[0].setTranslationX(0.0f);
                    jh3 jh3Var5 = jh3VarArr[1];
                    if (kh3Var.r) {
                        i = jh3VarArr[0].getMeasuredWidth();
                    } else {
                        i = -jh3VarArr[0].getMeasuredWidth();
                    }
                    jh3Var5.setTranslationX(i);
                    kh3Var.e.i(0.0f, jh3VarArr[1].f);
                }
            }
            if (this.c && !this.b) {
                if (Math.abs(x) >= hm.Z0(true, 0.3f) && Math.abs(x) > abs) {
                    if (x < 0) {
                        z4 = true;
                    }
                    b(motionEvent, z4);
                }
            } else if (this.b) {
                jh3VarArr[0].setTranslationX(x);
                if (kh3Var.r) {
                    jh3VarArr[1].setTranslationX(jh3VarArr[0].getMeasuredWidth() + x);
                } else {
                    jh3VarArr[1].setTranslationX(x - jh3VarArr[0].getMeasuredWidth());
                }
                kh3Var.e.i(Math.abs(x) / jh3VarArr[0].getMeasuredWidth(), jh3VarArr[1].f);
            }
        } else if (motionEvent == null || (motionEvent.getPointerId(0) == this.a && (motionEvent.getAction() == 3 || motionEvent.getAction() == 1 || motionEvent.getAction() == 6))) {
            this.f.computeCurrentVelocity(1000, kh3Var.w);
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
                float x2 = jh3VarArr[0].getX();
                kh3Var.h = new AnimatorSet();
                if (Math.abs(x2) < jh3VarArr[0].getMeasuredWidth() / 3.0f && (Math.abs(f) < 3500.0f || Math.abs(f) < Math.abs(f2))) {
                    z = true;
                } else {
                    z = false;
                }
                kh3Var.s = z;
                Property property = View.TRANSLATION_X;
                if (z) {
                    measuredWidth = Math.abs(x2);
                    boolean z5 = kh3Var.r;
                    AnimatorSet animatorSet = kh3Var.h;
                    if (z5) {
                        animatorSet.playTogether(ObjectAnimator.ofFloat(jh3VarArr[0], property, 0.0f), ObjectAnimator.ofFloat(jh3VarArr[1], property, jh3Var4.getMeasuredWidth()));
                    } else {
                        animatorSet.playTogether(ObjectAnimator.ofFloat(jh3VarArr[0], property, 0.0f), ObjectAnimator.ofFloat(jh3VarArr[1], property, -jh3Var3.getMeasuredWidth()));
                    }
                } else {
                    measuredWidth = jh3VarArr[0].getMeasuredWidth() - Math.abs(x2);
                    boolean z6 = kh3Var.r;
                    AnimatorSet animatorSet2 = kh3Var.h;
                    if (z6) {
                        animatorSet2.playTogether(ObjectAnimator.ofFloat(jh3VarArr[0], property, -jh3Var2.getMeasuredWidth()), ObjectAnimator.ofFloat(jh3VarArr[1], property, 0.0f));
                    } else {
                        animatorSet2.playTogether(ObjectAnimator.ofFloat(jh3VarArr[0], property, jh3Var.getMeasuredWidth()), ObjectAnimator.ofFloat(jh3VarArr[1], property, 0.0f));
                    }
                }
                kh3Var.h.setInterpolator(kh3.y);
                int measuredWidth3 = getMeasuredWidth();
                float f3 = measuredWidth3 / 2;
                float I = (hm.I(Math.min(1.0f, (measuredWidth * 1.0f) / measuredWidth3)) * f3) + f3;
                float abs2 = Math.abs(f);
                if (abs2 > 0.0f) {
                    measuredWidth2 = Math.round(Math.abs(I / abs2) * 1000.0f) << 2;
                } else {
                    measuredWidth2 = (int) (((measuredWidth / getMeasuredWidth()) + 1.0f) * 100.0f);
                }
                kh3Var.h.setDuration(Math.max(150, Math.min(measuredWidth2, 600)));
                kh3Var.h.addListener(new wh2(this, (byte) 7));
                kh3Var.h.start();
                kh3Var.n = true;
                this.b = false;
            } else {
                this.c = false;
                aVar = ((e) kh3Var).actionBar;
                aVar.setEnabled(true);
                kh3Var.e.setEnabled(true);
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
