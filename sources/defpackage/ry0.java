package defpackage;

import android.app.Activity;
import android.graphics.Paint;
import org.telegram.tgnet.ConnectionsManager;
import org.telegram.tgnet.TLRPC;
import org.telegram.tlgen.TLMethod_messages_prolongWebView;
import org.telegram.ui.LaunchActivity;
public final class ry0 implements Runnable {
    public final byte a;
    public final sz0 b;

    public ry0(sz0 sz0Var, byte b) {
        this.a = b;
        this.b = sz0Var;
    }

    @Override
    public final void run() {
        byte b = this.a;
        int i = 1;
        sz0 sz0Var = this.b;
        switch (b) {
            case 0:
                sz0Var.q();
                return;
            case 1:
                if (!sz0Var.h0 && sz0Var.O != 0) {
                    TLMethod_messages_prolongWebView tLMethod_messages_prolongWebView = new TLMethod_messages_prolongWebView();
                    tLMethod_messages_prolongWebView.bot = pq7.v1(sz0Var.L).r1(sz0Var.M);
                    tLMethod_messages_prolongWebView.peer = pq7.v1(sz0Var.L).m1(sz0Var.N);
                    tLMethod_messages_prolongWebView.query_id = sz0Var.O;
                    tLMethod_messages_prolongWebView.silent = false;
                    if (sz0Var.P != 0) {
                        eqa.B(sz0Var.L);
                        int i2 = sz0Var.P;
                        TLRPC.TL_inputReplyToMessage tL_inputReplyToMessage = new TLRPC.TL_inputReplyToMessage();
                        tL_inputReplyToMessage.reply_to_msg_id = i2;
                        tLMethod_messages_prolongWebView.reply_to = tL_inputReplyToMessage;
                        if (sz0Var.Q != 0) {
                            tL_inputReplyToMessage.monoforum_peer_id = pq7.v1(sz0Var.L).m1(sz0Var.Q);
                            tLMethod_messages_prolongWebView.reply_to.flags |= 32;
                        }
                    } else if (sz0Var.Q != 0) {
                        TLRPC.TL_inputReplyToMonoForum tL_inputReplyToMonoForum = new TLRPC.TL_inputReplyToMonoForum();
                        tLMethod_messages_prolongWebView.reply_to = tL_inputReplyToMonoForum;
                        tL_inputReplyToMonoForum.monoforum_peer_id = pq7.v1(sz0Var.L).m1(sz0Var.Q);
                    }
                    ConnectionsManager.getInstance(sz0Var.L).sendRequest(tLMethod_messages_prolongWebView, new oy0(sz0Var, (byte) 1));
                    return;
                }
                return;
            case 2:
                sz0Var.I();
                return;
            case 3:
                sz0Var.x.requestLayout();
                return;
            case 4:
                if (!sz0Var.H.A()) {
                    sz0Var.v();
                    return;
                }
                return;
            case 5:
                sz0Var.C0 = true;
                sz0Var.m(true);
                return;
            case 6:
                sz0Var.w();
                return;
            case 7:
                jz0 jz0Var = sz0Var.x;
                int i3 = (jz0Var.getSwipeOffsetY() > 0.0f ? 1 : (jz0Var.getSwipeOffsetY() == 0.0f ? 0 : -1));
                Paint paint = sz0Var.T;
                if (i3 > 0) {
                    paint.setAlpha((int) ((1.0f - qhf.a(jz0Var.getSwipeOffsetY() / jz0Var.getHeight(), 0.0f, 1.0f)) * 64.0f));
                } else {
                    paint.setAlpha(64);
                }
                sz0Var.f.invalidate();
                sz0Var.H.l(false, false);
                if (sz0Var.d != null) {
                    if (1.0f - (Math.min(jz0Var.getTopActionBarOffsetY(), jz0Var.getTranslationY() - jz0Var.getTopActionBarOffsetY()) / jz0Var.getTopActionBarOffsetY()) <= 0.5f) {
                        i = 0;
                    }
                    float f = i * 100.0f;
                    g9b g9bVar = sz0Var.d;
                    h9b h9bVar = g9bVar.m;
                    if (((float) h9bVar.i) != f) {
                        h9bVar.i = f;
                        g9bVar.h();
                    }
                }
                if (sz0Var.i0) {
                    int i4 = sz0Var.n.bottom;
                } else {
                    jz0Var.getSwipeOffsetY();
                }
                System.currentTimeMillis();
                return;
            case 8:
                sz0Var.H.l(true, false);
                return;
            case 9:
                Activity activity = sz0Var.p0;
                if (activity instanceof LaunchActivity) {
                    ((LaunchActivity) activity).u0(yx1.na(sz0Var.M));
                }
                sz0Var.m(true);
                return;
            case 10:
                kz0 kz0Var = sz0Var.H;
                kz0Var.getClass();
                kz0Var.T = System.currentTimeMillis();
                kz0Var.v("settings_button_pressed", null);
                return;
            case 11:
                x57.e0(sz0Var.L).A0(sz0Var.M, x57.i2 ? 1 : 0, null);
                return;
            case 12:
                m31.u(sz0Var.getContext(), xo6.M0(2131752836, null));
                return;
            case 13:
                gt9.A0(sz0Var.L, sz0Var.getContext(), new d61(p41.a(sz0Var.getContext()), sz0Var.J), sz0Var.M);
                return;
            case 14:
                sz0.l(sz0Var.L, sz0Var.M, new ry0(sz0Var, (byte) 15));
                return;
            case 15:
                sz0Var.m(false);
                return;
            default:
                sz0Var.m(false);
                return;
        }
    }
}
