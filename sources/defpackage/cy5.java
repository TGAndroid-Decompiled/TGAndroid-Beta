package defpackage;

import android.content.Context;
import android.view.GestureDetector;
import android.view.MotionEvent;
import android.view.VelocityTracker;
import androidx.recyclerview.widget.RecyclerView;
public final class cy5 implements dd9 {
    public final byte a = 0;
    public final Object b;

    public cy5(lc9 lc9Var, Context context) {
        this.b = lc9Var;
        bo4 bo4Var = new bo4(context, new ec9(this));
        lc9Var.L1 = bo4Var;
        ((ay4) bo4Var.b).t = false;
    }

    @Override
    public final void a(RecyclerView recyclerView, MotionEvent motionEvent) {
        switch (this.a) {
            case 0:
                hy5 hy5Var = (hy5) this.b;
                fw3 fw3Var = hy5Var.J;
                ((GestureDetector) hy5Var.O.b).onTouchEvent(motionEvent);
                VelocityTracker velocityTracker = hy5Var.K;
                if (velocityTracker != null) {
                    velocityTracker.addMovement(motionEvent);
                }
                if (hy5Var.x != -1) {
                    int actionMasked = motionEvent.getActionMasked();
                    int findPointerIndex = motionEvent.findPointerIndex(hy5Var.x);
                    if (findPointerIndex >= 0) {
                        hy5Var.j(actionMasked, findPointerIndex, motionEvent);
                    }
                    od9 od9Var = hy5Var.c;
                    if (od9Var != null) {
                        int i = 0;
                        if (actionMasked != 1) {
                            if (actionMasked != 2) {
                                if (actionMasked != 3) {
                                    if (actionMasked == 6) {
                                        int actionIndex = motionEvent.getActionIndex();
                                        if (motionEvent.getPointerId(actionIndex) == hy5Var.x) {
                                            if (actionIndex == 0) {
                                                i = 1;
                                            }
                                            hy5Var.x = motionEvent.getPointerId(i);
                                            hy5Var.t(hy5Var.F, actionIndex, motionEvent);
                                            return;
                                        }
                                        return;
                                    }
                                    return;
                                }
                                VelocityTracker velocityTracker2 = hy5Var.K;
                                if (velocityTracker2 != null) {
                                    velocityTracker2.clear();
                                }
                            } else if (findPointerIndex >= 0) {
                                hy5Var.t(hy5Var.F, findPointerIndex, motionEvent);
                                hy5Var.p(od9Var);
                                hy5Var.I.removeCallbacks(fw3Var);
                                fw3Var.run();
                                hy5Var.I.invalidate();
                                return;
                            } else {
                                return;
                            }
                        }
                        hy5Var.q(null, 0);
                        hy5Var.x = -1;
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
        throw new UnsupportedOperationException("Method not decompiled: defpackage.cy5.b(androidx.recyclerview.widget.RecyclerView, android.view.MotionEvent):boolean");
    }

    @Override
    public final void c(boolean z) {
        byte b = this.a;
        Object obj = this.b;
        switch (b) {
            case 0:
                if (z) {
                    ((hy5) obj).q(null, 0);
                    return;
                }
                return;
            default:
                ((lc9) obj).M0(true);
                return;
        }
    }

    public cy5(hy5 hy5Var) {
        this.b = hy5Var;
    }

    private final void d(RecyclerView recyclerView, MotionEvent motionEvent) {
    }
}
