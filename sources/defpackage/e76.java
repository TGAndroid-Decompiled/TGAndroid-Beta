package defpackage;

import android.content.Context;
import android.view.GestureDetector;
import android.view.MotionEvent;
import android.view.VelocityTracker;
import androidx.recyclerview.widget.RecyclerView;
public final class e76 implements ko9 {
    public final byte a = 0;
    public final Object b;

    public e76(un9 un9Var, Context context) {
        this.b = un9Var;
        mo4 mo4Var = new mo4(context, new nn9(this));
        un9Var.O1 = mo4Var;
        ((o45) mo4Var.b).t = false;
    }

    @Override
    public final void a(RecyclerView recyclerView, MotionEvent motionEvent) {
        switch (this.a) {
            case 0:
                j76 j76Var = (j76) this.b;
                x04 x04Var = j76Var.M;
                ((GestureDetector) j76Var.R.b).onTouchEvent(motionEvent);
                VelocityTracker velocityTracker = j76Var.N;
                if (velocityTracker != null) {
                    velocityTracker.addMovement(motionEvent);
                }
                if (j76Var.x != -1) {
                    int actionMasked = motionEvent.getActionMasked();
                    int findPointerIndex = motionEvent.findPointerIndex(j76Var.x);
                    if (findPointerIndex >= 0) {
                        j76Var.j(actionMasked, findPointerIndex, motionEvent);
                    }
                    vo9 vo9Var = j76Var.c;
                    if (vo9Var != null) {
                        int i = 0;
                        if (actionMasked != 1) {
                            if (actionMasked != 2) {
                                if (actionMasked != 3) {
                                    if (actionMasked == 6) {
                                        int actionIndex = motionEvent.getActionIndex();
                                        if (motionEvent.getPointerId(actionIndex) == j76Var.x) {
                                            if (actionIndex == 0) {
                                                i = 1;
                                            }
                                            j76Var.x = motionEvent.getPointerId(i);
                                            j76Var.t(j76Var.I, actionIndex, motionEvent);
                                            return;
                                        }
                                        return;
                                    }
                                    return;
                                }
                                VelocityTracker velocityTracker2 = j76Var.N;
                                if (velocityTracker2 != null) {
                                    velocityTracker2.clear();
                                }
                            } else if (findPointerIndex >= 0) {
                                j76Var.t(j76Var.I, findPointerIndex, motionEvent);
                                j76Var.p(vo9Var);
                                j76Var.L.removeCallbacks(x04Var);
                                x04Var.run();
                                j76Var.L.invalidate();
                                return;
                            } else {
                                return;
                            }
                        }
                        j76Var.q(null, 0);
                        j76Var.x = -1;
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
        throw new UnsupportedOperationException("Method not decompiled: defpackage.e76.b(androidx.recyclerview.widget.RecyclerView, android.view.MotionEvent):boolean");
    }

    @Override
    public final void c(boolean z) {
        byte b = this.a;
        Object obj = this.b;
        switch (b) {
            case 0:
                if (z) {
                    ((j76) obj).q(null, 0);
                    return;
                }
                return;
            default:
                ((un9) obj).P0(true);
                return;
        }
    }

    public e76(j76 j76Var) {
        this.b = j76Var;
    }

    private final void d(RecyclerView recyclerView, MotionEvent motionEvent) {
    }
}
