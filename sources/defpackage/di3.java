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
public final class di3 extends FrameLayout {
    public int a;
    public boolean b;
    public boolean c;
    public int d;
    public int e;
    public VelocityTracker f;
    public boolean h;
    public final fi3 n;

    public di3(fi3 fi3Var, Context context) {
        super(context);
        this.n = fi3Var;
    }

    public final boolean a() {
        throw new UnsupportedOperationException("Method not decompiled: defpackage.di3.a():boolean");
    }

    public final boolean b(MotionEvent motionEvent, boolean z) {
        int i;
        a aVar;
        fi3 fi3Var = this.n;
        ei3[] ei3VarArr = fi3Var.f;
        ScrollSlidingTextTabStrip scrollSlidingTextTabStrip = fi3Var.e;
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
        aVar = ((e) fi3Var).actionBar;
        aVar.setEnabled(false);
        fi3Var.e.setEnabled(false);
        ei3 ei3Var = ei3VarArr[1];
        ei3Var.f = i3;
        ei3Var.setVisibility(0);
        fi3Var.r = z;
        fi3Var.r0(true);
        if (z) {
            ei3VarArr[1].setTranslationX(ei3VarArr[0].getMeasuredWidth());
            return true;
        }
        ei3VarArr[1].setTranslationX(-ei3VarArr[0].getMeasuredWidth());
        return true;
    }

    @Override
    public final void dispatchDraw(Canvas canvas) {
        fp5 fp5Var;
        fp5 fp5Var2;
        a aVar;
        a aVar2;
        super.dispatchDraw(canvas);
        fi3 fi3Var = this.n;
        fp5Var = ((e) fi3Var).parentLayout;
        if (fp5Var != null) {
            fp5Var2 = ((e) fi3Var).parentLayout;
            aVar = ((e) fi3Var).actionBar;
            int measuredHeight = aVar.getMeasuredHeight();
            aVar2 = ((e) fi3Var).actionBar;
            ((ActionBarLayout) fp5Var2).o(canvas, measuredHeight + ((int) aVar2.getTranslationY()));
        }
    }

    @Override
    public final void onDraw(Canvas canvas) {
        a aVar;
        a aVar2;
        fi3 fi3Var = this.n;
        Paint paint = fi3Var.d;
        paint.setColor(svb.x0(null, svb.d6, false));
        aVar = ((e) fi3Var).actionBar;
        aVar2 = ((e) fi3Var).actionBar;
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
        fi3 fi3Var = this.n;
        ei3[] ei3VarArr = fi3Var.f;
        aVar = ((e) fi3Var).actionBar;
        measureChildWithMargins(aVar, i, 0, i2, 0);
        aVar2 = ((e) fi3Var).actionBar;
        int measuredHeight = aVar2.getMeasuredHeight();
        this.h = true;
        for (int i3 = 0; i3 < ei3VarArr.length; i3++) {
            ei3 ei3Var = ei3VarArr[i3];
            if (ei3Var != null) {
                ce9 ce9Var = ei3Var.d;
                if (ce9Var != null) {
                    ei3VarArr[i3].d.setPadding(0, measuredHeight - ((ViewGroup.MarginLayoutParams) ce9Var.getLayoutParams()).topMargin, 0, 0);
                }
                j3a j3aVar = ei3VarArr[i3].e;
                if (j3aVar != null) {
                    j3aVar.setPadding(0, measuredHeight, 0, 0);
                }
            }
        }
        xl3 xl3Var = fi3Var.a;
        xl3Var.q4 = measuredHeight;
        xl3Var.b3(true);
        this.h = false;
        int childCount = getChildCount();
        for (int i4 = 0; i4 < childCount; i4++) {
            View childAt = getChildAt(i4);
            if (childAt != null && childAt.getVisibility() != 8) {
                aVar3 = ((e) fi3Var).actionBar;
                if (childAt != aVar3) {
                    measureChildWithMargins(childAt, i, 0, i2, 0);
                }
            }
        }
    }

