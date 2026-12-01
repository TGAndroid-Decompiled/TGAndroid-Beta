package defpackage;

import android.app.Activity;
import android.graphics.Paint;
import org.telegram.tgnet.ConnectionsManager;
import org.telegram.tgnet.TLRPC;
import org.telegram.ui.LaunchActivity;
public final class hw0 implements Runnable {
    public final byte a;
    public final ix0 b;

    public hw0(ix0 ix0Var, byte b) {
        this.a = b;
        this.b = ix0Var;
    }

    @Override
    public final void run() {
        byte b = this.a;
        int i = 0;
        ix0 ix0Var = this.b;
        switch (b) {
            case 0:
                ix0Var.q();
                return;
            case 1:
                if (!ix0Var.e0 && ix0Var.L != 0) {
                    TLRPC.TL_messages_prolongWebView tL_messages_prolongWebView = new TLRPC.TL_messages_prolongWebView();
                    tL_messages_prolongWebView.bot = fg7.s1(ix0Var.I).o1(ix0Var.J);
                    tL_messages_prolongWebView.peer = fg7.s1(ix0Var.I).j1(ix0Var.K);
                    tL_messages_prolongWebView.query_id = ix0Var.L;
                    tL_messages_prolongWebView.silent = false;
                    if (ix0Var.M != 0) {
                        oca.B(ix0Var.I);
                        int i2 = ix0Var.M;
                        TLRPC.TL_inputReplyToMessage tL_inputReplyToMessage = new TLRPC.TL_inputReplyToMessage();
                        tL_inputReplyToMessage.reply_to_msg_id = i2;
                        tL_messages_prolongWebView.reply_to = tL_inputReplyToMessage;
                        if (ix0Var.N != 0) {
                            tL_inputReplyToMessage.monoforum_peer_id = fg7.s1(ix0Var.I).j1(ix0Var.N);
                            tL_messages_prolongWebView.reply_to.flags |= 32;
                        }
                        tL_messages_prolongWebView.flags |= 1;
                    } else if (ix0Var.N != 0) {
                        TLRPC.TL_inputReplyToMonoForum tL_inputReplyToMonoForum = new TLRPC.TL_inputReplyToMonoForum();
                        tL_messages_prolongWebView.reply_to = tL_inputReplyToMonoForum;
                        tL_inputReplyToMonoForum.monoforum_peer_id = fg7.s1(ix0Var.I).j1(ix0Var.N);
                        tL_messages_prolongWebView.flags |= 1;
                    }
                    ConnectionsManager.getInstance(ix0Var.I).sendRequest(tL_messages_prolongWebView, new ew0(ix0Var, (byte) 1));
                    return;
                }
                return;
            case 2:
                ix0Var.I();
                return;
            case 3:
                ix0Var.x.requestLayout();
                return;
            case 4:
                if (!ix0Var.E.A()) {
                    ix0Var.v();
                    return;
                }
                return;
            case 5:
                ix0Var.z0 = true;
                ix0Var.m(true);
                return;
            case 6:
                ix0Var.w();
                return;
            case 7:
                zw0 zw0Var = ix0Var.x;
                int i3 = (zw0Var.getSwipeOffsetY() > 0.0f ? 1 : (zw0Var.getSwipeOffsetY() == 0.0f ? 0 : -1));
                Paint paint = ix0Var.Q;
                if (i3 > 0) {
                    paint.setAlpha((int) ((1.0f - bze.a(zw0Var.getSwipeOffsetY() / zw0Var.getHeight(), 0.0f, 1.0f)) * 64.0f));
                } else {
                    paint.setAlpha(64);
                }
                ix0Var.f.invalidate();
                ix0Var.E.l(false, false);
                if (ix0Var.d != null) {
                    if (1.0f - (Math.min(zw0Var.getTopActionBarOffsetY(), zw0Var.getTranslationY() - zw0Var.getTopActionBarOffsetY()) / zw0Var.getTopActionBarOffsetY()) > 0.5f) {
                        i = 1;
                    }
                    float f = i * 100.0f;
                    uua uuaVar = ix0Var.d;
                    vua vuaVar = uuaVar.m;
                    if (((float) vuaVar.i) != f) {
                        vuaVar.i = f;
                        uuaVar.h();
                    }
                }
                if (ix0Var.f0) {
                    int i4 = ix0Var.n.bottom;
                } else {
                    zw0Var.getSwipeOffsetY();
                }
                System.currentTimeMillis();
                return;
            case 8:
                ix0Var.E.l(true, false);
                return;
            case 9:
                Activity activity = ix0Var.m0;
                if (activity instanceof LaunchActivity) {
                    ((LaunchActivity) activity).t0(ov1.ga(ix0Var.J));
                }
                ix0Var.m(true);
                return;
            case 10:
                ax0 ax0Var = ix0Var.E;
                ax0Var.getClass();
                ax0Var.Q = System.currentTimeMillis();
                ax0Var.v("settings_button_pressed", null);
                return;
            case 11:
                nv6.d0(ix0Var.I).z0(ix0Var.J, nv6.f2 ? 1 : 0, null);
                return;
            case 12:
                y01.u(ix0Var.getContext(), ue6.M0(2131752866, null));
                return;
            case 13:
                ig9.z0(ix0Var.I, ix0Var.getContext(), new p31(a21.a(ix0Var.getContext()), ix0Var.G), ix0Var.J);
                return;
            case 14:
                ix0.l(ix0Var.I, ix0Var.J, new hw0(ix0Var, (byte) 15));
                return;
            case 15:
                ix0Var.m(false);
                return;
            default:
                ix0Var.m(false);
                return;
        }
    }
}
