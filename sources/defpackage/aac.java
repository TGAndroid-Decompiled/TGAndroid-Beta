package defpackage;

import android.content.Context;
import android.graphics.Canvas;
import android.view.GestureDetector;
import android.view.MotionEvent;
public final class aac extends dg2 {
    public final GestureDetector Ke;
    public final gn Le;
    public final gn Me;
    public final int Ne;
    public final dac Oe;

    public aac(dac dacVar, Context context, int i, z6c z6cVar, Context context2, int i2) {
        super(context, i, false, null, z6cVar);
        this.Oe = dacVar;
        this.Ne = i2;
        this.Ke = new GestureDetector(context2, new hs3(this, (byte) 2));
        k93 k93Var = k93.g;
        this.Le = new gn(this, 180L, k93Var, 0);
        this.Me = new gn(this, 180L, k93Var, 0);
    }

    @Override
    public final void dispatchDraw(Canvas canvas) {
        int i;
        int u0;
        int u02;
        sp7 sp7Var;
        qh7 messageObject = getMessageObject();
        gn gnVar = this.Me;
        gn gnVar2 = this.Le;
        le0 le0Var = this.J7;
        if (messageObject != null && getMessageObject().e1 >= 0) {
            int i2 = getMessageObject().e1;
            if (i2 >= 14) {
                tp7 tp7Var = cq7.w1(yuc.w0).K3;
                if (tp7Var != null) {
                    sp7Var = tp7Var.d(i2);
                } else {
                    sp7Var = null;
                }
                if (sp7Var != null) {
                    int f = sp7Var.f();
                    u0 = d7c.u0(d7c.j8[le0.e(f)], this.pc);
                    u02 = d7c.u0(d7c.k8[le0.e(f)], this.pc);
                } else {
                    long j = i2;
                    u0 = d7c.u0(d7c.j8[le0.d(j)], this.pc);
                    u02 = d7c.u0(d7c.k8[le0.d(j)], this.pc);
                }
            } else {
                long j2 = i2;
                u0 = d7c.u0(d7c.j8[le0.d(j2)], this.pc);
                u02 = d7c.u0(d7c.k8[le0.d(j2)], this.pc);
            }
            le0Var.h(gnVar2.a(u0, false), gnVar.a(u02, false));
        } else {
            gnVar2.a(le0Var.b(), false);
            boolean z = le0Var.g;
            int i3 = le0Var.e;
            if (z) {
                b7c i4 = d7c.I.i(false);
                c7c c7cVar = d7c.I;
                if (i4 != null) {
                    i = i4.c;
                } else {
                    i = 0;
                }
                i3 = d7c.y(c7cVar, i, i3);
            }
            gnVar.a(i3, false);
        }
        if (getAvatarImage() != null && getAvatarImage().R0 != 0.0f) {
            getAvatarImage().h0(getAvatarImage().O0, (getMeasuredHeight() - getAvatarImage().R0) - cn.M(4.0f), getAvatarImage().Q0, getAvatarImage().R0);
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
