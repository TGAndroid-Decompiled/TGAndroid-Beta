package defpackage;

import android.app.Activity;
import android.graphics.Paint;
import org.telegram.tgnet.ConnectionsManager;
import org.telegram.tgnet.TLMethod;
import org.telegram.ui.LaunchActivity;
public final class mx0 implements Runnable {
    public final byte a;
    public final ny0 b;

    public mx0(ny0 ny0Var, byte b) {
        this.a = b;
        this.b = ny0Var;
    }

    @Override
    public final void run() {
        byte b = this.a;
        int i = 1;
        ny0 ny0Var = this.b;
        switch (b) {
            case 0:
                ny0Var.q();
                return;
            case 1:
                if (!ny0Var.h0 && ny0Var.O != 0) {
                    ?? tLMethod = new TLMethod();
                    tLMethod.bot = gj7.w1(ny0Var.L).s1(ny0Var.M);
                    tLMethod.peer = gj7.w1(ny0Var.L).n1(ny0Var.N);
                    tLMethod.query_id = ny0Var.O;
                    tLMethod.silent = false;
                    if (ny0Var.P != 0) {
                        vfa.B(ny0Var.L);
                        int i2 = ny0Var.P;
                        t6c t6cVar = new t6c();
                        t6cVar.reply_to_msg_id = i2;
                        tLMethod.reply_to = t6cVar;
                        if (ny0Var.Q != 0) {
                            t6cVar.monoforum_peer_id = gj7.w1(ny0Var.L).n1(ny0Var.Q);
                            tLMethod.reply_to.flags |= 32;
                        }
                    } else if (ny0Var.Q != 0) {
                        t6c t6cVar2 = new t6c();
                        tLMethod.reply_to = t6cVar2;
                        t6cVar2.monoforum_peer_id = gj7.w1(ny0Var.L).n1(ny0Var.Q);
                    }
                    ConnectionsManager.getInstance(ny0Var.L).sendRequest(tLMethod, new jx0(ny0Var, (byte) 1));
                    return;
                }
                return;
            case 2:
                ny0Var.I();
                return;
            case 3:
                ny0Var.x.requestLayout();
                return;
            case 4:
                if (!ny0Var.H.A()) {
                    ny0Var.v();
                    return;
                }
                return;
            case 5:
                ny0Var.C0 = true;
                ny0Var.m(true);
                return;
            case 6:
                ny0Var.w();
                return;
            case 7:
                ey0 ey0Var = ny0Var.x;
                int i3 = (ey0Var.getSwipeOffsetY() > 0.0f ? 1 : (ey0Var.getSwipeOffsetY() == 0.0f ? 0 : -1));
                Paint paint = ny0Var.T;
                if (i3 > 0) {
                    paint.setAlpha((int) ((1.0f - trh.a(ey0Var.getSwipeOffsetY() / ey0Var.getHeight(), 0.0f, 1.0f)) * 64.0f));
                } else {
                    paint.setAlpha(64);
                }
                ny0Var.f.invalidate();
                ny0Var.H.l(false, false);
                if (ny0Var.d != null) {
                    if (1.0f - (Math.min(ey0Var.getTopActionBarOffsetY(), ey0Var.getTranslationY() - ey0Var.getTopActionBarOffsetY()) / ey0Var.getTopActionBarOffsetY()) <= 0.5f) {
                        i = 0;
                    }
                    float f = i * 100.0f;
                    xxa xxaVar = ny0Var.d;
                    yxa yxaVar = xxaVar.m;
                    if (((float) yxaVar.i) != f) {
                        yxaVar.i = f;
                        xxaVar.h();
                    }
                }
                if (ny0Var.i0) {
                    int i4 = ny0Var.n.bottom;
                } else {
                    ey0Var.getSwipeOffsetY();
                }
                System.currentTimeMillis();
                return;
            case 8:
                ny0Var.H.l(true, false);
                return;
            case 9:
                Activity activity = ny0Var.p0;
                if (activity instanceof LaunchActivity) {
                    ((LaunchActivity) activity).u0(yv1.ra(ny0Var.M));
                }
                ny0Var.m(true);
                return;
            case 10:
                fy0 fy0Var = ny0Var.H;
                fy0Var.getClass();
                fy0Var.T = System.currentTimeMillis();
                fy0Var.v("settings_button_pressed", null);
                return;
            case 11:
                sy6.e0(ny0Var.L).A0(ny0Var.M, sy6.i2 ? 1 : 0, null);
                return;
            case 12:
                e21.u(ny0Var.getContext(), ki6.M0(2131752836, null));
                return;
            case 13:
                uj9.A0(ny0Var.L, ny0Var.getContext(), new u41(h31.a(ny0Var.getContext()), ny0Var.J), ny0Var.M);
                return;
            case 14:
                ny0.l(ny0Var.L, ny0Var.M, new mx0(ny0Var, (byte) 15));
                return;
            case 15:
                ny0Var.m(false);
                return;
            default:
                ny0Var.m(false);
                return;
        }
    }
}
