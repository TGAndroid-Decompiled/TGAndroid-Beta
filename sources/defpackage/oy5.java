package defpackage;

import android.content.Context;
import android.view.GestureDetector;
import android.view.MotionEvent;
import android.view.VelocityTracker;
import androidx.recyclerview.widget.RecyclerView;
public final class oy5 implements je9 {
    public final byte a = 1;
    public final Object b;

    public oy5(td9 td9Var, Context context) {
        this.b = td9Var;
        yi4 yi4Var = new yi4(context, new md9(this));
        td9Var.L1 = yi4Var;
        ((ky4) yi4Var.b).t = false;
    }

    @Override
    public final void a(RecyclerView recyclerView, MotionEvent motionEvent) {
        switch (this.a) {
            case 0:
                ty5 ty5Var = (ty5) this.b;
                hw3 hw3Var = ty5Var.J;
                ((GestureDetector) ty5Var.O.a).onTouchEvent(motionEvent);
                VelocityTracker velocityTracker = ty5Var.K;
                if (velocityTracker != null) {
                    velocityTracker.addMovement(motionEvent);
                }
                if (ty5Var.x != -1) {
                    int actionMasked = motionEvent.getActionMasked();
                    int findPointerIndex = motionEvent.findPointerIndex(ty5Var.x);
                    if (findPointerIndex >= 0) {
                        ty5Var.j(actionMasked, findPointerIndex, motionEvent);
                    }
                    ue9 ue9Var = ty5Var.c;
                    if (ue9Var != null) {
                        int i = 0;
                        if (actionMasked != 1) {
                            if (actionMasked != 2) {
                                if (actionMasked != 3) {
                                    if (actionMasked == 6) {
                                        int actionIndex = motionEvent.getActionIndex();
                                        if (motionEvent.getPointerId(actionIndex) == ty5Var.x) {
                                            if (actionIndex == 0) {
                                                i = 1;
                                            }
                                            ty5Var.x = motionEvent.getPointerId(i);
                                            ty5Var.t(ty5Var.F, actionIndex, motionEvent);
                                            return;
                                        }
                                        return;
                                    }
                                    return;
                                }
                                VelocityTracker velocityTracker2 = ty5Var.K;
                                if (velocityTracker2 != null) {
                                    velocityTracker2.clear();
                                }
                            } else if (findPointerIndex >= 0) {
                                ty5Var.t(ty5Var.F, findPointerIndex, motionEvent);
                                ty5Var.p(ue9Var);
                                ty5Var.I.removeCallbacks(hw3Var);
                                hw3Var.run();
                                ty5Var.I.invalidate();
                                return;
                            } else {
                                return;
                            }
                        }
                        ty5Var.q(null, 0);
                        ty5Var.x = -1;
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
        throw new UnsupportedOperationException("Method not decompiled: defpackage.oy5.b(androidx.recyclerview.widget.RecyclerView, android.view.MotionEvent):boolean");
    }

    @Override
    public final void c(boolean z) {
        byte b = this.a;
        Object obj = this.b;
        switch (b) {
            case 0:
                if (z) {
                    ((ty5) obj).q(null, 0);
                    return;
                }
                return;
            default:
                ((td9) obj).M0(true);
                return;
        }
    }

    public oy5(ty5 ty5Var) {
        this.b = ty5Var;
    }

    private final void d(RecyclerView recyclerView, MotionEvent motionEvent) {
    }
}
