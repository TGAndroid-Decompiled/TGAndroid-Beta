package defpackage;

import org.telegram.tgnet.ConnectionsManager;
import org.telegram.tgnet.TLRPC;
public final class h32 implements Runnable {
    public final byte a;
    public final r32 b;

    public h32(r32 r32Var, byte b) {
        this.a = b;
        this.b = r32Var;
    }

    @Override
    public final void run() {
        TLRPC.ChatFull N0;
        TLRPC.Peer peer;
        byte b = this.a;
        r32 r32Var = this.b;
        switch (b) {
            case 0:
                r32Var.J.O();
                return;
            case 1:
                r32Var.d0();
                return;
            case 2:
                if (!r32Var.g0) {
                    TLRPC.TL_messages_prolongWebView tL_messages_prolongWebView = new TLRPC.TL_messages_prolongWebView();
                    tL_messages_prolongWebView.bot = zg7.s1(r32Var.Q).o1(r32Var.L);
                    tL_messages_prolongWebView.peer = zg7.s1(r32Var.Q).j1(r32Var.M);
                    tL_messages_prolongWebView.query_id = r32Var.N;
                    tL_messages_prolongWebView.silent = false;
                    if (r32Var.O != 0) {
                        dda.B(r32Var.Q);
                        int i = r32Var.O;
                        TLRPC.TL_inputReplyToMessage tL_inputReplyToMessage = new TLRPC.TL_inputReplyToMessage();
                        tL_inputReplyToMessage.reply_to_msg_id = i;
                        tL_messages_prolongWebView.reply_to = tL_inputReplyToMessage;
                        if (r32Var.P != 0) {
                            tL_inputReplyToMessage.monoforum_peer_id = zg7.s1(r32Var.Q).j1(r32Var.P);
                            tL_messages_prolongWebView.reply_to.flags |= 32;
                        }
                        tL_messages_prolongWebView.flags |= 1;
                    } else if (r32Var.P != 0) {
                        TLRPC.TL_inputReplyToMonoForum tL_inputReplyToMonoForum = new TLRPC.TL_inputReplyToMonoForum();
                        tL_messages_prolongWebView.reply_to = tL_inputReplyToMonoForum;
                        tL_inputReplyToMonoForum.monoforum_peer_id = zg7.s1(r32Var.Q).j1(r32Var.P);
                        tL_messages_prolongWebView.flags |= 1;
                    }
                    if (r32Var.M < 0 && (N0 = zg7.s1(r32Var.Q).N0(-r32Var.M)) != null && (peer = N0.default_send_as) != null) {
                        tL_messages_prolongWebView.send_as = zg7.s1(r32Var.Q).m1(peer);
                        tL_messages_prolongWebView.flags |= 8192;
                    }
                    ConnectionsManager.getInstance(r32Var.Q).sendRequest(tL_messages_prolongWebView, new ff(r32Var, (byte) 11));
                    return;
                }
                return;
            case 3:
                r32Var.d.q1(r32Var, 0);
                r32Var.J.l(false, false);
                System.currentTimeMillis();
                return;
            default:
                r32Var.J.l(true, false);
                return;
        }
    }
}
