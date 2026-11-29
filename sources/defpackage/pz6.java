package defpackage;

import android.os.RemoteException;
public final class pz6 implements Runnable {
    public final byte a;
    public final vz6 b;

    public pz6(vz6 vz6Var, byte b) {
        this.a = b;
        this.b = vz6Var;
    }

    @Override
    public final void run() {
        byte b = this.a;
        vz6 vz6Var = this.b;
        switch (b) {
            case 0:
                vz6Var.getClass();
                return;
            case 1:
                synchronized (vz6Var.a) {
                    if (!vz6Var.v) {
                        final wca R0 = vz6Var.t.R0();
                        if (!vz6Var.c.hasMessages(1)) {
                            wca wcaVar = vz6Var.s.c;
                            ni8 ni8Var = R0.a;
                            int i = ni8Var.b;
                            ni8 ni8Var2 = wcaVar.a;
                            if (i == ni8Var2.b && ni8Var.e == ni8Var2.e && ni8Var.h == ni8Var2.h && ni8Var.i == ni8Var2.i) {
                                oz6 oz6Var = vz6Var.g.b;
                                kq5 L = oz6Var.L();
                                for (int i2 = 0; i2 < L.size(); i2++) {
                                    final uy6 uy6Var = (uy6) L.get(i2);
                                    oz6Var.B0();
                                    au2 au2Var = (au2) ((qt) oz6Var.c).get(uy6Var);
                                    final boolean Y = oz6Var.Y(uy6Var, 16);
                                    final boolean Y2 = oz6Var.Y(uy6Var, 17);
                                    vz6Var.c(uy6Var, new uz6() {
                                        @Override
                                        public final void c(ty6 ty6Var, int i3) {
                                            ty6Var.i(i3, wca.this, Y, Y2, uy6Var.c);
                                        }
                                    });
                                }
                                try {
                                    vz6Var.h.l.i(0, R0, true, true, 0);
                                } catch (RemoteException e) {
                                    rid.d("MediaSessionImpl", "Exception in using media1 API", e);
                                }
                            }
                        }
                        vz6Var.r();
                        return;
                    }
                    return;
                }
            default:
                vz6Var.r();
                return;
        }
    }
}
