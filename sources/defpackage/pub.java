package defpackage;

import android.content.Context;
import android.graphics.Canvas;
import android.view.GestureDetector;
import android.view.MotionEvent;
public final class pub extends fc2 {
    public final GestureDetector Md;
    public final ll Nd;
    public final ll Od;
    public final int Pd;
    public final qub Qd;

    public pub(qub qubVar, Context context, int i, trb trbVar, Context context2, int i2) {
        super(context, i, false, null, trbVar);
        this.Qd = qubVar;
        this.Pd = i2;
        this.Md = new GestureDetector(context2, new km3(this, (byte) 2));
        v43 v43Var = v43.g;
        this.Nd = new ll(this, 180L, v43Var, 0);
        this.Od = new ll(this, 180L, v43Var, 0);
    }

    @Override
    public final void dispatchDraw(Canvas canvas) {
        int i;
        int v0;
        int v02;
        ue7 ue7Var;
        a77 messageObject = getMessageObject();
        ll llVar = this.Od;
        ll llVar2 = this.Nd;
        rb0 rb0Var = this.B7;
        if (messageObject != null && getMessageObject().e1 >= 0) {
            int i2 = getMessageObject().e1;
            if (i2 >= 14) {
                ve7 ve7Var = ef7.s1(wec.t0).F3;
                if (ve7Var != null) {
                    ue7Var = ve7Var.d(i2);
                } else {
                    ue7Var = null;
                }
                if (ue7Var != null) {
                    int f = ue7Var.f();
                    v0 = xrb.v0(xrb.p8[rb0.e(f)], this.dc);
                    v02 = xrb.v0(xrb.q8[rb0.e(f)], this.dc);
                } else {
                    long j = i2;
                    v0 = xrb.v0(xrb.p8[rb0.d(j)], this.dc);
                    v02 = xrb.v0(xrb.q8[rb0.d(j)], this.dc);
                }
            } else {
                long j2 = i2;
                v0 = xrb.v0(xrb.p8[rb0.d(j2)], this.dc);
                v02 = xrb.v0(xrb.q8[rb0.d(j2)], this.dc);
            }
            rb0Var.h(llVar2.a(v0, false), llVar.a(v02, false));
        } else {
            llVar2.a(rb0Var.b(), false);
            boolean z = rb0Var.g;
            int i3 = rb0Var.e;
            if (z) {
                vrb i4 = xrb.I.i(false);
                wrb wrbVar = xrb.I;
                if (i4 != null) {
                    i = i4.c;
                } else {
                    i = 0;
                }
                i3 = xrb.B(wrbVar, i, i3);
            }
            llVar.a(i3, false);
        }
        if (getAvatarImage() != null && getAvatarImage().O0 != 0.0f) {
            getAvatarImage().i0(getAvatarImage().L0, (getMeasuredHeight() - getAvatarImage().O0) - hl.M(4.0f), getAvatarImage().N0, getAvatarImage().O0);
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
