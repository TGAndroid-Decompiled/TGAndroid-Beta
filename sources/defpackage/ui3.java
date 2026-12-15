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
public final class ui3 extends FrameLayout {
    public int a;
    public boolean b;
    public boolean c;
    public int d;
    public int e;
    public VelocityTracker f;
    public boolean h;
    public final wi3 n;

    public ui3(wi3 wi3Var, Context context) {
        super(context);
        this.n = wi3Var;
    }

    public final boolean a() {
        throw new UnsupportedOperationException("Method not decompiled: defpackage.ui3.a():boolean");
    }

    public final boolean b(MotionEvent motionEvent, boolean z) {
        int i;
        a aVar;
        wi3 wi3Var = this.n;
        vi3[] vi3VarArr = wi3Var.f;
        ScrollSlidingTextTabStrip scrollSlidingTextTabStrip = wi3Var.e;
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
        aVar = ((e) wi3Var).actionBar;
        aVar.setEnabled(false);
        wi3Var.e.setEnabled(false);
        vi3 vi3Var = vi3VarArr[1];
        vi3Var.f = i3;
        vi3Var.setVisibility(0);
        wi3Var.r = z;
        wi3Var.s0(true);
        if (z) {
            vi3VarArr[1].setTranslationX(vi3VarArr[0].getMeasuredWidth());
            return true;
        }
        vi3VarArr[1].setTranslationX(-vi3VarArr[0].getMeasuredWidth());
        return true;
    }

    @Override
    public final void dispatchDraw(Canvas canvas) {
        dr5 dr5Var;
        dr5 dr5Var2;
        a aVar;
        a aVar2;
        super.dispatchDraw(canvas);
        wi3 wi3Var = this.n;
        dr5Var = ((e) wi3Var).parentLayout;
        if (dr5Var != null) {
            dr5Var2 = ((e) wi3Var).parentLayout;
            aVar = ((e) wi3Var).actionBar;
            int measuredHeight = aVar.getMeasuredHeight();
            aVar2 = ((e) wi3Var).actionBar;
            ((ActionBarLayout) dr5Var2).n(canvas, 255, measuredHeight + ((int) aVar2.getTranslationY()));
        }
    }

    @Override
    public final void onDraw(Canvas canvas) {
        a aVar;
        a aVar2;
        wi3 wi3Var = this.n;
        Paint paint = wi3Var.d;
        paint.setColor(vxb.v0(null, vxb.X5, false));
        aVar = ((e) wi3Var).actionBar;
        aVar2 = ((e) wi3Var).actionBar;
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
        wi3 wi3Var = this.n;
        vi3[] vi3VarArr = wi3Var.f;
        aVar = ((e) wi3Var).actionBar;
        measureChildWithMargins(aVar, i, 0, i2, 0);
        aVar2 = ((e) wi3Var).actionBar;
        int measuredHeight = aVar2.getMeasuredHeight();
        this.h = true;
        for (int i3 = 0; i3 < vi3VarArr.length; i3++) {
            vi3 vi3Var = vi3VarArr[i3];
            if (vi3Var != null) {
                ag9 ag9Var = vi3Var.d;
                if (ag9Var != null) {
                    vi3VarArr[i3].d.setPadding(0, measuredHeight - ((ViewGroup.MarginLayoutParams) ag9Var.getLayoutParams()).topMargin, 0, 0);
                }
                tc9 tc9Var = vi3VarArr[i3].e;
                if (tc9Var != null) {
                    tc9Var.setPadding(0, measuredHeight, 0, 0);
                }
            }
        }
        nm3 nm3Var = wi3Var.a;
        nm3Var.q4 = measuredHeight;
        nm3Var.c3(true);
        this.h = false;
        int childCount = getChildCount();
        for (int i4 = 0; i4 < childCount; i4++) {
            View childAt = getChildAt(i4);
            if (childAt != null && childAt.getVisibility() != 8) {
                aVar3 = ((e) wi3Var).actionBar;
                if (childAt != aVar3) {
                    measureChildWithMargins(childAt, i, 0, i2, 0);
                }
            }
        }
    }

