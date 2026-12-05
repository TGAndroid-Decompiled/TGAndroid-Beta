package defpackage;

import android.app.Activity;
import android.graphics.Paint;
import org.telegram.tgnet.ConnectionsManager;
import org.telegram.tgnet.TLRPC;
import org.telegram.ui.LaunchActivity;
public final class uw0 implements Runnable {
    public final byte a;
    public final vx0 b;

    public uw0(vx0 vx0Var, byte b) {
        this.a = b;
        this.b = vx0Var;
    }

    @Override
    public final void run() {
        byte b = this.a;
        int i = 0;
        vx0 vx0Var = this.b;
        switch (b) {
            case 0:
                vx0Var.q();
                return;
            case 1:
                if (!vx0Var.e0 && vx0Var.L != 0) {
                    TLRPC.TL_messages_prolongWebView tL_messages_prolongWebView = new TLRPC.TL_messages_prolongWebView();
                    tL_messages_prolongWebView.bot = kh7.s1(vx0Var.I).o1(vx0Var.J);
                    tL_messages_prolongWebView.peer = kh7.s1(vx0Var.I).j1(vx0Var.K);
                    tL_messages_prolongWebView.query_id = vx0Var.L;
                    tL_messages_prolongWebView.silent = false;
                    if (vx0Var.M != 0) {
                        kea.B(vx0Var.I);
                        int i2 = vx0Var.M;
                        TLRPC.TL_inputReplyToMessage tL_inputReplyToMessage = new TLRPC.TL_inputReplyToMessage();
                        tL_inputReplyToMessage.reply_to_msg_id = i2;
                        tL_messages_prolongWebView.reply_to = tL_inputReplyToMessage;
                        if (vx0Var.N != 0) {
                            tL_inputReplyToMessage.monoforum_peer_id = kh7.s1(vx0Var.I).j1(vx0Var.N);
                            tL_messages_prolongWebView.reply_to.flags |= 32;
                        }
                        tL_messages_prolongWebView.flags |= 1;
                    } else if (vx0Var.N != 0) {
                        TLRPC.TL_inputReplyToMonoForum tL_inputReplyToMonoForum = new TLRPC.TL_inputReplyToMonoForum();
                        tL_messages_prolongWebView.reply_to = tL_inputReplyToMonoForum;
                        tL_inputReplyToMonoForum.monoforum_peer_id = kh7.s1(vx0Var.I).j1(vx0Var.N);
                        tL_messages_prolongWebView.flags |= 1;
                    }
                    ConnectionsManager.getInstance(vx0Var.I).sendRequest(tL_messages_prolongWebView, new rw0(vx0Var, (byte) 1));
                    return;
                }
                return;
            case 2:
                vx0Var.I();
                return;
            case 3:
                vx0Var.x.requestLayout();
                return;
            case 4:
                if (!vx0Var.E.A()) {
                    vx0Var.v();
                    return;
                }
                return;
            case 5:
                vx0Var.z0 = true;
                vx0Var.m(true);
                return;
            case 6:
                vx0Var.w();
                return;
            case 7:
                mx0 mx0Var = vx0Var.x;
                int i3 = (mx0Var.getSwipeOffsetY() > 0.0f ? 1 : (mx0Var.getSwipeOffsetY() == 0.0f ? 0 : -1));
                Paint paint = vx0Var.Q;
                if (i3 > 0) {
                    paint.setAlpha((int) ((1.0f - p1f.a(mx0Var.getSwipeOffsetY() / mx0Var.getHeight(), 0.0f, 1.0f)) * 64.0f));
                } else {
                    paint.setAlpha(64);
                }
                vx0Var.f.invalidate();
                vx0Var.E.l(false, false);
                if (vx0Var.d != null) {
                    if (1.0f - (Math.min(mx0Var.getTopActionBarOffsetY(), mx0Var.getTranslationY() - mx0Var.getTopActionBarOffsetY()) / mx0Var.getTopActionBarOffsetY()) > 0.5f) {
                        i = 1;
                    }
                    float f = i * 100.0f;
                    axa axaVar = vx0Var.d;
                    bxa bxaVar = axaVar.m;
                    if (((float) bxaVar.i) != f) {
                        bxaVar.i = f;
                        axaVar.h();
                    }
                }
                if (vx0Var.f0) {
                    int i4 = vx0Var.n.bottom;
                } else {
                    mx0Var.getSwipeOffsetY();
                }
                System.currentTimeMillis();
                return;
            case 8:
                vx0Var.E.l(true, false);
                return;
            case 9:
                Activity activity = vx0Var.m0;
                if (activity instanceof LaunchActivity) {
                    ((LaunchActivity) activity).t0(bw1.ga(vx0Var.J));
                }
                vx0Var.m(true);
                return;
            case 10:
                nx0 nx0Var = vx0Var.E;
                nx0Var.getClass();
                nx0Var.Q = System.currentTimeMillis();
                nx0Var.v("settings_button_pressed", null);
                return;
            case 11:
                sw6.d0(vx0Var.I).z0(vx0Var.J, sw6.f2 ? 1 : 0, null);
                return;
            case 12:
                l11.u(vx0Var.getContext(), ag6.M0(2131752866, null));
                return;
            case 13:
                di9.z0(vx0Var.I, vx0Var.getContext(), new c41(n21.a(vx0Var.getContext()), vx0Var.G), vx0Var.J);
                return;
            case 14:
                vx0.l(vx0Var.I, vx0Var.J, new uw0(vx0Var, (byte) 15));
                return;
            case 15:
                vx0Var.m(false);
                return;
            default:
                vx0Var.m(false);
                return;
        }
    }
}
