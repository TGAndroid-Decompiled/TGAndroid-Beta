package defpackage;

import android.content.Context;
import android.view.GestureDetector;
import android.view.MotionEvent;
import android.view.VelocityTracker;
import androidx.recyclerview.widget.RecyclerView;
public final class r06 implements qg9 {
    public final byte a = 1;
    public final Object b;

    public r06(ag9 ag9Var, Context context) {
        this.b = ag9Var;
        vl4 vl4Var = new vl4(context, new tf9(this));
        ag9Var.L1 = vl4Var;
        ((gz4) vl4Var.b).t = false;
    }

    @Override
    public final void a(RecyclerView recyclerView, MotionEvent motionEvent) {
        switch (this.a) {
            case 0:
                w06 w06Var = (w06) this.b;
                bx3 bx3Var = w06Var.J;
                ((GestureDetector) w06Var.O.b).onTouchEvent(motionEvent);
                VelocityTracker velocityTracker = w06Var.K;
                if (velocityTracker != null) {
                    velocityTracker.addMovement(motionEvent);
                }
                if (w06Var.x != -1) {
                    int actionMasked = motionEvent.getActionMasked();
                    int findPointerIndex = motionEvent.findPointerIndex(w06Var.x);
                    if (findPointerIndex >= 0) {
                        w06Var.j(actionMasked, findPointerIndex, motionEvent);
                    }
                    bh9 bh9Var = w06Var.c;
                    if (bh9Var != null) {
                        int i = 0;
                        if (actionMasked != 1) {
                            if (actionMasked != 2) {
                                if (actionMasked != 3) {
                                    if (actionMasked == 6) {
                                        int actionIndex = motionEvent.getActionIndex();
                                        if (motionEvent.getPointerId(actionIndex) == w06Var.x) {
                                            if (actionIndex == 0) {
                                                i = 1;
                                            }
                                            w06Var.x = motionEvent.getPointerId(i);
                                            w06Var.t(w06Var.F, actionIndex, motionEvent);
                                            return;
                                        }
                                        return;
                                    }
                                    return;
                                }
                                VelocityTracker velocityTracker2 = w06Var.K;
                                if (velocityTracker2 != null) {
                                    velocityTracker2.clear();
                                }
                            } else if (findPointerIndex >= 0) {
                                w06Var.t(w06Var.F, findPointerIndex, motionEvent);
                                w06Var.p(bh9Var);
                                w06Var.I.removeCallbacks(bx3Var);
                                bx3Var.run();
                                w06Var.I.invalidate();
                                return;
                            } else {
                                return;
                            }
                        }
                        w06Var.q(null, 0);
                        w06Var.x = -1;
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
        throw new UnsupportedOperationException("Method not decompiled: defpackage.r06.b(androidx.recyclerview.widget.RecyclerView, android.view.MotionEvent):boolean");
    }

    @Override
    public final void c(boolean z) {
        byte b = this.a;
        Object obj = this.b;
        switch (b) {
            case 0:
                if (z) {
                    ((w06) obj).q(null, 0);
                    return;
                }
                return;
            default:
                ((ag9) obj).O0(true);
                return;
        }
    }

    public r06(w06 w06Var) {
        this.b = w06Var;
    }

    private final void d(RecyclerView recyclerView, MotionEvent motionEvent) {
    }
}
