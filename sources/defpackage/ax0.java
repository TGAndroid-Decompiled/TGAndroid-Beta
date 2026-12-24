package defpackage;

import android.app.Activity;
import android.graphics.Paint;
import org.telegram.tgnet.ConnectionsManager;
import org.telegram.tgnet.TLRPC;
import org.telegram.tlgen.TLMethod_messages_prolongWebView;
import org.telegram.ui.LaunchActivity;
public final class ax0 implements Runnable {
    public final byte a;
    public final by0 b;

    public ax0(by0 by0Var, byte b) {
        this.a = b;
        this.b = by0Var;
    }

    @Override
    public final void run() {
        byte b = this.a;
        int i = 1;
        by0 by0Var = this.b;
        switch (b) {
            case 0:
                by0Var.q();
                return;
            case 1:
                if (!by0Var.e0 && by0Var.L != 0) {
                    TLMethod_messages_prolongWebView tLMethod_messages_prolongWebView = new TLMethod_messages_prolongWebView();
                    tLMethod_messages_prolongWebView.bot = pk7.u1(by0Var.I).q1(by0Var.J);
                    tLMethod_messages_prolongWebView.peer = pk7.u1(by0Var.I).l1(by0Var.K);
                    tLMethod_messages_prolongWebView.query_id = by0Var.L;
                    tLMethod_messages_prolongWebView.silent = false;
                    if (by0Var.M != 0) {
                        pia.B(by0Var.I);
                        int i2 = by0Var.M;
                        TLRPC.TL_inputReplyToMessage tL_inputReplyToMessage = new TLRPC.TL_inputReplyToMessage();
                        tL_inputReplyToMessage.reply_to_msg_id = i2;
                        tLMethod_messages_prolongWebView.reply_to = tL_inputReplyToMessage;
                        if (by0Var.N != 0) {
                            tL_inputReplyToMessage.monoforum_peer_id = pk7.u1(by0Var.I).l1(by0Var.N);
                            tLMethod_messages_prolongWebView.reply_to.flags |= 32;
                        }
                    } else if (by0Var.N != 0) {
                        TLRPC.TL_inputReplyToMonoForum tL_inputReplyToMonoForum = new TLRPC.TL_inputReplyToMonoForum();
                        tLMethod_messages_prolongWebView.reply_to = tL_inputReplyToMonoForum;
                        tL_inputReplyToMonoForum.monoforum_peer_id = pk7.u1(by0Var.I).l1(by0Var.N);
                    }
                    ConnectionsManager.getInstance(by0Var.I).sendRequest(tLMethod_messages_prolongWebView, new xw0(by0Var, (byte) 1));
                    return;
                }
                return;
            case 2:
                by0Var.I();
                return;
            case 3:
                by0Var.x.requestLayout();
                return;
            case 4:
                if (!by0Var.E.A()) {
                    by0Var.v();
                    return;
                }
                return;
            case 5:
                by0Var.z0 = true;
                by0Var.m(true);
                return;
            case 6:
                by0Var.w();
                return;
            case 7:
                sx0 sx0Var = by0Var.x;
                int i3 = (sx0Var.getSwipeOffsetY() > 0.0f ? 1 : (sx0Var.getSwipeOffsetY() == 0.0f ? 0 : -1));
                Paint paint = by0Var.Q;
                if (i3 > 0) {
                    paint.setAlpha((int) ((1.0f - u7f.a(sx0Var.getSwipeOffsetY() / sx0Var.getHeight(), 0.0f, 1.0f)) * 64.0f));
                } else {
                    paint.setAlpha(64);
                }
                by0Var.f.invalidate();
                by0Var.E.l(false, false);
                if (by0Var.d != null) {
                    if (1.0f - (Math.min(sx0Var.getTopActionBarOffsetY(), sx0Var.getTranslationY() - sx0Var.getTopActionBarOffsetY()) / sx0Var.getTopActionBarOffsetY()) <= 0.5f) {
                        i = 0;
                    }
                    float f = i * 100.0f;
                    l1b l1bVar = by0Var.d;
                    m1b m1bVar = l1bVar.m;
                    if (((float) m1bVar.i) != f) {
                        m1bVar.i = f;
                        l1bVar.h();
                    }
                }
                if (by0Var.f0) {
                    int i4 = by0Var.n.bottom;
                } else {
                    sx0Var.getSwipeOffsetY();
                }
                System.currentTimeMillis();
                return;
            case 8:
                by0Var.E.l(true, false);
                return;
            case 9:
                Activity activity = by0Var.m0;
                if (activity instanceof LaunchActivity) {
                    ((LaunchActivity) activity).u0(zv1.fa(by0Var.J));
                }
                by0Var.m(true);
                return;
            case 10:
                tx0 tx0Var = by0Var.E;
                tx0Var.getClass();
                tx0Var.Q = System.currentTimeMillis();
                tx0Var.v("settings_button_pressed", null);
                return;
            case 11:
                uz6.e0(by0Var.I).A0(by0Var.J, uz6.f2 ? 1 : 0, null);
                return;
            case 12:
                s11.u(by0Var.getContext(), wi6.M0(2131752868, null));
                return;
            case 13:
                mm9.A0(by0Var.I, by0Var.getContext(), new j41(u21.a(by0Var.getContext()), by0Var.G), by0Var.J);
                return;
            case 14:
                by0.l(by0Var.I, by0Var.J, new ax0(by0Var, (byte) 15));
                return;
            case 15:
                by0Var.m(false);
                return;
            default:
                by0Var.m(false);
                return;
        }
    }
}
