package defpackage;

import android.view.MotionEvent;
import android.view.VelocityTracker;
import android.view.View;
import android.widget.OverScroller;
public final class a76 implements View.OnTouchListener {
    public boolean a;
    public boolean b;
    public float c;
    public float d;
    public VelocityTracker e;
    public final OverScroller f;
    public final int h;
    public final Runnable[] n;
    public final View.OnTouchListener r;
    public final g76 s;

    public a76(g76 g76Var, OverScroller overScroller, int i, Runnable[] runnableArr, View.OnTouchListener onTouchListener) {
        this.s = g76Var;
        this.f = overScroller;
        this.h = i;
        this.n = runnableArr;
        this.r = onTouchListener;
    }

    @Override
    public final boolean onTouch(View view, MotionEvent motionEvent) {
        VelocityTracker velocityTracker;
        boolean z;
        boolean z2;
        g76 g76Var = this.s;
        c76 c76Var = g76Var.E;
        int actionMasked = motionEvent.getActionMasked();
        OverScroller overScroller = this.f;
        if (actionMasked == 0) {
            if (motionEvent.getX() >= 0.0f && motionEvent.getX() < view.getWidth() && motionEvent.getY() >= 0.0f && motionEvent.getY() < view.getHeight()) {
                z = true;
            } else {
                z = false;
            }
            if (c76Var != null && !z) {
                z2 = true;
            } else {
                z2 = false;
            }
            this.a = z2;
            if (z2) {
                overScroller.forceFinished(true);
                this.b = false;
                float rawY = motionEvent.getRawY();
                this.d = rawY;
                this.c = rawY;
                VelocityTracker velocityTracker2 = this.e;
                if (velocityTracker2 != null) {
                    velocityTracker2.recycle();
                }
                VelocityTracker obtain = VelocityTracker.obtain();
                this.e = obtain;
                obtain.addMovement(motionEvent);
                return true;
            }
        } else if (this.a) {
            VelocityTracker velocityTracker3 = this.e;
            if (velocityTracker3 != null) {
                velocityTracker3.addMovement(motionEvent);
            }
            float rawY2 = motionEvent.getRawY();
            if (actionMasked == 2) {
                if (!this.b && Math.abs(rawY2 - this.c) > this.h) {
                    this.b = true;
                    this.d = rawY2;
                }
                if (this.b && c76Var != null) {
                    g76Var.e0 = Math.max(0.0f, Math.min(g76Var.d0, (g76Var.e0 + this.d) - rawY2));
                    this.d = rawY2;
                    c76Var.invalidate();
                    return true;
                }
            } else if (actionMasked == 1 || actionMasked == 3) {
                this.a = false;
                boolean z3 = this.b;
                if (z3 && (velocityTracker = this.e) != null && c76Var != null) {
                    velocityTracker.computeCurrentVelocity(1000);
                    overScroller.fling(0, (int) g76Var.e0, 0, (int) (-this.e.getYVelocity()), 0, 0, 0, (int) g76Var.d0);
                    c76Var.postOnAnimation(this.n[0]);
                } else if (actionMasked == 1 && !z3) {
                    g76Var.v();
                }
                VelocityTracker velocityTracker4 = this.e;
                if (velocityTracker4 != null) {
                    velocityTracker4.recycle();
                    this.e = null;
                    return true;
                }
            }
            return true;
        }
        View.OnTouchListener onTouchListener = this.r;
        if (onTouchListener == null || !onTouchListener.onTouch(view, motionEvent)) {
            return false;
        }
        return true;
    }
}
