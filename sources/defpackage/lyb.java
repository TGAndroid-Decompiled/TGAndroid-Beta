package defpackage;

import android.content.Context;
import android.graphics.Canvas;
import android.view.GestureDetector;
import android.view.MotionEvent;
public final class lyb extends qd2 {
    public final GestureDetector Nd;
    public final yl Od;
    public final yl Pd;
    public final int Qd;
    public final myb Rd;

    public lyb(myb mybVar, Context context, int i, nvb nvbVar, Context context2, int i2) {
        super(context, i, false, null, nvbVar);
        this.Rd = mybVar;
        this.Qd = i2;
        this.Nd = new GestureDetector(context2, new bo3(this, (byte) 2));
        n63 n63Var = n63.g;
        this.Od = new yl(this, 180L, n63Var, 0);
        this.Pd = new yl(this, 180L, n63Var, 0);
    }

    @Override
    public final void dispatchDraw(Canvas canvas) {
        int i;
        int w0;
        int w02;
        gh7 gh7Var;
        k97 messageObject = getMessageObject();
        yl ylVar = this.Pd;
        yl ylVar2 = this.Od;
        uc0 uc0Var = this.D7;
        if (messageObject != null && getMessageObject().e1 >= 0) {
            int i2 = getMessageObject().e1;
            if (i2 >= 14) {
                hh7 hh7Var = qh7.s1(uic.t0).H3;
                if (hh7Var != null) {
                    gh7Var = hh7Var.d(i2);
                } else {
                    gh7Var = null;
                }
                if (gh7Var != null) {
                    int f = gh7Var.f();
                    w0 = svb.w0(svb.p8[uc0.e(f)], this.fc);
                    w02 = svb.w0(svb.q8[uc0.e(f)], this.fc);
                } else {
                    long j = i2;
                    w0 = svb.w0(svb.p8[uc0.d(j)], this.fc);
                    w02 = svb.w0(svb.q8[uc0.d(j)], this.fc);
                }
            } else {
                long j2 = i2;
                w0 = svb.w0(svb.p8[uc0.d(j2)], this.fc);
                w02 = svb.w0(svb.q8[uc0.d(j2)], this.fc);
            }
            uc0Var.h(ylVar2.a(w0, false), ylVar.a(w02, false));
        } else {
            ylVar2.a(uc0Var.b(), false);
            boolean z = uc0Var.g;
            int i3 = uc0Var.e;
            if (z) {
                qvb i4 = svb.I.i(false);
                rvb rvbVar = svb.I;
                if (i4 != null) {
                    i = i4.c;
                } else {
                    i = 0;
                }
                i3 = svb.B(rvbVar, i, i3);
            }
            ylVar.a(i3, false);
        }
        if (getAvatarImage() != null && getAvatarImage().O0 != 0.0f) {
            getAvatarImage().i0(getAvatarImage().L0, (getMeasuredHeight() - getAvatarImage().O0) - ul.M(4.0f), getAvatarImage().N0, getAvatarImage().O0);
            getAvatarImage().q0((int) (getAvatarImage().O0 / 2.0f));
            getAvatarImage().h(canvas, null);
        } else if (this.Qd == 2) {
            invalidate();
        }
        super.dispatchDraw(canvas);
    }

    @Override
    public final boolean onTouchEvent(MotionEvent motionEvent) {
        if (this.Rd.a()) {
            return super.onTouchEvent(motionEvent);
        }
        this.Nd.onTouchEvent(motionEvent);
        return true;
    }
}
