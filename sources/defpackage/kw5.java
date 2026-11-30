package defpackage;

import android.content.Context;
import android.view.GestureDetector;
import android.view.MotionEvent;
import android.view.VelocityTracker;
import androidx.recyclerview.widget.RecyclerView;
public final class kw5 implements jb9 {
    public final byte a = 0;
    public final Object b;

    public kw5(ra9 ra9Var, Context context) {
        this.b = ra9Var;
        yj3 yj3Var = new yj3(context, new ka9(this));
        ra9Var.L1 = yj3Var;
        ((kw4) yj3Var.b).t = false;
    }

    @Override
    public final void a(RecyclerView recyclerView, MotionEvent motionEvent) {
        switch (this.a) {
            case 0:
                pw5 pw5Var = (pw5) this.b;
                l04 l04Var = pw5Var.J;
                ((GestureDetector) pw5Var.O.b).onTouchEvent(motionEvent);
                VelocityTracker velocityTracker = pw5Var.K;
                if (velocityTracker != null) {
                    velocityTracker.addMovement(motionEvent);
                }
                if (pw5Var.x != -1) {
                    int actionMasked = motionEvent.getActionMasked();
                    int findPointerIndex = motionEvent.findPointerIndex(pw5Var.x);
                    if (findPointerIndex >= 0) {
                        pw5Var.j(actionMasked, findPointerIndex, motionEvent);
                    }
                    ub9 ub9Var = pw5Var.c;
                    if (ub9Var != null) {
                        int i = 0;
                        if (actionMasked != 1) {
                            if (actionMasked != 2) {
                                if (actionMasked != 3) {
                                    if (actionMasked == 6) {
                                        int actionIndex = motionEvent.getActionIndex();
                                        if (motionEvent.getPointerId(actionIndex) == pw5Var.x) {
                                            if (actionIndex == 0) {
                                                i = 1;
                                            }
                                            pw5Var.x = motionEvent.getPointerId(i);
                                            pw5Var.t(pw5Var.F, actionIndex, motionEvent);
                                            return;
                                        }
                                        return;
                                    }
                                    return;
                                }
                                VelocityTracker velocityTracker2 = pw5Var.K;
                                if (velocityTracker2 != null) {
                                    velocityTracker2.clear();
                                }
                            } else if (findPointerIndex >= 0) {
                                pw5Var.t(pw5Var.F, findPointerIndex, motionEvent);
                                pw5Var.p(ub9Var);
                                pw5Var.I.removeCallbacks(l04Var);
                                l04Var.run();
                                pw5Var.I.invalidate();
                                return;
                            } else {
                                return;
                            }
                        }
                        pw5Var.q(null, 0);
                        pw5Var.x = -1;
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
        throw new UnsupportedOperationException("Method not decompiled: defpackage.kw5.b(androidx.recyclerview.widget.RecyclerView, android.view.MotionEvent):boolean");
    }

    @Override
    public final void c(boolean z) {
        byte b = this.a;
        Object obj = this.b;
        switch (b) {
            case 0:
                if (z) {
                    ((pw5) obj).q(null, 0);
                    return;
                }
                return;
            default:
                ((ra9) obj).L0(true);
                return;
        }
    }

    public kw5(pw5 pw5Var) {
        this.b = pw5Var;
    }

    private final void d(RecyclerView recyclerView, MotionEvent motionEvent) {
    }
}
