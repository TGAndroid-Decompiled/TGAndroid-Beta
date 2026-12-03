package defpackage;

import android.os.RemoteException;
public final class o17 implements Runnable {
    public final byte a;
    public final u17 b;

    public o17(u17 u17Var, byte b) {
        this.a = b;
        this.b = u17Var;
    }

    @Override
    public final void run() {
        byte b = this.a;
        u17 u17Var = this.b;
        switch (b) {
            case 0:
                u17Var.getClass();
                return;
            case 1:
                synchronized (u17Var.a) {
                    if (!u17Var.v) {
                        final pfa R0 = u17Var.t.R0();
                        if (!u17Var.c.hasMessages(1)) {
                            pfa pfaVar = u17Var.s.c;
                            hl8 hl8Var = R0.a;
                            int i = hl8Var.b;
                            hl8 hl8Var2 = pfaVar.a;
                            if (i == hl8Var2.b && hl8Var.e == hl8Var2.e && hl8Var.h == hl8Var2.h && hl8Var.i == hl8Var2.i) {
                                n17 n17Var = u17Var.g.b;
                                is5 M = n17Var.M();
                                for (int i2 = 0; i2 < M.size(); i2++) {
                                    final t07 t07Var = (t07) M.get(i2);
                                    n17Var.F0();
                                    pu2 pu2Var = (pu2) ((bt) n17Var.c).get(t07Var);
                                    final boolean a0 = n17Var.a0(t07Var, 16);
                                    final boolean a02 = n17Var.a0(t07Var, 17);
                                    u17Var.c(t07Var, new t17() {
                                        @Override
                                        public final void b(s07 s07Var, int i3) {
                                            s07Var.i(i3, pfa.this, a0, a02, t07Var.c);
                                        }
                                    });
                                }
                                try {
                                    u17Var.h.l.i(0, R0, true, true, 0);
                                } catch (RemoteException e) {
                                    amd.d("MediaSessionImpl", "Exception in using media1 API", e);
                                }
                            }
                        }
                        u17Var.r();
                        return;
                    }
                    return;
                }
            default:
                u17Var.r();
                return;
        }
    }
}
