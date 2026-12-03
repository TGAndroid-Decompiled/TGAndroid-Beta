package defpackage;

import org.telegram.tgnet.ConnectionsManager;
import org.telegram.tgnet.TLRPC;
public final class i32 implements Runnable {
    public final byte a;
    public final s32 b;

    public i32(s32 s32Var, byte b) {
        this.a = b;
        this.b = s32Var;
    }

    @Override
    public final void run() {
        TLRPC.ChatFull N0;
        TLRPC.Peer peer;
        byte b = this.a;
        s32 s32Var = this.b;
        switch (b) {
            case 0:
                s32Var.J.O();
                return;
            case 1:
                s32Var.d0();
                return;
            case 2:
                if (!s32Var.g0) {
                    TLRPC.TL_messages_prolongWebView tL_messages_prolongWebView = new TLRPC.TL_messages_prolongWebView();
                    tL_messages_prolongWebView.bot = ah7.s1(s32Var.Q).o1(s32Var.L);
                    tL_messages_prolongWebView.peer = ah7.s1(s32Var.Q).j1(s32Var.M);
                    tL_messages_prolongWebView.query_id = s32Var.N;
                    tL_messages_prolongWebView.silent = false;
                    if (s32Var.O != 0) {
                        dda.B(s32Var.Q);
                        int i = s32Var.O;
                        TLRPC.TL_inputReplyToMessage tL_inputReplyToMessage = new TLRPC.TL_inputReplyToMessage();
                        tL_inputReplyToMessage.reply_to_msg_id = i;
                        tL_messages_prolongWebView.reply_to = tL_inputReplyToMessage;
                        if (s32Var.P != 0) {
                            tL_inputReplyToMessage.monoforum_peer_id = ah7.s1(s32Var.Q).j1(s32Var.P);
                            tL_messages_prolongWebView.reply_to.flags |= 32;
                        }
                        tL_messages_prolongWebView.flags |= 1;
                    } else if (s32Var.P != 0) {
                        TLRPC.TL_inputReplyToMonoForum tL_inputReplyToMonoForum = new TLRPC.TL_inputReplyToMonoForum();
                        tL_messages_prolongWebView.reply_to = tL_inputReplyToMonoForum;
                        tL_inputReplyToMonoForum.monoforum_peer_id = ah7.s1(s32Var.Q).j1(s32Var.P);
                        tL_messages_prolongWebView.flags |= 1;
                    }
                    if (s32Var.M < 0 && (N0 = ah7.s1(s32Var.Q).N0(-s32Var.M)) != null && (peer = N0.default_send_as) != null) {
                        tL_messages_prolongWebView.send_as = ah7.s1(s32Var.Q).m1(peer);
                        tL_messages_prolongWebView.flags |= 8192;
                    }
                    ConnectionsManager.getInstance(s32Var.Q).sendRequest(tL_messages_prolongWebView, new gf(s32Var, (byte) 11));
                    return;
                }
                return;
            case 3:
                s32Var.d.q1(s32Var, 0);
                s32Var.J.l(false, false);
                System.currentTimeMillis();
                return;
            default:
                s32Var.J.l(true, false);
                return;
        }
    }
}
