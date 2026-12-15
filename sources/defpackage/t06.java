package defpackage;

import android.content.Context;
import android.view.GestureDetector;
import android.view.MotionEvent;
import android.view.VelocityTracker;
import androidx.recyclerview.widget.RecyclerView;
public final class t06 implements tg9 {
    public final byte a = 1;
    public final Object b;

    public t06(dg9 dg9Var, Context context) {
        this.b = dg9Var;
        xl4 xl4Var = new xl4(context, new wf9(this));
        dg9Var.L1 = xl4Var;
        ((iz4) xl4Var.b).t = false;
    }

    @Override
    public final void a(RecyclerView recyclerView, MotionEvent motionEvent) {
        switch (this.a) {
            case 0:
                y06 y06Var = (y06) this.b;
                dx3 dx3Var = y06Var.J;
                ((GestureDetector) y06Var.O.b).onTouchEvent(motionEvent);
                VelocityTracker velocityTracker = y06Var.K;
                if (velocityTracker != null) {
                    velocityTracker.addMovement(motionEvent);
                }
                if (y06Var.x != -1) {
                    int actionMasked = motionEvent.getActionMasked();
                    int findPointerIndex = motionEvent.findPointerIndex(y06Var.x);
                    if (findPointerIndex >= 0) {
                        y06Var.j(actionMasked, findPointerIndex, motionEvent);
                    }
                    eh9 eh9Var = y06Var.c;
                    if (eh9Var != null) {
                        int i = 0;
                        if (actionMasked != 1) {
                            if (actionMasked != 2) {
                                if (actionMasked != 3) {
                                    if (actionMasked == 6) {
                                        int actionIndex = motionEvent.getActionIndex();
                                        if (motionEvent.getPointerId(actionIndex) == y06Var.x) {
                                            if (actionIndex == 0) {
                                                i = 1;
                                            }
                                            y06Var.x = motionEvent.getPointerId(i);
                                            y06Var.t(y06Var.F, actionIndex, motionEvent);
                                            return;
                                        }
                                        return;
                                    }
                                    return;
                                }
                                VelocityTracker velocityTracker2 = y06Var.K;
                                if (velocityTracker2 != null) {
                                    velocityTracker2.clear();
                                }
                            } else if (findPointerIndex >= 0) {
                                y06Var.t(y06Var.F, findPointerIndex, motionEvent);
                                y06Var.p(eh9Var);
                                y06Var.I.removeCallbacks(dx3Var);
                                dx3Var.run();
                                y06Var.I.invalidate();
                                return;
                            } else {
                                return;
                            }
                        }
                        y06Var.q(null, 0);
                        y06Var.x = -1;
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
        throw new UnsupportedOperationException("Method not decompiled: defpackage.t06.b(androidx.recyclerview.widget.RecyclerView, android.view.MotionEvent):boolean");
    }

    @Override
    public final void c(boolean z) {
        byte b = this.a;
        Object obj = this.b;
        switch (b) {
            case 0:
                if (z) {
                    ((y06) obj).q(null, 0);
                    return;
                }
                return;
            default:
                ((dg9) obj).O0(true);
                return;
        }
    }

    public t06(y06 y06Var) {
        this.b = y06Var;
    }

    private final void d(RecyclerView recyclerView, MotionEvent motionEvent) {
    }
}
