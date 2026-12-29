package defpackage;

import org.telegram.tgnet.ConnectionsManager;
import org.telegram.tgnet.TLMethod;
public final class h32 implements Runnable {
    public final byte a;
    public final q32 b;

    public h32(q32 q32Var, byte b) {
        this.a = b;
        this.b = q32Var;
    }

    @Override
    public final void run() {
        dxb P0;
        ukc ukcVar;
        byte b = this.a;
        q32 q32Var = this.b;
        switch (b) {
            case 0:
                q32Var.M.O();
                return;
            case 1:
                q32Var.e0();
                return;
            case 2:
                if (!q32Var.j0) {
                    ?? tLMethod = new TLMethod();
                    tLMethod.bot = mk7.w1(q32Var.T).s1(q32Var.O);
                    tLMethod.peer = mk7.w1(q32Var.T).n1(q32Var.P);
                    tLMethod.query_id = q32Var.Q;
                    tLMethod.silent = false;
                    if (q32Var.R != 0) {
                        oha.B(q32Var.T);
                        int i = q32Var.R;
                        k9c k9cVar = new k9c();
                        k9cVar.reply_to_msg_id = i;
                        tLMethod.reply_to = k9cVar;
                        if (q32Var.S != 0) {
                            k9cVar.monoforum_peer_id = mk7.w1(q32Var.T).n1(q32Var.S);
                            tLMethod.reply_to.flags |= 32;
                        }
                    } else if (q32Var.S != 0) {
                        k9c k9cVar2 = new k9c();
                        tLMethod.reply_to = k9cVar2;
                        k9cVar2.monoforum_peer_id = mk7.w1(q32Var.T).n1(q32Var.S);
                    }
                    if (q32Var.P < 0 && (P0 = mk7.w1(q32Var.T).P0(-q32Var.P)) != null && (ukcVar = P0.default_send_as) != null) {
                        tLMethod.send_as = mk7.w1(q32Var.T).p1(ukcVar);
                    }
                    ConnectionsManager.getInstance(q32Var.T).sendRequest(tLMethod, new fg(q32Var, (byte) 11));
                    return;
                }
                return;
            case 3:
                q32Var.d.q1(q32Var, 0);
                q32Var.M.l(false, false);
                System.currentTimeMillis();
                return;
            default:
                q32Var.M.l(true, false);
                return;
        }
    }
}
