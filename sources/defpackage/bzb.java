package defpackage;

import android.content.Context;
import android.graphics.Canvas;
import android.view.GestureDetector;
import android.view.MotionEvent;
public final class bzb extends td2 {
    public final GestureDetector Yd;
    public final em Zd;
    public final em ae;
    public final int be;
    public final czb ce;

    public bzb(czb czbVar, Context context, int i, ewb ewbVar, Context context2, int i2) {
        super(context, i, false, null, ewbVar);
        this.ce = czbVar;
        this.be = i2;
        this.Yd = new GestureDetector(context2, new do3(this, (byte) 2));
        r63 r63Var = r63.g;
        this.Zd = new em(this, 180L, r63Var, 0);
        this.ae = new em(this, 180L, r63Var, 0);
    }

    @Override
    public final void dispatchDraw(Canvas canvas) {
        int i;
        int w0;
        int w02;
        ai7 ai7Var;
        ca7 messageObject = getMessageObject();
        em emVar = this.ae;
        em emVar2 = this.Zd;
        zc0 zc0Var = this.D7;
        if (messageObject != null && getMessageObject().e1 >= 0) {
            int i2 = getMessageObject().e1;
            if (i2 >= 14) {
                bi7 bi7Var = li7.s1(djc.t0).H3;
                if (bi7Var != null) {
                    ai7Var = bi7Var.d(i2);
                } else {
                    ai7Var = null;
                }
                if (ai7Var != null) {
                    int f = ai7Var.f();
                    w0 = jwb.w0(jwb.p8[zc0.e(f)], this.fc);
                    w02 = jwb.w0(jwb.q8[zc0.e(f)], this.fc);
                } else {
                    long j = i2;
                    w0 = jwb.w0(jwb.p8[zc0.d(j)], this.fc);
                    w02 = jwb.w0(jwb.q8[zc0.d(j)], this.fc);
                }
            } else {
                long j2 = i2;
                w0 = jwb.w0(jwb.p8[zc0.d(j2)], this.fc);
                w02 = jwb.w0(jwb.q8[zc0.d(j2)], this.fc);
            }
            zc0Var.h(emVar2.a(w0, false), emVar.a(w02, false));
        } else {
            emVar2.a(zc0Var.b(), false);
            boolean z = zc0Var.g;
            int i3 = zc0Var.e;
            if (z) {
                hwb i4 = jwb.I.i(false);
                iwb iwbVar = jwb.I;
                if (i4 != null) {
                    i = i4.c;
                } else {
                    i = 0;
                }
                i3 = jwb.B(iwbVar, i, i3);
            }
            emVar.a(i3, false);
        }
        if (getAvatarImage() != null && getAvatarImage().O0 != 0.0f) {
            getAvatarImage().i0(getAvatarImage().L0, (getMeasuredHeight() - getAvatarImage().O0) - am.M(4.0f), getAvatarImage().N0, getAvatarImage().O0);
            getAvatarImage().q0((int) (getAvatarImage().O0 / 2.0f));
            getAvatarImage().h(canvas, null);
        } else if (this.be == 2) {
            invalidate();
        }
        super.dispatchDraw(canvas);
    }

    @Override
    public final boolean onTouchEvent(MotionEvent motionEvent) {
        if (this.ce.a()) {
            return super.onTouchEvent(motionEvent);
        }
        this.Yd.onTouchEvent(motionEvent);
        return true;
    }
}
