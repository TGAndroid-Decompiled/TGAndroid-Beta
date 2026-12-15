package defpackage;

import android.app.Activity;
import android.graphics.Paint;
import org.telegram.tgnet.ConnectionsManager;
import org.telegram.tgnet.TLRPC;
import org.telegram.ui.LaunchActivity;
public final class ex0 implements Runnable {
    public final byte a;
    public final fy0 b;

    public ex0(fy0 fy0Var, byte b) {
        this.a = b;
        this.b = fy0Var;
    }

    @Override
    public final void run() {
        byte b = this.a;
        int i = 0;
        fy0 fy0Var = this.b;
        switch (b) {
            case 0:
                fy0Var.q();
                return;
            case 1:
                if (!fy0Var.e0 && fy0Var.L != 0) {
                    TLRPC.TL_messages_prolongWebView tL_messages_prolongWebView = new TLRPC.TL_messages_prolongWebView();
                    tL_messages_prolongWebView.bot = lj7.s1(fy0Var.I).o1(fy0Var.J);
                    tL_messages_prolongWebView.peer = lj7.s1(fy0Var.I).j1(fy0Var.K);
                    tL_messages_prolongWebView.query_id = fy0Var.L;
                    tL_messages_prolongWebView.silent = false;
                    if (fy0Var.M != 0) {
                        qga.B(fy0Var.I);
                        int i2 = fy0Var.M;
                        TLRPC.TL_inputReplyToMessage tL_inputReplyToMessage = new TLRPC.TL_inputReplyToMessage();
                        tL_inputReplyToMessage.reply_to_msg_id = i2;
                        tL_messages_prolongWebView.reply_to = tL_inputReplyToMessage;
                        if (fy0Var.N != 0) {
                            tL_inputReplyToMessage.monoforum_peer_id = lj7.s1(fy0Var.I).j1(fy0Var.N);
                            tL_messages_prolongWebView.reply_to.flags |= 32;
                        }
                        tL_messages_prolongWebView.flags |= 1;
                    } else if (fy0Var.N != 0) {
                        TLRPC.TL_inputReplyToMonoForum tL_inputReplyToMonoForum = new TLRPC.TL_inputReplyToMonoForum();
                        tL_messages_prolongWebView.reply_to = tL_inputReplyToMonoForum;
                        tL_inputReplyToMonoForum.monoforum_peer_id = lj7.s1(fy0Var.I).j1(fy0Var.N);
                        tL_messages_prolongWebView.flags |= 1;
                    }
                    ConnectionsManager.getInstance(fy0Var.I).sendRequest(tL_messages_prolongWebView, new bx0(fy0Var, (byte) 1));
                    return;
                }
                return;
            case 2:
                fy0Var.I();
                return;
            case 3:
                fy0Var.x.requestLayout();
                return;
            case 4:
                if (!fy0Var.E.A()) {
                    fy0Var.v();
                    return;
                }
                return;
            case 5:
                fy0Var.z0 = true;
                fy0Var.m(true);
                return;
            case 6:
                fy0Var.w();
                return;
            case 7:
                wx0 wx0Var = fy0Var.x;
                int i3 = (wx0Var.getSwipeOffsetY() > 0.0f ? 1 : (wx0Var.getSwipeOffsetY() == 0.0f ? 0 : -1));
                Paint paint = fy0Var.Q;
                if (i3 > 0) {
                    paint.setAlpha((int) ((1.0f - m4f.a(wx0Var.getSwipeOffsetY() / wx0Var.getHeight(), 0.0f, 1.0f)) * 64.0f));
                } else {
                    paint.setAlpha(64);
                }
                fy0Var.f.invalidate();
                fy0Var.E.l(false, false);
                if (fy0Var.d != null) {
                    if (1.0f - (Math.min(wx0Var.getTopActionBarOffsetY(), wx0Var.getTranslationY() - wx0Var.getTopActionBarOffsetY()) / wx0Var.getTopActionBarOffsetY()) > 0.5f) {
                        i = 1;
                    }
                    float f = i * 100.0f;
                    mza mzaVar = fy0Var.d;
                    nza nzaVar = mzaVar.m;
                    if (((float) nzaVar.i) != f) {
                        nzaVar.i = f;
                        mzaVar.h();
                    }
                }
                if (fy0Var.f0) {
                    int i4 = fy0Var.n.bottom;
                } else {
                    wx0Var.getSwipeOffsetY();
                }
                System.currentTimeMillis();
                return;
            case 8:
                fy0Var.E.l(true, false);
                return;
            case 9:
                Activity activity = fy0Var.m0;
                if (activity instanceof LaunchActivity) {
                    ((LaunchActivity) activity).t0(gw1.da(fy0Var.J));
                }
                fy0Var.m(true);
                return;
            case 10:
                xx0 xx0Var = fy0Var.E;
                xx0Var.getClass();
                xx0Var.Q = System.currentTimeMillis();
                xx0Var.v("settings_button_pressed", null);
                return;
            case 11:
                py6.d0(fy0Var.I).z0(fy0Var.J, py6.f2 ? 1 : 0, null);
                return;
            case 12:
                v11.u(fy0Var.getContext(), hi6.M0(2131752868, null));
                return;
            case 13:
                ok9.z0(fy0Var.I, fy0Var.getContext(), new m41(x21.a(fy0Var.getContext()), fy0Var.G), fy0Var.J);
                return;
            case 14:
                fy0.l(fy0Var.I, fy0Var.J, new ex0(fy0Var, (byte) 15));
                return;
            case 15:
                fy0Var.m(false);
                return;
            default:
                fy0Var.m(false);
                return;
        }
    }
}
