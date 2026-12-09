package defpackage;

import android.os.RemoteException;
public final class k37 implements Runnable {
    public final byte a;
    public final q37 b;

    public k37(q37 q37Var, byte b) {
        this.a = b;
        this.b = q37Var;
    }

    @Override
    public final void run() {
        byte b = this.a;
        q37 q37Var = this.b;
        switch (b) {
            case 0:
                q37Var.getClass();
                return;
            case 1:
                synchronized (q37Var.a) {
                    if (!q37Var.v) {
                        final dia R0 = q37Var.t.R0();
                        if (!q37Var.c.hasMessages(1)) {
                            dia diaVar = q37Var.s.c;
                            do8 do8Var = R0.a;
                            int i = do8Var.b;
                            do8 do8Var2 = diaVar.a;
                            if (i == do8Var2.b && do8Var.e == do8Var2.e && do8Var.h == do8Var2.h && do8Var.i == do8Var2.i) {
                                j37 j37Var = q37Var.g.b;
                                cu5 P = j37Var.P();
                                for (int i2 = 0; i2 < P.size(); i2++) {
                                    final p27 p27Var = (p27) P.get(i2);
                                    j37Var.F0();
                                    zu2 zu2Var = (zu2) ((ot) j37Var.c).get(p27Var);
                                    final boolean d0 = j37Var.d0(p27Var, 16);
                                    final boolean d02 = j37Var.d0(p27Var, 17);
                                    q37Var.c(p27Var, new p37() {
                                        @Override
                                        public final void e(o27 o27Var, int i3) {
                                            o27Var.i(i3, dia.this, d0, d02, p27Var.c);
                                        }
                                    });
                                }
                                try {
                                    q37Var.h.l.i(0, R0, true, true, 0);
                                } catch (RemoteException e) {
                                    ood.d("MediaSessionImpl", "Exception in using media1 API", e);
                                }
                            }
                        }
                        q37Var.r();
                        return;
                    }
                    return;
                }
            default:
                q37Var.r();
                return;
        }
    }
}
