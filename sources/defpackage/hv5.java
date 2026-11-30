package defpackage;

import android.content.Context;
import android.view.GestureDetector;
import android.view.MotionEvent;
import android.view.VelocityTracker;
import androidx.recyclerview.widget.RecyclerView;
public final class hv5 implements ca9 {
    public final byte a = 1;
    public final Object b;

    public hv5(l99 l99Var, Context context) {
        this.b = l99Var;
        ui4 ui4Var = new ui4(context, new e99(this));
        l99Var.L1 = ui4Var;
        ((pv4) ui4Var.b).t = false;
    }

    @Override
    public final void a(RecyclerView recyclerView, MotionEvent motionEvent) {
        switch (this.a) {
            case 0:
                mv5 mv5Var = (mv5) this.b;
                i04 i04Var = mv5Var.J;
                ((GestureDetector) mv5Var.O.b).onTouchEvent(motionEvent);
                VelocityTracker velocityTracker = mv5Var.K;
                if (velocityTracker != null) {
                    velocityTracker.addMovement(motionEvent);
                }
                if (mv5Var.x != -1) {
                    int actionMasked = motionEvent.getActionMasked();
                    int findPointerIndex = motionEvent.findPointerIndex(mv5Var.x);
                    if (findPointerIndex >= 0) {
                        mv5Var.j(actionMasked, findPointerIndex, motionEvent);
                    }
                    na9 na9Var = mv5Var.c;
                    if (na9Var != null) {
                        int i = 0;
                        if (actionMasked != 1) {
                            if (actionMasked != 2) {
                                if (actionMasked != 3) {
                                    if (actionMasked == 6) {
                                        int actionIndex = motionEvent.getActionIndex();
                                        if (motionEvent.getPointerId(actionIndex) == mv5Var.x) {
                                            if (actionIndex == 0) {
                                                i = 1;
                                            }
                                            mv5Var.x = motionEvent.getPointerId(i);
                                            mv5Var.t(mv5Var.F, actionIndex, motionEvent);
                                            return;
                                        }
                                        return;
                                    }
                                    return;
                                }
                                VelocityTracker velocityTracker2 = mv5Var.K;
                                if (velocityTracker2 != null) {
                                    velocityTracker2.clear();
                                }
                            } else if (findPointerIndex >= 0) {
                                mv5Var.t(mv5Var.F, findPointerIndex, motionEvent);
                                mv5Var.p(na9Var);
                                mv5Var.I.removeCallbacks(i04Var);
                                i04Var.run();
                                mv5Var.I.invalidate();
                                return;
                            } else {
                                return;
                            }
                        }
                        mv5Var.q(null, 0);
                        mv5Var.x = -1;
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
        throw new UnsupportedOperationException("Method not decompiled: defpackage.hv5.b(androidx.recyclerview.widget.RecyclerView, android.view.MotionEvent):boolean");
    }

    @Override
    public final void c(boolean z) {
        byte b = this.a;
        Object obj = this.b;
        switch (b) {
            case 0:
                if (z) {
                    ((mv5) obj).q(null, 0);
                    return;
                }
                return;
            default:
                ((l99) obj).L0(true);
                return;
        }
    }

    public hv5(mv5 mv5Var) {
        this.b = mv5Var;
    }

    private final void d(RecyclerView recyclerView, MotionEvent motionEvent) {
    }
}
