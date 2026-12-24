package defpackage;

import android.content.Context;
import android.graphics.Canvas;
import android.view.GestureDetector;
import android.view.MotionEvent;
public final class m3c extends yd2 {
    public final fm Ae;
    public final fm Be;
    public final int Ce;
    public final p3c De;
    public final GestureDetector ze;

    public m3c(p3c p3cVar, Context context, int i, k0c k0cVar, Context context2, int i2) {
        super(context, i, false, null, k0cVar);
        this.De = p3cVar;
        this.Ce = i2;
        this.ze = new GestureDetector(context2, new ro3(this, (byte) 3));
        a73 a73Var = a73.g;
        this.Ae = new fm(this, 180L, a73Var, 0);
        this.Be = new fm(this, 180L, a73Var, 0);
    }

    @Override
    public final void dispatchDraw(Canvas canvas) {
        int i;
        int u0;
        int u02;
        fk7 fk7Var;
        fc7 messageObject = getMessageObject();
        fm fmVar = this.Be;
        fm fmVar2 = this.Ae;
        ad0 ad0Var = this.G7;
        if (messageObject != null && getMessageObject().e1 >= 0) {
            int i2 = getMessageObject().e1;
            if (i2 >= 14) {
                gk7 gk7Var = pk7.u1(znc.t0).H3;
                if (gk7Var != null) {
                    fk7Var = gk7Var.d(i2);
                } else {
                    fk7Var = null;
                }
                if (fk7Var != null) {
                    int f = fk7Var.f();
                    u0 = p0c.u0(p0c.j8[ad0.e(f)], this.ic);
                    u02 = p0c.u0(p0c.k8[ad0.e(f)], this.ic);
                } else {
                    long j = i2;
                    u0 = p0c.u0(p0c.j8[ad0.d(j)], this.ic);
                    u02 = p0c.u0(p0c.k8[ad0.d(j)], this.ic);
                }
            } else {
                long j2 = i2;
                u0 = p0c.u0(p0c.j8[ad0.d(j2)], this.ic);
                u02 = p0c.u0(p0c.k8[ad0.d(j2)], this.ic);
            }
            ad0Var.h(fmVar2.a(u0, false), fmVar.a(u02, false));
        } else {
            fmVar2.a(ad0Var.b(), false);
            boolean z = ad0Var.g;
            int i3 = ad0Var.e;
            if (z) {
                n0c i4 = p0c.I.i(false);
                o0c o0cVar = p0c.I;
                if (i4 != null) {
                    i = i4.c;
                } else {
                    i = 0;
                }
                i3 = p0c.y(o0cVar, i, i3);
            }
            fmVar.a(i3, false);
        }
        if (getAvatarImage() != null && getAvatarImage().O0 != 0.0f) {
            getAvatarImage().g0(getAvatarImage().L0, (getMeasuredHeight() - getAvatarImage().O0) - bm.M(4.0f), getAvatarImage().N0, getAvatarImage().O0);
            getAvatarImage().o0((int) (getAvatarImage().O0 / 2.0f));
            getAvatarImage().g(canvas);
        } else if (this.Ce == 2) {
            invalidate();
        }
        super.dispatchDraw(canvas);
    }

    @Override
    public final boolean onTouchEvent(MotionEvent motionEvent) {
        if (this.De.a()) {
            return super.onTouchEvent(motionEvent);
        }
        this.ze.onTouchEvent(motionEvent);
        return true;
    }
}
