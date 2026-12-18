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
import android.view.ViewGroup;
import android.widget.FrameLayout;
import org.telegram.ui.ActionBar.ActionBarLayout;
import org.telegram.ui.ActionBar.a;
import org.telegram.ui.ActionBar.e;
import org.telegram.ui.Components.ScrollSlidingTextTabStrip;
public final class jl3 extends FrameLayout {
    public int a;
    public boolean b;
    public boolean c;
    public int d;
    public int e;
    public VelocityTracker f;
    public boolean h;
    public final ll3 n;

    public jl3(ll3 ll3Var, Context context) {
        super(context);
        this.n = ll3Var;
    }

    public final boolean a() {
        throw new UnsupportedOperationException("Method not decompiled: defpackage.jl3.a():boolean");
    }

    public final boolean b(MotionEvent motionEvent, boolean z) {
        int i;
        a aVar;
        ll3 ll3Var = this.n;
        kl3[] kl3VarArr = ll3Var.f;
        ScrollSlidingTextTabStrip scrollSlidingTextTabStrip = ll3Var.e;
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
        this.c = false;
        this.b = true;
        this.d = (int) motionEvent.getX();
        aVar = ((e) ll3Var).actionBar;
        aVar.setEnabled(false);
        ll3Var.e.setEnabled(false);
        kl3 kl3Var = kl3VarArr[1];
        kl3Var.f = i3;
        kl3Var.setVisibility(0);
        ll3Var.r = z;
        ll3Var.y0(true);
        if (z) {
            kl3VarArr[1].setTranslationX(kl3VarArr[0].getMeasuredWidth());
            return true;
        }
        kl3VarArr[1].setTranslationX(-kl3VarArr[0].getMeasuredWidth());
        return true;
    }

    @Override
    public final void dispatchDraw(Canvas canvas) {
        aw5 aw5Var;
        aw5 aw5Var2;
        a aVar;
        a aVar2;
        super.dispatchDraw(canvas);
        ll3 ll3Var = this.n;
        aw5Var = ((e) ll3Var).parentLayout;
        if (aw5Var != null) {
            aw5Var2 = ((e) ll3Var).parentLayout;
            aVar = ((e) ll3Var).actionBar;
            int measuredHeight = aVar.getMeasuredHeight();
            aVar2 = ((e) ll3Var).actionBar;
            ((ActionBarLayout) aw5Var2).n(canvas, 255, measuredHeight + ((int) aVar2.getTranslationY()));
        }
    }

    @Override
    public final void onDraw(Canvas canvas) {
        a aVar;
        a aVar2;
        ll3 ll3Var = this.n;
        Paint paint = ll3Var.d;
        paint.setColor(j6c.v0(null, j6c.X5, false));
        aVar = ((e) ll3Var).actionBar;
        aVar2 = ((e) ll3Var).actionBar;
        canvas.drawRect(0.0f, aVar2.getTranslationY() + aVar.getMeasuredHeight(), getMeasuredWidth(), getMeasuredHeight(), paint);
    }

