package defpackage;

import android.app.Activity;
import android.graphics.Paint;
import org.telegram.tgnet.ConnectionsManager;
import org.telegram.tgnet.TLRPC;
import org.telegram.ui.LaunchActivity;
public final class sx0 implements Runnable {
    public final byte a;
    public final ty0 b;

    public sx0(ty0 ty0Var, byte b) {
        this.a = b;
        this.b = ty0Var;
    }

    @Override
    public final void run() {
        byte b = this.a;
        int i = 0;
        ty0 ty0Var = this.b;
        switch (b) {
            case 0:
                ty0Var.q();
                return;
            case 1:
                if (!ty0Var.h0 && ty0Var.O != 0) {
                    TLRPC.TL_messages_prolongWebView tL_messages_prolongWebView = new TLRPC.TL_messages_prolongWebView();
                    tL_messages_prolongWebView.bot = ep7.s1(ty0Var.L).o1(ty0Var.M);
                    tL_messages_prolongWebView.peer = ep7.s1(ty0Var.L).j1(ty0Var.N);
                    tL_messages_prolongWebView.query_id = ty0Var.O;
                    tL_messages_prolongWebView.silent = false;
                    if (ty0Var.P != 0) {
                        noa.B(ty0Var.L);
                        int i2 = ty0Var.P;
                        TLRPC.TL_inputReplyToMessage tL_inputReplyToMessage = new TLRPC.TL_inputReplyToMessage();
                        tL_inputReplyToMessage.reply_to_msg_id = i2;
                        tL_messages_prolongWebView.reply_to = tL_inputReplyToMessage;
                        if (ty0Var.Q != 0) {
                            tL_inputReplyToMessage.monoforum_peer_id = ep7.s1(ty0Var.L).j1(ty0Var.Q);
                            tL_messages_prolongWebView.reply_to.flags |= 32;
                        }
                        tL_messages_prolongWebView.flags |= 1;
                    } else if (ty0Var.Q != 0) {
                        TLRPC.TL_inputReplyToMonoForum tL_inputReplyToMonoForum = new TLRPC.TL_inputReplyToMonoForum();
                        tL_messages_prolongWebView.reply_to = tL_inputReplyToMonoForum;
                        tL_inputReplyToMonoForum.monoforum_peer_id = ep7.s1(ty0Var.L).j1(ty0Var.Q);
                        tL_messages_prolongWebView.flags |= 1;
                    }
                    ConnectionsManager.getInstance(ty0Var.L).sendRequest(tL_messages_prolongWebView, new px0(ty0Var, (byte) 1));
                    return;
                }
                return;
            case 2:
                ty0Var.I();
                return;
            case 3:
                ty0Var.x.requestLayout();
                return;
            case 4:
                if (!ty0Var.H.A()) {
                    ty0Var.v();
                    return;
                }
                return;
            case 5:
                ty0Var.C0 = true;
                ty0Var.m(true);
                return;
            case 6:
                ty0Var.w();
                return;
            case 7:
                ky0 ky0Var = ty0Var.x;
                int i3 = (ky0Var.getSwipeOffsetY() > 0.0f ? 1 : (ky0Var.getSwipeOffsetY() == 0.0f ? 0 : -1));
                Paint paint = ty0Var.T;
                if (i3 > 0) {
                    paint.setAlpha((int) ((1.0f - dff.a(ky0Var.getSwipeOffsetY() / ky0Var.getHeight(), 0.0f, 1.0f)) * 64.0f));
                } else {
                    paint.setAlpha(64);
                }
                ty0Var.f.invalidate();
                ty0Var.H.l(false, false);
                if (ty0Var.d != null) {
                    if (1.0f - (Math.min(ky0Var.getTopActionBarOffsetY(), ky0Var.getTranslationY() - ky0Var.getTopActionBarOffsetY()) / ky0Var.getTopActionBarOffsetY()) > 0.5f) {
                        i = 1;
                    }
                    float f = i * 100.0f;
                    j7b j7bVar = ty0Var.d;
                    k7b k7bVar = j7bVar.m;
                    if (((float) k7bVar.i) != f) {
                        k7bVar.i = f;
                        j7bVar.h();
                    }
                }
                if (ty0Var.i0) {
                    int i4 = ty0Var.n.bottom;
                } else {
                    ky0Var.getSwipeOffsetY();
                }
                System.currentTimeMillis();
                return;
            case 8:
                ty0Var.H.l(true, false);
                return;
            case 9:
                Activity activity = ty0Var.p0;
                if (activity instanceof LaunchActivity) {
                    ((LaunchActivity) activity).t0(zw1.ka(ty0Var.M));
                }
                ty0Var.m(true);
                return;
            case 10:
                ly0 ly0Var = ty0Var.H;
                ly0Var.getClass();
                ly0Var.T = System.currentTimeMillis();
                ly0Var.v("settings_button_pressed", null);
                return;
            case 11:
                l47.d0(ty0Var.L).z0(ty0Var.M, l47.i2 ? 1 : 0, null);
                return;
            case 12:
                l21.u(ty0Var.getContext(), on6.M0(2131752868, null));
                return;
            case 13:
                or9.y0(ty0Var.L, ty0Var.getContext(), new d51(p31.a(ty0Var.getContext()), ty0Var.J), ty0Var.M);
                return;
            case 14:
                ty0.l(ty0Var.L, ty0Var.M, new sx0(ty0Var, (byte) 15));
                return;
            case 15:
                ty0Var.m(false);
                return;
            default:
                ty0Var.m(false);
                return;
        }
    }
}
