package defpackage;

import org.telegram.tgnet.ConnectionsManager;
import org.telegram.tgnet.TLRPC;
public final class q32 implements Runnable {
    public final byte a;
    public final a42 b;

    public q32(a42 a42Var, byte b) {
        this.a = b;
        this.b = a42Var;
    }

    @Override
    public final void run() {
        TLRPC.ChatFull N0;
        TLRPC.Peer peer;
        byte b = this.a;
        a42 a42Var = this.b;
        switch (b) {
            case 0:
                a42Var.J.O();
                return;
            case 1:
                a42Var.d0();
                return;
            case 2:
                if (!a42Var.g0) {
                    TLRPC.TL_messages_prolongWebView tL_messages_prolongWebView = new TLRPC.TL_messages_prolongWebView();
                    tL_messages_prolongWebView.bot = xi7.s1(a42Var.Q).o1(a42Var.L);
                    tL_messages_prolongWebView.peer = xi7.s1(a42Var.Q).j1(a42Var.M);
                    tL_messages_prolongWebView.query_id = a42Var.N;
                    tL_messages_prolongWebView.silent = false;
                    if (a42Var.O != 0) {
                        qfa.B(a42Var.Q);
                        int i = a42Var.O;
                        TLRPC.TL_inputReplyToMessage tL_inputReplyToMessage = new TLRPC.TL_inputReplyToMessage();
                        tL_inputReplyToMessage.reply_to_msg_id = i;
                        tL_messages_prolongWebView.reply_to = tL_inputReplyToMessage;
                        if (a42Var.P != 0) {
                            tL_inputReplyToMessage.monoforum_peer_id = xi7.s1(a42Var.Q).j1(a42Var.P);
                            tL_messages_prolongWebView.reply_to.flags |= 32;
                        }
                        tL_messages_prolongWebView.flags |= 1;
                    } else if (a42Var.P != 0) {
                        TLRPC.TL_inputReplyToMonoForum tL_inputReplyToMonoForum = new TLRPC.TL_inputReplyToMonoForum();
                        tL_messages_prolongWebView.reply_to = tL_inputReplyToMonoForum;
                        tL_inputReplyToMonoForum.monoforum_peer_id = xi7.s1(a42Var.Q).j1(a42Var.P);
                        tL_messages_prolongWebView.flags |= 1;
                    }
                    if (a42Var.M < 0 && (N0 = xi7.s1(a42Var.Q).N0(-a42Var.M)) != null && (peer = N0.default_send_as) != null) {
                        tL_messages_prolongWebView.send_as = xi7.s1(a42Var.Q).m1(peer);
                        tL_messages_prolongWebView.flags |= 8192;
                    }
                    ConnectionsManager.getInstance(a42Var.Q).sendRequest(tL_messages_prolongWebView, new tf(a42Var, (byte) 11));
                    return;
                }
                return;
            case 3:
                a42Var.d.q1(a42Var, 0);
                a42Var.J.l(false, false);
                System.currentTimeMillis();
                return;
            default:
                a42Var.J.l(true, false);
                return;
        }
    }
}
