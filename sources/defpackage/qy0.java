package defpackage;

import android.app.Activity;
import android.graphics.Paint;
import org.telegram.tgnet.ConnectionsManager;
import org.telegram.tgnet.TLRPC;
import org.telegram.tlgen.TLMethod_messages_prolongWebView;
import org.telegram.ui.LaunchActivity;
public final class qy0 implements Runnable {
    public final byte a;
    public final rz0 b;

    public qy0(rz0 rz0Var, byte b) {
        this.a = b;
        this.b = rz0Var;
    }

    @Override
    public final void run() {
        byte b = this.a;
        int i = 1;
        rz0 rz0Var = this.b;
        switch (b) {
            case 0:
                rz0Var.q();
                return;
            case 1:
                if (!rz0Var.h0 && rz0Var.O != 0) {
                    TLMethod_messages_prolongWebView tLMethod_messages_prolongWebView = new TLMethod_messages_prolongWebView();
                    tLMethod_messages_prolongWebView.bot = cq7.w1(rz0Var.L).s1(rz0Var.M);
                    tLMethod_messages_prolongWebView.peer = cq7.w1(rz0Var.L).n1(rz0Var.N);
                    tLMethod_messages_prolongWebView.query_id = rz0Var.O;
                    tLMethod_messages_prolongWebView.silent = false;
                    if (rz0Var.P != 0) {
                        epa.B(rz0Var.L);
                        int i2 = rz0Var.P;
                        TLRPC.TL_inputReplyToMessage tL_inputReplyToMessage = new TLRPC.TL_inputReplyToMessage();
                        tL_inputReplyToMessage.reply_to_msg_id = i2;
                        tLMethod_messages_prolongWebView.reply_to = tL_inputReplyToMessage;
                        if (rz0Var.Q != 0) {
                            tL_inputReplyToMessage.monoforum_peer_id = cq7.w1(rz0Var.L).n1(rz0Var.Q);
                            tLMethod_messages_prolongWebView.reply_to.flags |= 32;
                        }
                    } else if (rz0Var.Q != 0) {
                        TLRPC.TL_inputReplyToMonoForum tL_inputReplyToMonoForum = new TLRPC.TL_inputReplyToMonoForum();
                        tLMethod_messages_prolongWebView.reply_to = tL_inputReplyToMonoForum;
                        tL_inputReplyToMonoForum.monoforum_peer_id = cq7.w1(rz0Var.L).n1(rz0Var.Q);
                    }
                    ConnectionsManager.getInstance(rz0Var.L).sendRequest(tLMethod_messages_prolongWebView, new ny0(rz0Var, (byte) 1));
                    return;
                }
                return;
            case 2:
                rz0Var.I();
                return;
            case 3:
                rz0Var.x.requestLayout();
                return;
            case 4:
                if (!rz0Var.H.A()) {
                    rz0Var.v();
                    return;
                }
                return;
            case 5:
                rz0Var.C0 = true;
                rz0Var.m(true);
                return;
            case 6:
                rz0Var.w();
                return;
            case 7:
                iz0 iz0Var = rz0Var.x;
                int i3 = (iz0Var.getSwipeOffsetY() > 0.0f ? 1 : (iz0Var.getSwipeOffsetY() == 0.0f ? 0 : -1));
                Paint paint = rz0Var.T;
                if (i3 > 0) {
                    paint.setAlpha((int) ((1.0f - igf.a(iz0Var.getSwipeOffsetY() / iz0Var.getHeight(), 0.0f, 1.0f)) * 64.0f));
                } else {
                    paint.setAlpha(64);
                }
                rz0Var.f.invalidate();
                rz0Var.H.l(false, false);
                if (rz0Var.d != null) {
                    if (1.0f - (Math.min(iz0Var.getTopActionBarOffsetY(), iz0Var.getTranslationY() - iz0Var.getTopActionBarOffsetY()) / iz0Var.getTopActionBarOffsetY()) <= 0.5f) {
                        i = 0;
                    }
                    float f = i * 100.0f;
                    h8b h8bVar = rz0Var.d;
                    i8b i8bVar = h8bVar.m;
                    if (((float) i8bVar.i) != f) {
                        i8bVar.i = f;
                        h8bVar.h();
                    }
                }
                if (rz0Var.i0) {
                    int i4 = rz0Var.n.bottom;
                } else {
                    iz0Var.getSwipeOffsetY();
                }
                System.currentTimeMillis();
                return;
            case 8:
                rz0Var.H.l(true, false);
                return;
            case 9:
                Activity activity = rz0Var.p0;
                if (activity instanceof LaunchActivity) {
                    ((LaunchActivity) activity).u0(wx1.oa(rz0Var.M));
                }
                rz0Var.m(true);
                return;
            case 10:
                jz0 jz0Var = rz0Var.H;
                jz0Var.getClass();
                jz0Var.T = System.currentTimeMillis();
                jz0Var.v("settings_button_pressed", null);
                return;
            case 11:
                i57.e0(rz0Var.L).A0(rz0Var.M, i57.i2 ? 1 : 0, null);
                return;
            case 12:
                k31.u(rz0Var.getContext(), uo6.M0(2131752836, null));
                return;
            case 13:
                gs9.A0(rz0Var.L, rz0Var.getContext(), new b61(n41.a(rz0Var.getContext()), rz0Var.J), rz0Var.M);
                return;
            case 14:
                rz0.l(rz0Var.L, rz0Var.M, new qy0(rz0Var, (byte) 15));
                return;
            case 15:
                rz0Var.m(false);
                return;
            default:
                rz0Var.m(false);
                return;
        }
    }
}
