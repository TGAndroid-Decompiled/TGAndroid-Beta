package defpackage;

import android.content.Context;
import android.graphics.Point;
import android.os.SystemClock;
import android.view.MotionEvent;
import android.view.VelocityTracker;
import android.view.ViewConfiguration;
import org.telegram.ui.Components.ChatActivityEnterView;
public class f14 extends hx9 {
    public float A0;
    public boolean B0;
    public boolean C0;
    public VelocityTracker D0;
    public final x24 E0;
    public final int v0;
    public boolean w0;
    public float x0;
    public boolean y0;
    public float z0;

    public f14(x24 x24Var, Context context, kqb kqbVar) {
        super(kqbVar, context, x24Var.j2);
        this.E0 = x24Var;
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
            x24 x24Var = this.E0;
            if (x24Var.P0 != null && Math.abs(motionEvent.getRawY() - this.A0) >= this.v0) {
                this.B0 = true;
                this.A0 = motionEvent.getRawY();
                ((tfc) x24Var.P0).c();
                if (this.w0) {
                    x24Var.h.i();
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
        x24 x24Var = this.E0;
        i04 i04Var = x24Var.g2;
        m04 m04Var = x24Var.h;
        if (this.s != null) {
            return super.onTouchEvent(motionEvent);
        }
        if (this.y0) {
            this.y0 = false;
            this.x0 = motionEvent.getX();
        }
        if (motionEvent.getAction() == 0 || motionEvent.getAction() == 2) {
            x24Var.X1 = motionEvent.getRawX();
        }
        if (motionEvent.getAction() == 0) {
            this.C0 = false;
            this.B0 = false;
            this.z0 = motionEvent.getRawX();
            this.A0 = motionEvent.getRawY();
        } else if (!this.B0 && !this.C0 && x24Var.P0 != null) {
            float abs = Math.abs(motionEvent.getRawX() - this.z0);
            float f = this.v0;
            if (abs >= f && canScrollHorizontally((int) (this.z0 - motionEvent.getRawX()))) {
                this.C0 = true;
                gl.r(i04Var);
                x24Var.Y1 = true;
                x24Var.Y();
            } else if (Math.abs(motionEvent.getRawY() - this.A0) >= f) {
                this.B0 = true;
                this.A0 = motionEvent.getRawY();
                ((tfc) x24Var.P0).c();
                if (this.w0) {
                    m04Var.i();
                    this.w0 = false;
                }
            }
        }
        if (x24Var.Y1 && (motionEvent.getAction() == 1 || motionEvent.getAction() == 3)) {
            gl.e3(i04Var, 1500L);
        }
        if (this.B0) {
            VelocityTracker velocityTracker = this.D0;
            if (velocityTracker == null) {
                velocityTracker = VelocityTracker.obtain();
                this.D0 = velocityTracker;
            }
            velocityTracker.addMovement(motionEvent);
            if (motionEvent.getAction() != 1 && motionEvent.getAction() != 3) {
                e14 e14Var = x24Var.P0;
                int round = Math.round(motionEvent.getRawY() - this.A0);
                tfc tfcVar = (tfc) e14Var;
                ChatActivityEnterView chatActivityEnterView = (ChatActivityEnterView) tfcVar.c;
                if (tfcVar.a()) {
                    Point point = gl.q;
                    if (point.x > point.y) {
                        i = chatActivityEnterView.n3;
                    } else {
                        i = chatActivityEnterView.m3;
                    }
                    int max = Math.max(Math.min(round + tfcVar.b, 0), -(chatActivityEnterView.s4 - i));
                    if (chatActivityEnterView.I7 == null) {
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
                e14 e14Var2 = x24Var.P0;
                if (action == 1) {
                    tfc tfcVar2 = (tfc) e14Var2;
                    ChatActivityEnterView chatActivityEnterView2 = (ChatActivityEnterView) tfcVar2.c;
                    if (tfcVar2.a()) {
                        chatActivityEnterView2.t4 = false;
                        if ((!tfcVar2.a || yVelocity < gl.M(200.0f)) && (tfcVar2.a || yVelocity > gl.M(-200.0f))) {
                            boolean z = tfcVar2.a;
                            float f3 = chatActivityEnterView2.r4;
                            if (!z ? f3 < 0.4f : f3 > 0.6f) {
                                chatActivityEnterView2.a2(z, true, true, true);
                            }
                        }
                        chatActivityEnterView2.a2(!tfcVar2.a, true, true, true);
                    }
                } else {
                    tfc tfcVar3 = (tfc) e14Var2;
                    ChatActivityEnterView chatActivityEnterView3 = (ChatActivityEnterView) tfcVar3.c;
                    if (chatActivityEnterView3.m4) {
                        chatActivityEnterView3.t4 = false;
                        chatActivityEnterView3.a2(tfcVar3.a, true, false, true);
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
                if (!m04Var.N) {
                    m04Var.f0 = true;
                    m04Var.setScrollState(1);
                    m04Var.S = 0.0f;
                    m04Var.U = 0.0f;
                    VelocityTracker velocityTracker2 = m04Var.a0;
                    if (velocityTracker2 == null) {
                        m04Var.a0 = VelocityTracker.obtain();
                    } else {
                        velocityTracker2.clear();
                    }
                    long uptimeMillis = SystemClock.uptimeMillis();
                    MotionEvent obtain = MotionEvent.obtain(uptimeMillis, uptimeMillis, 0, 0.0f, 0.0f, 0);
                    m04Var.a0.addMovement(obtain);
                    obtain.recycle();
                    this.w0 = true;
                    getTranslationX();
                }
            } else if (this.w0 && this.x0 - motionEvent.getX() > 0.0f && m04Var.f0) {
                m04Var.i();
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
                m04Var.i();
                this.w0 = false;
            }
        }
        if (!this.w0 && !super.onTouchEvent(motionEvent)) {
            return false;
        }
        return true;
    }
}
