package defpackage;

import android.content.Context;
import android.view.GestureDetector;
import android.view.MotionEvent;
import android.view.VelocityTracker;
import androidx.recyclerview.widget.RecyclerView;
public final class h16 implements ri9 {
    public final byte a = 1;
    public final Object b;

    public h16(bi9 bi9Var, Context context) {
        this.b = bi9Var;
        gm3 gm3Var = new gm3(context, new uh9(this));
        bi9Var.L1 = gm3Var;
        ((pz4) gm3Var.b).t = false;
    }

    @Override
    public final void a(RecyclerView recyclerView, MotionEvent motionEvent) {
        switch (this.a) {
            case 0:
                m16 m16Var = (m16) this.b;
                gx3 gx3Var = m16Var.J;
                ((GestureDetector) m16Var.O.b).onTouchEvent(motionEvent);
                VelocityTracker velocityTracker = m16Var.K;
                if (velocityTracker != null) {
                    velocityTracker.addMovement(motionEvent);
                }
                if (m16Var.x != -1) {
                    int actionMasked = motionEvent.getActionMasked();
                    int findPointerIndex = motionEvent.findPointerIndex(m16Var.x);
                    if (findPointerIndex >= 0) {
                        m16Var.j(actionMasked, findPointerIndex, motionEvent);
                    }
                    cj9 cj9Var = m16Var.c;
                    if (cj9Var != null) {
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
                                            m16Var.t(m16Var.F, actionIndex, motionEvent);
                                            return;
                                        }
                                        return;
                                    }
                                    return;
                                }
                                VelocityTracker velocityTracker2 = m16Var.K;
                                if (velocityTracker2 != null) {
                                    velocityTracker2.clear();
                                }
                            } else if (findPointerIndex >= 0) {
                                m16Var.t(m16Var.F, findPointerIndex, motionEvent);
                                m16Var.p(cj9Var);
                                m16Var.I.removeCallbacks(gx3Var);
                                gx3Var.run();
                                m16Var.I.invalidate();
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
                ((bi9) obj).P0(true);
                return;
        }
    }

    public h16(m16 m16Var) {
        this.b = m16Var;
    }

    private final void d(RecyclerView recyclerView, MotionEvent motionEvent) {
    }
}
