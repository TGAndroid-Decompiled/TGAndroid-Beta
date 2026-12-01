package defpackage;

import android.content.Context;
import android.graphics.Canvas;
import android.view.GestureDetector;
import android.view.MotionEvent;
public final class rvb extends yc2 {
    public final GestureDetector Md;
    public final kl Nd;
    public final kl Od;
    public final int Pd;
    public final svb Qd;

    public rvb(svb svbVar, Context context, int i, vsb vsbVar, Context context2, int i2) {
        super(context, i, false, null, vsbVar);
        this.Qd = svbVar;
        this.Pd = i2;
        this.Md = new GestureDetector(context2, new cn3(this, (byte) 2));
        q53 q53Var = q53.g;
        this.Nd = new kl(this, 180L, q53Var, 0);
        this.Od = new kl(this, 180L, q53Var, 0);
    }

    @Override
    public final void dispatchDraw(Canvas canvas) {
        int i;
        int v0;
        int v02;
        vf7 vf7Var;
        z77 messageObject = getMessageObject();
        kl klVar = this.Od;
        kl klVar2 = this.Nd;
        bc0 bc0Var = this.B7;
        if (messageObject != null && getMessageObject().e1 >= 0) {
            int i2 = getMessageObject().e1;
            if (i2 >= 14) {
                wf7 wf7Var = fg7.s1(yfc.t0).F3;
                if (wf7Var != null) {
                    vf7Var = wf7Var.d(i2);
                } else {
                    vf7Var = null;
                }
                if (vf7Var != null) {
                    int f = vf7Var.f();
                    v0 = zsb.v0(zsb.p8[bc0.e(f)], this.dc);
                    v02 = zsb.v0(zsb.q8[bc0.e(f)], this.dc);
                } else {
                    long j = i2;
                    v0 = zsb.v0(zsb.p8[bc0.d(j)], this.dc);
                    v02 = zsb.v0(zsb.q8[bc0.d(j)], this.dc);
                }
            } else {
                long j2 = i2;
                v0 = zsb.v0(zsb.p8[bc0.d(j2)], this.dc);
                v02 = zsb.v0(zsb.q8[bc0.d(j2)], this.dc);
            }
            bc0Var.h(klVar2.a(v0, false), klVar.a(v02, false));
        } else {
            klVar2.a(bc0Var.b(), false);
            boolean z = bc0Var.g;
            int i3 = bc0Var.e;
            if (z) {
                xsb i4 = zsb.I.i(false);
                ysb ysbVar = zsb.I;
                if (i4 != null) {
                    i = i4.c;
                } else {
                    i = 0;
                }
                i3 = zsb.B(ysbVar, i, i3);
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
