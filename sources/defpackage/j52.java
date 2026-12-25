package defpackage;

import org.telegram.tgnet.ConnectionsManager;
import org.telegram.tgnet.TLRPC;
import org.telegram.tlgen.TLMethod_messages_prolongWebView;
public final class j52 implements Runnable {
    public final byte a;
    public final s52 b;

    public j52(s52 s52Var, byte b) {
        this.a = b;
        this.b = s52Var;
    }

    @Override
    public final void run() {
        TLRPC.ChatFull P0;
        TLRPC.Peer peer;
        byte b = this.a;
        s52 s52Var = this.b;
        switch (b) {
            case 0:
                s52Var.M.O();
                return;
            case 1:
                s52Var.d0();
                return;
            case 2:
                if (!s52Var.j0) {
                    TLMethod_messages_prolongWebView tLMethod_messages_prolongWebView = new TLMethod_messages_prolongWebView();
                    tLMethod_messages_prolongWebView.bot = cq7.w1(s52Var.T).s1(s52Var.O);
                    tLMethod_messages_prolongWebView.peer = cq7.w1(s52Var.T).n1(s52Var.P);
                    tLMethod_messages_prolongWebView.query_id = s52Var.Q;
                    tLMethod_messages_prolongWebView.silent = false;
                    if (s52Var.R != 0) {
                        epa.B(s52Var.T);
                        int i = s52Var.R;
                        TLRPC.TL_inputReplyToMessage tL_inputReplyToMessage = new TLRPC.TL_inputReplyToMessage();
                        tL_inputReplyToMessage.reply_to_msg_id = i;
                        tLMethod_messages_prolongWebView.reply_to = tL_inputReplyToMessage;
                        if (s52Var.S != 0) {
                            tL_inputReplyToMessage.monoforum_peer_id = cq7.w1(s52Var.T).n1(s52Var.S);
                            tLMethod_messages_prolongWebView.reply_to.flags |= 32;
                        }
                    } else if (s52Var.S != 0) {
                        TLRPC.TL_inputReplyToMonoForum tL_inputReplyToMonoForum = new TLRPC.TL_inputReplyToMonoForum();
                        tLMethod_messages_prolongWebView.reply_to = tL_inputReplyToMonoForum;
                        tL_inputReplyToMonoForum.monoforum_peer_id = cq7.w1(s52Var.T).n1(s52Var.S);
                    }
                    if (s52Var.P < 0 && (P0 = cq7.w1(s52Var.T).P0(-s52Var.P)) != null && (peer = P0.default_send_as) != null) {
                        tLMethod_messages_prolongWebView.send_as = cq7.w1(s52Var.T).q1(peer);
                    }
                    ConnectionsManager.getInstance(s52Var.T).sendRequest(tLMethod_messages_prolongWebView, new ug(s52Var, (byte) 11));
                    return;
                }
                return;
            case 3:
                s52Var.d.q1(s52Var, 0);
                s52Var.M.l(false, false);
                System.currentTimeMillis();
                return;
            default:
                s52Var.M.l(true, false);
                return;
        }
    }
}
