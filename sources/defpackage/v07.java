package defpackage;

import android.os.RemoteException;
public final class v07 implements Runnable {
    public final byte a;
    public final b17 b;

    public v07(b17 b17Var, byte b) {
        this.a = b;
        this.b = b17Var;
    }

    @Override
    public final void run() {
        byte b = this.a;
        b17 b17Var = this.b;
        switch (b) {
            case 0:
                b17Var.getClass();
                return;
            case 1:
                synchronized (b17Var.a) {
                    if (!b17Var.v) {
                        final xea R0 = b17Var.t.R0();
                        if (!b17Var.c.hasMessages(1)) {
                            xea xeaVar = b17Var.s.c;
                            ok8 ok8Var = R0.a;
                            int i = ok8Var.b;
                            ok8 ok8Var2 = xeaVar.a;
                            if (i == ok8Var2.b && ok8Var.e == ok8Var2.e && ok8Var.h == ok8Var2.h && ok8Var.i == ok8Var2.i) {
                                u07 u07Var = b17Var.g.b;
                                or5 N = u07Var.N();
                                for (int i2 = 0; i2 < N.size(); i2++) {
                                    final a07 a07Var = (a07) N.get(i2);
                                    u07Var.F0();
                                    xt2 xt2Var = (xt2) ((os) u07Var.c).get(a07Var);
                                    final boolean a0 = u07Var.a0(a07Var, 16);
                                    final boolean a02 = u07Var.a0(a07Var, 17);
                                    b17Var.c(a07Var, new a17() {
                                        @Override
                                        public final void e(zz6 zz6Var, int i3) {
                                            zz6Var.i(i3, xea.this, a0, a02, a07Var.c);
                                        }
                                    });
                                }
                                try {
                                    b17Var.h.l.i(0, R0, true, true, 0);
                                } catch (RemoteException e) {
                                    xkd.d("MediaSessionImpl", "Exception in using media1 API", e);
                                }
                            }
                        }
                        b17Var.r();
                        return;
                    }
                    return;
                }
            default:
                b17Var.r();
                return;
        }
    }
}
