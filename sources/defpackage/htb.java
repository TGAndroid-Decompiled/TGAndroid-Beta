package defpackage;

import android.content.Context;
import android.graphics.Canvas;
import android.view.GestureDetector;
import android.view.MotionEvent;
public final class htb extends ec2 {
    public final GestureDetector Md;
    public final kl Nd;
    public final kl Od;
    public final int Pd;
    public final itb Qd;

    public htb(itb itbVar, Context context, int i, kqb kqbVar, Context context2, int i2) {
        super(context, i, false, null, kqbVar);
        this.Qd = itbVar;
        this.Pd = i2;
        this.Md = new GestureDetector(context2, new im3(this, (byte) 2));
        t43 t43Var = t43.g;
        this.Nd = new kl(this, 180L, t43Var, 0);
        this.Od = new kl(this, 180L, t43Var, 0);
    }

    @Override
    public final void dispatchDraw(Canvas canvas) {
        int i;
        int v0;
        int v02;
        sd7 sd7Var;
        y57 messageObject = getMessageObject();
        kl klVar = this.Od;
        kl klVar2 = this.Nd;
        rb0 rb0Var = this.B7;
        if (messageObject != null && getMessageObject().e1 >= 0) {
            int i2 = getMessageObject().e1;
            if (i2 >= 14) {
                td7 td7Var = ce7.s1(pdc.t0).F3;
                if (td7Var != null) {
                    sd7Var = td7Var.d(i2);
                } else {
                    sd7Var = null;
                }
                if (sd7Var != null) {
                    int f = sd7Var.f();
                    v0 = pqb.v0(pqb.p8[rb0.e(f)], this.dc);
                    v02 = pqb.v0(pqb.q8[rb0.e(f)], this.dc);
                } else {
                    long j = i2;
                    v0 = pqb.v0(pqb.p8[rb0.d(j)], this.dc);
                    v02 = pqb.v0(pqb.q8[rb0.d(j)], this.dc);
                }
            } else {
                long j2 = i2;
                v0 = pqb.v0(pqb.p8[rb0.d(j2)], this.dc);
                v02 = pqb.v0(pqb.q8[rb0.d(j2)], this.dc);
            }
            rb0Var.h(klVar2.a(v0, false), klVar.a(v02, false));
        } else {
            klVar2.a(rb0Var.b(), false);
            boolean z = rb0Var.g;
            int i3 = rb0Var.e;
            if (z) {
                nqb i4 = pqb.I.i(false);
                oqb oqbVar = pqb.I;
                if (i4 != null) {
                    i = i4.c;
                } else {
                    i = 0;
                }
                i3 = pqb.B(oqbVar, i, i3);
            }
            klVar.a(i3, false);
        }
        if (getAvatarImage() != null && getAvatarImage().O0 != 0.0f) {
            getAvatarImage().i0(getAvatarImage().L0, (getMeasuredHeight() - getAvatarImage().O0) - gl.M(4.0f), getAvatarImage().N0, getAvatarImage().O0);
            getAvatarImage().q0((int) (getAvatarImage().O0 / 2.0f));
            getAvatarImage().h(canvas, null);
        } else if (this.Pd == 2) {
            invalidate();
        }
        super.dispatchDraw(canvas);
    }

    @Override
    public final boolean onTouchEvent(MotionEvent motionEvent) {
        if (this.Qd.a()) {
            return super.onTouchEvent(motionEvent);
        }
        this.Md.onTouchEvent(motionEvent);
        return true;
    }
}
