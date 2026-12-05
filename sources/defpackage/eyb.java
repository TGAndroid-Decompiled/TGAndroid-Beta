package defpackage;

import android.content.Context;
import android.graphics.Canvas;
import android.view.GestureDetector;
import android.view.MotionEvent;
public final class eyb extends ld2 {
    public final GestureDetector Pd;
    public final tl Qd;
    public final tl Rd;
    public final int Sd;
    public final fyb Td;

    public eyb(fyb fybVar, Context context, int i, hvb hvbVar, Context context2, int i2) {
        super(context, i, false, null, hvbVar);
        this.Td = fybVar;
        this.Sd = i2;
        this.Pd = new GestureDetector(context2, new vn3(this, (byte) 2));
        j63 j63Var = j63.g;
        this.Qd = new tl(this, 180L, j63Var, 0);
        this.Rd = new tl(this, 180L, j63Var, 0);
    }

    @Override
    public final void dispatchDraw(Canvas canvas) {
        int i;
        int v0;
        int v02;
        ah7 ah7Var;
        e97 messageObject = getMessageObject();
        tl tlVar = this.Rd;
        tl tlVar2 = this.Qd;
        pc0 pc0Var = this.E7;
        if (messageObject != null && getMessageObject().e1 >= 0) {
            int i2 = getMessageObject().e1;
            if (i2 >= 14) {
                bh7 bh7Var = kh7.s1(nic.t0).H3;
                if (bh7Var != null) {
                    ah7Var = bh7Var.d(i2);
                } else {
                    ah7Var = null;
                }
                if (ah7Var != null) {
                    int f = ah7Var.f();
                    v0 = lvb.v0(lvb.p8[pc0.e(f)], this.gc);
                    v02 = lvb.v0(lvb.q8[pc0.e(f)], this.gc);
                } else {
                    long j = i2;
                    v0 = lvb.v0(lvb.p8[pc0.d(j)], this.gc);
                    v02 = lvb.v0(lvb.q8[pc0.d(j)], this.gc);
                }
            } else {
                long j2 = i2;
                v0 = lvb.v0(lvb.p8[pc0.d(j2)], this.gc);
                v02 = lvb.v0(lvb.q8[pc0.d(j2)], this.gc);
            }
            pc0Var.h(tlVar2.a(v0, false), tlVar.a(v02, false));
        } else {
            tlVar2.a(pc0Var.b(), false);
            boolean z = pc0Var.g;
            int i3 = pc0Var.e;
            if (z) {
                jvb i4 = lvb.I.i(false);
                kvb kvbVar = lvb.I;
                if (i4 != null) {
                    i = i4.c;
                } else {
                    i = 0;
                }
                i3 = lvb.B(kvbVar, i, i3);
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
