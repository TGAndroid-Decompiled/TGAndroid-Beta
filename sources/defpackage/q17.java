package defpackage;

import android.os.RemoteException;
public final class q17 implements Runnable {
    public final byte a;
    public final w17 b;

    public q17(w17 w17Var, byte b) {
        this.a = b;
        this.b = w17Var;
    }

    @Override
    public final void run() {
        byte b = this.a;
        w17 w17Var = this.b;
        switch (b) {
            case 0:
                w17Var.getClass();
                return;
            case 1:
                synchronized (w17Var.a) {
                    if (!w17Var.v) {
                        final qfa R0 = w17Var.t.R0();
                        if (!w17Var.c.hasMessages(1)) {
                            qfa qfaVar = w17Var.s.c;
                            il8 il8Var = R0.a;
                            int i = il8Var.b;
                            il8 il8Var2 = qfaVar.a;
                            if (i == il8Var2.b && il8Var.e == il8Var2.e && il8Var.h == il8Var2.h && il8Var.i == il8Var2.i) {
                                p17 p17Var = w17Var.g.b;
                                ks5 M = p17Var.M();
                                for (int i2 = 0; i2 < M.size(); i2++) {
                                    final u07 u07Var = (u07) M.get(i2);
                                    p17Var.F0();
                                    qu2 qu2Var = (qu2) ((ct) p17Var.c).get(u07Var);
                                    final boolean a0 = p17Var.a0(u07Var, 16);
                                    final boolean a02 = p17Var.a0(u07Var, 17);
                                    w17Var.c(u07Var, new v17() {
                                        @Override
                                        public final void b(t07 t07Var, int i3) {
                                            t07Var.i(i3, qfa.this, a0, a02, u07Var.c);
                                        }
                                    });
                                }
                                try {
                                    w17Var.h.l.i(0, R0, true, true, 0);
                                } catch (RemoteException e) {
                                    amd.d("MediaSessionImpl", "Exception in using media1 API", e);
                                }
                            }
                        }
                        w17Var.r();
                        return;
                    }
                    return;
                }
            default:
                w17Var.r();
                return;
        }
    }
}
