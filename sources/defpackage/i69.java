package defpackage;

import android.content.Context;
import android.graphics.RectF;
import android.view.MotionEvent;
import android.view.VelocityTracker;
import android.view.View;
import org.telegram.ui.ActionBar.a;
import org.telegram.ui.ActionBar.e;
import org.telegram.ui.ProfileActivity;
public final class i69 extends un9 implements apb {
    public final ProfileActivity i3;
    public VelocityTracker j3;
    public final ProfileActivity k3;

    public i69(ProfileActivity profileActivity, Context context, z6c z6cVar) {
        super(context, z6cVar);
        this.k3 = profileActivity;
        this.i3 = profileActivity;
    }

    @Override
    public final boolean M0(View view) {
        if (view != this.k3.R) {
            return true;
        }
        return false;
    }

    @Override
    public final boolean O0(View view, float f, float f2) {
        return !(view instanceof s1);
    }

    @Override
    public final void b(int[] iArr) {
        a aVar;
        aVar = ((e) this.i3).actionBar;
        iArr[0] = aVar.getMeasuredHeight();
        iArr[1] = getMeasuredHeight() - getPaddingBottom();
    }

    @Override
    public final void invalidate() {
        super.invalidate();
        View view = this.k3.fragmentView;
        if (view != null) {
            view.invalidate();
        }
    }

    @Override
    public final boolean onInterceptTouchEvent(MotionEvent motionEvent) {
        g69 g69Var = this.k3.R;
        if (g69Var != null && g69Var.q0()) {
            return false;
        }
        return super.onInterceptTouchEvent(motionEvent);
    }

    @Override
    public final void onLayout(boolean z, int i, int i2, int i3, int i4) {
        super.onLayout(z, i, i2, i3, i4);
        RectF rectF = ProfileActivity.o7;
        this.k3.g4();
    }

    @Override
    public final boolean onTouchEvent(MotionEvent motionEvent) {
        VelocityTracker velocityTracker;
        View m;
        a aVar;
        int i;
        int k2;
        int action = motionEvent.getAction();
        ProfileActivity profileActivity = this.k3;
        if (action == 0) {
            VelocityTracker velocityTracker2 = this.j3;
            if (velocityTracker2 == null) {
                this.j3 = VelocityTracker.obtain();
            } else {
                velocityTracker2.clear();
            }
            this.j3.addMovement(motionEvent);
        } else if (action == 2) {
            VelocityTracker velocityTracker3 = this.j3;
            if (velocityTracker3 != null) {
                velocityTracker3.addMovement(motionEvent);
                this.j3.computeCurrentVelocity(1000);
                profileActivity.m2 = this.j3.getYVelocity(motionEvent.getPointerId(motionEvent.getActionIndex()));
            }
        } else if ((action == 1 || action == 3) && (velocityTracker = this.j3) != null) {
            if (action == 1) {
                velocityTracker.addMovement(motionEvent);
                this.j3.computeCurrentVelocity(1000);
                profileActivity.m2 = this.j3.getYVelocity(motionEvent.getPointerId(motionEvent.getActionIndex()));
            }
            this.j3.recycle();
            this.j3 = null;
        }
        boolean onTouchEvent = super.onTouchEvent(motionEvent);
        if (action == 2) {
            int currentActionBarHeight = a.getCurrentActionBarHeight();
            aVar = ((e) profileActivity).actionBar;
            if (aVar.getOccupyStatusBar()) {
                i = cn.m;
            } else {
                i = 0;
            }
            int i2 = currentActionBarHeight + i;
            if (profileActivity.r2 && !profileActivity.M0) {
                k2 = profileActivity.r2();
            } else {
                i2 = profileActivity.a.getMeasuredWidth();
                k2 = profileActivity.k2();
            }
            if (profileActivity.T1 >= (k2 + i2) - 1.0f) {
                profileActivity.x3(true);
                onTouchEvent = false;
            }
        }
        if ((action == 1 || action == 3) && (m = profileActivity.c.m(0)) != null) {
            if (profileActivity.R1) {
                profileActivity.R1 = false;
                profileActivity.a.S0 = true;
            }
            profileActivity.X3(m, profileActivity.m2);
        }
        return onTouchEvent;
    }

    @Override
    public final void x0(View view, View view2) {
    }
}
