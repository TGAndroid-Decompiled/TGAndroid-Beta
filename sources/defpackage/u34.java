package defpackage;

import android.content.Context;
import android.graphics.Point;
import android.os.SystemClock;
import android.view.MotionEvent;
import android.view.VelocityTracker;
import android.view.ViewConfiguration;
import org.telegram.ui.Components.ChatActivityEnterView;
public class u34 extends r3a {
    public float A0;
    public boolean B0;
    public boolean C0;
    public VelocityTracker D0;
    public final m54 E0;
    public final int v0;
    public boolean w0;
    public float x0;
    public boolean y0;
    public float z0;

    public u34(m54 m54Var, Context context, rxb rxbVar) {
        super(rxbVar, context, m54Var.j2);
        this.E0 = m54Var;
        this.y0 = true;
        this.v0 = ViewConfiguration.get(context).getScaledTouchSlop();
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
            this.C0 = false;
            this.B0 = false;
            this.z0 = motionEvent.getRawX();
            this.A0 = motionEvent.getRawY();
        } else if (!this.B0 && !this.C0) {
            m54 m54Var = this.E0;
            if (m54Var.P0 != null && Math.abs(motionEvent.getRawY() - this.A0) >= this.v0) {
                this.B0 = true;
                this.A0 = motionEvent.getRawY();
                ((dnc) m54Var.P0).d();
                if (this.w0) {
                    m54Var.h.i();
                    this.w0 = false;
                }
                return true;
            }
        }
        return super.onInterceptTouchEvent(motionEvent);
    }

    @Override
    public final boolean onTouchEvent(MotionEvent motionEvent) {
        int i;
        m54 m54Var = this.E0;
        bx3 bx3Var = m54Var.g2;
        b34 b34Var = m54Var.h;
        if (this.s != null) {
            return super.onTouchEvent(motionEvent);
        }
        if (this.y0) {
            this.y0 = false;
            this.x0 = motionEvent.getX();
        }
        if (motionEvent.getAction() == 0 || motionEvent.getAction() == 2) {
            m54Var.X1 = motionEvent.getRawX();
        }
        if (motionEvent.getAction() == 0) {
            this.C0 = false;
            this.B0 = false;
            this.z0 = motionEvent.getRawX();
            this.A0 = motionEvent.getRawY();
        } else if (!this.B0 && !this.C0 && m54Var.P0 != null) {
            float abs = Math.abs(motionEvent.getRawX() - this.z0);
            float f = this.v0;
            if (abs >= f && canScrollHorizontally((int) (this.z0 - motionEvent.getRawX()))) {
                this.C0 = true;
                bm.r(bx3Var);
                m54Var.Y1 = true;
                m54Var.Z();
            } else if (Math.abs(motionEvent.getRawY() - this.A0) >= f) {
                this.B0 = true;
                this.A0 = motionEvent.getRawY();
                ((dnc) m54Var.P0).d();
                if (this.w0) {
                    b34Var.i();
                    this.w0 = false;
                }
            }
        }
        if (m54Var.Y1 && (motionEvent.getAction() == 1 || motionEvent.getAction() == 3)) {
            bm.g3(bx3Var, 1500L);
        }
        if (this.B0) {
            VelocityTracker velocityTracker = this.D0;
            if (velocityTracker == null) {
                velocityTracker = VelocityTracker.obtain();
                this.D0 = velocityTracker;
            }
            velocityTracker.addMovement(motionEvent);
            if (motionEvent.getAction() != 1 && motionEvent.getAction() != 3) {
                t34 t34Var = m54Var.P0;
                int round = Math.round(motionEvent.getRawY() - this.A0);
                dnc dncVar = (dnc) t34Var;
                ChatActivityEnterView chatActivityEnterView = (ChatActivityEnterView) dncVar.c;
                if (dncVar.a()) {
                    Point point = bm.q;
                    if (point.x > point.y) {
                        i = chatActivityEnterView.n3;
                    } else {
                        i = chatActivityEnterView.m3;
                    }
                    int max = Math.max(Math.min(round + dncVar.b, 0), -(chatActivityEnterView.s4 - i));
                    if (chatActivityEnterView.F7 == null) {
                        float f2 = max;
                        chatActivityEnterView.V0.setTranslationY(f2);
                        chatActivityEnterView.setTranslationY(f2);
                    }
                    chatActivityEnterView.r4 = max / (-(chatActivityEnterView.s4 - i));
                    chatActivityEnterView.b2.invalidate();
                }
            } else {
                this.D0.computeCurrentVelocity(1000);
                float yVelocity = this.D0.getYVelocity();
                this.D0.recycle();
                this.D0 = null;
                int action = motionEvent.getAction();
                t34 t34Var2 = m54Var.P0;
                if (action == 1) {
                    dnc dncVar2 = (dnc) t34Var2;
                    ChatActivityEnterView chatActivityEnterView2 = (ChatActivityEnterView) dncVar2.c;
                    if (dncVar2.a()) {
                        chatActivityEnterView2.t4 = false;
                        if ((!dncVar2.a || yVelocity < bm.M(200.0f)) && (dncVar2.a || yVelocity > bm.M(-200.0f))) {
                            boolean z = dncVar2.a;
                            float f3 = chatActivityEnterView2.r4;
                            if (!z ? f3 < 0.4f : f3 > 0.6f) {
                                chatActivityEnterView2.Z1(z, true, true, true);
                            }
                        }
                        chatActivityEnterView2.Z1(!dncVar2.a, true, true, true);
                    }
                } else {
                    dnc dncVar3 = (dnc) t34Var2;
                    ChatActivityEnterView chatActivityEnterView3 = (ChatActivityEnterView) dncVar3.c;
                    if (chatActivityEnterView3.m4) {
                        chatActivityEnterView3.t4 = false;
                        chatActivityEnterView3.Z1(dncVar3.a, true, false, true);
                    }
                }
                this.y0 = true;
                this.C0 = false;
                this.B0 = false;
            }
            cancelLongPress();
            return true;
        }
        float translationX = getTranslationX();
        if (getScrollX() == 0 && translationX == 0.0f) {
            if (!this.w0 && this.x0 - motionEvent.getX() < 0.0f) {
                if (!b34Var.N) {
                    b34Var.f0 = true;
                    b34Var.setScrollState(1);
                    b34Var.S = 0.0f;
                    b34Var.U = 0.0f;
                    VelocityTracker velocityTracker2 = b34Var.a0;
                    if (velocityTracker2 == null) {
                        b34Var.a0 = VelocityTracker.obtain();
                    } else {
                        velocityTracker2.clear();
                    }
                    long uptimeMillis = SystemClock.uptimeMillis();
                    MotionEvent obtain = MotionEvent.obtain(uptimeMillis, uptimeMillis, 0, 0.0f, 0.0f, 0);
                    b34Var.a0.addMovement(obtain);
                    obtain.recycle();
                    this.w0 = true;
                    getTranslationX();
                }
            } else if (this.w0 && this.x0 - motionEvent.getX() > 0.0f && b34Var.f0) {
                b34Var.i();
                this.w0 = false;
            }
        }
        if (this.w0) {
            motionEvent.getX();
        }
        this.x0 = motionEvent.getX();
        if (motionEvent.getAction() == 3 || motionEvent.getAction() == 1) {
            this.y0 = true;
            this.C0 = false;
            this.B0 = false;
            if (this.w0) {
                b34Var.i();
                this.w0 = false;
            }
        }
        if (!this.w0 && !super.onTouchEvent(motionEvent)) {
            return false;
        }
        return true;
    }
}
