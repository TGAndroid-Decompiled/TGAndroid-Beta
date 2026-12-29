package defpackage;

import android.content.Context;
import android.view.GestureDetector;
import android.view.MotionEvent;
import android.view.VelocityTracker;
import androidx.recyclerview.widget.RecyclerView;
public final class i16 implements rh9 {
    public final byte a = 1;
    public final Object b;

    public i16(ch9 ch9Var, Context context) {
        this.b = ch9Var;
        zd3 zd3Var = new zd3(context, new vg9(this));
        ch9Var.O1 = zd3Var;
        ((l05) zd3Var.b).t = false;
    }

    @Override
    public final void a(RecyclerView recyclerView, MotionEvent motionEvent) {
        switch (this.a) {
            case 0:
                n16 n16Var = (n16) this.b;
                ru3 ru3Var = n16Var.M;
                ((GestureDetector) n16Var.R.b).onTouchEvent(motionEvent);
                VelocityTracker velocityTracker = n16Var.N;
                if (velocityTracker != null) {
                    velocityTracker.addMovement(motionEvent);
                }
                if (n16Var.x != -1) {
                    int actionMasked = motionEvent.getActionMasked();
                    int findPointerIndex = motionEvent.findPointerIndex(n16Var.x);
                    if (findPointerIndex >= 0) {
                        n16Var.j(actionMasked, findPointerIndex, motionEvent);
                    }
                    ci9 ci9Var = n16Var.c;
                    if (ci9Var != null) {
                        int i = 0;
                        if (actionMasked != 1) {
                            if (actionMasked != 2) {
                                if (actionMasked != 3) {
                                    if (actionMasked == 6) {
                                        int actionIndex = motionEvent.getActionIndex();
                                        if (motionEvent.getPointerId(actionIndex) == n16Var.x) {
                                            if (actionIndex == 0) {
                                                i = 1;
                                            }
                                            n16Var.x = motionEvent.getPointerId(i);
                                            n16Var.t(n16Var.I, actionIndex, motionEvent);
                                            return;
                                        }
                                        return;
                                    }
                                    return;
                                }
                                VelocityTracker velocityTracker2 = n16Var.N;
                                if (velocityTracker2 != null) {
                                    velocityTracker2.clear();
                                }
                            } else if (findPointerIndex >= 0) {
                                n16Var.t(n16Var.I, findPointerIndex, motionEvent);
                                n16Var.p(ci9Var);
                                n16Var.L.removeCallbacks(ru3Var);
                                ru3Var.run();
                                n16Var.L.invalidate();
                                return;
                            } else {
                                return;
                            }
                        }
                        n16Var.q(null, 0);
                        n16Var.x = -1;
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
        throw new UnsupportedOperationException("Method not decompiled: defpackage.i16.b(androidx.recyclerview.widget.RecyclerView, android.view.MotionEvent):boolean");
    }

    @Override
    public final void c(boolean z) {
        byte b = this.a;
        Object obj = this.b;
        switch (b) {
            case 0:
                if (z) {
                    ((n16) obj).q(null, 0);
                    return;
                }
                return;
            default:
                ((ch9) obj).P0(true);
                return;
        }
    }

    public i16(n16 n16Var) {
        this.b = n16Var;
    }

    private final void d(RecyclerView recyclerView, MotionEvent motionEvent) {
    }
}
