package defpackage;

import android.os.RemoteException;
public final class p17 implements Runnable {
    public final byte a;
    public final v17 b;

    public p17(v17 v17Var, byte b) {
        this.a = b;
        this.b = v17Var;
    }

    @Override
    public final void run() {
        byte b = this.a;
        v17 v17Var = this.b;
        switch (b) {
            case 0:
                v17Var.getClass();
                return;
            case 1:
                synchronized (v17Var.a) {
                    if (!v17Var.v) {
                        final qfa R0 = v17Var.t.R0();
                        if (!v17Var.c.hasMessages(1)) {
                            qfa qfaVar = v17Var.s.c;
                            il8 il8Var = R0.a;
                            int i = il8Var.b;
                            il8 il8Var2 = qfaVar.a;
                            if (i == il8Var2.b && il8Var.e == il8Var2.e && il8Var.h == il8Var2.h && il8Var.i == il8Var2.i) {
                                o17 o17Var = v17Var.g.b;
                                js5 M = o17Var.M();
                                for (int i2 = 0; i2 < M.size(); i2++) {
                                    final u07 u07Var = (u07) M.get(i2);
                                    o17Var.F0();
                                    pu2 pu2Var = (pu2) ((bt) o17Var.c).get(u07Var);
                                    final boolean a0 = o17Var.a0(u07Var, 16);
                                    final boolean a02 = o17Var.a0(u07Var, 17);
                                    v17Var.c(u07Var, new u17() {
                                        @Override
                                        public final void b(t07 t07Var, int i3) {
                                            t07Var.i(i3, qfa.this, a0, a02, u07Var.c);
                                        }
                                    });
                                }
                                try {
                                    v17Var.h.l.i(0, R0, true, true, 0);
                                } catch (RemoteException e) {
                                    bmd.d("MediaSessionImpl", "Exception in using media1 API", e);
                                }
                            }
                        }
                        v17Var.r();
                        return;
                    }
                    return;
                }
            default:
                v17Var.r();
                return;
        }
    }
}
