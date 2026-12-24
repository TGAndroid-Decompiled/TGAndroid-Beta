package defpackage;

import android.content.Context;
import android.graphics.Canvas;
import android.view.GestureDetector;
import android.view.MotionEvent;
public final class jbc extends eg2 {
    public final GestureDetector Ke;
    public final gn Le;
    public final gn Me;
    public final int Ne;
    public final mbc Oe;

    public jbc(mbc mbcVar, Context context, int i, h8c h8cVar, Context context2, int i2) {
        super(context, i, false, null, h8cVar);
        this.Oe = mbcVar;
        this.Ne = i2;
        this.Ke = new GestureDetector(context2, new js3(this, (byte) 3));
        m93 m93Var = m93.g;
        this.Le = new gn(this, 180L, m93Var, 0);
        this.Me = new gn(this, 180L, m93Var, 0);
    }

    @Override
    public final void dispatchDraw(Canvas canvas) {
        int i;
        int u0;
        int u02;
        fq7 fq7Var;
        fi7 messageObject = getMessageObject();
        gn gnVar = this.Me;
        gn gnVar2 = this.Le;
        le0 le0Var = this.J7;
        if (messageObject != null && getMessageObject().e1 >= 0) {
            int i2 = getMessageObject().e1;
            if (i2 >= 14) {
                gq7 gq7Var = pq7.v1(hwc.w0).K3;
                if (gq7Var != null) {
                    fq7Var = gq7Var.d(i2);
                } else {
                    fq7Var = null;
                }
                if (fq7Var != null) {
                    int f = fq7Var.f();
                    u0 = l8c.u0(l8c.j8[le0.e(f)], this.pc);
                    u02 = l8c.u0(l8c.k8[le0.e(f)], this.pc);
                } else {
                    long j = i2;
                    u0 = l8c.u0(l8c.j8[le0.d(j)], this.pc);
                    u02 = l8c.u0(l8c.k8[le0.d(j)], this.pc);
                }
            } else {
                long j2 = i2;
                u0 = l8c.u0(l8c.j8[le0.d(j2)], this.pc);
                u02 = l8c.u0(l8c.k8[le0.d(j2)], this.pc);
            }
            le0Var.h(gnVar2.a(u0, false), gnVar.a(u02, false));
        } else {
            gnVar2.a(le0Var.b(), false);
            boolean z = le0Var.g;
            int i3 = le0Var.e;
            if (z) {
                j8c i4 = l8c.I.i(false);
                k8c k8cVar = l8c.I;
                if (i4 != null) {
                    i = i4.c;
                } else {
                    i = 0;
                }
                i3 = l8c.y(k8cVar, i, i3);
            }
            gnVar.a(i3, false);
        }
        if (getAvatarImage() != null && getAvatarImage().R0 != 0.0f) {
            getAvatarImage().h0(getAvatarImage().O0, (getMeasuredHeight() - getAvatarImage().R0) - cn.M(4.0f), getAvatarImage().Q0, getAvatarImage().R0);
            getAvatarImage().p0((int) (getAvatarImage().R0 / 2.0f));
            getAvatarImage().g(canvas);
        } else if (this.Ne == 2) {
            invalidate();
        }
        super.dispatchDraw(canvas);
    }

    @Override
    public final boolean onTouchEvent(MotionEvent motionEvent) {
        if (this.Oe.a()) {
            return super.onTouchEvent(motionEvent);
        }
        this.Ke.onTouchEvent(motionEvent);
        return true;
    }
}
