package defpackage;

import org.telegram.tgnet.ConnectionsManager;
import org.telegram.tgnet.TLMethod;
public final class d22 implements Runnable {
    public final byte a;
    public final m22 b;

    public d22(m22 m22Var, byte b) {
        this.a = b;
        this.b = m22Var;
    }

    @Override
    public final void run() {
        lqb P0;
        bnc bncVar;
        byte b = this.a;
        m22 m22Var = this.b;
        switch (b) {
            case 0:
                m22Var.M.O();
                return;
            case 1:
                m22Var.d0();
                return;
            case 2:
                if (!m22Var.j0) {
                    ?? tLMethod = new TLMethod();
                    tLMethod.bot = gg7.w1(m22Var.T).s1(m22Var.O);
                    tLMethod.peer = gg7.w1(m22Var.T).n1(m22Var.P);
                    tLMethod.query_id = m22Var.Q;
                    tLMethod.silent = false;
                    if (m22Var.R != 0) {
                        hba.B(m22Var.T);
                        int i = m22Var.R;
                        l5c l5cVar = new l5c();
                        l5cVar.reply_to_msg_id = i;
                        tLMethod.reply_to = l5cVar;
                        if (m22Var.S != 0) {
                            l5cVar.monoforum_peer_id = gg7.w1(m22Var.T).n1(m22Var.S);
                            tLMethod.reply_to.flags |= 32;
                        }
                    } else if (m22Var.S != 0) {
                        l5c l5cVar2 = new l5c();
                        tLMethod.reply_to = l5cVar2;
                        l5cVar2.monoforum_peer_id = gg7.w1(m22Var.T).n1(m22Var.S);
                    }
                    if (m22Var.P < 0 && (P0 = gg7.w1(m22Var.T).P0(-m22Var.P)) != null && (bncVar = P0.default_send_as) != null) {
                        tLMethod.send_as = gg7.w1(m22Var.T).p1(bncVar);
                    }
                    ConnectionsManager.getInstance(m22Var.T).sendRequest(tLMethod, new hg(m22Var, (byte) 11));
                    return;
                }
                return;
            case 3:
                m22Var.d.q1(m22Var, 0);
                m22Var.M.l(false, false);
                System.currentTimeMillis();
                return;
            default:
                m22Var.M.l(true, false);
                return;
        }
    }
}
