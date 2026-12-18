package defpackage;

import android.content.Context;
import android.graphics.RectF;
import android.view.MotionEvent;
import android.view.VelocityTracker;
import android.view.View;
import org.telegram.ui.ActionBar.a;
import org.telegram.ui.ActionBar.e;
import org.telegram.ui.ProfileActivity;
public final class u59 extends bn9 implements bob {
    public final ProfileActivity j3;
    public VelocityTracker k3;
    public final ProfileActivity l3;

    public u59(ProfileActivity profileActivity, Context context, f6c f6cVar) {
        super(context, f6cVar);
        this.l3 = profileActivity;
        this.j3 = profileActivity;
    }

    @Override
    public final boolean L0(View view) {
        if (view != this.l3.R) {
            return true;
        }
        return false;
    }

    @Override
    public final boolean N0(View view, float f, float f2) {
        return !(view instanceof s1);
    }

    @Override
    public final void b(int[] iArr) {
        a aVar;
        aVar = ((e) this.j3).actionBar;
        iArr[0] = aVar.getMeasuredHeight();
        iArr[1] = getMeasuredHeight() - getPaddingBottom();
    }

    @Override
    public final void invalidate() {
        super.invalidate();
        View view = this.l3.fragmentView;
        if (view != null) {
            view.invalidate();
        }
    }

    @Override
    public final boolean onInterceptTouchEvent(MotionEvent motionEvent) {
        s59 s59Var = this.l3.R;
        if (s59Var != null && s59Var.p0()) {
            return false;
        }
        return super.onInterceptTouchEvent(motionEvent);
    }

    @Override
    public final void onLayout(boolean z, int i, int i2, int i3, int i4) {
        super.onLayout(z, i, i2, i3, i4);
        RectF rectF = ProfileActivity.v7;
        this.l3.b4();
    }

    @Override
    public final boolean onTouchEvent(MotionEvent motionEvent) {
        VelocityTracker velocityTracker;
        View m;
        a aVar;
        int i;
        int l2;
        int action = motionEvent.getAction();
        ProfileActivity profileActivity = this.l3;
        if (action == 0) {
            VelocityTracker velocityTracker2 = this.k3;
            if (velocityTracker2 == null) {
                this.k3 = VelocityTracker.obtain();
            } else {
                velocityTracker2.clear();
            }
            this.k3.addMovement(motionEvent);
        } else if (action == 2) {
            VelocityTracker velocityTracker3 = this.k3;
            if (velocityTracker3 != null) {
                velocityTracker3.addMovement(motionEvent);
                this.k3.computeCurrentVelocity(1000);
                profileActivity.m2 = this.k3.getYVelocity(motionEvent.getPointerId(motionEvent.getActionIndex()));
            }
        } else if ((action == 1 || action == 3) && (velocityTracker = this.k3) != null) {
            if (action == 1) {
                velocityTracker.addMovement(motionEvent);
                this.k3.computeCurrentVelocity(1000);
                profileActivity.m2 = this.k3.getYVelocity(motionEvent.getPointerId(motionEvent.getActionIndex()));
            }
            this.k3.recycle();
            this.k3 = null;
        }
        boolean onTouchEvent = super.onTouchEvent(motionEvent);
        if (action == 2) {
            int currentActionBarHeight = a.getCurrentActionBarHeight();
            aVar = ((e) profileActivity).actionBar;
            if (aVar.getOccupyStatusBar()) {
                i = cm.m;
            } else {
                i = 0;
            }
            int i2 = currentActionBarHeight + i;
            if (profileActivity.r2 && !profileActivity.M0) {
                l2 = profileActivity.v2();
            } else {
                i2 = profileActivity.a.getMeasuredWidth();
                l2 = profileActivity.l2();
            }
            if (profileActivity.T1 >= (l2 + i2) - 1.0f) {
                profileActivity.s3(true);
                onTouchEvent = false;
            }
        }
        if ((action == 1 || action == 3) && (m = profileActivity.c.m(0)) != null) {
            if (profileActivity.R1) {
                profileActivity.R1 = false;
                profileActivity.a.S0 = true;
            }
            profileActivity.S3(m, profileActivity.m2);
        }
        return onTouchEvent;
    }

    @Override
    public final void x0(View view, View view2) {
    }
}
