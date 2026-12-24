package defpackage;

import android.content.Context;
import android.view.GestureDetector;
import android.view.MotionEvent;
import android.view.VelocityTracker;
import androidx.recyclerview.widget.RecyclerView;
public final class h76 implements kp9 {
    public final byte a = 0;
    public final Object b;

    public h76(uo9 uo9Var, Context context) {
        this.b = uo9Var;
        oo4 oo4Var = new oo4(context, new no9(this));
        uo9Var.O1 = oo4Var;
        ((q45) oo4Var.b).t = false;
    }

    @Override
    public final void a(RecyclerView recyclerView, MotionEvent motionEvent) {
        switch (this.a) {
            case 0:
                m76 m76Var = (m76) this.b;
                z04 z04Var = m76Var.M;
                ((GestureDetector) m76Var.R.b).onTouchEvent(motionEvent);
                VelocityTracker velocityTracker = m76Var.N;
                if (velocityTracker != null) {
                    velocityTracker.addMovement(motionEvent);
                }
                if (m76Var.x != -1) {
                    int actionMasked = motionEvent.getActionMasked();
                    int findPointerIndex = motionEvent.findPointerIndex(m76Var.x);
                    if (findPointerIndex >= 0) {
                        m76Var.j(actionMasked, findPointerIndex, motionEvent);
                    }
                    vp9 vp9Var = m76Var.c;
                    if (vp9Var != null) {
                        int i = 0;
                        if (actionMasked != 1) {
                            if (actionMasked != 2) {
                                if (actionMasked != 3) {
                                    if (actionMasked == 6) {
                                        int actionIndex = motionEvent.getActionIndex();
                                        if (motionEvent.getPointerId(actionIndex) == m76Var.x) {
                                            if (actionIndex == 0) {
                                                i = 1;
                                            }
                                            m76Var.x = motionEvent.getPointerId(i);
                                            m76Var.t(m76Var.I, actionIndex, motionEvent);
                                            return;
                                        }
                                        return;
                                    }
                                    return;
                                }
                                VelocityTracker velocityTracker2 = m76Var.N;
                                if (velocityTracker2 != null) {
                                    velocityTracker2.clear();
                                }
                            } else if (findPointerIndex >= 0) {
                                m76Var.t(m76Var.I, findPointerIndex, motionEvent);
                                m76Var.p(vp9Var);
                                m76Var.L.removeCallbacks(z04Var);
                                z04Var.run();
                                m76Var.L.invalidate();
                                return;
                            } else {
                                return;
                            }
                        }
                        m76Var.q(null, 0);
                        m76Var.x = -1;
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
        throw new UnsupportedOperationException("Method not decompiled: defpackage.h76.b(androidx.recyclerview.widget.RecyclerView, android.view.MotionEvent):boolean");
    }

    @Override
    public final void c(boolean z) {
        byte b = this.a;
        Object obj = this.b;
        switch (b) {
            case 0:
                if (z) {
                    ((m76) obj).q(null, 0);
                    return;
                }
                return;
            default:
                ((uo9) obj).P0(true);
                return;
        }
    }

    public h76(m76 m76Var) {
        this.b = m76Var;
    }

    private final void d(RecyclerView recyclerView, MotionEvent motionEvent) {
    }
}
