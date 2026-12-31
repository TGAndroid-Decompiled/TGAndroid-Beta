package defpackage;

import android.content.Context;
import android.graphics.Point;
import android.os.SystemClock;
import android.view.MotionEvent;
import android.view.VelocityTracker;
import android.view.ViewConfiguration;
import org.telegram.ui.Components.ChatActivityEnterView;
public class j24 extends yy9 {
    public float A0;
    public boolean B0;
    public float C0;
    public float D0;
    public boolean E0;
    public boolean F0;
    public VelocityTracker G0;
    public final w34 H0;
    public final int y0;
    public boolean z0;

    public j24(w34 w34Var, Context context, wue wueVar) {
        super(wueVar, context, w34Var.l2);
        this.H0 = w34Var;
        this.B0 = true;
        this.y0 = ViewConfiguration.get(context).getScaledTouchSlop();
    }

    @Override
    public final boolean onInterceptTouchEvent(MotionEvent motionEvent) {
        if (this.s != null) {
            return super.onInterceptTouchEvent(motionEvent);
        }
        if (getParent() != null) {
            getParent().requestDisallowInterceptTouchEvent(true);
        }
        if (motionEvent.getAction() == 0) {
            this.F0 = false;
            this.E0 = false;
            this.C0 = motionEvent.getRawX();
            this.D0 = motionEvent.getRawY();
        } else if (!this.E0 && !this.F0) {
            w34 w34Var = this.H0;
            if (w34Var.S0 != null && Math.abs(motionEvent.getRawY() - this.D0) >= this.y0) {
                this.E0 = true;
                this.D0 = motionEvent.getRawY();
                ((lkf) w34Var.S0).d();
                if (this.z0) {
                    w34Var.h.i();
                    this.z0 = false;
                }
                return true;
            }
        }
        return super.onInterceptTouchEvent(motionEvent);
    }

