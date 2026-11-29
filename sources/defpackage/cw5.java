package defpackage;

import android.content.Context;
import android.view.GestureDetector;
import android.view.MotionEvent;
import android.view.VelocityTracker;
import androidx.recyclerview.widget.RecyclerView;
public final class cw5 implements ma9 {
    public final byte a = 0;
    public final Object b;

    public cw5(u99 u99Var, Context context) {
        this.b = u99Var;
        tk3 tk3Var = new tk3(context, new n99(this));
        u99Var.L1 = tk3Var;
        ((kw4) tk3Var.b).t = false;
    }

    @Override
    public final void a(RecyclerView recyclerView, MotionEvent motionEvent) {
        switch (this.a) {
            case 0:
                hw5 hw5Var = (hw5) this.b;
                e14 e14Var = hw5Var.J;
                ((GestureDetector) hw5Var.O.b).onTouchEvent(motionEvent);
                VelocityTracker velocityTracker = hw5Var.K;
                if (velocityTracker != null) {
                    velocityTracker.addMovement(motionEvent);
                }
                if (hw5Var.x != -1) {
                    int actionMasked = motionEvent.getActionMasked();
                    int findPointerIndex = motionEvent.findPointerIndex(hw5Var.x);
                    if (findPointerIndex >= 0) {
                        hw5Var.j(actionMasked, findPointerIndex, motionEvent);
                    }
                    xa9 xa9Var = hw5Var.c;
                    if (xa9Var != null) {
                        int i = 0;
                        if (actionMasked != 1) {
                            if (actionMasked != 2) {
                                if (actionMasked != 3) {
                                    if (actionMasked == 6) {
                                        int actionIndex = motionEvent.getActionIndex();
                                        if (motionEvent.getPointerId(actionIndex) == hw5Var.x) {
                                            if (actionIndex == 0) {
                                                i = 1;
                                            }
                                            hw5Var.x = motionEvent.getPointerId(i);
                                            hw5Var.t(hw5Var.F, actionIndex, motionEvent);
                                            return;
                                        }
                                        return;
                                    }
                                    return;
                                }
                                VelocityTracker velocityTracker2 = hw5Var.K;
                                if (velocityTracker2 != null) {
                                    velocityTracker2.clear();
                                }
                            } else if (findPointerIndex >= 0) {
                                hw5Var.t(hw5Var.F, findPointerIndex, motionEvent);
                                hw5Var.p(xa9Var);
                                hw5Var.I.removeCallbacks(e14Var);
                                e14Var.run();
                                hw5Var.I.invalidate();
                                return;
                            } else {
                                return;
                            }
                        }
                        hw5Var.q(null, 0);
                        hw5Var.x = -1;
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
        throw new UnsupportedOperationException("Method not decompiled: defpackage.cw5.b(androidx.recyclerview.widget.RecyclerView, android.view.MotionEvent):boolean");
    }

    @Override
    public final void c(boolean z) {
        byte b = this.a;
        Object obj = this.b;
        switch (b) {
            case 0:
                if (z) {
                    ((hw5) obj).q(null, 0);
                    return;
                }
                return;
            default:
                ((u99) obj).K0(true);
                return;
        }
    }

    public cw5(hw5 hw5Var) {
        this.b = hw5Var;
    }

    private final void d(RecyclerView recyclerView, MotionEvent motionEvent) {
    }
}
