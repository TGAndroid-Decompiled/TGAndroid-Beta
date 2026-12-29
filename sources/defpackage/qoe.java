package defpackage;

import android.content.Context;
import android.graphics.Canvas;
import android.view.GestureDetector;
import android.view.MotionEvent;
public final class qoe extends pd2 {
    public final GestureDetector Ye;
    public final rm Ze;
    public final rm af;
    public final int bf;
    public final toe cf;

    public qoe(toe toeVar, Context context, int i, ule uleVar, Context context2, int i2) {
        super(context, i, false, null, uleVar);
        this.cf = toeVar;
        this.bf = i2;
        this.Ye = new GestureDetector(context2, new dp3(this, (byte) 3));
        i63 i63Var = i63.g;
        this.Ze = new rm(this, 180L, i63Var, 0);
        this.af = new rm(this, 180L, i63Var, 0);
    }

    @Override
    public final void dispatchDraw(Canvas canvas) {
        int i;
        int u0;
        int u02;
        ck7 ck7Var;
        dc7 messageObject = getMessageObject();
        rm rmVar = this.af;
        rm rmVar2 = this.Ze;
        sd0 sd0Var = this.J7;
        if (messageObject != null && getMessageObject().e1 >= 0) {
            int i2 = getMessageObject().e1;
            if (i2 >= 14) {
                l01 l01Var = mk7.w1(t9f.w0).K3;
                if (l01Var != null) {
                    ck7Var = l01Var.g(i2);
                } else {
                    ck7Var = null;
                }
                if (ck7Var != null) {
                    int f = ck7Var.f();
                    u0 = yle.u0(yle.j8[sd0.e(f)], this.Dc);
                    u02 = yle.u0(yle.k8[sd0.e(f)], this.Dc);
                } else {
                    long j = i2;
                    u0 = yle.u0(yle.j8[sd0.d(j)], this.Dc);
                    u02 = yle.u0(yle.k8[sd0.d(j)], this.Dc);
                }
            } else {
                long j2 = i2;
                u0 = yle.u0(yle.j8[sd0.d(j2)], this.Dc);
                u02 = yle.u0(yle.k8[sd0.d(j2)], this.Dc);
            }
            sd0Var.h(rmVar2.a(u0, false), rmVar.a(u02, false));
        } else {
            rmVar2.a(sd0Var.b(), false);
            boolean z = sd0Var.g;
            int i3 = sd0Var.e;
            if (z) {
                wle i4 = yle.I.i(false);
                xle xleVar = yle.I;
                if (i4 != null) {
                    i = i4.c;
                } else {
                    i = 0;
                }
                i3 = yle.y(xleVar, i, i3);
            }
            rmVar.a(i3, false);
        }
        if (getAvatarImage() != null && getAvatarImage().R0 != 0.0f) {
            getAvatarImage().g0(getAvatarImage().O0, (getMeasuredHeight() - getAvatarImage().R0) - nm.M(4.0f), getAvatarImage().Q0, getAvatarImage().R0);
            getAvatarImage().o0((int) (getAvatarImage().R0 / 2.0f));
            getAvatarImage().g(canvas);
        } else if (this.bf == 2) {
            invalidate();
        }
        super.dispatchDraw(canvas);
    }

    @Override
    public final boolean onTouchEvent(MotionEvent motionEvent) {
        if (this.cf.a()) {
            return super.onTouchEvent(motionEvent);
        }
        this.Ye.onTouchEvent(motionEvent);
        return true;
    }
}