    @Override
    public final boolean onTouchEvent(MotionEvent motionEvent) {
        fp5 fp5Var;
        float f;
        float f2;
        a aVar;
        boolean z;
        float measuredWidth;
        ei3 ei3Var;
        ei3 ei3Var2;
        int measuredWidth2;
        ei3 ei3Var3;
        ei3 ei3Var4;
        boolean z2;
        boolean z3;
        int i;
        fi3 fi3Var = this.n;
        ei3[] ei3VarArr = fi3Var.f;
        fp5Var = ((e) fi3Var).parentLayout;
        boolean z4 = false;
        if (((ActionBarLayout) fp5Var).h() || a()) {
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
            if (this.b && (!fi3Var.r ? x < 0 : x > 0)) {
                if (x < 0) {
                    z3 = true;
                } else {
                    z3 = false;
                }
                if (!b(motionEvent, z3)) {
                    this.c = true;
                    this.b = false;
                    ei3VarArr[0].setTranslationX(0.0f);
                    ei3 ei3Var5 = ei3VarArr[1];
                    if (fi3Var.r) {
                        i = ei3VarArr[0].getMeasuredWidth();
                    } else {
                        i = -ei3VarArr[0].getMeasuredWidth();
                    }
                    ei3Var5.setTranslationX(i);
                    fi3Var.e.i(0.0f, ei3VarArr[1].f);
                }
            }
            if (this.c && !this.b) {
                if (Math.abs(x) >= ul.b1(true, 0.3f) && Math.abs(x) > abs) {
                    if (x < 0) {
                        z4 = true;
                    }
                    b(motionEvent, z4);
                }
            } else if (this.b) {
                ei3VarArr[0].setTranslationX(x);
                if (fi3Var.r) {
                    ei3VarArr[1].setTranslationX(ei3VarArr[0].getMeasuredWidth() + x);
                } else {
                    ei3VarArr[1].setTranslationX(x - ei3VarArr[0].getMeasuredWidth());
                }
                fi3Var.e.i(Math.abs(x) / ei3VarArr[0].getMeasuredWidth(), ei3VarArr[1].f);
            }
        } else if (motionEvent == null || (motionEvent.getPointerId(0) == this.a && (motionEvent.getAction() == 3 || motionEvent.getAction() == 1 || motionEvent.getAction() == 6))) {
            this.f.computeCurrentVelocity(1000, fi3Var.w);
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
                float x2 = ei3VarArr[0].getX();
                fi3Var.h = new AnimatorSet();
                if (Math.abs(x2) < ei3VarArr[0].getMeasuredWidth() / 3.0f && (Math.abs(f) < 3500.0f || Math.abs(f) < Math.abs(f2))) {
                    z = true;
                } else {
                    z = false;
                }
                fi3Var.s = z;
                Property property = View.TRANSLATION_X;
                if (z) {
                    measuredWidth = Math.abs(x2);
                    boolean z5 = fi3Var.r;
                    AnimatorSet animatorSet = fi3Var.h;
                    if (z5) {
                        animatorSet.playTogether(ObjectAnimator.ofFloat(ei3VarArr[0], property, 0.0f), ObjectAnimator.ofFloat(ei3VarArr[1], property, ei3Var4.getMeasuredWidth()));
                    } else {
                        animatorSet.playTogether(ObjectAnimator.ofFloat(ei3VarArr[0], property, 0.0f), ObjectAnimator.ofFloat(ei3VarArr[1], property, -ei3Var3.getMeasuredWidth()));
                    }
                } else {
                    measuredWidth = ei3VarArr[0].getMeasuredWidth() - Math.abs(x2);
                    boolean z6 = fi3Var.r;
                    AnimatorSet animatorSet2 = fi3Var.h;
                    if (z6) {
                        animatorSet2.playTogether(ObjectAnimator.ofFloat(ei3VarArr[0], property, -ei3Var2.getMeasuredWidth()), ObjectAnimator.ofFloat(ei3VarArr[1], property, 0.0f));
                    } else {
                        animatorSet2.playTogether(ObjectAnimator.ofFloat(ei3VarArr[0], property, ei3Var.getMeasuredWidth()), ObjectAnimator.ofFloat(ei3VarArr[1], property, 0.0f));
                    }
                }
                fi3Var.h.setInterpolator(fi3.y);
                int measuredWidth3 = getMeasuredWidth();
                float f3 = measuredWidth3 / 2;
                float J = (ul.J(Math.min(1.0f, (measuredWidth * 1.0f) / measuredWidth3)) * f3) + f3;
                float abs2 = Math.abs(f);
                if (abs2 > 0.0f) {
                    measuredWidth2 = Math.round(Math.abs(J / abs2) * 1000.0f) << 2;
                } else {
                    measuredWidth2 = (int) (((measuredWidth / getMeasuredWidth()) + 1.0f) * 100.0f);
                }
                fi3Var.h.setDuration(Math.max(150, Math.min(measuredWidth2, 600)));
                fi3Var.h.addListener(new ji2(this, (byte) 7));
                fi3Var.h.start();
                fi3Var.n = true;
                this.b = false;
            } else {
                this.c = false;
                aVar = ((e) fi3Var).actionBar;
                aVar.setEnabled(true);
                fi3Var.e.setEnabled(true);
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
