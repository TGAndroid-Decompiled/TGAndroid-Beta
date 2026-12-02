package defpackage;

import android.content.Context;
import android.graphics.Canvas;
import android.view.GestureDetector;
import android.view.MotionEvent;
public final class pwb extends ld2 {
    public final GestureDetector Pd;
    public final sl Qd;
    public final sl Rd;
    public final int Sd;
    public final qwb Td;

    public pwb(qwb qwbVar, Context context, int i, stb stbVar, Context context2, int i2) {
        super(context, i, false, null, stbVar);
        this.Td = qwbVar;
        this.Sd = i2;
        this.Pd = new GestureDetector(context2, new vn3(this, (byte) 2));
        j63 j63Var = j63.g;
        this.Qd = new sl(this, 180L, j63Var, 0);
        this.Rd = new sl(this, 180L, j63Var, 0);
    }

    @Override
    public final void dispatchDraw(Canvas canvas) {
        int i;
        int v0;
        int v02;
        pg7 pg7Var;
        t87 messageObject = getMessageObject();
        sl slVar = this.Rd;
        sl slVar2 = this.Qd;
        oc0 oc0Var = this.E7;
        if (messageObject != null && getMessageObject().e1 >= 0) {
            int i2 = getMessageObject().e1;
            if (i2 >= 14) {
                qg7 qg7Var = zg7.s1(ygc.t0).F3;
                if (qg7Var != null) {
                    pg7Var = qg7Var.d(i2);
                } else {
                    pg7Var = null;
                }
                if (pg7Var != null) {
                    int f = pg7Var.f();
                    v0 = xtb.v0(xtb.p8[oc0.e(f)], this.gc);
                    v02 = xtb.v0(xtb.q8[oc0.e(f)], this.gc);
                } else {
                    long j = i2;
                    v0 = xtb.v0(xtb.p8[oc0.d(j)], this.gc);
                    v02 = xtb.v0(xtb.q8[oc0.d(j)], this.gc);
                }
            } else {
                long j2 = i2;
                v0 = xtb.v0(xtb.p8[oc0.d(j2)], this.gc);
                v02 = xtb.v0(xtb.q8[oc0.d(j2)], this.gc);
            }
            oc0Var.h(slVar2.a(v0, false), slVar.a(v02, false));
        } else {
            slVar2.a(oc0Var.b(), false);
            boolean z = oc0Var.g;
            int i3 = oc0Var.e;
            if (z) {
                vtb i4 = xtb.I.i(false);
                wtb wtbVar = xtb.I;
                if (i4 != null) {
                    i = i4.c;
                } else {
                    i = 0;
                }
                i3 = xtb.B(wtbVar, i, i3);
            }
            slVar.a(i3, false);
        }
        if (getAvatarImage() != null && getAvatarImage().O0 != 0.0f) {
            getAvatarImage().i0(getAvatarImage().L0, (getMeasuredHeight() - getAvatarImage().O0) - ol.M(4.0f), getAvatarImage().N0, getAvatarImage().O0);
            getAvatarImage().q0((int) (getAvatarImage().O0 / 2.0f));
            getAvatarImage().h(canvas, null);
        } else if (this.Sd == 2) {
            invalidate();
        }
        super.dispatchDraw(canvas);
    }

    @Override
    public final boolean onTouchEvent(MotionEvent motionEvent) {
        if (this.Td.a()) {
            return super.onTouchEvent(motionEvent);
        }
        this.Pd.onTouchEvent(motionEvent);
        return true;
    }
}
