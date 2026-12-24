package defpackage;

import android.os.RemoteException;
public final class cb7 implements Runnable {
    public final byte a;
    public final ib7 b;

    public cb7(ib7 ib7Var, byte b) {
        this.a = b;
        this.b = ib7Var;
    }

    @Override
    public final void run() {
        byte b = this.a;
        ib7 ib7Var = this.b;
        switch (b) {
            case 0:
                ib7Var.getClass();
                return;
            case 1:
                synchronized (ib7Var.a) {
                    if (!ib7Var.v) {
                        final zsa R0 = ib7Var.t.R0();
                        if (!ib7Var.c.hasMessages(1)) {
                            zsa zsaVar = ib7Var.s.c;
                            dx8 dx8Var = R0.a;
                            int i = dx8Var.b;
                            dx8 dx8Var2 = zsaVar.a;
                            if (i == dx8Var2.b && dx8Var.e == dx8Var2.e && dx8Var.h == dx8Var2.h && dx8Var.i == dx8Var2.i) {
                                bb7 bb7Var = ib7Var.g.b;
                                b16 P = bb7Var.P();
                                for (int i2 = 0; i2 < P.size(); i2++) {
                                    final ha7 ha7Var = (ha7) P.get(i2);
                                    bb7Var.I0();
                                    tx2 tx2Var = (tx2) ((ru) bb7Var.c).get(ha7Var);
                                    final boolean e0 = bb7Var.e0(ha7Var, 16);
                                    final boolean e02 = bb7Var.e0(ha7Var, 17);
                                    ib7Var.c(ha7Var, new hb7() {
                                        @Override
                                        public final void f(ga7 ga7Var, int i3) {
                                            ga7Var.j(i3, zsa.this, e0, e02, ha7Var.c);
                                        }
                                    });
                                }
                                try {
                                    ib7Var.h.l.j(0, R0, true, true, 0);
                                } catch (RemoteException e) {
                                    j3e.e("MediaSessionImpl", "Exception in using media1 API", e);
                                }
                            }
                        }
                        ib7Var.r();
                        return;
                    }
                    return;
                }
            default:
                ib7Var.r();
                return;
        }
    }
}
