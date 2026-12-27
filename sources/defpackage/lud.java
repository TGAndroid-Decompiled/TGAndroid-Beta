package defpackage;

import android.content.Context;
import android.graphics.Canvas;
import android.view.GestureDetector;
import android.view.MotionEvent;
public final class lud extends wf2 {
    public final GestureDetector Ke;
    public final en Le;
    public final en Me;
    public final int Ne;
    public final oud Oe;

    public lud(oud oudVar, Context context, int i, krd krdVar, Context context2, int i2) {
        super(context, i, false, null, krdVar);
        this.Oe = oudVar;
        this.Ne = i2;
        this.Ke = new GestureDetector(context2, new ds3(this, (byte) 3));
        d93 d93Var = d93.g;
        this.Le = new en(this, 180L, d93Var, 0);
        this.Me = new en(this, 180L, d93Var, 0);
    }

    @Override
    public final void dispatchDraw(Canvas canvas) {
        int i;
        int u0;
        int u02;
        aq7 aq7Var;
        vh7 messageObject = getMessageObject();
        en enVar = this.Me;
        en enVar2 = this.Le;
        je0 je0Var = this.J7;
        if (messageObject != null && getMessageObject().e1 >= 0) {
            int i2 = getMessageObject().e1;
            if (i2 >= 14) {
                bq7 bq7Var = kq7.w1(mfe.w0).K3;
                if (bq7Var != null) {
                    aq7Var = bq7Var.d(i2);
                } else {
                    aq7Var = null;
                }
                if (aq7Var != null) {
                    int f = aq7Var.f();
                    u0 = ord.u0(ord.j8[je0.e(f)], this.pc);
                    u02 = ord.u0(ord.k8[je0.e(f)], this.pc);
                } else {
                    long j = i2;
                    u0 = ord.u0(ord.j8[je0.d(j)], this.pc);
                    u02 = ord.u0(ord.k8[je0.d(j)], this.pc);
                }
            } else {
                long j2 = i2;
                u0 = ord.u0(ord.j8[je0.d(j2)], this.pc);
                u02 = ord.u0(ord.k8[je0.d(j2)], this.pc);
            }
            je0Var.h(enVar2.a(u0, false), enVar.a(u02, false));
        } else {
            enVar2.a(je0Var.b(), false);
            boolean z = je0Var.g;
            int i3 = je0Var.e;
            if (z) {
                mrd i4 = ord.I.i(false);
                nrd nrdVar = ord.I;
                if (i4 != null) {
                    i = i4.c;
                } else {
                    i = 0;
                }
                i3 = ord.y(nrdVar, i, i3);
            }
            enVar.a(i3, false);
        }
        if (getAvatarImage() != null && getAvatarImage().R0 != 0.0f) {
            getAvatarImage().h0(getAvatarImage().O0, (getMeasuredHeight() - getAvatarImage().R0) - an.M(4.0f), getAvatarImage().Q0, getAvatarImage().R0);
            getAvatarImage().p0((int) (getAvatarImage().R0 / 2.0f));
            getAvatarImage().g(canvas);
        } else if (this.Ne == 2) {
            invalidate();
        }
        super.dispatchDraw(canvas);
    }

    @Override
    public final boolean onTouchEvent(MotionEvent motionEvent) {
        if (this.Oe.a()) {
            return super.onTouchEvent(motionEvent);
        }
        this.Ke.onTouchEvent(motionEvent);
        return true;
    }
}
