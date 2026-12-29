package defpackage;

import java.util.Locale;
import org.telegram.messenger.Utilities;
import org.telegram.tgnet.ConnectionsManager;
public final class tua implements Runnable {
    public final byte a;
    public final yua b;

    public tua(yua yuaVar, byte b) {
        this.a = b;
        this.b = yuaVar;
    }

    @Override
    public final void run() {
        byte b = this.a;
        yua yuaVar = this.b;
        switch (b) {
            case 0:
                if (yuaVar.a) {
                    ConnectionsManager.native_setSimBindFrozen(yuaVar.currentAccount, false);
                }
                yuaVar.a = false;
                yuaVar.c = null;
                yuaVar.Q = -1;
                yuaVar.d = -1;
                synchronized (yuaVar) {
                    yuaVar.e = 0L;
                }
                yuaVar.f.clear();
                yuaVar.w = 0;
                yuaVar.s = 0;
                yuaVar.r = 0;
                yuaVar.h = 0;
                yuaVar.n = null;
                yuaVar.b = false;
                yuaVar.M = false;
                yuaVar.V = false;
                yuaVar.H = false;
                yuaVar.y = false;
                yuaVar.x = false;
                yuaVar.K = 0L;
                yuaVar.L = null;
                yuaVar.U = null;
                yuaVar.S = null;
                yuaVar.T = 0;
                if (yuaVar.W != null) {
                    Utilities.d.a(yuaVar.W);
                    yuaVar.W = null;
                }
                if (yuaVar.J != null) {
                    Utilities.d.a(yuaVar.J);
                    yuaVar.J = null;
                }
                ava avaVar = yuaVar.R;
                avaVar.i = null;
                avaVar.f = 0;
                avaVar.e = 0;
                if (!avaVar.g) {
                    avaVar.b();
                }
                zt6.j(yuaVar.z().edit().remove("simb_frozen").remove("simb_state").remove("simb_anchor").remove("simb_seq"), "simb_outbox", "simb_last_report", "simb_next_check_done", "simb_prompted").remove("simb_outcome").remove("simb_state_time").remove("simb_corr").apply();
                nm.h3(new tua(yuaVar, (byte) 4));
                return;
            case 1:
                yuaVar.v("frozen by server");
                yuaVar.F(true);
                return;
            case 2:
                ava avaVar2 = yuaVar.R;
                if (!avaVar2.g) {
                    if (avaVar2.f()) {
                        eac eacVar = avaVar2.i;
                        if (eacVar != null) {
                            avaVar2.d(eacVar);
                            avaVar2.i = null;
                        }
                        avaVar2.l();
                    } else {
                        avaVar2.i = null;
                        avaVar2.e();
                        if (!avaVar2.b.isEmpty()) {
                            avaVar2.b();
                        }
                    }
                }
                if (yuaVar.getMessagesController().r4.C.f) {
                    nm.h3(new uua((byte) 0));
                    if (yuaVar.x && yuaVar.c == null && !yuaVar.H) {
                        yuaVar.u(null);
                        return;
                    } else {
                        yuaVar.y();
                        return;
                    }
                }
                return;
            case 3:
                yuaVar.getMessagesController().Z0();
                ex7.f(yuaVar.currentAccount).k(205, new Object[0]);
                return;
            case 4:
                ex7.f(yuaVar.currentAccount).k(204, new Object[0]);
                return;
            case 5:
                ex7.f(yuaVar.currentAccount).k(206, new Object[0]);
                return;
            case 6:
                yuaVar.W = null;
                yuaVar.h("subscription_changed", null, null);
                return;
            case 7:
                yuaVar.y();
                return;
            case 8:
                if (!yuaVar.a && !yuaVar.b) {
                    yuaVar.b = true;
                    yuaVar.v("401 while unfrozen, reading the state");
                    yuaVar.u(new tua(yuaVar, (byte) 1));
                    return;
                }
                return;
            case 9:
                yuaVar.h("background", null, null);
                return;
            case 10:
                yuaVar.u(null);
                return;
            case 11:
                if (yuaVar.getUserConfig().o()) {
                    if (yuaVar.r()) {
                        yuaVar.d("push", true);
                        return;
                    } else {
                        yuaVar.u(null);
                        return;
                    }
                }
                return;
            default:
                if (yuaVar.U == null) {
                    String format = String.format(Locale.US, "%016x", Long.valueOf(Utilities.b.nextLong()));
                    yuaVar.U = format;
                    yuaVar.h("recovery", "verify_shown", format);
                    yuaVar.D();
                    return;
                }
                return;
        }
    }
}
