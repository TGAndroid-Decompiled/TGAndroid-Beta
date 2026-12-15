package defpackage;

import android.content.Context;
import android.graphics.RectF;
import android.view.MotionEvent;
import android.view.VelocityTracker;
import android.view.View;
import org.telegram.ui.ActionBar.a;
import org.telegram.ui.ActionBar.e;
import org.telegram.ui.ProfileActivity;
public final class bz8 extends gg9 implements kgb {
    public final ProfileActivity g3;
    public VelocityTracker h3;
    public final ProfileActivity i3;

    public bz8(ProfileActivity profileActivity, Context context, cyb cybVar) {
        super(context, cybVar);
        this.i3 = profileActivity;
        this.g3 = profileActivity;
    }

    @Override
    public final boolean L0(View view) {
        if (view != this.i3.O) {
            return true;
        }
        return false;
    }

    @Override
    public final boolean N0(View view, float f, float f2) {
        return !(view instanceof t1);
    }

    @Override
    public final void b(int[] iArr) {
        a aVar;
        aVar = ((e) this.g3).actionBar;
        iArr[0] = aVar.getMeasuredHeight();
        iArr[1] = getMeasuredHeight() - getPaddingBottom();
    }

    @Override
    public final void invalidate() {
        super.invalidate();
        View view = this.i3.fragmentView;
        if (view != null) {
            view.invalidate();
        }
    }

    @Override
    public final boolean onInterceptTouchEvent(MotionEvent motionEvent) {
        zy8 zy8Var = this.i3.O;
        if (zy8Var != null && zy8Var.r0()) {
            return false;
        }
        return super.onInterceptTouchEvent(motionEvent);
    }

    @Override
    public final void onLayout(boolean z, int i, int i2, int i3, int i4) {
        super.onLayout(z, i, i2, i3, i4);
        RectF rectF = ProfileActivity.s7;
        this.i3.U3();
    }

    @Override
    public final boolean onTouchEvent(MotionEvent motionEvent) {
        VelocityTracker velocityTracker;
        View m;
        a aVar;
        int i;
        int e2;
        int action = motionEvent.getAction();
        ProfileActivity profileActivity = this.i3;
        if (action == 0) {
            VelocityTracker velocityTracker2 = this.h3;
            if (velocityTracker2 == null) {
                this.h3 = VelocityTracker.obtain();
            } else {
                velocityTracker2.clear();
            }
            this.h3.addMovement(motionEvent);
        } else if (action == 2) {
            VelocityTracker velocityTracker3 = this.h3;
            if (velocityTracker3 != null) {
                velocityTracker3.addMovement(motionEvent);
                this.h3.computeCurrentVelocity(1000);
                profileActivity.j2 = this.h3.getYVelocity(motionEvent.getPointerId(motionEvent.getActionIndex()));
            }
        } else if ((action == 1 || action == 3) && (velocityTracker = this.h3) != null) {
            if (action == 1) {
                velocityTracker.addMovement(motionEvent);
                this.h3.computeCurrentVelocity(1000);
                profileActivity.j2 = this.h3.getYVelocity(motionEvent.getPointerId(motionEvent.getActionIndex()));
            }
            this.h3.recycle();
            this.h3 = null;
        }
        boolean onTouchEvent = super.onTouchEvent(motionEvent);
        if (action == 2) {
            int currentActionBarHeight = a.getCurrentActionBarHeight();
            aVar = ((e) profileActivity).actionBar;
            if (aVar.getOccupyStatusBar()) {
                i = bm.m;
            } else {
                i = 0;
            }
            int i2 = currentActionBarHeight + i;
            if (profileActivity.o2 && !profileActivity.J0) {
                e2 = profileActivity.o2();
            } else {
                i2 = profileActivity.a.getMeasuredWidth();
                e2 = profileActivity.e2();
            }
            if (profileActivity.Q1 >= (e2 + i2) - 1.0f) {
                profileActivity.l3(true);
                onTouchEvent = false;
            }
        }
        if ((action == 1 || action == 3) && (m = profileActivity.c.m(0)) != null) {
            if (profileActivity.O1) {
                profileActivity.O1 = false;
                profileActivity.a.P0 = true;
            }
            profileActivity.L3(m, profileActivity.j2);
        }
        return onTouchEvent;
    }

    @Override
    public final void w0(View view, View view2) {
    }
}
