package defpackage;

import org.telegram.tgnet.ConnectionsManager;
import org.telegram.tgnet.TLRPC;
public final class m32 implements Runnable {
    public final byte a;
    public final w32 b;

    public m32(w32 w32Var, byte b) {
        this.a = b;
        this.b = w32Var;
    }

    @Override
    public final void run() {
        TLRPC.ChatFull N0;
        TLRPC.Peer peer;
        byte b = this.a;
        w32 w32Var = this.b;
        switch (b) {
            case 0:
                w32Var.J.O();
                return;
            case 1:
                w32Var.d0();
                return;
            case 2:
                if (!w32Var.g0) {
                    TLRPC.TL_messages_prolongWebView tL_messages_prolongWebView = new TLRPC.TL_messages_prolongWebView();
                    tL_messages_prolongWebView.bot = qh7.s1(w32Var.Q).o1(w32Var.L);
                    tL_messages_prolongWebView.peer = qh7.s1(w32Var.Q).j1(w32Var.M);
                    tL_messages_prolongWebView.query_id = w32Var.N;
                    tL_messages_prolongWebView.silent = false;
                    if (w32Var.O != 0) {
                        vea.B(w32Var.Q);
                        int i = w32Var.O;
                        TLRPC.TL_inputReplyToMessage tL_inputReplyToMessage = new TLRPC.TL_inputReplyToMessage();
                        tL_inputReplyToMessage.reply_to_msg_id = i;
                        tL_messages_prolongWebView.reply_to = tL_inputReplyToMessage;
                        if (w32Var.P != 0) {
                            tL_inputReplyToMessage.monoforum_peer_id = qh7.s1(w32Var.Q).j1(w32Var.P);
                            tL_messages_prolongWebView.reply_to.flags |= 32;
                        }
                        tL_messages_prolongWebView.flags |= 1;
                    } else if (w32Var.P != 0) {
                        TLRPC.TL_inputReplyToMonoForum tL_inputReplyToMonoForum = new TLRPC.TL_inputReplyToMonoForum();
                        tL_messages_prolongWebView.reply_to = tL_inputReplyToMonoForum;
                        tL_inputReplyToMonoForum.monoforum_peer_id = qh7.s1(w32Var.Q).j1(w32Var.P);
                        tL_messages_prolongWebView.flags |= 1;
                    }
                    if (w32Var.M < 0 && (N0 = qh7.s1(w32Var.Q).N0(-w32Var.M)) != null && (peer = N0.default_send_as) != null) {
                        tL_messages_prolongWebView.send_as = qh7.s1(w32Var.Q).m1(peer);
                        tL_messages_prolongWebView.flags |= 8192;
                    }
                    ConnectionsManager.getInstance(w32Var.Q).sendRequest(tL_messages_prolongWebView, new nf(w32Var, (byte) 11));
                    return;
                }
                return;
            case 3:
                w32Var.d.q1(w32Var, 0);
                w32Var.J.l(false, false);
                System.currentTimeMillis();
                return;
            default:
                w32Var.J.l(true, false);
                return;
        }
    }
}
