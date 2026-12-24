package defpackage;

import java.util.Locale;
import org.telegram.messenger.Utilities;
import org.telegram.tgnet.ConnectionsManager;
import org.telegram.tgnet.tl.TL_account;
public final class g4b implements Runnable {
    public final byte a;
    public final k4b b;

    public g4b(k4b k4bVar, byte b) {
        this.a = b;
        this.b = k4bVar;
    }

    @Override
    public final void run() {
        byte b = this.a;
        k4b k4bVar = this.b;
        switch (b) {
            case 0:
                if (k4bVar.a) {
                    ConnectionsManager.native_setSimBindFrozen(k4bVar.currentAccount, false);
                }
                k4bVar.a = false;
                k4bVar.c = null;
                k4bVar.Q = -1;
                k4bVar.d = -1;
                synchronized (k4bVar) {
                    k4bVar.e = 0L;
                }
                k4bVar.f.clear();
                k4bVar.w = 0;
                k4bVar.s = 0;
                k4bVar.r = 0;
                k4bVar.h = 0;
                k4bVar.n = null;
                k4bVar.b = false;
                k4bVar.M = false;
                k4bVar.V = false;
                k4bVar.H = false;
                k4bVar.y = false;
                k4bVar.x = false;
                k4bVar.K = 0L;
                k4bVar.L = null;
                k4bVar.U = null;
                k4bVar.S = null;
                k4bVar.T = 0;
                if (k4bVar.W != null) {
                    Utilities.d.a(k4bVar.W);
                    k4bVar.W = null;
                }
                if (k4bVar.J != null) {
                    Utilities.d.a(k4bVar.J);
                    k4bVar.J = null;
                }
                m4b m4bVar = k4bVar.R;
                m4bVar.i = null;
                m4bVar.f = 0;
                m4bVar.e = 0;
                if (!m4bVar.g) {
                    m4bVar.b();
                }
                yz6.h(k4bVar.z().edit().remove("simb_frozen").remove("simb_state").remove("simb_anchor").remove("simb_seq"), "simb_outbox", "simb_last_report", "simb_next_check_done", "simb_prompted").remove("simb_outcome").remove("simb_state_time").remove("simb_corr").apply();
                cn.g3(new g4b(k4bVar, (byte) 4));
                return;
            case 1:
                k4bVar.v("frozen by server");
                k4bVar.F(true);
                return;
            case 2:
                m4b m4bVar2 = k4bVar.R;
                if (!m4bVar2.g) {
                    if (m4bVar2.f()) {
                        TL_account.inputSimBindDiagnosticEvent inputsimbinddiagnosticevent = m4bVar2.i;
                        if (inputsimbinddiagnosticevent != null) {
                            m4bVar2.d(inputsimbinddiagnosticevent);
                            m4bVar2.i = null;
                        }
                        m4bVar2.l();
                    } else {
                        m4bVar2.i = null;
                        m4bVar2.e();
                        if (!m4bVar2.b.isEmpty()) {
                            m4bVar2.b();
                        }
                    }
                }
                if (k4bVar.getMessagesController().r4.C.f) {
                    cn.g3(new hz6((byte) 28));
                    if (k4bVar.x && k4bVar.c == null && !k4bVar.H) {
                        k4bVar.u(null);
                        return;
                    } else {
                        k4bVar.y();
                        return;
                    }
                }
                return;
            case 3:
                k4bVar.getMessagesController().Y0();
                j38.f(k4bVar.currentAccount).k(205, new Object[0]);
                return;
            case 4:
                j38.f(k4bVar.currentAccount).k(204, new Object[0]);
                return;
            case 5:
                j38.f(k4bVar.currentAccount).k(206, new Object[0]);
                return;
            case 6:
                k4bVar.W = null;
                k4bVar.h("subscription_changed", null, null);
                return;
            case 7:
                k4bVar.y();
                return;
            case 8:
                if (!k4bVar.a && !k4bVar.b) {
                    k4bVar.b = true;
                    k4bVar.v("401 while unfrozen, reading the state");
                    k4bVar.u(new g4b(k4bVar, (byte) 1));
                    return;
                }
                return;
            case 9:
                k4bVar.h("background", null, null);
                return;
            case 10:
                k4bVar.u(null);
                return;
            case 11:
                if (k4bVar.getUserConfig().o()) {
                    if (k4bVar.r()) {
                        k4bVar.d("push", true);
                        return;
                    } else {
                        k4bVar.u(null);
                        return;
                    }
                }
                return;
            default:
                if (k4bVar.U == null) {
                    String format = String.format(Locale.US, "%016x", Long.valueOf(Utilities.b.nextLong()));
                    k4bVar.U = format;
                    k4bVar.h("recovery", "verify_shown", format);
                    k4bVar.D();
                    return;
                }
                return;
        }
    }
}