    @Override
    public final boolean onTouchEvent(MotionEvent motionEvent) {
        int i;
        w34 w34Var = this.H0;
        bt3 bt3Var = w34Var.i2;
        w14 w14Var = w34Var.h;
        if (this.s != null) {
            return super.onTouchEvent(motionEvent);
        }
        if (this.B0) {
            this.B0 = false;
            this.A0 = motionEvent.getX();
        }
        if (motionEvent.getAction() == 0 || motionEvent.getAction() == 2) {
            w34Var.a2 = motionEvent.getRawX();
        }
        if (motionEvent.getAction() == 0) {
            this.F0 = false;
            this.E0 = false;
            this.C0 = motionEvent.getRawX();
            this.D0 = motionEvent.getRawY();
        } else if (!this.E0 && !this.F0 && w34Var.S0 != null) {
            float abs = Math.abs(motionEvent.getRawX() - this.C0);
            float f = this.y0;
            if (abs >= f && canScrollHorizontally((int) (this.C0 - motionEvent.getRawX()))) {
                this.F0 = true;
                pm.r(bt3Var);
                w34Var.b2 = true;
                w34Var.Y();
            } else if (Math.abs(motionEvent.getRawY() - this.D0) >= f) {
                this.E0 = true;
                this.D0 = motionEvent.getRawY();
                ((lkf) w34Var.S0).d();
                if (this.z0) {
                    w14Var.i();
                    this.z0 = false;
                }
            }
        }
        if (w34Var.b2 && (motionEvent.getAction() == 1 || motionEvent.getAction() == 3)) {
            pm.i3(bt3Var, 1500L);
        }
        if (this.E0) {
            VelocityTracker velocityTracker = this.G0;
            if (velocityTracker == null) {
                velocityTracker = VelocityTracker.obtain();
                this.G0 = velocityTracker;
            }
            velocityTracker.addMovement(motionEvent);
            if (motionEvent.getAction() != 1 && motionEvent.getAction() != 3) {
                i24 i24Var = w34Var.S0;
                int round = Math.round(motionEvent.getRawY() - this.D0);
                lkf lkfVar = (lkf) i24Var;
                ChatActivityEnterView chatActivityEnterView = (ChatActivityEnterView) lkfVar.c;
                if (lkfVar.a()) {
                    Point point = pm.q;
                    if (point.x > point.y) {
                        i = chatActivityEnterView.q3;
                    } else {
                        i = chatActivityEnterView.p3;
                    }
                    int max = Math.max(Math.min(round + lkfVar.b, 0), -(chatActivityEnterView.v4 - i));
                    if (chatActivityEnterView.d9 == null) {
                        float f2 = max;
                        chatActivityEnterView.Y0.setTranslationY(f2);
                        chatActivityEnterView.setTranslationY(f2);
                    }
                    chatActivityEnterView.u4 = max / (-(chatActivityEnterView.v4 - i));
                    chatActivityEnterView.e2.invalidate();
                }
            } else {
                this.G0.computeCurrentVelocity(1000);
                float yVelocity = this.G0.getYVelocity();
                this.G0.recycle();
                this.G0 = null;
                int action = motionEvent.getAction();
                i24 i24Var2 = w34Var.S0;
                if (action == 1) {
                    lkf lkfVar2 = (lkf) i24Var2;
                    ChatActivityEnterView chatActivityEnterView2 = (ChatActivityEnterView) lkfVar2.c;
                    if (lkfVar2.a()) {
                        chatActivityEnterView2.w4 = false;
                        if ((!lkfVar2.a || yVelocity < pm.M(200.0f)) && (lkfVar2.a || yVelocity > pm.M(-200.0f))) {
                            boolean z = lkfVar2.a;
                            float f3 = chatActivityEnterView2.u4;
                            if (!z ? f3 < 0.4f : f3 > 0.6f) {
                                chatActivityEnterView2.h2(z, true, true, true);
                            }
                        }
                        chatActivityEnterView2.h2(!lkfVar2.a, true, true, true);
                    }
                } else {
                    lkf lkfVar3 = (lkf) i24Var2;
                    ChatActivityEnterView chatActivityEnterView3 = (ChatActivityEnterView) lkfVar3.c;
                    if (chatActivityEnterView3.p4) {
                        chatActivityEnterView3.w4 = false;
                        chatActivityEnterView3.h2(lkfVar3.a, true, false, true);
                    }
                }
                this.B0 = true;
                this.F0 = false;
                this.E0 = false;
            }
            cancelLongPress();
            return true;
        }
        float translationX = getTranslationX();
        if (getScrollX() == 0 && translationX == 0.0f) {
            if (!this.z0 && this.A0 - motionEvent.getX() < 0.0f) {
                if (!w14Var.Q) {
                    w14Var.i0 = true;
                    w14Var.setScrollState(1);
                    w14Var.V = 0.0f;
                    w14Var.a0 = 0.0f;
                    VelocityTracker velocityTracker2 = w14Var.d0;
                    if (velocityTracker2 == null) {
                        w14Var.d0 = VelocityTracker.obtain();
                    } else {
                        velocityTracker2.clear();
                    }
                    long uptimeMillis = SystemClock.uptimeMillis();
                    MotionEvent obtain = MotionEvent.obtain(uptimeMillis, uptimeMillis, 0, 0.0f, 0.0f, 0);
                    w14Var.d0.addMovement(obtain);
                    obtain.recycle();
                    this.z0 = true;
                    getTranslationX();
                }
            } else if (this.z0 && this.A0 - motionEvent.getX() > 0.0f && w14Var.i0) {
                w14Var.i();
                this.z0 = false;
            }
        }
        if (this.z0) {
            motionEvent.getX();
        }
        this.A0 = motionEvent.getX();
        if (motionEvent.getAction() == 3 || motionEvent.getAction() == 1) {
            this.B0 = true;
            this.F0 = false;
            this.E0 = false;
            if (this.z0) {
                w14Var.i();
                this.z0 = false;
            }
        }
        if (!this.z0 && !super.onTouchEvent(motionEvent)) {
            return false;
        }
        return true;
    }
}
