package defpackage;

import android.content.Context;
import android.graphics.Canvas;
import android.view.GestureDetector;
import android.view.MotionEvent;
public final class rle extends od2 {
    public final GestureDetector Ke;
    public final rm Le;
    public final rm Me;
    public final int Ne;
    public final ule Oe;

    public rle(ule uleVar, Context context, int i, wie wieVar, Context context2, int i2) {
        super(context, i, false, null, wieVar);
        this.Oe = uleVar;
        this.Ne = i2;
        this.Ke = new GestureDetector(context2, new cp3(this, (byte) 2));
        h63 h63Var = h63.g;
        this.Le = new rm(this, 180L, h63Var, 0);
        this.Me = new rm(this, 180L, h63Var, 0);
    }

    @Override
    public final void dispatchDraw(Canvas canvas) {
        int i;
        int u0;
        int u02;
        xi7 xi7Var;
        xa7 messageObject = getMessageObject();
        rm rmVar = this.Me;
        rm rmVar2 = this.Le;
        sd0 sd0Var = this.J7;
        if (messageObject != null && getMessageObject().e1 >= 0) {
            int i2 = getMessageObject().e1;
            if (i2 >= 14) {
                l01 l01Var = gj7.w1(b6f.w0).K3;
                if (l01Var != null) {
                    xi7Var = l01Var.g(i2);
                } else {
                    xi7Var = null;
                }
                if (xi7Var != null) {
                    int f = xi7Var.f();
                    u0 = aje.u0(aje.j8[sd0.e(f)], this.pc);
                    u02 = aje.u0(aje.k8[sd0.e(f)], this.pc);
                } else {
                    long j = i2;
                    u0 = aje.u0(aje.j8[sd0.d(j)], this.pc);
                    u02 = aje.u0(aje.k8[sd0.d(j)], this.pc);
                }
            } else {
                long j2 = i2;
                u0 = aje.u0(aje.j8[sd0.d(j2)], this.pc);
                u02 = aje.u0(aje.k8[sd0.d(j2)], this.pc);
            }
            sd0Var.h(rmVar2.a(u0, false), rmVar.a(u02, false));
        } else {
            rmVar2.a(sd0Var.b(), false);
            boolean z = sd0Var.g;
            int i3 = sd0Var.e;
            if (z) {
                yie i4 = aje.I.i(false);
                zie zieVar = aje.I;
                if (i4 != null) {
                    i = i4.c;
                } else {
                    i = 0;
                }
                i3 = aje.y(zieVar, i, i3);
            }
            rmVar.a(i3, false);
        }
        if (getAvatarImage() != null && getAvatarImage().R0 != 0.0f) {
            getAvatarImage().g0(getAvatarImage().O0, (getMeasuredHeight() - getAvatarImage().R0) - nm.M(4.0f), getAvatarImage().Q0, getAvatarImage().R0);
            getAvatarImage().o0((int) (getAvatarImage().R0 / 2.0f));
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
