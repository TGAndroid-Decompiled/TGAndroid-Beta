package defpackage;

import j$.util.Objects;
import org.telegram.messenger.a;
public final class py9 implements Runnable {
    public final byte a;
    public final ty9 b;

    public py9(ty9 ty9Var, byte b) {
        this.a = b;
        this.b = ty9Var;
    }

    @Override
    public final void run() {
        sy9 sy9Var;
        byte b = this.a;
        ty9 ty9Var = this.b;
        switch (b) {
            case 0:
                ty9Var.T = null;
                ty9Var.J();
                return;
            default:
                boolean z = ty9Var.w;
                if (!z) {
                    wz9 wz9Var = ty9Var.R;
                    if (wz9Var != null) {
                        if (ty9Var.S) {
                            ty9Var.S = false;
                            o11 o11Var = wz9Var.e;
                            Objects.requireNonNull(o11Var);
                            wz9Var.b.post(new x01(o11Var, (byte) 7));
                            return;
                        }
                        return;
                    }
                    ty9Var.S = false;
                    if (!z && wz9Var == null) {
                        if (!ty9Var.J) {
                            ty9Var.J = true;
                            nm.h3(new qg6(ty9Var, (byte) 3));
                        }
                        wz9 wz9Var2 = new wz9(ty9Var.e, ty9Var.f, ty9Var.k(), new q19(ty9Var, (byte) 10));
                        ty9Var.R = wz9Var2;
                        vz9 vz9Var = ty9Var.X;
                        if (vz9Var != null) {
                            sy9Var = new sy9(ty9Var, vz9Var);
                        } else {
                            sy9Var = null;
                        }
                        ty9Var.Y = sy9Var;
                        wz9Var2.l(sy9Var, null);
                        wz9 wz9Var3 = ty9Var.R;
                        float f = ty9Var.K;
                        wz9Var3.getClass();
                        wz9Var3.b.post(new su(wz9Var3, f, (byte) 6));
                        ty9Var.R.k(a.o());
                        wz9 wz9Var4 = ty9Var.R;
                        wz9Var4.getClass();
                        wz9Var4.b.post(new ry9(wz9Var4, (byte) 3));
                        return;
                    }
                    return;
                }
                return;
        }
    }
}
