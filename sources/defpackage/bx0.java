package defpackage;

import android.app.Activity;
import android.graphics.Paint;
import org.telegram.tgnet.ConnectionsManager;
import org.telegram.tgnet.TLMethod;
import org.telegram.ui.LaunchActivity;
public final class bx0 implements Runnable {
    public final byte a;
    public final cy0 b;

    public bx0(cy0 cy0Var, byte b) {
        this.a = b;
        this.b = cy0Var;
    }

    @Override
    public final void run() {
        byte b = this.a;
        int i = 1;
        cy0 cy0Var = this.b;
        switch (b) {
            case 0:
                cy0Var.q();
                return;
            case 1:
                if (!cy0Var.h0 && cy0Var.O != 0) {
                    ?? tLMethod = new TLMethod();
                    tLMethod.bot = gg7.w1(cy0Var.L).s1(cy0Var.M);
                    tLMethod.peer = gg7.w1(cy0Var.L).n1(cy0Var.N);
                    tLMethod.query_id = cy0Var.O;
                    tLMethod.silent = false;
                    if (cy0Var.P != 0) {
                        hba.B(cy0Var.L);
                        int i2 = cy0Var.P;
                        l5c l5cVar = new l5c();
                        l5cVar.reply_to_msg_id = i2;
                        tLMethod.reply_to = l5cVar;
                        if (cy0Var.Q != 0) {
                            l5cVar.monoforum_peer_id = gg7.w1(cy0Var.L).n1(cy0Var.Q);
                            tLMethod.reply_to.flags |= 32;
                        }
                    } else if (cy0Var.Q != 0) {
                        l5c l5cVar2 = new l5c();
                        tLMethod.reply_to = l5cVar2;
                        l5cVar2.monoforum_peer_id = gg7.w1(cy0Var.L).n1(cy0Var.Q);
                    }
                    ConnectionsManager.getInstance(cy0Var.L).sendRequest(tLMethod, new yw0(cy0Var, (byte) 1));
                    return;
                }
                return;
            case 2:
                cy0Var.I();
                return;
            case 3:
                cy0Var.x.requestLayout();
                return;
            case 4:
                if (!cy0Var.H.A()) {
                    cy0Var.v();
                    return;
                }
                return;
            case 5:
                cy0Var.C0 = true;
                cy0Var.m(true);
                return;
            case 6:
                cy0Var.w();
                return;
            case 7:
                tx0 tx0Var = cy0Var.x;
                int i3 = (tx0Var.getSwipeOffsetY() > 0.0f ? 1 : (tx0Var.getSwipeOffsetY() == 0.0f ? 0 : -1));
                Paint paint = cy0Var.T;
                if (i3 > 0) {
                    paint.setAlpha((int) ((1.0f - o3i.a(tx0Var.getSwipeOffsetY() / tx0Var.getHeight(), 0.0f, 1.0f)) * 64.0f));
                } else {
                    paint.setAlpha(64);
                }
                cy0Var.f.invalidate();
                cy0Var.H.l(false, false);
                if (cy0Var.d != null) {
                    if (1.0f - (Math.min(tx0Var.getTopActionBarOffsetY(), tx0Var.getTranslationY() - tx0Var.getTopActionBarOffsetY()) / tx0Var.getTopActionBarOffsetY()) <= 0.5f) {
                        i = 0;
                    }
                    float f = i * 100.0f;
                    ata ataVar = cy0Var.d;
                    bta btaVar = ataVar.m;
                    if (((float) btaVar.i) != f) {
                        btaVar.i = f;
                        ataVar.h();
                    }
                }
                if (cy0Var.i0) {
                    int i4 = cy0Var.n.bottom;
                } else {
                    tx0Var.getSwipeOffsetY();
                }
                System.currentTimeMillis();
                return;
            case 8:
                cy0Var.H.l(true, false);
                return;
            case 9:
                Activity activity = cy0Var.p0;
                if (activity instanceof LaunchActivity) {
                    ((LaunchActivity) activity).u0(wu1.ra(cy0Var.M));
                }
                cy0Var.m(true);
                return;
            case 10:
                ux0 ux0Var = cy0Var.H;
                ux0Var.getClass();
                ux0Var.T = System.currentTimeMillis();
                ux0Var.v("settings_button_pressed", null);
                return;
            case 11:
                cw6.e0(cy0Var.L).A0(cy0Var.M, cw6.i2 ? 1 : 0, null);
                return;
            case 12:
                j4h.u(cy0Var.getContext(), rf6.M0(2131752836, null));
                return;
            case 13:
                bg9.z0(cy0Var.L, cy0Var.getContext(), new j41(w21.a(cy0Var.getContext()), cy0Var.J), cy0Var.M);
                return;
            case 14:
                cy0.l(cy0Var.L, cy0Var.M, new bx0(cy0Var, (byte) 15));
                return;
            case 15:
                cy0Var.m(false);
                return;
            default:
                cy0Var.m(false);
                return;
        }
    }
}
