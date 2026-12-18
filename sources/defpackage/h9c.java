package defpackage;

import android.content.Context;
import android.graphics.Canvas;
import android.view.GestureDetector;
import android.view.MotionEvent;
public final class h9c extends bf2 {
    public final GestureDetector qe;
    public final gm re;
    public final gm se;
    public final int te;
    public final k9c ue;

    public h9c(k9c k9cVar, Context context, int i, f6c f6cVar, Context context2, int i2) {
        super(context, i, false, null, f6cVar);
        this.ue = k9cVar;
        this.te = i2;
        this.qe = new GestureDetector(context2, new fr3(this, (byte) 3));
        i83 i83Var = i83.g;
        this.re = new gm(this, 180L, i83Var, 0);
        this.se = new gm(this, 180L, i83Var, 0);
    }

    @Override
    public final void dispatchDraw(Canvas canvas) {
        int i;
        int u0;
        int u02;
        uo7 uo7Var;
        ug7 messageObject = getMessageObject();
        gm gmVar = this.se;
        gm gmVar2 = this.re;
        ld0 ld0Var = this.J7;
        if (messageObject != null && getMessageObject().e1 >= 0) {
            int i2 = getMessageObject().e1;
            if (i2 >= 14) {
                vo7 vo7Var = ep7.s1(ztc.w0).K3;
                if (vo7Var != null) {
                    uo7Var = vo7Var.d(i2);
                } else {
                    uo7Var = null;
                }
                if (uo7Var != null) {
                    int f = uo7Var.f();
                    u0 = j6c.u0(j6c.j8[ld0.e(f)], this.pc);
                    u02 = j6c.u0(j6c.k8[ld0.e(f)], this.pc);
                } else {
                    long j = i2;
                    u0 = j6c.u0(j6c.j8[ld0.d(j)], this.pc);
                    u02 = j6c.u0(j6c.k8[ld0.d(j)], this.pc);
                }
            } else {
                long j2 = i2;
                u0 = j6c.u0(j6c.j8[ld0.d(j2)], this.pc);
                u02 = j6c.u0(j6c.k8[ld0.d(j2)], this.pc);
            }
            ld0Var.h(gmVar2.a(u0, false), gmVar.a(u02, false));
        } else {
            gmVar2.a(ld0Var.b(), false);
            boolean z = ld0Var.g;
            int i3 = ld0Var.e;
            if (z) {
                h6c i4 = j6c.I.i(false);
                i6c i6cVar = j6c.I;
                if (i4 != null) {
                    i = i4.c;
                } else {
                    i = 0;
                }
                i3 = j6c.y(i6cVar, i, i3);
            }
            gmVar.a(i3, false);
        }
        if (getAvatarImage() != null && getAvatarImage().R0 != 0.0f) {
            getAvatarImage().h0(getAvatarImage().O0, (getMeasuredHeight() - getAvatarImage().R0) - cm.M(4.0f), getAvatarImage().Q0, getAvatarImage().R0);
            getAvatarImage().p0((int) (getAvatarImage().R0 / 2.0f));
            getAvatarImage().g(canvas);
        } else if (this.te == 2) {
            invalidate();
        }
        super.dispatchDraw(canvas);
    }

    @Override
    public final boolean onTouchEvent(MotionEvent motionEvent) {
        if (this.ue.a()) {
            return super.onTouchEvent(motionEvent);
        }
        this.qe.onTouchEvent(motionEvent);
        return true;
    }
}
