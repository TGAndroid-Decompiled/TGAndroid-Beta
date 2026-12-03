package defpackage;

import android.content.Context;
import android.graphics.Point;
import android.os.SystemClock;
import android.view.MotionEvent;
import android.view.VelocityTracker;
import android.view.ViewConfiguration;
import org.telegram.ui.Components.ChatActivityEnterView;
public class a34 extends h0a {
    public float A0;
    public boolean B0;
    public boolean C0;
    public VelocityTracker D0;
    public final s44 E0;
    public final int v0;
    public boolean w0;
    public float x0;
    public boolean y0;
    public float z0;

    public a34(s44 s44Var, Context context, stb stbVar) {
        super(stbVar, context, s44Var.j2);
        this.E0 = s44Var;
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
            s44 s44Var = this.E0;
            if (s44Var.P0 != null && Math.abs(motionEvent.getRawY() - this.A0) >= this.v0) {
                this.B0 = true;
                this.A0 = motionEvent.getRawY();
                ((djc) s44Var.P0).d();
                if (this.w0) {
                    s44Var.h.i();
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
        s44 s44Var = this.E0;
        gw3 gw3Var = s44Var.g2;
        h24 h24Var = s44Var.h;
        if (this.s != null) {
            return super.onTouchEvent(motionEvent);
        }
        if (this.y0) {
            this.y0 = false;
            this.x0 = motionEvent.getX();
        }
        if (motionEvent.getAction() == 0 || motionEvent.getAction() == 2) {
            s44Var.X1 = motionEvent.getRawX();
        }
        if (motionEvent.getAction() == 0) {
            this.C0 = false;
            this.B0 = false;
            this.z0 = motionEvent.getRawX();
            this.A0 = motionEvent.getRawY();
        } else if (!this.B0 && !this.C0 && s44Var.P0 != null) {
            float abs = Math.abs(motionEvent.getRawX() - this.z0);
            float f = this.v0;
            if (abs >= f && canScrollHorizontally((int) (this.z0 - motionEvent.getRawX()))) {
                this.C0 = true;
                pl.r(gw3Var);
                s44Var.Y1 = true;
                s44Var.Z();
            } else if (Math.abs(motionEvent.getRawY() - this.A0) >= f) {
                this.B0 = true;
                this.A0 = motionEvent.getRawY();
                ((djc) s44Var.P0).d();
                if (this.w0) {
                    h24Var.i();
                    this.w0 = false;
                }
            }
        }
        if (s44Var.Y1 && (motionEvent.getAction() == 1 || motionEvent.getAction() == 3)) {
            pl.f3(gw3Var, 1500L);
        }
        if (this.B0) {
            VelocityTracker velocityTracker = this.D0;
            if (velocityTracker == null) {
                velocityTracker = VelocityTracker.obtain();
                this.D0 = velocityTracker;
            }
            velocityTracker.addMovement(motionEvent);
            if (motionEvent.getAction() != 1 && motionEvent.getAction() != 3) {
                z24 z24Var = s44Var.P0;
                int round = Math.round(motionEvent.getRawY() - this.A0);
                djc djcVar = (djc) z24Var;
                ChatActivityEnterView chatActivityEnterView = (ChatActivityEnterView) djcVar.c;
                if (djcVar.a()) {
                    Point point = pl.q;
                    if (point.x > point.y) {
                        i = chatActivityEnterView.n3;
                    } else {
                        i = chatActivityEnterView.m3;
                    }
                    int max = Math.max(Math.min(round + djcVar.b, 0), -(chatActivityEnterView.s4 - i));
                    if (chatActivityEnterView.J7 == null) {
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
                z24 z24Var2 = s44Var.P0;
                if (action == 1) {
                    djc djcVar2 = (djc) z24Var2;
                    ChatActivityEnterView chatActivityEnterView2 = (ChatActivityEnterView) djcVar2.c;
                    if (djcVar2.a()) {
                        chatActivityEnterView2.t4 = false;
                        if ((!djcVar2.a || yVelocity < pl.M(200.0f)) && (djcVar2.a || yVelocity > pl.M(-200.0f))) {
                            boolean z = djcVar2.a;
                            float f3 = chatActivityEnterView2.r4;
                            if (!z ? f3 < 0.4f : f3 > 0.6f) {
                                chatActivityEnterView2.Z1(z, true, true, true);
                            }
                        }
                        chatActivityEnterView2.Z1(!djcVar2.a, true, true, true);
                    }
                } else {
                    djc djcVar3 = (djc) z24Var2;
                    ChatActivityEnterView chatActivityEnterView3 = (ChatActivityEnterView) djcVar3.c;
                    if (chatActivityEnterView3.m4) {
                        chatActivityEnterView3.t4 = false;
                        chatActivityEnterView3.Z1(djcVar3.a, true, false, true);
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
                if (!h24Var.N) {
                    h24Var.f0 = true;
                    h24Var.setScrollState(1);
                    h24Var.S = 0.0f;
                    h24Var.U = 0.0f;
                    VelocityTracker velocityTracker2 = h24Var.a0;
                    if (velocityTracker2 == null) {
                        h24Var.a0 = VelocityTracker.obtain();
                    } else {
                        velocityTracker2.clear();
                    }
                    long uptimeMillis = SystemClock.uptimeMillis();
                    MotionEvent obtain = MotionEvent.obtain(uptimeMillis, uptimeMillis, 0, 0.0f, 0.0f, 0);
                    h24Var.a0.addMovement(obtain);
                    obtain.recycle();
                    this.w0 = true;
                    getTranslationX();
                }
            } else if (this.w0 && this.x0 - motionEvent.getX() > 0.0f && h24Var.f0) {
                h24Var.i();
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
                h24Var.i();
                this.w0 = false;
            }
        }
        if (!this.w0 && !super.onTouchEvent(motionEvent)) {
            return false;
        }
        return true;
    }
}
