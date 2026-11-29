package defpackage;

import android.content.Context;
import android.graphics.Canvas;
import android.view.GestureDetector;
import android.view.MotionEvent;
public final class utb extends bd2 {
    public final GestureDetector Md;
    public final lm Nd;
    public final lm Od;
    public final int Pd;
    public final vtb Qd;

    public utb(vtb vtbVar, Context context, int i, wqb wqbVar, Context context2, int i2) {
        super(context, i, false, null, wqbVar);
        this.Qd = vtbVar;
        this.Pd = i2;
        this.Md = new GestureDetector(context2, new fn3(this, (byte) 2));
        r53 r53Var = r53.g;
        this.Nd = new lm(this, 180L, r53Var, 0);
        this.Od = new lm(this, 180L, r53Var, 0);
    }

    @Override
    public final void dispatchDraw(Canvas canvas) {
        int i;
        int v0;
        int v02;
        oe7 oe7Var;
        s67 messageObject = getMessageObject();
        lm lmVar = this.Od;
        lm lmVar2 = this.Nd;
        rc0 rc0Var = this.B7;
        if (messageObject != null && getMessageObject().e1 >= 0) {
            int i2 = getMessageObject().e1;
            if (i2 >= 14) {
                pe7 pe7Var = ye7.t1(aec.t0).F3;
                if (pe7Var != null) {
                    oe7Var = pe7Var.d(i2);
                } else {
                    oe7Var = null;
                }
                if (oe7Var != null) {
                    int f = oe7Var.f();
                    v0 = brb.v0(brb.p8[rc0.e(f)], this.dc);
                    v02 = brb.v0(brb.q8[rc0.e(f)], this.dc);
                } else {
                    long j = i2;
                    v0 = brb.v0(brb.p8[rc0.d(j)], this.dc);
                    v02 = brb.v0(brb.q8[rc0.d(j)], this.dc);
                }
            } else {
                long j2 = i2;
                v0 = brb.v0(brb.p8[rc0.d(j2)], this.dc);
                v02 = brb.v0(brb.q8[rc0.d(j2)], this.dc);
            }
            rc0Var.h(lmVar2.a(v0, false), lmVar.a(v02, false));
        } else {
            lmVar2.a(rc0Var.b(), false);
            boolean z = rc0Var.g;
            int i3 = rc0Var.e;
            if (z) {
                zqb i4 = brb.I.i(false);
                arb arbVar = brb.I;
                if (i4 != null) {
                    i = i4.c;
                } else {
                    i = 0;
                }
                i3 = brb.B(arbVar, i, i3);
            }
            lmVar.a(i3, false);
        }
        if (getAvatarImage() != null && getAvatarImage().O0 != 0.0f) {
            getAvatarImage().i0(getAvatarImage().L0, (getMeasuredHeight() - getAvatarImage().O0) - hm.L(4.0f), getAvatarImage().N0, getAvatarImage().O0);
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
