package defpackage;

import org.telegram.tgnet.ConnectionsManager;
import org.telegram.tgnet.TLRPC;
import org.telegram.tlgen.TLMethod_messages_prolongWebView;
public final class f32 implements Runnable {
    public final byte a;
    public final p32 b;

    public f32(p32 p32Var, byte b) {
        this.a = b;
        this.b = p32Var;
    }

    @Override
    public final void run() {
        TLRPC.ChatFull N0;
        TLRPC.Peer peer;
        byte b = this.a;
        p32 p32Var = this.b;
        switch (b) {
            case 0:
                p32Var.J.O();
                return;
            case 1:
                p32Var.d0();
                return;
            case 2:
                if (!p32Var.g0) {
                    TLMethod_messages_prolongWebView tLMethod_messages_prolongWebView = new TLMethod_messages_prolongWebView();
                    tLMethod_messages_prolongWebView.bot = pk7.u1(p32Var.Q).q1(p32Var.L);
                    tLMethod_messages_prolongWebView.peer = pk7.u1(p32Var.Q).l1(p32Var.M);
                    tLMethod_messages_prolongWebView.query_id = p32Var.N;
                    tLMethod_messages_prolongWebView.silent = false;
                    if (p32Var.O != 0) {
                        pia.B(p32Var.Q);
                        int i = p32Var.O;
                        TLRPC.TL_inputReplyToMessage tL_inputReplyToMessage = new TLRPC.TL_inputReplyToMessage();
                        tL_inputReplyToMessage.reply_to_msg_id = i;
                        tLMethod_messages_prolongWebView.reply_to = tL_inputReplyToMessage;
                        if (p32Var.P != 0) {
                            tL_inputReplyToMessage.monoforum_peer_id = pk7.u1(p32Var.Q).l1(p32Var.P);
                            tLMethod_messages_prolongWebView.reply_to.flags |= 32;
                        }
                    } else if (p32Var.P != 0) {
                        TLRPC.TL_inputReplyToMonoForum tL_inputReplyToMonoForum = new TLRPC.TL_inputReplyToMonoForum();
                        tLMethod_messages_prolongWebView.reply_to = tL_inputReplyToMonoForum;
                        tL_inputReplyToMonoForum.monoforum_peer_id = pk7.u1(p32Var.Q).l1(p32Var.P);
                    }
                    if (p32Var.M < 0 && (N0 = pk7.u1(p32Var.Q).N0(-p32Var.M)) != null && (peer = N0.default_send_as) != null) {
                        tLMethod_messages_prolongWebView.send_as = pk7.u1(p32Var.Q).o1(peer);
                    }
                    ConnectionsManager.getInstance(p32Var.Q).sendRequest(tLMethod_messages_prolongWebView, new tf(p32Var, (byte) 11));
                    return;
                }
                return;
            case 3:
                p32Var.d.q1(p32Var, 0);
                p32Var.J.l(false, false);
                System.currentTimeMillis();
                return;
            default:
                p32Var.J.l(true, false);
                return;
        }
    }
}
