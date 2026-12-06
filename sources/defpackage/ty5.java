package defpackage;

import android.content.Context;
import android.view.GestureDetector;
import android.view.MotionEvent;
import android.view.VelocityTracker;
import androidx.recyclerview.widget.RecyclerView;
public final class ty5 implements te9 {
    public final byte a = 1;
    public final Object b;

    public ty5(ce9 ce9Var, Context context) {
        this.b = ce9Var;
        kt4 kt4Var = new kt4(context, new vd9(this));
        ce9Var.L1 = kt4Var;
        ((qy4) kt4Var.b).t = false;
    }

    @Override
    public final void a(RecyclerView recyclerView, MotionEvent motionEvent) {
        switch (this.a) {
            case 0:
                yy5 yy5Var = (yy5) this.b;
                lw3 lw3Var = yy5Var.J;
                ((GestureDetector) yy5Var.O.b).onTouchEvent(motionEvent);
                VelocityTracker velocityTracker = yy5Var.K;
                if (velocityTracker != null) {
                    velocityTracker.addMovement(motionEvent);
                }
                if (yy5Var.x != -1) {
                    int actionMasked = motionEvent.getActionMasked();
                    int findPointerIndex = motionEvent.findPointerIndex(yy5Var.x);
                    if (findPointerIndex >= 0) {
                        yy5Var.j(actionMasked, findPointerIndex, motionEvent);
                    }
                    ef9 ef9Var = yy5Var.c;
                    if (ef9Var != null) {
                        int i = 0;
                        if (actionMasked != 1) {
                            if (actionMasked != 2) {
                                if (actionMasked != 3) {
                                    if (actionMasked == 6) {
                                        int actionIndex = motionEvent.getActionIndex();
                                        if (motionEvent.getPointerId(actionIndex) == yy5Var.x) {
                                            if (actionIndex == 0) {
                                                i = 1;
                                            }
                                            yy5Var.x = motionEvent.getPointerId(i);
                                            yy5Var.t(yy5Var.F, actionIndex, motionEvent);
                                            return;
                                        }
                                        return;
                                    }
                                    return;
                                }
                                VelocityTracker velocityTracker2 = yy5Var.K;
                                if (velocityTracker2 != null) {
                                    velocityTracker2.clear();
                                }
                            } else if (findPointerIndex >= 0) {
                                yy5Var.t(yy5Var.F, findPointerIndex, motionEvent);
                                yy5Var.p(ef9Var);
                                yy5Var.I.removeCallbacks(lw3Var);
                                lw3Var.run();
                                yy5Var.I.invalidate();
                                return;
                            } else {
                                return;
                            }
                        }
                        yy5Var.q(null, 0);
                        yy5Var.x = -1;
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
        throw new UnsupportedOperationException("Method not decompiled: defpackage.ty5.b(androidx.recyclerview.widget.RecyclerView, android.view.MotionEvent):boolean");
    }

    @Override
    public final void c(boolean z) {
        byte b = this.a;
        Object obj = this.b;
        switch (b) {
            case 0:
                if (z) {
                    ((yy5) obj).q(null, 0);
                    return;
                }
                return;
            default:
                ((ce9) obj).N0(true);
                return;
        }
    }

    public ty5(yy5 yy5Var) {
        this.b = yy5Var;
    }

    private final void d(RecyclerView recyclerView, MotionEvent motionEvent) {
    }
}
