package defpackage;

import android.content.Context;
import android.graphics.Point;
import android.os.SystemClock;
import android.view.MotionEvent;
import android.view.VelocityTracker;
import android.view.ViewConfiguration;
import org.telegram.ui.Components.ChatActivityEnterView;
public class f24 extends qz9 {
    public float A0;
    public boolean B0;
    public boolean C0;
    public VelocityTracker D0;
    public final x34 E0;
    public final int v0;
    public boolean w0;
    public float x0;
    public boolean y0;
    public float z0;

    public f24(x34 x34Var, Context context, ysb ysbVar) {
        super(ysbVar, context, x34Var.j2);
        this.E0 = x34Var;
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
            x34 x34Var = this.E0;
            if (x34Var.P0 != null && Math.abs(motionEvent.getRawY() - this.A0) >= this.v0) {
                this.B0 = true;
                this.A0 = motionEvent.getRawY();
                ((fic) x34Var.P0).c();
                if (this.w0) {
                    x34Var.h.i();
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
        x34 x34Var = this.E0;
        mv3 mv3Var = x34Var.g2;
        m14 m14Var = x34Var.h;
        if (this.s != null) {
            return super.onTouchEvent(motionEvent);
        }
        if (this.y0) {
            this.y0 = false;
            this.x0 = motionEvent.getX();
        }
        if (motionEvent.getAction() == 0 || motionEvent.getAction() == 2) {
            x34Var.X1 = motionEvent.getRawX();
        }
        if (motionEvent.getAction() == 0) {
            this.C0 = false;
            this.B0 = false;
            this.z0 = motionEvent.getRawX();
            this.A0 = motionEvent.getRawY();
        } else if (!this.B0 && !this.C0 && x34Var.P0 != null) {
            float abs = Math.abs(motionEvent.getRawX() - this.z0);
            float f = this.v0;
            if (abs >= f && canScrollHorizontally((int) (this.z0 - motionEvent.getRawX()))) {
                this.C0 = true;
                gl.r(mv3Var);
                x34Var.Y1 = true;
                x34Var.Z();
            } else if (Math.abs(motionEvent.getRawY() - this.A0) >= f) {
                this.B0 = true;
                this.A0 = motionEvent.getRawY();
                ((fic) x34Var.P0).c();
                if (this.w0) {
                    m14Var.i();
                    this.w0 = false;
                }
            }
        }
        if (x34Var.Y1 && (motionEvent.getAction() == 1 || motionEvent.getAction() == 3)) {
            gl.e3(mv3Var, 1500L);
        }
        if (this.B0) {
            VelocityTracker velocityTracker = this.D0;
            if (velocityTracker == null) {
                velocityTracker = VelocityTracker.obtain();
                this.D0 = velocityTracker;
            }
            velocityTracker.addMovement(motionEvent);
            if (motionEvent.getAction() != 1 && motionEvent.getAction() != 3) {
                e24 e24Var = x34Var.P0;
                int round = Math.round(motionEvent.getRawY() - this.A0);
                fic ficVar = (fic) e24Var;
                ChatActivityEnterView chatActivityEnterView = (ChatActivityEnterView) ficVar.c;
                if (ficVar.a()) {
                    Point point = gl.q;
                    if (point.x > point.y) {
                        i = chatActivityEnterView.n3;
                    } else {
                        i = chatActivityEnterView.m3;
                    }
                    int max = Math.max(Math.min(round + ficVar.b, 0), -(chatActivityEnterView.s4 - i));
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
                e24 e24Var2 = x34Var.P0;
                if (action == 1) {
                    fic ficVar2 = (fic) e24Var2;
                    ChatActivityEnterView chatActivityEnterView2 = (ChatActivityEnterView) ficVar2.c;
                    if (ficVar2.a()) {
                        chatActivityEnterView2.t4 = false;
                        if ((!ficVar2.a || yVelocity < gl.M(200.0f)) && (ficVar2.a || yVelocity > gl.M(-200.0f))) {
                            boolean z = ficVar2.a;
                            float f3 = chatActivityEnterView2.r4;
                            if (!z ? f3 < 0.4f : f3 > 0.6f) {
                                chatActivityEnterView2.a2(z, true, true, true);
                            }
                        }
                        chatActivityEnterView2.a2(!ficVar2.a, true, true, true);
                    }
                } else {
                    fic ficVar3 = (fic) e24Var2;
                    ChatActivityEnterView chatActivityEnterView3 = (ChatActivityEnterView) ficVar3.c;
                    if (chatActivityEnterView3.m4) {
                        chatActivityEnterView3.t4 = false;
                        chatActivityEnterView3.a2(ficVar3.a, true, false, true);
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
                if (!m14Var.N) {
                    m14Var.f0 = true;
                    m14Var.setScrollState(1);
                    m14Var.S = 0.0f;
                    m14Var.U = 0.0f;
                    VelocityTracker velocityTracker2 = m14Var.a0;
                    if (velocityTracker2 == null) {
                        m14Var.a0 = VelocityTracker.obtain();
                    } else {
                        velocityTracker2.clear();
                    }
                    long uptimeMillis = SystemClock.uptimeMillis();
                    MotionEvent obtain = MotionEvent.obtain(uptimeMillis, uptimeMillis, 0, 0.0f, 0.0f, 0);
                    m14Var.a0.addMovement(obtain);
                    obtain.recycle();
                    this.w0 = true;
                    getTranslationX();
                }
            } else if (this.w0 && this.x0 - motionEvent.getX() > 0.0f && m14Var.f0) {
                m14Var.i();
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
                m14Var.i();
                this.w0 = false;
            }
        }
        if (!this.w0 && !super.onTouchEvent(motionEvent)) {
            return false;
        }
        return true;
    }
}
