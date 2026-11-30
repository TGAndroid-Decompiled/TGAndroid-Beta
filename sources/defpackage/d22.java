package defpackage;

import org.telegram.tgnet.ConnectionsManager;
import org.telegram.tgnet.TLRPC;
public final class d22 implements Runnable {
    public final byte a;
    public final o22 b;

    public d22(o22 o22Var, byte b) {
        this.a = b;
        this.b = o22Var;
    }

    @Override
    public final void run() {
        TLRPC.ChatFull N0;
        TLRPC.Peer peer;
        byte b = this.a;
        o22 o22Var = this.b;
        switch (b) {
            case 0:
                o22Var.n.O();
                return;
            case 1:
                o22Var.P();
                return;
            case 2:
                if (!o22Var.U) {
                    TLRPC.TL_messages_prolongWebView tL_messages_prolongWebView = new TLRPC.TL_messages_prolongWebView();
                    tL_messages_prolongWebView.bot = ce7.s1(o22Var.G).o1(o22Var.w);
                    tL_messages_prolongWebView.peer = ce7.s1(o22Var.G).j1(o22Var.x);
                    tL_messages_prolongWebView.query_id = o22Var.y;
                    tL_messages_prolongWebView.silent = false;
                    if (o22Var.E != 0) {
                        eaa.B(o22Var.G);
                        int i = o22Var.E;
                        TLRPC.TL_inputReplyToMessage tL_inputReplyToMessage = new TLRPC.TL_inputReplyToMessage();
                        tL_inputReplyToMessage.reply_to_msg_id = i;
                        tL_messages_prolongWebView.reply_to = tL_inputReplyToMessage;
                        if (o22Var.F != 0) {
                            tL_inputReplyToMessage.monoforum_peer_id = ce7.s1(o22Var.G).j1(o22Var.F);
                            tL_messages_prolongWebView.reply_to.flags |= 32;
                        }
                        tL_messages_prolongWebView.flags |= 1;
                    } else if (o22Var.F != 0) {
                        TLRPC.TL_inputReplyToMonoForum tL_inputReplyToMonoForum = new TLRPC.TL_inputReplyToMonoForum();
                        tL_messages_prolongWebView.reply_to = tL_inputReplyToMonoForum;
                        tL_inputReplyToMonoForum.monoforum_peer_id = ce7.s1(o22Var.G).j1(o22Var.F);
                        tL_messages_prolongWebView.flags |= 1;
                    }
                    if (o22Var.x < 0 && (N0 = ce7.s1(o22Var.G).N0(-o22Var.x)) != null && (peer = N0.default_send_as) != null) {
                        tL_messages_prolongWebView.send_as = ce7.s1(o22Var.G).m1(peer);
                        tL_messages_prolongWebView.flags |= 8192;
                    }
                    ConnectionsManager.getInstance(o22Var.G).sendRequest(tL_messages_prolongWebView, new xe(o22Var, (byte) 11));
                    return;
                }
                return;
            case 3:
                o22Var.b.I1(o22Var, 0);
                o22Var.n.l(false, false);
                System.currentTimeMillis();
                return;
            default:
                o22Var.n.l(true, false);
                return;
        }
    }
}
