package defpackage;

import android.content.Context;
import android.graphics.Canvas;
import android.view.GestureDetector;
import android.view.MotionEvent;
public final class owb extends ld2 {
    public final GestureDetector Pd;
    public final sl Qd;
    public final sl Rd;
    public final int Sd;
    public final pwb Td;

    public owb(pwb pwbVar, Context context, int i, rtb rtbVar, Context context2, int i2) {
        super(context, i, false, null, rtbVar);
        this.Td = pwbVar;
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
        og7 og7Var;
        s87 messageObject = getMessageObject();
        sl slVar = this.Rd;
        sl slVar2 = this.Qd;
        oc0 oc0Var = this.E7;
        if (messageObject != null && getMessageObject().e1 >= 0) {
            int i2 = getMessageObject().e1;
            if (i2 >= 14) {
                pg7 pg7Var = yg7.s1(xgc.t0).F3;
                if (pg7Var != null) {
                    og7Var = pg7Var.d(i2);
                } else {
                    og7Var = null;
                }
                if (og7Var != null) {
                    int f = og7Var.f();
                    v0 = wtb.v0(wtb.p8[oc0.e(f)], this.gc);
                    v02 = wtb.v0(wtb.q8[oc0.e(f)], this.gc);
                } else {
                    long j = i2;
                    v0 = wtb.v0(wtb.p8[oc0.d(j)], this.gc);
                    v02 = wtb.v0(wtb.q8[oc0.d(j)], this.gc);
                }
            } else {
                long j2 = i2;
                v0 = wtb.v0(wtb.p8[oc0.d(j2)], this.gc);
                v02 = wtb.v0(wtb.q8[oc0.d(j2)], this.gc);
            }
            oc0Var.h(slVar2.a(v0, false), slVar.a(v02, false));
        } else {
            slVar2.a(oc0Var.b(), false);
            boolean z = oc0Var.g;
            int i3 = oc0Var.e;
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
