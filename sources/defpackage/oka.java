package defpackage;

import org.telegram.tgnet.ConnectionsManager;
import org.telegram.tgnet.RequestDelegate;
import org.telegram.tgnet.TLObject;
import org.telegram.tgnet.TLRPC;
import org.telegram.ui.SessionsActivity;
public final class oka implements RequestDelegate {
    public final byte a;
    public final SessionsActivity b;

    public oka(SessionsActivity sessionsActivity, byte b) {
        this.a = b;
        this.b = sessionsActivity;
    }

    @Override
    public final void run(final TLObject tLObject, final TLRPC.TL_error tL_error) {
        byte b = this.a;
        final SessionsActivity sessionsActivity = this.b;
        switch (b) {
            case 0:
                nm.h3(new l8a(sessionsActivity, (byte) 17));
                return;
            case 1:
                nm.h3(new Runnable() {
                    @Override
                    public final void run() {
                        byte b2 = r4;
                        psb psbVar = psb.boolTrue;
                        TLObject tLObject2 = tLObject;
                        TLRPC.TL_error tL_error2 = tL_error;
                        SessionsActivity sessionsActivity2 = sessionsActivity;
                        switch (b2) {
                            case 0:
                                if (sessionsActivity2.getParentActivity() != null) {
                                    if (tL_error2 == null && mob.d(psbVar, tLObject2)) {
                                        eu2.v(null, 2131754238, v41.b0(sessionsActivity2), 2131623990, 36);
                                    } else {
                                        eu2.v(null, 2131743294, v41.b0(sessionsActivity2), 2131624012, 36);
                                    }
                                    sessionsActivity2.x0(false);
                                    return;
                                }
                                return;
                            case 1:
                                if (sessionsActivity2.getParentActivity() != null && tL_error2 == null && mob.d(psbVar, tLObject2)) {
                                    eu2.v(null, 2131754243, v41.b0(sessionsActivity2), 2131623990, 36);
                                    sessionsActivity2.x0(false);
                                    return;
                                }
                                return;
                            default:
                                if (sessionsActivity2.getParentActivity() != null && tL_error2 == null && mob.d(psbVar, tLObject2)) {
                                    eu2.v(null, 2131754243, v41.b0(sessionsActivity2), 2131623990, 36);
                                    sessionsActivity2.x0(false);
                                    return;
                                }
                                return;
                        }
                    }
                });
                for (int i = 0; i < 4; i++) {
                    t9f h = t9f.h(i);
                    if (h.o()) {
                        h.d = false;
                        h.u(false);
                        mk7.w1(i).p4(apa.e, apa.f);
                        ConnectionsManager.getInstance(i).setUserId(h.e());
                    }
                }
                return;
            case 2:
                nm.h3(new Runnable() {
                    @Override
                    public final void run() {
                        byte b2 = r4;
                        psb psbVar = psb.boolTrue;
                        TLObject tLObject2 = tLObject;
                        TLRPC.TL_error tL_error2 = tL_error;
                        SessionsActivity sessionsActivity2 = sessionsActivity;
                        switch (b2) {
                            case 0:
                                if (sessionsActivity2.getParentActivity() != null) {
                                    if (tL_error2 == null && mob.d(psbVar, tLObject2)) {
                                        eu2.v(null, 2131754238, v41.b0(sessionsActivity2), 2131623990, 36);
                                    } else {
                                        eu2.v(null, 2131743294, v41.b0(sessionsActivity2), 2131624012, 36);
                                    }
                                    sessionsActivity2.x0(false);
                                    return;
                                }
                                return;
                            case 1:
                                if (sessionsActivity2.getParentActivity() != null && tL_error2 == null && mob.d(psbVar, tLObject2)) {
                                    eu2.v(null, 2131754243, v41.b0(sessionsActivity2), 2131623990, 36);
                                    sessionsActivity2.x0(false);
                                    return;
                                }
                                return;
                            default:
                                if (sessionsActivity2.getParentActivity() != null && tL_error2 == null && mob.d(psbVar, tLObject2)) {
                                    eu2.v(null, 2131754243, v41.b0(sessionsActivity2), 2131623990, 36);
                                    sessionsActivity2.x0(false);
                                    return;
                                }
                                return;
                        }
                    }
                });
                for (int i2 = 0; i2 < 4; i2++) {
                    t9f h2 = t9f.h(i2);
                    if (h2.o()) {
                        h2.d = false;
                        h2.u(false);
                        mk7.w1(i2).p4(apa.e, apa.f);
                        ConnectionsManager.getInstance(i2).setUserId(h2.e());
                    }
                }
                return;
            default:
                nm.h3(new Runnable() {
                    @Override
                    public final void run() {
                        byte b2 = r4;
                        psb psbVar = psb.boolTrue;
                        TLObject tLObject2 = tLObject;
                        TLRPC.TL_error tL_error2 = tL_error;
                        SessionsActivity sessionsActivity2 = sessionsActivity;
                        switch (b2) {
                            case 0:
                                if (sessionsActivity2.getParentActivity() != null) {
                                    if (tL_error2 == null && mob.d(psbVar, tLObject2)) {
                                        eu2.v(null, 2131754238, v41.b0(sessionsActivity2), 2131623990, 36);
                                    } else {
                                        eu2.v(null, 2131743294, v41.b0(sessionsActivity2), 2131624012, 36);
                                    }
                                    sessionsActivity2.x0(false);
                                    return;
                                }
                                return;
                            case 1:
                                if (sessionsActivity2.getParentActivity() != null && tL_error2 == null && mob.d(psbVar, tLObject2)) {
                                    eu2.v(null, 2131754243, v41.b0(sessionsActivity2), 2131623990, 36);
                                    sessionsActivity2.x0(false);
                                    return;
                                }
                                return;
                            default:
                                if (sessionsActivity2.getParentActivity() != null && tL_error2 == null && mob.d(psbVar, tLObject2)) {
                                    eu2.v(null, 2131754243, v41.b0(sessionsActivity2), 2131623990, 36);
                                    sessionsActivity2.x0(false);
                                    return;
                                }
                                return;
                        }
                    }
                });
                return;
        }
    }
}
