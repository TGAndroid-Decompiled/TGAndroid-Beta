package defpackage;

import android.content.Context;
import android.graphics.Point;
import android.os.SystemClock;
import android.view.MotionEvent;
import android.view.VelocityTracker;
import android.view.ViewConfiguration;
import org.telegram.ui.Components.ChatActivityEnterView;
public class r64 extends nba {
    public float A0;
    public boolean B0;
    public float C0;
    public float D0;
    public boolean E0;
    public boolean F0;
    public VelocityTracker G0;
    public final i84 H0;
    public final int y0;
    public boolean z0;

    public r64(i84 i84Var, Context context, f6c f6cVar) {
        super(f6cVar, context, i84Var.l2);
        this.H0 = i84Var;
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
            i84 i84Var = this.H0;
            if (i84Var.S0 != null && Math.abs(motionEvent.getRawY() - this.D0) >= this.y0) {
                this.E0 = true;
                this.D0 = motionEvent.getRawY();
                ((lwc) i84Var.S0).d();
                if (this.z0) {
                    i84Var.h.i();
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
        i84 i84Var = this.H0;
        rz3 rz3Var = i84Var.i2;
        y54 y54Var = i84Var.h;
        if (this.s != null) {
            return super.onTouchEvent(motionEvent);
        }
        if (this.B0) {
            this.B0 = false;
            this.A0 = motionEvent.getX();
        }
        if (motionEvent.getAction() == 0 || motionEvent.getAction() == 2) {
            i84Var.a2 = motionEvent.getRawX();
        }
        if (motionEvent.getAction() == 0) {
            this.F0 = false;
            this.E0 = false;
            this.C0 = motionEvent.getRawX();
            this.D0 = motionEvent.getRawY();
        } else if (!this.E0 && !this.F0 && i84Var.S0 != null) {
            float abs = Math.abs(motionEvent.getRawX() - this.C0);
            float f = this.y0;
            if (abs >= f && canScrollHorizontally((int) (this.C0 - motionEvent.getRawX()))) {
                this.F0 = true;
                cm.r(rz3Var);
                i84Var.b2 = true;
                i84Var.Y();
            } else if (Math.abs(motionEvent.getRawY() - this.D0) >= f) {
                this.E0 = true;
                this.D0 = motionEvent.getRawY();
                ((lwc) i84Var.S0).d();
                if (this.z0) {
                    y54Var.i();
                    this.z0 = false;
                }
            }
        }
        if (i84Var.b2 && (motionEvent.getAction() == 1 || motionEvent.getAction() == 3)) {
            cm.g3(rz3Var, 1500L);
        }
        if (this.E0) {
            VelocityTracker velocityTracker = this.G0;
            if (velocityTracker == null) {
                velocityTracker = VelocityTracker.obtain();
                this.G0 = velocityTracker;
            }
            velocityTracker.addMovement(motionEvent);
            if (motionEvent.getAction() != 1 && motionEvent.getAction() != 3) {
                q64 q64Var = i84Var.S0;
                int round = Math.round(motionEvent.getRawY() - this.D0);
                lwc lwcVar = (lwc) q64Var;
                ChatActivityEnterView chatActivityEnterView = (ChatActivityEnterView) lwcVar.c;
                if (lwcVar.a()) {
                    Point point = cm.q;
                    if (point.x > point.y) {
                        i = chatActivityEnterView.q3;
                    } else {
                        i = chatActivityEnterView.p3;
                    }
                    int max = Math.max(Math.min(round + lwcVar.b, 0), -(chatActivityEnterView.v4 - i));
                    if (chatActivityEnterView.U8 == null) {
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
                q64 q64Var2 = i84Var.S0;
                if (action == 1) {
                    lwc lwcVar2 = (lwc) q64Var2;
                    ChatActivityEnterView chatActivityEnterView2 = (ChatActivityEnterView) lwcVar2.c;
                    if (lwcVar2.a()) {
                        chatActivityEnterView2.w4 = false;
                        if ((!lwcVar2.a || yVelocity < cm.M(200.0f)) && (lwcVar2.a || yVelocity > cm.M(-200.0f))) {
                            boolean z = lwcVar2.a;
                            float f3 = chatActivityEnterView2.u4;
                            if (!z ? f3 < 0.4f : f3 > 0.6f) {
                                chatActivityEnterView2.c2(z, true, true, true);
                            }
                        }
                        chatActivityEnterView2.c2(!lwcVar2.a, true, true, true);
                    }
                } else {
                    lwc lwcVar3 = (lwc) q64Var2;
                    ChatActivityEnterView chatActivityEnterView3 = (ChatActivityEnterView) lwcVar3.c;
                    if (chatActivityEnterView3.p4) {
                        chatActivityEnterView3.w4 = false;
                        chatActivityEnterView3.c2(lwcVar3.a, true, false, true);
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
                if (!y54Var.Q) {
                    y54Var.i0 = true;
                    y54Var.setScrollState(1);
                    y54Var.V = 0.0f;
                    y54Var.a0 = 0.0f;
                    VelocityTracker velocityTracker2 = y54Var.d0;
                    if (velocityTracker2 == null) {
                        y54Var.d0 = VelocityTracker.obtain();
                    } else {
                        velocityTracker2.clear();
                    }
                    long uptimeMillis = SystemClock.uptimeMillis();
                    MotionEvent obtain = MotionEvent.obtain(uptimeMillis, uptimeMillis, 0, 0.0f, 0.0f, 0);
                    y54Var.d0.addMovement(obtain);
                    obtain.recycle();
                    this.z0 = true;
                    getTranslationX();
                }
            } else if (this.z0 && this.A0 - motionEvent.getX() > 0.0f && y54Var.i0) {
                y54Var.i();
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
                y54Var.i();
                this.z0 = false;
            }
        }
        if (!this.z0 && !super.onTouchEvent(motionEvent)) {
            return false;
        }
        return true;
    }
}