    @Override
    public final boolean onTouchEvent(MotionEvent motionEvent) {
        dr5 dr5Var;
        float f;
        float f2;
        a aVar;
        boolean z;
        float measuredWidth;
        vi3 vi3Var;
        vi3 vi3Var2;
        int measuredWidth2;
        vi3 vi3Var3;
        vi3 vi3Var4;
        boolean z2;
        boolean z3;
        int i;
        wi3 wi3Var = this.n;
        vi3[] vi3VarArr = wi3Var.f;
        dr5Var = ((e) wi3Var).parentLayout;
        boolean z4 = false;
        if (((ActionBarLayout) dr5Var).h() || a()) {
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
            if (this.b && (!wi3Var.r ? x < 0 : x > 0)) {
                if (x < 0) {
                    z3 = true;
                } else {
                    z3 = false;
                }
                if (!b(motionEvent, z3)) {
                    this.c = true;
                    this.b = false;
                    vi3VarArr[0].setTranslationX(0.0f);
                    vi3 vi3Var5 = vi3VarArr[1];
                    if (wi3Var.r) {
                        i = vi3VarArr[0].getMeasuredWidth();
                    } else {
                        i = -vi3VarArr[0].getMeasuredWidth();
                    }
                    vi3Var5.setTranslationX(i);
                    wi3Var.e.j(0.0f, vi3VarArr[1].f);
                }
            }
            if (this.c && !this.b) {
                if (Math.abs(x) >= bm.c1(true, 0.3f) && Math.abs(x) > abs) {
                    if (x < 0) {
                        z4 = true;
                    }
                    b(motionEvent, z4);
                }
            } else if (this.b) {
                vi3VarArr[0].setTranslationX(x);
                if (wi3Var.r) {
                    vi3VarArr[1].setTranslationX(vi3VarArr[0].getMeasuredWidth() + x);
                } else {
                    vi3VarArr[1].setTranslationX(x - vi3VarArr[0].getMeasuredWidth());
                }
                wi3Var.e.j(Math.abs(x) / vi3VarArr[0].getMeasuredWidth(), vi3VarArr[1].f);
            }
        } else if (motionEvent == null || (motionEvent.getPointerId(0) == this.a && (motionEvent.getAction() == 3 || motionEvent.getAction() == 1 || motionEvent.getAction() == 6))) {
            this.f.computeCurrentVelocity(1000, wi3Var.w);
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
                float x2 = vi3VarArr[0].getX();
                wi3Var.h = new AnimatorSet();
                if (Math.abs(x2) < vi3VarArr[0].getMeasuredWidth() / 3.0f && (Math.abs(f) < 3500.0f || Math.abs(f) < Math.abs(f2))) {
                    z = true;
                } else {
                    z = false;
                }
                wi3Var.s = z;
                Property property = View.TRANSLATION_X;
                if (z) {
                    measuredWidth = Math.abs(x2);
                    boolean z5 = wi3Var.r;
                    AnimatorSet animatorSet = wi3Var.h;
                    if (z5) {
                        animatorSet.playTogether(ObjectAnimator.ofFloat(vi3VarArr[0], property, 0.0f), ObjectAnimator.ofFloat(vi3VarArr[1], property, vi3Var4.getMeasuredWidth()));
                    } else {
                        animatorSet.playTogether(ObjectAnimator.ofFloat(vi3VarArr[0], property, 0.0f), ObjectAnimator.ofFloat(vi3VarArr[1], property, -vi3Var3.getMeasuredWidth()));
                    }
                } else {
                    measuredWidth = vi3VarArr[0].getMeasuredWidth() - Math.abs(x2);
                    boolean z6 = wi3Var.r;
                    AnimatorSet animatorSet2 = wi3Var.h;
                    if (z6) {
                        animatorSet2.playTogether(ObjectAnimator.ofFloat(vi3VarArr[0], property, -vi3Var2.getMeasuredWidth()), ObjectAnimator.ofFloat(vi3VarArr[1], property, 0.0f));
                    } else {
                        animatorSet2.playTogether(ObjectAnimator.ofFloat(vi3VarArr[0], property, vi3Var.getMeasuredWidth()), ObjectAnimator.ofFloat(vi3VarArr[1], property, 0.0f));
                    }
                }
                wi3Var.h.setInterpolator(wi3.y);
                int measuredWidth3 = getMeasuredWidth();
                float f3 = measuredWidth3 / 2;
                float J = (bm.J(Math.min(1.0f, (measuredWidth * 1.0f) / measuredWidth3)) * f3) + f3;
                float abs2 = Math.abs(f);
                if (abs2 > 0.0f) {
                    measuredWidth2 = Math.round(Math.abs(J / abs2) * 1000.0f) << 2;
                } else {
                    measuredWidth2 = (int) (((measuredWidth / getMeasuredWidth()) + 1.0f) * 100.0f);
                }
                wi3Var.h.setDuration(Math.max(150, Math.min(measuredWidth2, 600)));
                wi3Var.h.addListener(new zi2(this, (byte) 7));
                wi3Var.h.start();
                wi3Var.n = true;
                this.b = false;
            } else {
                this.c = false;
                aVar = ((e) wi3Var).actionBar;
                aVar.setEnabled(true);
                wi3Var.e.setEnabled(true);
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
