package defpackage;

import android.app.Activity;
import android.content.Context;
public final class va extends vec {
    public final byte n3 = 3;
    public final Object o3;

    public va(Context context, int i, cn8 cn8Var, oy8 oy8Var, oy8 oy8Var2, atb atbVar, cla claVar) {
        super(context, i, 0, false, cn8Var, oy8Var, oy8Var2, atbVar, 3, 1);
        this.o3 = claVar;
    }

    @Override
    public final boolean I0(float f) {
        int i;
        switch (this.n3) {
            case 1:
                j22 j22Var = ((t22) this.o3).d;
                int M = gl.M(30.0f) + j22Var.f3.b[0];
                if (!j22Var.l1) {
                    i = j22Var.T.c;
                } else {
                    i = 0;
                }
                if (f < M + i) {
                    return false;
                }
                return true;
            default:
                return super.I0(f);
        }
    }

    @Override
    public final void L1() {
        switch (this.n3) {
            case 1:
                t22 t22Var = (t22) this.o3;
                t22Var.d.q1(t22Var, 0);
                return;
            default:
                return;
        }
    }

    @Override
    public final void Q1() {
        switch (this.n3) {
            case 2:
                gl.e0(((rfb) this.o3).b, new vl7(this, (byte) 2));
                return;
            default:
                return;
        }
    }

    @Override
    public final Integer a1(int i) {
        switch (this.n3) {
            case 2:
                return 0;
            default:
                return super.a1(i);
        }
    }

    @Override
    public final void o0(int i) {
        cb cbVar;
        switch (this.n3) {
            case 0:
                if (!canScrollVertically(1) && (cbVar = ((eb) this.o3).E) != null && cbVar.h) {
                    cbVar.d();
                    return;
                }
                return;
            default:
                return;
        }
    }

    @Override
    public final void onLayout(boolean z, int i, int i2, int i3, int i4) {
        byte b = this.n3;
        Object obj = this.o3;
        switch (b) {
            case 1:
                super.onLayout(z, i, i2, i3, i4);
                t22 t22Var = (t22) obj;
                t22Var.d.q1(t22Var, 0);
                return;
            case 2:
            default:
                super.onLayout(z, i, i2, i3, i4);
                return;
            case 3:
                super.onLayout(z, i, i2, i3, i4);
                ((cla) obj).p();
                return;
            case 4:
                super.onLayout(z, i, i2, i3, i4);
                ((sec) obj).c = -1;
                return;
        }
    }

    public va(rfb rfbVar, Activity activity, int i, tm7 tm7Var, gp6 gp6Var, d73 d73Var) {
        super(activity, i, 0, false, tm7Var, gp6Var, null, d73Var, -1, 0);
        this.o3 = rfbVar;
    }

    public va(eb ebVar, Activity activity, int i, c cVar, ta taVar, un5 un5Var) {
        super(activity, i, 0, false, cVar, taVar, null, un5Var);
        this.o3 = ebVar;
    }

    public va(t22 t22Var, Context context, int i, c cVar, n22 n22Var, n22 n22Var2, atb atbVar) {
        super(context, i, 0, false, cVar, n22Var, n22Var2, atbVar);
        this.o3 = t22Var;
    }

    public va(sec secVar, sec secVar2, h9b h9bVar, rec recVar, rec recVar2) {
        super(secVar2, h9bVar, recVar, recVar2);
        this.o3 = secVar;
    }
}
