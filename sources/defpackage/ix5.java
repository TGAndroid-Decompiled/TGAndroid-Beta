package defpackage;

import android.content.Context;
import android.view.GestureDetector;
import android.view.MotionEvent;
import android.view.VelocityTracker;
import androidx.recyclerview.widget.RecyclerView;
public final class ix5 implements oc9 {
    public final byte a = 0;
    public final Object b;

    public ix5(ub9 ub9Var, Context context) {
        this.b = ub9Var;
        th4 th4Var = new th4(context, new nb9(this));
        ub9Var.L1 = th4Var;
        ((gx4) th4Var.b).t = false;
    }

    @Override
    public final void a(RecyclerView recyclerView, MotionEvent motionEvent) {
        switch (this.a) {
            case 0:
                nx5 nx5Var = (nx5) this.b;
                lv3 lv3Var = nx5Var.J;
                ((GestureDetector) nx5Var.O.a).onTouchEvent(motionEvent);
                VelocityTracker velocityTracker = nx5Var.K;
                if (velocityTracker != null) {
                    velocityTracker.addMovement(motionEvent);
                }
                if (nx5Var.x != -1) {
                    int actionMasked = motionEvent.getActionMasked();
                    int findPointerIndex = motionEvent.findPointerIndex(nx5Var.x);
                    if (findPointerIndex >= 0) {
                        nx5Var.j(actionMasked, findPointerIndex, motionEvent);
                    }
                    zc9 zc9Var = nx5Var.c;
                    if (zc9Var != null) {
                        int i = 0;
                        if (actionMasked != 1) {
                            if (actionMasked != 2) {
                                if (actionMasked != 3) {
                                    if (actionMasked == 6) {
                                        int actionIndex = motionEvent.getActionIndex();
                                        if (motionEvent.getPointerId(actionIndex) == nx5Var.x) {
                                            if (actionIndex == 0) {
                                                i = 1;
                                            }
                                            nx5Var.x = motionEvent.getPointerId(i);
                                            nx5Var.t(nx5Var.F, actionIndex, motionEvent);
                                            return;
                                        }
                                        return;
                                    }
                                    return;
                                }
                                VelocityTracker velocityTracker2 = nx5Var.K;
                                if (velocityTracker2 != null) {
                                    velocityTracker2.clear();
                                }
                            } else if (findPointerIndex >= 0) {
                                nx5Var.t(nx5Var.F, findPointerIndex, motionEvent);
                                nx5Var.p(zc9Var);
                                nx5Var.I.removeCallbacks(lv3Var);
                                lv3Var.run();
                                nx5Var.I.invalidate();
                                return;
                            } else {
                                return;
                            }
                        }
                        nx5Var.q(null, 0);
                        nx5Var.x = -1;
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
        throw new UnsupportedOperationException("Method not decompiled: defpackage.ix5.b(androidx.recyclerview.widget.RecyclerView, android.view.MotionEvent):boolean");
    }

    @Override
    public final void c(boolean z) {
        byte b = this.a;
        Object obj = this.b;
        switch (b) {
            case 0:
                if (z) {
                    ((nx5) obj).q(null, 0);
                    return;
                }
                return;
            default:
                ((ub9) obj).M0(true);
                return;
        }
    }

    public ix5(nx5 nx5Var) {
        this.b = nx5Var;
    }

    private final void d(RecyclerView recyclerView, MotionEvent motionEvent) {
    }
}
