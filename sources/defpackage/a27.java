package defpackage;

import android.os.RemoteException;
public final class a27 implements Runnable {
    public final byte a;
    public final g27 b;

    public a27(g27 g27Var, byte b) {
        this.a = b;
        this.b = g27Var;
    }

    @Override
    public final void run() {
        byte b = this.a;
        g27 g27Var = this.b;
        switch (b) {
            case 0:
                g27Var.getClass();
                return;
            case 1:
                synchronized (g27Var.a) {
                    if (!g27Var.v) {
                        final xga R0 = g27Var.t.R0();
                        if (!g27Var.c.hasMessages(1)) {
                            xga xgaVar = g27Var.s.c;
                            pm8 pm8Var = R0.a;
                            int i = pm8Var.b;
                            pm8 pm8Var2 = xgaVar.a;
                            if (i == pm8Var2.b && pm8Var.e == pm8Var2.e && pm8Var.h == pm8Var2.h && pm8Var.i == pm8Var2.i) {
                                z17 z17Var = g27Var.g.b;
                                rs5 N = z17Var.N();
                                for (int i2 = 0; i2 < N.size(); i2++) {
                                    final f17 f17Var = (f17) N.get(i2);
                                    z17Var.F0();
                                    qu2 qu2Var = (qu2) ((ct) z17Var.c).get(f17Var);
                                    final boolean a0 = z17Var.a0(f17Var, 16);
                                    final boolean a02 = z17Var.a0(f17Var, 17);
                                    g27Var.c(f17Var, new f27() {
                                        @Override
                                        public final void b(e17 e17Var, int i3) {
                                            e17Var.i(i3, xga.this, a0, a02, f17Var.c);
                                        }
                                    });
                                }
                                try {
                                    g27Var.h.l.i(0, R0, true, true, 0);
                                } catch (RemoteException e) {
                                    qnd.d("MediaSessionImpl", "Exception in using media1 API", e);
                                }
                            }
                        }
                        g27Var.r();
                        return;
                    }
                    return;
                }
            default:
                g27Var.r();
                return;
        }
    }
}
