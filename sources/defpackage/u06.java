package defpackage;

import android.content.Context;
import android.view.GestureDetector;
import android.view.MotionEvent;
import android.view.VelocityTracker;
import androidx.recyclerview.widget.RecyclerView;
public final class u06 implements ug9 {
    public final byte a = 1;
    public final Object b;

    public u06(eg9 eg9Var, Context context) {
        this.b = eg9Var;
        yl4 yl4Var = new yl4(context, new xf9(this));
        eg9Var.L1 = yl4Var;
        ((jz4) yl4Var.b).t = false;
    }

    @Override
    public final void a(RecyclerView recyclerView, MotionEvent motionEvent) {
        switch (this.a) {
            case 0:
                z06 z06Var = (z06) this.b;
                ex3 ex3Var = z06Var.J;
                ((GestureDetector) z06Var.O.b).onTouchEvent(motionEvent);
                VelocityTracker velocityTracker = z06Var.K;
                if (velocityTracker != null) {
                    velocityTracker.addMovement(motionEvent);
                }
                if (z06Var.x != -1) {
                    int actionMasked = motionEvent.getActionMasked();
                    int findPointerIndex = motionEvent.findPointerIndex(z06Var.x);
                    if (findPointerIndex >= 0) {
                        z06Var.j(actionMasked, findPointerIndex, motionEvent);
                    }
                    fh9 fh9Var = z06Var.c;
                    if (fh9Var != null) {
                        int i = 0;
                        if (actionMasked != 1) {
                            if (actionMasked != 2) {
                                if (actionMasked != 3) {
                                    if (actionMasked == 6) {
                                        int actionIndex = motionEvent.getActionIndex();
                                        if (motionEvent.getPointerId(actionIndex) == z06Var.x) {
                                            if (actionIndex == 0) {
                                                i = 1;
                                            }
                                            z06Var.x = motionEvent.getPointerId(i);
                                            z06Var.t(z06Var.F, actionIndex, motionEvent);
                                            return;
                                        }
                                        return;
                                    }
                                    return;
                                }
                                VelocityTracker velocityTracker2 = z06Var.K;
                                if (velocityTracker2 != null) {
                                    velocityTracker2.clear();
                                }
                            } else if (findPointerIndex >= 0) {
                                z06Var.t(z06Var.F, findPointerIndex, motionEvent);
                                z06Var.p(fh9Var);
                                z06Var.I.removeCallbacks(ex3Var);
                                ex3Var.run();
                                z06Var.I.invalidate();
                                return;
                            } else {
                                return;
                            }
                        }
                        z06Var.q(null, 0);
                        z06Var.x = -1;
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
        throw new UnsupportedOperationException("Method not decompiled: defpackage.u06.b(androidx.recyclerview.widget.RecyclerView, android.view.MotionEvent):boolean");
    }

    @Override
    public final void c(boolean z) {
        byte b = this.a;
        Object obj = this.b;
        switch (b) {
            case 0:
                if (z) {
                    ((z06) obj).q(null, 0);
                    return;
                }
                return;
            default:
                ((eg9) obj).O0(true);
                return;
        }
    }

    public u06(z06 z06Var) {
        this.b = z06Var;
    }

    private final void d(RecyclerView recyclerView, MotionEvent motionEvent) {
    }
}
