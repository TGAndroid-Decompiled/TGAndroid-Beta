package defpackage;

import android.content.Context;
import android.graphics.Canvas;
import android.view.GestureDetector;
import android.view.MotionEvent;
public final class mxe extends hc2 {
    public final GestureDetector Ye;
    public final tm Ze;
    public final tm af;
    public final int bf;
    public final pxe cf;

    public mxe(pxe pxeVar, Context context, int i, wue wueVar, Context context2, int i2) {
        super(context, i, false, null, wueVar);
        this.cf = pxeVar;
        this.bf = i2;
        this.Ye = new GestureDetector(context2, new nn3(this, (byte) 3));
        t43 t43Var = t43.g;
        this.Ze = new tm(this, 180L, t43Var, 0);
        this.af = new tm(this, 180L, t43Var, 0);
    }

    @Override
    public final void dispatchDraw(Canvas canvas) {
        int i;
        int u0;
        int u02;
        wf7 wf7Var;
        z77 messageObject = getMessageObject();
        tm tmVar = this.af;
        tm tmVar2 = this.Ze;
        nd0 nd0Var = this.J7;
        if (messageObject != null && getMessageObject().e1 >= 0) {
            int i2 = getMessageObject().e1;
            if (i2 >= 14) {
                a01 a01Var = gg7.w1(zhf.w0).K3;
                if (a01Var != null) {
                    wf7Var = a01Var.g(i2);
                } else {
                    wf7Var = null;
                }
                if (wf7Var != null) {
                    int f = wf7Var.f();
                    u0 = ave.u0(ave.j8[nd0.e(f)], this.Dc);
                    u02 = ave.u0(ave.k8[nd0.e(f)], this.Dc);
                } else {
                    long j = i2;
                    u0 = ave.u0(ave.j8[nd0.d(j)], this.Dc);
                    u02 = ave.u0(ave.k8[nd0.d(j)], this.Dc);
                }
            } else {
                long j2 = i2;
                u0 = ave.u0(ave.j8[nd0.d(j2)], this.Dc);
                u02 = ave.u0(ave.k8[nd0.d(j2)], this.Dc);
            }
            nd0Var.h(tmVar2.a(u0, false), tmVar.a(u02, false));
        } else {
            tmVar2.a(nd0Var.b(), false);
            boolean z = nd0Var.g;
            int i3 = nd0Var.e;
            if (z) {
                yue i4 = ave.I.i(false);
                zue zueVar = ave.I;
                if (i4 != null) {
                    i = i4.c;
                } else {
                    i = 0;
                }
                i3 = ave.y(zueVar, i, i3);
            }
            tmVar.a(i3, false);
        }
        if (getAvatarImage() != null && getAvatarImage().R0 != 0.0f) {
            getAvatarImage().g0(getAvatarImage().O0, (getMeasuredHeight() - getAvatarImage().R0) - pm.M(4.0f), getAvatarImage().Q0, getAvatarImage().R0);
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
