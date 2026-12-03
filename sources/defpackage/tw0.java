package defpackage;

import android.app.Activity;
import android.graphics.Paint;
import org.telegram.tgnet.ConnectionsManager;
import org.telegram.tgnet.TLRPC;
import org.telegram.ui.LaunchActivity;
public final class tw0 implements Runnable {
    public final byte a;
    public final ux0 b;

    public tw0(ux0 ux0Var, byte b) {
        this.a = b;
        this.b = ux0Var;
    }

    @Override
    public final void run() {
        byte b = this.a;
        int i = 0;
        ux0 ux0Var = this.b;
        switch (b) {
            case 0:
                ux0Var.q();
                return;
            case 1:
                if (!ux0Var.e0 && ux0Var.L != 0) {
                    TLRPC.TL_messages_prolongWebView tL_messages_prolongWebView = new TLRPC.TL_messages_prolongWebView();
                    tL_messages_prolongWebView.bot = yg7.s1(ux0Var.I).o1(ux0Var.J);
                    tL_messages_prolongWebView.peer = yg7.s1(ux0Var.I).j1(ux0Var.K);
                    tL_messages_prolongWebView.query_id = ux0Var.L;
                    tL_messages_prolongWebView.silent = false;
                    if (ux0Var.M != 0) {
                        cda.B(ux0Var.I);
                        int i2 = ux0Var.M;
                        TLRPC.TL_inputReplyToMessage tL_inputReplyToMessage = new TLRPC.TL_inputReplyToMessage();
                        tL_inputReplyToMessage.reply_to_msg_id = i2;
                        tL_messages_prolongWebView.reply_to = tL_inputReplyToMessage;
                        if (ux0Var.N != 0) {
                            tL_inputReplyToMessage.monoforum_peer_id = yg7.s1(ux0Var.I).j1(ux0Var.N);
                            tL_messages_prolongWebView.reply_to.flags |= 32;
                        }
                        tL_messages_prolongWebView.flags |= 1;
                    } else if (ux0Var.N != 0) {
                        TLRPC.TL_inputReplyToMonoForum tL_inputReplyToMonoForum = new TLRPC.TL_inputReplyToMonoForum();
                        tL_messages_prolongWebView.reply_to = tL_inputReplyToMonoForum;
                        tL_inputReplyToMonoForum.monoforum_peer_id = yg7.s1(ux0Var.I).j1(ux0Var.N);
                        tL_messages_prolongWebView.flags |= 1;
                    }
                    ConnectionsManager.getInstance(ux0Var.I).sendRequest(tL_messages_prolongWebView, new qw0(ux0Var, (byte) 1));
                    return;
                }
                return;
            case 2:
                ux0Var.I();
                return;
            case 3:
                ux0Var.x.requestLayout();
                return;
            case 4:
                if (!ux0Var.E.A()) {
                    ux0Var.v();
                    return;
                }
                return;
            case 5:
                ux0Var.z0 = true;
                ux0Var.m(true);
                return;
            case 6:
                ux0Var.w();
                return;
            case 7:
                lx0 lx0Var = ux0Var.x;
                int i3 = (lx0Var.getSwipeOffsetY() > 0.0f ? 1 : (lx0Var.getSwipeOffsetY() == 0.0f ? 0 : -1));
                Paint paint = ux0Var.Q;
                if (i3 > 0) {
                    paint.setAlpha((int) ((1.0f - yze.a(lx0Var.getSwipeOffsetY() / lx0Var.getHeight(), 0.0f, 1.0f)) * 64.0f));
                } else {
                    paint.setAlpha(64);
                }
                ux0Var.f.invalidate();
                ux0Var.E.l(false, false);
                if (ux0Var.d != null) {
                    if (1.0f - (Math.min(lx0Var.getTopActionBarOffsetY(), lx0Var.getTranslationY() - lx0Var.getTopActionBarOffsetY()) / lx0Var.getTopActionBarOffsetY()) > 0.5f) {
                        i = 1;
                    }
                    float f = i * 100.0f;
                    mva mvaVar = ux0Var.d;
                    nva nvaVar = mvaVar.m;
                    if (((float) nvaVar.i) != f) {
                        nvaVar.i = f;
                        mvaVar.h();
                    }
                }
                if (ux0Var.f0) {
                    int i4 = ux0Var.n.bottom;
                } else {
                    lx0Var.getSwipeOffsetY();
                }
                System.currentTimeMillis();
                return;
            case 8:
                ux0Var.E.l(true, false);
                return;
            case 9:
                Activity activity = ux0Var.m0;
                if (activity instanceof LaunchActivity) {
                    ((LaunchActivity) activity).t0(bw1.ga(ux0Var.J));
                }
                ux0Var.m(true);
                return;
            case 10:
                mx0 mx0Var = ux0Var.E;
                mx0Var.getClass();
                mx0Var.Q = System.currentTimeMillis();
                mx0Var.v("settings_button_pressed", null);
                return;
            case 11:
                gw6.d0(ux0Var.I).z0(ux0Var.J, gw6.f2 ? 1 : 0, null);
                return;
            case 12:
                k11.u(ux0Var.getContext(), of6.M0(2131752866, null));
                return;
            case 13:
                xg9.z0(ux0Var.I, ux0Var.getContext(), new b41(m21.a(ux0Var.getContext()), ux0Var.G), ux0Var.J);
                return;
            case 14:
                ux0.l(ux0Var.I, ux0Var.J, new tw0(ux0Var, (byte) 15));
                return;
            case 15:
                ux0Var.m(false);
                return;
            default:
                ux0Var.m(false);
                return;
        }
    }
}
