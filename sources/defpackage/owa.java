package defpackage;

import java.util.Locale;
import org.telegram.messenger.Utilities;
import org.telegram.tgnet.ConnectionsManager;
import org.telegram.tgnet.tl.TL_account;
public final class owa implements Runnable {
    public final byte a;
    public final swa b;

    public owa(swa swaVar, byte b) {
        this.a = b;
        this.b = swaVar;
    }

    @Override
    public final void run() {
        byte b = this.a;
        swa swaVar = this.b;
        switch (b) {
            case 0:
                if (swaVar.a) {
                    ConnectionsManager.native_setSimBindFrozen(swaVar.currentAccount, false);
                }
                swaVar.a = false;
                swaVar.c = null;
                swaVar.N = -1;
                swaVar.d = -1;
                synchronized (swaVar) {
                    swaVar.e = 0L;
                }
                swaVar.f.clear();
                swaVar.w = 0;
                swaVar.s = 0;
                swaVar.r = 0;
                swaVar.h = 0;
                swaVar.n = null;
                swaVar.b = false;
                swaVar.J = false;
                swaVar.S = false;
                swaVar.E = false;
                swaVar.y = false;
                swaVar.x = false;
                swaVar.H = 0L;
                swaVar.I = null;
                swaVar.R = null;
                swaVar.P = null;
                swaVar.Q = 0;
                if (swaVar.T != null) {
                    Utilities.d.a(swaVar.T);
                    swaVar.T = null;
                }
                if (swaVar.G != null) {
                    Utilities.d.a(swaVar.G);
                    swaVar.G = null;
                }
                uwa uwaVar = swaVar.O;
                uwaVar.i = null;
                uwaVar.f = 0;
                uwaVar.e = 0;
                if (!uwaVar.g) {
                    uwaVar.b();
                }
                j47.i(swaVar.z().edit().remove("simb_frozen").remove("simb_state").remove("simb_anchor").remove("simb_seq"), "simb_outbox", "simb_last_report", "simb_next_check_done", "simb_prompted").remove("simb_outcome").remove("simb_state_time").remove("simb_corr").apply();
                bm.g3(new owa(swaVar, (byte) 4));
                return;
            case 1:
                swaVar.v("frozen by server");
                swaVar.F(true);
                return;
            case 2:
                uwa uwaVar2 = swaVar.O;
                if (!uwaVar2.g) {
                    if (uwaVar2.f()) {
                        TL_account.inputSimBindDiagnosticEvent inputsimbinddiagnosticevent = uwaVar2.i;
                        if (inputsimbinddiagnosticevent != null) {
                            uwaVar2.d(inputsimbinddiagnosticevent);
                            uwaVar2.i = null;
                        }
                        uwaVar2.l();
                    } else {
                        uwaVar2.i = null;
                        uwaVar2.e();
                        if (!uwaVar2.b.isEmpty()) {
                            uwaVar2.b();
                        }
                    }
                }
                if (swaVar.getMessagesController().n4.C.f) {
                    bm.g3(new ft6((byte) 28));
                    if (swaVar.x && swaVar.c == null && !swaVar.E) {
                        swaVar.u(null);
                        return;
                    } else {
                        swaVar.y();
                        return;
                    }
                }
                return;
            case 3:
                swaVar.getMessagesController().X0();
                xw7.f(swaVar.currentAccount).k(205, new Object[0]);
                return;
            case 4:
                xw7.f(swaVar.currentAccount).k(204, new Object[0]);
                return;
            case 5:
                xw7.f(swaVar.currentAccount).k(206, new Object[0]);
                return;
            case 6:
                swaVar.T = null;
                swaVar.h("subscription_changed", null, null);
                return;
            case 7:
                swaVar.y();
                return;
            case 8:
                if (!swaVar.a && !swaVar.b) {
                    swaVar.b = true;
                    swaVar.v("401 while unfrozen, reading the state");
                    swaVar.u(new owa(swaVar, (byte) 1));
                    return;
                }
                return;
            case 9:
                swaVar.h("background", null, null);
                return;
            case 10:
                swaVar.u(null);
                return;
            case 11:
                if (swaVar.getUserConfig().o()) {
                    if (swaVar.r()) {
                        swaVar.d("push", true);
                        return;
                    } else {
                        swaVar.u(null);
                        return;
                    }
                }
                return;
            default:
                if (swaVar.R == null) {
                    String format = String.format(Locale.US, "%016x", Long.valueOf(Utilities.b.nextLong()));
                    swaVar.R = format;
                    swaVar.h("recovery", "verify_shown", format);
                    swaVar.D();
                    return;
                }
                return;
        }
    }
}
