package defpackage;

import java.util.Locale;
import org.telegram.messenger.Utilities;
import org.telegram.tgnet.ConnectionsManager;
public final class coa implements Runnable {
    public final byte a;
    public final hoa b;

    public coa(hoa hoaVar, byte b) {
        this.a = b;
        this.b = hoaVar;
    }

    @Override
    public final void run() {
        byte b = this.a;
        hoa hoaVar = this.b;
        switch (b) {
            case 0:
                if (hoaVar.a) {
                    ConnectionsManager.native_setSimBindFrozen(hoaVar.currentAccount, false);
                }
                hoaVar.a = false;
                hoaVar.c = null;
                hoaVar.Q = -1;
                hoaVar.d = -1;
                synchronized (hoaVar) {
                    hoaVar.e = 0L;
                }
                hoaVar.f.clear();
                hoaVar.w = 0;
                hoaVar.s = 0;
                hoaVar.r = 0;
                hoaVar.h = 0;
                hoaVar.n = null;
                hoaVar.b = false;
                hoaVar.M = false;
                hoaVar.V = false;
                hoaVar.H = false;
                hoaVar.y = false;
                hoaVar.x = false;
                hoaVar.K = 0L;
                hoaVar.L = null;
                hoaVar.U = null;
                hoaVar.S = null;
                hoaVar.T = 0;
                if (hoaVar.W != null) {
                    Utilities.d.a(hoaVar.W);
                    hoaVar.W = null;
                }
                if (hoaVar.J != null) {
                    Utilities.d.a(hoaVar.J);
                    hoaVar.J = null;
                }
                joa joaVar = hoaVar.R;
                joaVar.i = null;
                joaVar.e = 0;
                joaVar.d = 0;
                if (!joaVar.g) {
                    joaVar.b();
                }
                zo6.k(hoaVar.z().edit().remove("simb_frozen").remove("simb_state").remove("simb_anchor").remove("simb_seq"), "simb_outbox", "simb_last_report", "simb_next_check_done", "simb_prompted").remove("simb_outcome").remove("simb_state_time").remove("simb_corr").apply();
                pm.h3(new coa(hoaVar, (byte) 4));
                return;
            case 1:
                hoaVar.v("frozen by server");
                hoaVar.F(true);
                return;
            case 2:
                joa joaVar2 = hoaVar.R;
                if (!joaVar2.g) {
                    if (joaVar2.f()) {
                        g6c g6cVar = (g6c) joaVar2.i;
                        if (g6cVar != null) {
                            joaVar2.d(g6cVar);
                            joaVar2.i = null;
                        }
                        joaVar2.l();
                    } else {
                        joaVar2.i = null;
                        joaVar2.e();
                        if (!joaVar2.c.isEmpty()) {
                            joaVar2.b();
                        }
                    }
                }
                if (hoaVar.getMessagesController().r4.C.f) {
                    pm.h3(new doa((byte) 0));
                    if (hoaVar.x && hoaVar.c == null && !hoaVar.H) {
                        hoaVar.u(null);
                        return;
                    } else {
                        hoaVar.y();
                        return;
                    }
                }
                return;
            case 3:
                hoaVar.getMessagesController().Z0();
                ws7.f(hoaVar.currentAccount).k(205, new Object[0]);
                return;
            case 4:
                ws7.f(hoaVar.currentAccount).k(204, new Object[0]);
                return;
            case 5:
                ws7.f(hoaVar.currentAccount).k(206, new Object[0]);
                return;
            case 6:
                hoaVar.W = null;
                hoaVar.h("subscription_changed", null, null);
                return;
            case 7:
                hoaVar.y();
                return;
            case 8:
                if (!hoaVar.a && !hoaVar.b) {
                    hoaVar.b = true;
                    hoaVar.v("401 while unfrozen, reading the state");
                    hoaVar.u(new coa(hoaVar, (byte) 1));
                    return;
                }
                return;
            case 9:
                hoaVar.h("background", null, null);
                return;
            case 10:
                hoaVar.u(null);
                return;
            case 11:
                if (hoaVar.getUserConfig().o()) {
                    if (hoaVar.r()) {
                        hoaVar.d("push", true);
                        return;
                    } else {
                        hoaVar.u(null);
                        return;
                    }
                }
                return;
            default:
                if (hoaVar.U == null) {
                    String format = String.format(Locale.US, "%016x", Long.valueOf(Utilities.b.nextLong()));
                    hoaVar.U = format;
                    hoaVar.h("recovery", "verify_shown", format);
                    hoaVar.D();
                    return;
                }
                return;
        }
    }
}
