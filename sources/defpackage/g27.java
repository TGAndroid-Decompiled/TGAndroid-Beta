package defpackage;

import android.os.RemoteException;
public final class g27 implements Runnable {
    public final byte a;
    public final m27 b;

    public g27(m27 m27Var, byte b) {
        this.a = b;
        this.b = m27Var;
    }

    @Override
    public final void run() {
        byte b = this.a;
        m27 m27Var = this.b;
        switch (b) {
            case 0:
                m27Var.getClass();
                return;
            case 1:
                synchronized (m27Var.a) {
                    if (!m27Var.v) {
                        final iha R0 = m27Var.t.R0();
                        if (!m27Var.c.hasMessages(1)) {
                            iha ihaVar = m27Var.s.c;
                            wm8 wm8Var = R0.a;
                            int i = wm8Var.b;
                            wm8 wm8Var2 = ihaVar.a;
                            if (i == wm8Var2.b && wm8Var.e == wm8Var2.e && wm8Var.h == wm8Var2.h && wm8Var.i == wm8Var2.i) {
                                f27 f27Var = m27Var.g.b;
                                ys5 M = f27Var.M();
                                for (int i2 = 0; i2 < M.size(); i2++) {
                                    final l17 l17Var = (l17) M.get(i2);
                                    f27Var.E0();
                                    uu2 uu2Var = (uu2) ((ht) f27Var.c).get(l17Var);
                                    final boolean a0 = f27Var.a0(l17Var, 16);
                                    final boolean a02 = f27Var.a0(l17Var, 17);
                                    m27Var.c(l17Var, new l27() {
                                        @Override
                                        public final void b(k17 k17Var, int i3) {
                                            k17Var.i(i3, iha.this, a0, a02, l17Var.c);
                                        }
                                    });
                                }
                                try {
                                    m27Var.h.l.i(0, R0, true, true, 0);
                                } catch (RemoteException e) {
                                    vnd.d("MediaSessionImpl", "Exception in using media1 API", e);
                                }
                            }
                        }
                        m27Var.r();
                        return;
                    }
                    return;
                }
            default:
                m27Var.r();
                return;
        }
    }
}
