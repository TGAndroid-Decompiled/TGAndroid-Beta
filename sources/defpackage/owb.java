package defpackage;

import android.content.Context;
import android.graphics.Canvas;
import android.view.GestureDetector;
import android.view.MotionEvent;
public final class owb extends md2 {
    public final GestureDetector Pd;
    public final tl Qd;
    public final tl Rd;
    public final int Sd;
    public final pwb Td;

    public owb(pwb pwbVar, Context context, int i, stb stbVar, Context context2, int i2) {
        super(context, i, false, null, stbVar);
        this.Td = pwbVar;
        this.Sd = i2;
        this.Pd = new GestureDetector(context2, new wn3(this, (byte) 2));
        k63 k63Var = k63.g;
        this.Qd = new tl(this, 180L, k63Var, 0);
        this.Rd = new tl(this, 180L, k63Var, 0);
    }

    @Override
    public final void dispatchDraw(Canvas canvas) {
        int i;
        int v0;
        int v02;
        qg7 qg7Var;
        u87 messageObject = getMessageObject();
        tl tlVar = this.Rd;
        tl tlVar2 = this.Qd;
        pc0 pc0Var = this.E7;
        if (messageObject != null && getMessageObject().e1 >= 0) {
            int i2 = getMessageObject().e1;
            if (i2 >= 14) {
                rg7 rg7Var = ah7.s1(ygc.t0).H3;
                if (rg7Var != null) {
                    qg7Var = rg7Var.d(i2);
                } else {
                    qg7Var = null;
                }
                if (qg7Var != null) {
                    int f = qg7Var.f();
                    v0 = wtb.v0(wtb.p8[pc0.e(f)], this.gc);
                    v02 = wtb.v0(wtb.q8[pc0.e(f)], this.gc);
                } else {
                    long j = i2;
                    v0 = wtb.v0(wtb.p8[pc0.d(j)], this.gc);
                    v02 = wtb.v0(wtb.q8[pc0.d(j)], this.gc);
                }
            } else {
                long j2 = i2;
                v0 = wtb.v0(wtb.p8[pc0.d(j2)], this.gc);
                v02 = wtb.v0(wtb.q8[pc0.d(j2)], this.gc);
            }
            pc0Var.h(tlVar2.a(v0, false), tlVar.a(v02, false));
        } else {
            tlVar2.a(pc0Var.b(), false);
            boolean z = pc0Var.g;
            int i3 = pc0Var.e;
            if (z) {
                utb i4 = wtb.I.i(false);
                vtb vtbVar = wtb.I;
                if (i4 != null) {
                    i = i4.c;
                } else {
                    i = 0;
                }
                i3 = wtb.B(vtbVar, i, i3);
            }
            tlVar.a(i3, false);
        }
        if (getAvatarImage() != null && getAvatarImage().O0 != 0.0f) {
            getAvatarImage().i0(getAvatarImage().L0, (getMeasuredHeight() - getAvatarImage().O0) - pl.M(4.0f), getAvatarImage().N0, getAvatarImage().O0);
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
