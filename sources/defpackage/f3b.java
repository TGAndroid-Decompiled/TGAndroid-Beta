package defpackage;

import java.util.Locale;
import org.telegram.messenger.Utilities;
import org.telegram.tgnet.ConnectionsManager;
import org.telegram.tgnet.tl.TL_account;
public final class f3b implements Runnable {
    public final byte a;
    public final k3b b;

    public f3b(k3b k3bVar, byte b) {
        this.a = b;
        this.b = k3bVar;
    }

    @Override
    public final void run() {
        byte b = this.a;
        k3b k3bVar = this.b;
        switch (b) {
            case 0:
                if (k3bVar.a) {
                    ConnectionsManager.native_setSimBindFrozen(k3bVar.currentAccount, false);
                }
                k3bVar.a = false;
                k3bVar.c = null;
                k3bVar.Q = -1;
                k3bVar.d = -1;
                synchronized (k3bVar) {
                    k3bVar.e = 0L;
                }
                k3bVar.f.clear();
                k3bVar.w = 0;
                k3bVar.s = 0;
                k3bVar.r = 0;
                k3bVar.h = 0;
                k3bVar.n = null;
                k3bVar.b = false;
                k3bVar.M = false;
                k3bVar.V = false;
                k3bVar.H = false;
                k3bVar.y = false;
                k3bVar.x = false;
                k3bVar.K = 0L;
                k3bVar.L = null;
                k3bVar.U = null;
                k3bVar.S = null;
                k3bVar.T = 0;
                if (k3bVar.W != null) {
                    Utilities.d.a(k3bVar.W);
                    k3bVar.W = null;
                }
                if (k3bVar.J != null) {
                    Utilities.d.a(k3bVar.J);
                    k3bVar.J = null;
                }
                m3b m3bVar = k3bVar.R;
                m3bVar.i = null;
                m3bVar.f = 0;
                m3bVar.e = 0;
                if (!m3bVar.g) {
                    m3bVar.b();
                }
                jz6.i(k3bVar.z().edit().remove("simb_frozen").remove("simb_state").remove("simb_anchor").remove("simb_seq"), "simb_outbox", "simb_last_report", "simb_next_check_done", "simb_prompted").remove("simb_outcome").remove("simb_state_time").remove("simb_corr").apply();
                cn.g3(new f3b(k3bVar, (byte) 4));
                return;
            case 1:
                k3bVar.v("frozen by server");
                k3bVar.F(true);
                return;
            case 2:
                m3b m3bVar2 = k3bVar.R;
                if (!m3bVar2.g) {
                    if (m3bVar2.f()) {
                        TL_account.inputSimBindDiagnosticEvent inputsimbinddiagnosticevent = m3bVar2.i;
                        if (inputsimbinddiagnosticevent != null) {
                            m3bVar2.d(inputsimbinddiagnosticevent);
                            m3bVar2.i = null;
                        }
                        m3bVar2.l();
                    } else {
                        m3bVar2.i = null;
                        m3bVar2.e();
                        if (!m3bVar2.b.isEmpty()) {
                            m3bVar2.b();
                        }
                    }
                }
                if (k3bVar.getMessagesController().r4.C.f) {
                    cn.g3(new sy6((byte) 28));
                    if (k3bVar.x && k3bVar.c == null && !k3bVar.H) {
                        k3bVar.u(null);
                        return;
                    } else {
                        k3bVar.y();
                        return;
                    }
                }
                return;
            case 3:
                k3bVar.getMessagesController().Z0();
                v28.f(k3bVar.currentAccount).k(205, new Object[0]);
                return;
            case 4:
                v28.f(k3bVar.currentAccount).k(204, new Object[0]);
                return;
            case 5:
                v28.f(k3bVar.currentAccount).k(206, new Object[0]);
                return;
            case 6:
                k3bVar.W = null;
                k3bVar.h("subscription_changed", null, null);
                return;
            case 7:
                k3bVar.y();
                return;
            case 8:
                if (!k3bVar.a && !k3bVar.b) {
                    k3bVar.b = true;
                    k3bVar.v("401 while unfrozen, reading the state");
                    k3bVar.u(new f3b(k3bVar, (byte) 1));
                    return;
                }
                return;
            case 9:
                k3bVar.h("background", null, null);
                return;
            case 10:
                k3bVar.u(null);
                return;
            case 11:
                if (k3bVar.getUserConfig().o()) {
                    if (k3bVar.r()) {
                        k3bVar.d("push", true);
                        return;
                    } else {
                        k3bVar.u(null);
                        return;
                    }
                }
                return;
            default:
                if (k3bVar.U == null) {
                    String format = String.format(Locale.US, "%016x", Long.valueOf(Utilities.b.nextLong()));
                    k3bVar.U = format;
                    k3bVar.h("recovery", "verify_shown", format);
                    k3bVar.D();
                    return;
                }
                return;
        }
    }
}