    @Override
    public final boolean onInterceptTouchEvent(MotionEvent motionEvent) {
        if (!a() && !this.n.e.L && !onTouchEvent(motionEvent)) {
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
        ll3 ll3Var = this.n;
        kl3[] kl3VarArr = ll3Var.f;
        aVar = ((e) ll3Var).actionBar;
        measureChildWithMargins(aVar, i, 0, i2, 0);
        aVar2 = ((e) ll3Var).actionBar;
        int measuredHeight = aVar2.getMeasuredHeight();
        this.h = true;
        for (int i3 = 0; i3 < kl3VarArr.length; i3++) {
            kl3 kl3Var = kl3VarArr[i3];
            if (kl3Var != null) {
                bn9 bn9Var = kl3Var.d;
                if (bn9Var != null) {
                    kl3VarArr[i3].d.setPadding(0, measuredHeight - ((ViewGroup.MarginLayoutParams) bn9Var.getLayoutParams()).topMargin, 0, 0);
                }
                mca mcaVar = kl3VarArr[i3].e;
                if (mcaVar != null) {
                    mcaVar.setPadding(0, measuredHeight, 0, 0);
                }
            }
        }
        bp3 bp3Var = ll3Var.a;
        bp3Var.t4 = measuredHeight;
        bp3Var.j3(true);
        this.h = false;
        int childCount = getChildCount();
        for (int i4 = 0; i4 < childCount; i4++) {
            View childAt = getChildAt(i4);
            if (childAt != null && childAt.getVisibility() != 8) {
                aVar3 = ((e) ll3Var).actionBar;
                if (childAt != aVar3) {
                    measureChildWithMargins(childAt, i, 0, i2, 0);
                }
            }
        }
    }

    @Override
    public final boolean onTouchEvent(MotionEvent motionEvent) {
        aw5 aw5Var;
        float f;
        float f2;
        a aVar;
        boolean z;
        float measuredWidth;
        kl3 kl3Var;
        kl3 kl3Var2;
        int measuredWidth2;
        kl3 kl3Var3;
        kl3 kl3Var4;
        boolean z2;
        boolean z3;
        int i;
        ll3 ll3Var = this.n;
        kl3[] kl3VarArr = ll3Var.f;
        aw5Var = ((e) ll3Var).parentLayout;
        boolean z4 = false;
        if (((ActionBarLayout) aw5Var).h() || a()) {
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
            if (this.b && (!ll3Var.r ? x < 0 : x > 0)) {
                if (x < 0) {
                    z3 = true;
                } else {
                    z3 = false;
                }
                if (!b(motionEvent, z3)) {
                    this.c = true;
                    this.b = false;
                    kl3VarArr[0].setTranslationX(0.0f);
                    kl3 kl3Var5 = kl3VarArr[1];
                    if (ll3Var.r) {
                        i = kl3VarArr[0].getMeasuredWidth();
                    } else {
                        i = -kl3VarArr[0].getMeasuredWidth();
                    }
                    kl3Var5.setTranslationX(i);
                    ll3Var.e.j(0.0f, kl3VarArr[1].f);
                }
            }
            if (this.c && !this.b) {
                if (Math.abs(x) >= cm.c1(true, 0.3f) && Math.abs(x) > abs) {
                    if (x < 0) {
                        z4 = true;
                    }
                    b(motionEvent, z4);
                }
            } else if (this.b) {
                kl3VarArr[0].setTranslationX(x);
                if (ll3Var.r) {
                    kl3VarArr[1].setTranslationX(kl3VarArr[0].getMeasuredWidth() + x);
                } else {
                    kl3VarArr[1].setTranslationX(x - kl3VarArr[0].getMeasuredWidth());
                }
                ll3Var.e.j(Math.abs(x) / kl3VarArr[0].getMeasuredWidth(), kl3VarArr[1].f);
            }
        } else if (motionEvent == null || (motionEvent.getPointerId(0) == this.a && (motionEvent.getAction() == 3 || motionEvent.getAction() == 1 || motionEvent.getAction() == 6))) {
            this.f.computeCurrentVelocity(1000, ll3Var.w);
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
                float x2 = kl3VarArr[0].getX();
                ll3Var.h = new AnimatorSet();
                if (Math.abs(x2) < kl3VarArr[0].getMeasuredWidth() / 3.0f && (Math.abs(f) < 3500.0f || Math.abs(f) < Math.abs(f2))) {
                    z = true;
                } else {
                    z = false;
                }
                ll3Var.s = z;
                Property property = View.TRANSLATION_X;
                if (z) {
                    measuredWidth = Math.abs(x2);
                    boolean z5 = ll3Var.r;
                    AnimatorSet animatorSet = ll3Var.h;
                    if (z5) {
                        animatorSet.playTogether(ObjectAnimator.ofFloat(kl3VarArr[0], property, 0.0f), ObjectAnimator.ofFloat(kl3VarArr[1], property, kl3Var4.getMeasuredWidth()));
                    } else {
                        animatorSet.playTogether(ObjectAnimator.ofFloat(kl3VarArr[0], property, 0.0f), ObjectAnimator.ofFloat(kl3VarArr[1], property, -kl3Var3.getMeasuredWidth()));
                    }
                } else {
                    measuredWidth = kl3VarArr[0].getMeasuredWidth() - Math.abs(x2);
                    boolean z6 = ll3Var.r;
                    AnimatorSet animatorSet2 = ll3Var.h;
                    if (z6) {
                        animatorSet2.playTogether(ObjectAnimator.ofFloat(kl3VarArr[0], property, -kl3Var2.getMeasuredWidth()), ObjectAnimator.ofFloat(kl3VarArr[1], property, 0.0f));
                    } else {
                        animatorSet2.playTogether(ObjectAnimator.ofFloat(kl3VarArr[0], property, kl3Var.getMeasuredWidth()), ObjectAnimator.ofFloat(kl3VarArr[1], property, 0.0f));
                    }
                }
                ll3Var.h.setInterpolator(ll3.y);
                int measuredWidth3 = getMeasuredWidth();
                float f3 = measuredWidth3 / 2;
                float J = (cm.J(Math.min(1.0f, (measuredWidth * 1.0f) / measuredWidth3)) * f3) + f3;
                float abs2 = Math.abs(f);
                if (abs2 > 0.0f) {
                    measuredWidth2 = Math.round(Math.abs(J / abs2) * 1000.0f) << 2;
                } else {
                    measuredWidth2 = (int) (((measuredWidth / getMeasuredWidth()) + 1.0f) * 100.0f);
                }
                ll3Var.h.setDuration(Math.max(150, Math.min(measuredWidth2, 600)));
                ll3Var.h.addListener(new bk2(this, (byte) 8));
                ll3Var.h.start();
                ll3Var.n = true;
                this.b = false;
            } else {
                this.c = false;
                aVar = ((e) ll3Var).actionBar;
                aVar.setEnabled(true);
                ll3Var.e.setEnabled(true);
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
