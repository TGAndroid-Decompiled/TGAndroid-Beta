package defpackage;

import android.content.Context;
import android.view.GestureDetector;
import android.view.MotionEvent;
import android.view.VelocityTracker;
import androidx.recyclerview.widget.RecyclerView;
public final class ey5 implements ed9 {
    public final byte a = 0;
    public final Object b;

    public ey5(mc9 mc9Var, Context context) {
        this.b = mc9Var;
        do4 do4Var = new do4(context, new fc9(this));
        mc9Var.L1 = do4Var;
        ((cy4) do4Var.b).t = false;
    }

    @Override
    public final void a(RecyclerView recyclerView, MotionEvent motionEvent) {
        switch (this.a) {
            case 0:
                jy5 jy5Var = (jy5) this.b;
                gw3 gw3Var = jy5Var.J;
                ((GestureDetector) jy5Var.O.b).onTouchEvent(motionEvent);
                VelocityTracker velocityTracker = jy5Var.K;
                if (velocityTracker != null) {
                    velocityTracker.addMovement(motionEvent);
                }
                if (jy5Var.x != -1) {
                    int actionMasked = motionEvent.getActionMasked();
                    int findPointerIndex = motionEvent.findPointerIndex(jy5Var.x);
                    if (findPointerIndex >= 0) {
                        jy5Var.j(actionMasked, findPointerIndex, motionEvent);
                    }
                    pd9 pd9Var = jy5Var.c;
                    if (pd9Var != null) {
                        int i = 0;
                        if (actionMasked != 1) {
                            if (actionMasked != 2) {
                                if (actionMasked != 3) {
                                    if (actionMasked == 6) {
                                        int actionIndex = motionEvent.getActionIndex();
                                        if (motionEvent.getPointerId(actionIndex) == jy5Var.x) {
                                            if (actionIndex == 0) {
                                                i = 1;
                                            }
                                            jy5Var.x = motionEvent.getPointerId(i);
                                            jy5Var.t(jy5Var.F, actionIndex, motionEvent);
                                            return;
                                        }
                                        return;
                                    }
                                    return;
                                }
                                VelocityTracker velocityTracker2 = jy5Var.K;
                                if (velocityTracker2 != null) {
                                    velocityTracker2.clear();
                                }
                            } else if (findPointerIndex >= 0) {
                                jy5Var.t(jy5Var.F, findPointerIndex, motionEvent);
                                jy5Var.p(pd9Var);
                                jy5Var.I.removeCallbacks(gw3Var);
                                gw3Var.run();
                                jy5Var.I.invalidate();
                                return;
                            } else {
                                return;
                            }
                        }
                        jy5Var.q(null, 0);
                        jy5Var.x = -1;
                        return;
                    }
                    return;
                }
                return;
            default:
                return;
        }
    }

    @Override
    public final boolean b(androidx.recyclerview.widget.RecyclerView r22, android.view.MotionEvent r23) {
        throw new UnsupportedOperationException("Method not decompiled: defpackage.ey5.b(androidx.recyclerview.widget.RecyclerView, android.view.MotionEvent):boolean");
    }

    @Override
    public final void c(boolean z) {
        byte b = this.a;
        Object obj = this.b;
        switch (b) {
            case 0:
                if (z) {
                    ((jy5) obj).q(null, 0);
                    return;
                }
                return;
            default:
                ((mc9) obj).M0(true);
                return;
        }
    }

    public ey5(jy5 jy5Var) {
        this.b = jy5Var;
    }

    private final void d(RecyclerView recyclerView, MotionEvent motionEvent) {
    }
}
