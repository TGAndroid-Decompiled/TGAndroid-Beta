package defpackage;

import android.content.Context;
import android.view.GestureDetector;
import android.view.MotionEvent;
import android.view.VelocityTracker;
import androidx.recyclerview.widget.RecyclerView;
public final class jx5 implements nc9 {
    public final byte a = 0;
    public final Object b;

    public jx5(tb9 tb9Var, Context context) {
        this.b = tb9Var;
        uh4 uh4Var = new uh4(context, new mb9(this));
        tb9Var.L1 = uh4Var;
        ((hx4) uh4Var.b).t = false;
    }

    @Override
    public final void a(RecyclerView recyclerView, MotionEvent motionEvent) {
        switch (this.a) {
            case 0:
                ox5 ox5Var = (ox5) this.b;
                mv3 mv3Var = ox5Var.J;
                ((GestureDetector) ox5Var.O.a).onTouchEvent(motionEvent);
                VelocityTracker velocityTracker = ox5Var.K;
                if (velocityTracker != null) {
                    velocityTracker.addMovement(motionEvent);
                }
                if (ox5Var.x != -1) {
                    int actionMasked = motionEvent.getActionMasked();
                    int findPointerIndex = motionEvent.findPointerIndex(ox5Var.x);
                    if (findPointerIndex >= 0) {
                        ox5Var.j(actionMasked, findPointerIndex, motionEvent);
                    }
                    yc9 yc9Var = ox5Var.c;
                    if (yc9Var != null) {
                        int i = 0;
                        if (actionMasked != 1) {
                            if (actionMasked != 2) {
                                if (actionMasked != 3) {
                                    if (actionMasked == 6) {
                                        int actionIndex = motionEvent.getActionIndex();
                                        if (motionEvent.getPointerId(actionIndex) == ox5Var.x) {
                                            if (actionIndex == 0) {
                                                i = 1;
                                            }
                                            ox5Var.x = motionEvent.getPointerId(i);
                                            ox5Var.t(ox5Var.F, actionIndex, motionEvent);
                                            return;
                                        }
                                        return;
                                    }
                                    return;
                                }
                                VelocityTracker velocityTracker2 = ox5Var.K;
                                if (velocityTracker2 != null) {
                                    velocityTracker2.clear();
                                }
                            } else if (findPointerIndex >= 0) {
                                ox5Var.t(ox5Var.F, findPointerIndex, motionEvent);
                                ox5Var.p(yc9Var);
                                ox5Var.I.removeCallbacks(mv3Var);
                                mv3Var.run();
                                ox5Var.I.invalidate();
                                return;
                            } else {
                                return;
                            }
                        }
                        ox5Var.q(null, 0);
                        ox5Var.x = -1;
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
        throw new UnsupportedOperationException("Method not decompiled: defpackage.jx5.b(androidx.recyclerview.widget.RecyclerView, android.view.MotionEvent):boolean");
    }

    @Override
    public final void c(boolean z) {
        byte b = this.a;
        Object obj = this.b;
        switch (b) {
            case 0:
                if (z) {
                    ((ox5) obj).q(null, 0);
                    return;
                }
                return;
            default:
                ((tb9) obj).M0(true);
                return;
        }
    }

    public jx5(ox5 ox5Var) {
        this.b = ox5Var;
    }

    private final void d(RecyclerView recyclerView, MotionEvent motionEvent) {
    }
}
