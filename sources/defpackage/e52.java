package defpackage;

import org.telegram.tgnet.ConnectionsManager;
import org.telegram.tgnet.TLMethod;
import org.telegram.tgnet.TLRPC;
public final class e52 implements Runnable {
    public final byte a;
    public final n52 b;

    public e52(n52 n52Var, byte b) {
        this.a = b;
        this.b = n52Var;
    }

    @Override
    public final void run() {
        TLRPC.ChatFull P0;
        TLRPC.Peer peer;
        byte b = this.a;
        n52 n52Var = this.b;
        switch (b) {
            case 0:
                n52Var.M.O();
                return;
            case 1:
                n52Var.d0();
                return;
            case 2:
                if (!n52Var.j0) {
                    ?? tLMethod = new TLMethod();
                    tLMethod.bot = kq7.w1(n52Var.T).s1(n52Var.O);
                    tLMethod.peer = kq7.w1(n52Var.T).n1(n52Var.P);
                    tLMethod.query_id = n52Var.Q;
                    tLMethod.silent = false;
                    if (n52Var.R != 0) {
                        wpa.B(n52Var.T);
                        int i = n52Var.R;
                        TLRPC.TL_inputReplyToMessage tL_inputReplyToMessage = new TLRPC.TL_inputReplyToMessage();
                        tL_inputReplyToMessage.reply_to_msg_id = i;
                        tLMethod.reply_to = tL_inputReplyToMessage;
                        if (n52Var.S != 0) {
                            tL_inputReplyToMessage.monoforum_peer_id = kq7.w1(n52Var.T).n1(n52Var.S);
                            tLMethod.reply_to.flags |= 32;
                        }
                    } else if (n52Var.S != 0) {
                        TLRPC.TL_inputReplyToMonoForum tL_inputReplyToMonoForum = new TLRPC.TL_inputReplyToMonoForum();
                        tLMethod.reply_to = tL_inputReplyToMonoForum;
                        tL_inputReplyToMonoForum.monoforum_peer_id = kq7.w1(n52Var.T).n1(n52Var.S);
                    }
                    if (n52Var.P < 0 && (P0 = kq7.w1(n52Var.T).P0(-n52Var.P)) != null && (peer = P0.default_send_as) != null) {
                        tLMethod.send_as = kq7.w1(n52Var.T).q1(peer);
                    }
                    ConnectionsManager.getInstance(n52Var.T).sendRequest(tLMethod, new sg(n52Var, (byte) 11));
                    return;
                }
                return;
            case 3:
                n52Var.d.q1(n52Var, 0);
                n52Var.M.l(false, false);
                System.currentTimeMillis();
                return;
            default:
                n52Var.M.l(true, false);
                return;
        }
    }
}
