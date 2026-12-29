package defpackage;

import android.os.RemoteException;
public final class e57 implements Runnable {
    public final byte a;
    public final l57 b;

    public e57(l57 l57Var, byte b) {
        this.a = b;
        this.b = l57Var;
    }

    @Override
    public final void run() {
        byte b = this.a;
        l57 l57Var = this.b;
        switch (b) {
            case 0:
                l57Var.getClass();
                return;
            case 1:
                synchronized (l57Var.a) {
                    if (!l57Var.v) {
                        final dka R0 = l57Var.t.R0();
                        if (!l57Var.c.hasMessages(1)) {
                            dka dkaVar = l57Var.s.c;
                            gq8 gq8Var = R0.a;
                            int i = gq8Var.b;
                            gq8 gq8Var2 = dkaVar.a;
                            if (i == gq8Var2.b && gq8Var.e == gq8Var2.e && gq8Var.h == gq8Var2.h && gq8Var.i == gq8Var2.i) {
                                cl2 cl2Var = l57Var.g.b;
                                fv5 t = cl2Var.t();
                                for (int i2 = 0; i2 < t.size(); i2++) {
                                    final j47 j47Var = (j47) t.get(i2);
                                    cl2Var.K();
                                    uu2 uu2Var = (uu2) ((bu) cl2Var.c).get(j47Var);
                                    final boolean C = cl2Var.C(j47Var, 16);
                                    final boolean C2 = cl2Var.C(j47Var, 17);
                                    l57Var.c(j47Var, new k57() {
                                        @Override
                                        public final void c(i47 i47Var, int i3) {
                                            i47Var.o(i3, dka.this, C, C2, j47Var.c);
                                        }
                                    });
                                }
                                try {
                                    l57Var.h.l.o(0, R0, true, true, 0);
                                } catch (RemoteException e) {
                                    tgg.e("MediaSessionImpl", "Exception in using media1 API", e);
                                }
                            }
                        }
                        l57Var.r();
                        return;
                    }
                    return;
                }
            default:
                l57Var.r();
                return;
        }
    }
}
