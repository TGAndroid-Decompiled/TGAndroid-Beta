package defpackage;

import android.content.Context;
import android.view.GestureDetector;
import android.view.MotionEvent;
import android.view.VelocityTracker;
import androidx.recyclerview.widget.RecyclerView;
public final class dy5 implements ed9 {
    public final byte a = 0;
    public final Object b;

    public dy5(mc9 mc9Var, Context context) {
        this.b = mc9Var;
        co4 co4Var = new co4(context, new fc9(this));
        mc9Var.L1 = co4Var;
        ((by4) co4Var.b).t = false;
    }

    @Override
    public final void a(RecyclerView recyclerView, MotionEvent motionEvent) {
        switch (this.a) {
            case 0:
                iy5 iy5Var = (iy5) this.b;
                fw3 fw3Var = iy5Var.J;
                ((GestureDetector) iy5Var.O.b).onTouchEvent(motionEvent);
                VelocityTracker velocityTracker = iy5Var.K;
                if (velocityTracker != null) {
                    velocityTracker.addMovement(motionEvent);
                }
                if (iy5Var.x != -1) {
                    int actionMasked = motionEvent.getActionMasked();
                    int findPointerIndex = motionEvent.findPointerIndex(iy5Var.x);
                    if (findPointerIndex >= 0) {
                        iy5Var.j(actionMasked, findPointerIndex, motionEvent);
                    }
                    pd9 pd9Var = iy5Var.c;
                    if (pd9Var != null) {
                        int i = 0;
                        if (actionMasked != 1) {
                            if (actionMasked != 2) {
                                if (actionMasked != 3) {
                                    if (actionMasked == 6) {
                                        int actionIndex = motionEvent.getActionIndex();
                                        if (motionEvent.getPointerId(actionIndex) == iy5Var.x) {
                                            if (actionIndex == 0) {
                                                i = 1;
                                            }
                                            iy5Var.x = motionEvent.getPointerId(i);
                                            iy5Var.t(iy5Var.F, actionIndex, motionEvent);
                                            return;
                                        }
                                        return;
                                    }
                                    return;
                                }
                                VelocityTracker velocityTracker2 = iy5Var.K;
                                if (velocityTracker2 != null) {
                                    velocityTracker2.clear();
                                }
                            } else if (findPointerIndex >= 0) {
                                iy5Var.t(iy5Var.F, findPointerIndex, motionEvent);
                                iy5Var.p(pd9Var);
                                iy5Var.I.removeCallbacks(fw3Var);
                                fw3Var.run();
                                iy5Var.I.invalidate();
                                return;
                            } else {
                                return;
                            }
                        }
                        iy5Var.q(null, 0);
                        iy5Var.x = -1;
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
        throw new UnsupportedOperationException("Method not decompiled: defpackage.dy5.b(androidx.recyclerview.widget.RecyclerView, android.view.MotionEvent):boolean");
    }

    @Override
    public final void c(boolean z) {
        byte b = this.a;
        Object obj = this.b;
        switch (b) {
            case 0:
                if (z) {
                    ((iy5) obj).q(null, 0);
                    return;
                }
                return;
            default:
                ((mc9) obj).M0(true);
                return;
        }
    }

    public dy5(iy5 iy5Var) {
        this.b = iy5Var;
    }

    private final void d(RecyclerView recyclerView, MotionEvent motionEvent) {
    }
}
