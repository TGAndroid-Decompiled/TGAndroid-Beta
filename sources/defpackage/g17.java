package defpackage;

import android.os.RemoteException;
public final class g17 implements Runnable {
    public final byte a;
    public final n17 b;

    public g17(n17 n17Var, byte b) {
        this.a = b;
        this.b = n17Var;
    }

    @Override
    public final void run() {
        byte b = this.a;
        n17 n17Var = this.b;
        switch (b) {
            case 0:
                n17Var.getClass();
                return;
            case 1:
                synchronized (n17Var.a) {
                    if (!n17Var.v) {
                        final vda R0 = n17Var.t.R0();
                        if (!n17Var.c.hasMessages(1)) {
                            vda vdaVar = n17Var.s.c;
                            ml8 ml8Var = R0.a;
                            int i = ml8Var.b;
                            ml8 ml8Var2 = vdaVar.a;
                            if (i == ml8Var2.b && ml8Var.e == ml8Var2.e && ml8Var.h == ml8Var2.h && ml8Var.i == ml8Var2.i) {
                                oh2 oh2Var = n17Var.g.b;
                                vr5 t = oh2Var.t();
                                for (int i2 = 0; i2 < t.size(); i2++) {
                                    final l07 l07Var = (l07) t.get(i2);
                                    oh2Var.O();
                                    et2 et2Var = (et2) ((cu) oh2Var.c).get(l07Var);
                                    final boolean C = oh2Var.C(l07Var, 16);
                                    final boolean C2 = oh2Var.C(l07Var, 17);
                                    n17Var.c(l07Var, new m17() {
                                        @Override
                                        public final void c(k07 k07Var, int i3) {
                                            k07Var.n(i3, vda.this, C, C2, l07Var.c);
                                        }
                                    });
                                }
                                try {
                                    n17Var.h.l.n(0, R0, true, true, 0);
                                } catch (RemoteException e) {
                                    log.e("MediaSessionImpl", "Exception in using media1 API", e);
                                }
                            }
                        }
                        n17Var.r();
                        return;
                    }
                    return;
                }
            default:
                n17Var.r();
                return;
        }
    }
}
