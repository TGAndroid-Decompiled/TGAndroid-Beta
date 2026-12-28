package defpackage;

import org.telegram.tgnet.ConnectionsManager;
import org.telegram.tgnet.TLMethod;
public final class g32 implements Runnable {
    public final byte a;
    public final p32 b;

    public g32(p32 p32Var, byte b) {
        this.a = b;
        this.b = p32Var;
    }

    @Override
    public final void run() {
        vub P0;
        cic cicVar;
        byte b = this.a;
        p32 p32Var = this.b;
        switch (b) {
            case 0:
                p32Var.M.O();
                return;
            case 1:
                p32Var.e0();
                return;
            case 2:
                if (!p32Var.j0) {
                    ?? tLMethod = new TLMethod();
                    tLMethod.bot = gj7.w1(p32Var.T).s1(p32Var.O);
                    tLMethod.peer = gj7.w1(p32Var.T).n1(p32Var.P);
                    tLMethod.query_id = p32Var.Q;
                    tLMethod.silent = false;
                    if (p32Var.R != 0) {
                        vfa.B(p32Var.T);
                        int i = p32Var.R;
                        t6c t6cVar = new t6c();
                        t6cVar.reply_to_msg_id = i;
                        tLMethod.reply_to = t6cVar;
                        if (p32Var.S != 0) {
                            t6cVar.monoforum_peer_id = gj7.w1(p32Var.T).n1(p32Var.S);
                            tLMethod.reply_to.flags |= 32;
                        }
                    } else if (p32Var.S != 0) {
                        t6c t6cVar2 = new t6c();
                        tLMethod.reply_to = t6cVar2;
                        t6cVar2.monoforum_peer_id = gj7.w1(p32Var.T).n1(p32Var.S);
                    }
                    if (p32Var.P < 0 && (P0 = gj7.w1(p32Var.T).P0(-p32Var.P)) != null && (cicVar = P0.default_send_as) != null) {
                        tLMethod.send_as = gj7.w1(p32Var.T).p1(cicVar);
                    }
                    ConnectionsManager.getInstance(p32Var.T).sendRequest(tLMethod, new fg(p32Var, (byte) 11));
                    return;
                }
                return;
            case 3:
                p32Var.d.q1(p32Var, 0);
                p32Var.M.l(false, false);
                System.currentTimeMillis();
                return;
            default:
                p32Var.M.l(true, false);
                return;
        }
    }
}
