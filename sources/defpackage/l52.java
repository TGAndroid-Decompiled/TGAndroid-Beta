package defpackage;

import org.telegram.tgnet.ConnectionsManager;
import org.telegram.tgnet.TLRPC;
import org.telegram.tlgen.TLMethod_messages_prolongWebView;
public final class l52 implements Runnable {
    public final byte a;
    public final u52 b;

    public l52(u52 u52Var, byte b) {
        this.a = b;
        this.b = u52Var;
    }

    @Override
    public final void run() {
        TLRPC.ChatFull O0;
        TLRPC.Peer peer;
        byte b = this.a;
        u52 u52Var = this.b;
        switch (b) {
            case 0:
                u52Var.M.O();
                return;
            case 1:
                u52Var.d0();
                return;
            case 2:
                if (!u52Var.j0) {
                    TLMethod_messages_prolongWebView tLMethod_messages_prolongWebView = new TLMethod_messages_prolongWebView();
                    tLMethod_messages_prolongWebView.bot = pq7.v1(u52Var.T).r1(u52Var.O);
                    tLMethod_messages_prolongWebView.peer = pq7.v1(u52Var.T).m1(u52Var.P);
                    tLMethod_messages_prolongWebView.query_id = u52Var.Q;
                    tLMethod_messages_prolongWebView.silent = false;
                    if (u52Var.R != 0) {
                        eqa.B(u52Var.T);
                        int i = u52Var.R;
                        TLRPC.TL_inputReplyToMessage tL_inputReplyToMessage = new TLRPC.TL_inputReplyToMessage();
                        tL_inputReplyToMessage.reply_to_msg_id = i;
                        tLMethod_messages_prolongWebView.reply_to = tL_inputReplyToMessage;
                        if (u52Var.S != 0) {
                            tL_inputReplyToMessage.monoforum_peer_id = pq7.v1(u52Var.T).m1(u52Var.S);
                            tLMethod_messages_prolongWebView.reply_to.flags |= 32;
                        }
                    } else if (u52Var.S != 0) {
                        TLRPC.TL_inputReplyToMonoForum tL_inputReplyToMonoForum = new TLRPC.TL_inputReplyToMonoForum();
                        tLMethod_messages_prolongWebView.reply_to = tL_inputReplyToMonoForum;
                        tL_inputReplyToMonoForum.monoforum_peer_id = pq7.v1(u52Var.T).m1(u52Var.S);
                    }
                    if (u52Var.P < 0 && (O0 = pq7.v1(u52Var.T).O0(-u52Var.P)) != null && (peer = O0.default_send_as) != null) {
                        tLMethod_messages_prolongWebView.send_as = pq7.v1(u52Var.T).p1(peer);
                    }
                    ConnectionsManager.getInstance(u52Var.T).sendRequest(tLMethod_messages_prolongWebView, new ug(u52Var, (byte) 11));
                    return;
                }
                return;
            case 3:
                u52Var.d.q1(u52Var, 0);
                u52Var.M.l(false, false);
                System.currentTimeMillis();
                return;
            default:
                u52Var.M.l(true, false);
                return;
        }
    }
}
