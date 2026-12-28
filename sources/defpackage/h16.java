package defpackage;

import android.content.Context;
import android.view.GestureDetector;
import android.view.MotionEvent;
import android.view.VelocityTracker;
import androidx.recyclerview.widget.RecyclerView;
public final class h16 implements zf9 {
    public final byte a = 1;
    public final Object b;

    public h16(kf9 kf9Var, Context context) {
        this.b = kf9Var;
        yd3 yd3Var = new yd3(context, new df9(this));
        kf9Var.O1 = yd3Var;
        ((k05) yd3Var.b).t = false;
    }

    @Override
    public final void a(RecyclerView recyclerView, MotionEvent motionEvent) {
        switch (this.a) {
            case 0:
                m16 m16Var = (m16) this.b;
                qu3 qu3Var = m16Var.M;
                ((GestureDetector) m16Var.R.b).onTouchEvent(motionEvent);
                VelocityTracker velocityTracker = m16Var.N;
                if (velocityTracker != null) {
                    velocityTracker.addMovement(motionEvent);
                }
                if (m16Var.x != -1) {
                    int actionMasked = motionEvent.getActionMasked();
                    int findPointerIndex = motionEvent.findPointerIndex(m16Var.x);
                    if (findPointerIndex >= 0) {
                        m16Var.j(actionMasked, findPointerIndex, motionEvent);
                    }
                    kg9 kg9Var = m16Var.c;
                    if (kg9Var != null) {
                        int i = 0;
                        if (actionMasked != 1) {
                            if (actionMasked != 2) {
                                if (actionMasked != 3) {
                                    if (actionMasked == 6) {
                                        int actionIndex = motionEvent.getActionIndex();
                                        if (motionEvent.getPointerId(actionIndex) == m16Var.x) {
                                            if (actionIndex == 0) {
                                                i = 1;
                                            }
                                            m16Var.x = motionEvent.getPointerId(i);
                                            m16Var.t(m16Var.I, actionIndex, motionEvent);
                                            return;
                                        }
                                        return;
                                    }
                                    return;
                                }
                                VelocityTracker velocityTracker2 = m16Var.N;
                                if (velocityTracker2 != null) {
                                    velocityTracker2.clear();
                                }
                            } else if (findPointerIndex >= 0) {
                                m16Var.t(m16Var.I, findPointerIndex, motionEvent);
                                m16Var.p(kg9Var);
                                m16Var.L.removeCallbacks(qu3Var);
                                qu3Var.run();
                                m16Var.L.invalidate();
                                return;
                            } else {
                                return;
                            }
                        }
                        m16Var.q(null, 0);
                        m16Var.x = -1;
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
        throw new UnsupportedOperationException("Method not decompiled: defpackage.h16.b(androidx.recyclerview.widget.RecyclerView, android.view.MotionEvent):boolean");
    }

    @Override
    public final void c(boolean z) {
        byte b = this.a;
        Object obj = this.b;
        switch (b) {
            case 0:
                if (z) {
                    ((m16) obj).q(null, 0);
                    return;
                }
                return;
            default:
                ((kf9) obj).P0(true);
                return;
        }
    }

    public h16(m16 m16Var) {
        this.b = m16Var;
    }

    private final void d(RecyclerView recyclerView, MotionEvent motionEvent) {
    }
}
