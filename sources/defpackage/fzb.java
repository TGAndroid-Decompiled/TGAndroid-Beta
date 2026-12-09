package defpackage;

import android.content.Context;
import android.graphics.Canvas;
import android.view.GestureDetector;
import android.view.MotionEvent;
public final class fzb extends vd2 {
    public final GestureDetector Nd;
    public final fm Od;
    public final fm Pd;
    public final int Qd;
    public final gzb Rd;

    public fzb(gzb gzbVar, Context context, int i, iwb iwbVar, Context context2, int i2) {
        super(context, i, false, null, iwbVar);
        this.Rd = gzbVar;
        this.Qd = i2;
        this.Nd = new GestureDetector(context2, new eo3(this, (byte) 2));
        t63 t63Var = t63.g;
        this.Od = new fm(this, 180L, t63Var, 0);
        this.Pd = new fm(this, 180L, t63Var, 0);
    }

    @Override
    public final void dispatchDraw(Canvas canvas) {
        int i;
        int w0;
        int w02;
        ni7 ni7Var;
        pa7 messageObject = getMessageObject();
        fm fmVar = this.Pd;
        fm fmVar2 = this.Od;
        zc0 zc0Var = this.D7;
        if (messageObject != null && getMessageObject().e1 >= 0) {
            int i2 = getMessageObject().e1;
            if (i2 >= 14) {
                oi7 oi7Var = xi7.s1(njc.t0).H3;
                if (oi7Var != null) {
                    ni7Var = oi7Var.d(i2);
                } else {
                    ni7Var = null;
                }
                if (ni7Var != null) {
                    int f = ni7Var.f();
                    w0 = nwb.w0(nwb.p8[zc0.e(f)], this.fc);
                    w02 = nwb.w0(nwb.q8[zc0.e(f)], this.fc);
                } else {
                    long j = i2;
                    w0 = nwb.w0(nwb.p8[zc0.d(j)], this.fc);
                    w02 = nwb.w0(nwb.q8[zc0.d(j)], this.fc);
                }
            } else {
                long j2 = i2;
                w0 = nwb.w0(nwb.p8[zc0.d(j2)], this.fc);
                w02 = nwb.w0(nwb.q8[zc0.d(j2)], this.fc);
            }
            zc0Var.h(fmVar2.a(w0, false), fmVar.a(w02, false));
        } else {
            fmVar2.a(zc0Var.b(), false);
            boolean z = zc0Var.g;
            int i3 = zc0Var.e;
            if (z) {
                lwb i4 = nwb.I.i(false);
                mwb mwbVar = nwb.I;
                if (i4 != null) {
                    i = i4.c;
                } else {
                    i = 0;
                }
                i3 = nwb.B(mwbVar, i, i3);
            }
            fmVar.a(i3, false);
        }
        if (getAvatarImage() != null && getAvatarImage().O0 != 0.0f) {
            getAvatarImage().i0(getAvatarImage().L0, (getMeasuredHeight() - getAvatarImage().O0) - bm.M(4.0f), getAvatarImage().N0, getAvatarImage().O0);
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
