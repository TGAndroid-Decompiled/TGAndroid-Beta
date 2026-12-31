package defpackage;

import j$.util.Objects;
import org.telegram.messenger.a;
public final class ku9 implements Runnable {
    public final byte a;
    public final ou9 b;

    public ku9(ou9 ou9Var, byte b) {
        this.a = b;
        this.b = ou9Var;
    }

    @Override
    public final void run() {
        nu9 nu9Var;
        byte b = this.a;
        ou9 ou9Var = this.b;
        switch (b) {
            case 0:
                ou9Var.T = null;
                ou9Var.J();
                return;
            default:
                boolean z = ou9Var.w;
                if (!z) {
                    qv9 qv9Var = ou9Var.R;
                    if (qv9Var != null) {
                        if (ou9Var.S) {
                            ou9Var.S = false;
                            e11 e11Var = qv9Var.e;
                            Objects.requireNonNull(e11Var);
                            qv9Var.b.post(new n01(e11Var, (byte) 7));
                            return;
                        }
                        return;
                    }
                    ou9Var.S = false;
                    if (!z && qv9Var == null) {
                        if (!ou9Var.J) {
                            ou9Var.J = true;
                            pm.h3(new gd6(ou9Var, (byte) 3));
                        }
                        qv9 qv9Var2 = new qv9(ou9Var.e, ou9Var.f, ou9Var.k(), new m59(ou9Var, (byte) 9));
                        ou9Var.R = qv9Var2;
                        pv9 pv9Var = ou9Var.X;
                        if (pv9Var != null) {
                            nu9Var = new nu9(ou9Var, pv9Var);
                        } else {
                            nu9Var = null;
                        }
                        ou9Var.Y = nu9Var;
                        qv9Var2.l(nu9Var, null);
                        qv9 qv9Var3 = ou9Var.R;
                        float f = ou9Var.K;
                        qv9Var3.getClass();
                        qv9Var3.b.post(new tu(qv9Var3, f, (byte) 6));
                        ou9Var.R.k(a.o());
                        qv9 qv9Var4 = ou9Var.R;
                        qv9Var4.getClass();
                        qv9Var4.b.post(new mu9(qv9Var4, (byte) 3));
                        return;
                    }
                    return;
                }
                return;
        }
    }
}
