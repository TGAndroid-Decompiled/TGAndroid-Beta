package defpackage;

import org.telegram.tgnet.ConnectionsManager;
import org.telegram.tgnet.RequestDelegate;
import org.telegram.tgnet.TLObject;
import org.telegram.tgnet.TLRPC;
import org.telegram.ui.SessionsActivity;
public final class cta implements RequestDelegate {
    public final byte a;
    public final SessionsActivity b;

    public cta(SessionsActivity sessionsActivity, byte b) {
        this.a = b;
        this.b = sessionsActivity;
    }

    @Override
    public final void run(final TLObject tLObject, final TLRPC.TL_error tL_error) {
        byte b = this.a;
        final SessionsActivity sessionsActivity = this.b;
        switch (b) {
            case 0:
                an.h3(new yja(sessionsActivity, (byte) 12));
                return;
            case 1:
                an.h3(new Runnable() {
                    @Override
                    public final void run() {
                        byte b2 = r4;
                        TLObject tLObject2 = tLObject;
                        TLRPC.TL_error tL_error2 = tL_error;
                        SessionsActivity sessionsActivity2 = sessionsActivity;
                        switch (b2) {
                            case 0:
                                if (sessionsActivity2.getParentActivity() != null) {
                                    if (tL_error2 == null && (tLObject2 instanceof TLRPC.TL_boolTrue)) {
                                        sw2.v(null, 2131754238, x51.b0(sessionsActivity2), 2131623990, 36);
                                    } else {
                                        sw2.v(null, 2131743328, x51.b0(sessionsActivity2), 2131624012, 36);
                                    }
                                    sessionsActivity2.x0(false);
                                    return;
                                }
                                return;
                            case 1:
                                if (sessionsActivity2.getParentActivity() != null && tL_error2 == null && (tLObject2 instanceof TLRPC.TL_boolTrue)) {
                                    sw2.v(null, 2131754243, x51.b0(sessionsActivity2), 2131623990, 36);
                                    sessionsActivity2.x0(false);
                                    return;
                                }
                                return;
                            default:
                                if (sessionsActivity2.getParentActivity() != null && tL_error2 == null && (tLObject2 instanceof TLRPC.TL_boolTrue)) {
                                    sw2.v(null, 2131754243, x51.b0(sessionsActivity2), 2131623990, 36);
                                    sessionsActivity2.x0(false);
                                    return;
                                }
                                return;
                        }
                    }
                });
                for (int i = 0; i < 4; i++) {
                    mfe h = mfe.h(i);
                    if (h.o()) {
                        h.d = false;
                        h.u(false);
                        kq7.w1(i).r4(pxa.e, pxa.f);
                        ConnectionsManager.getInstance(i).setUserId(h.e());
                    }
                }
                return;
            case 2:
                an.h3(new Runnable() {
                    @Override
                    public final void run() {
                        byte b2 = r4;
                        TLObject tLObject2 = tLObject;
                        TLRPC.TL_error tL_error2 = tL_error;
                        SessionsActivity sessionsActivity2 = sessionsActivity;
                        switch (b2) {
                            case 0:
                                if (sessionsActivity2.getParentActivity() != null) {
                                    if (tL_error2 == null && (tLObject2 instanceof TLRPC.TL_boolTrue)) {
                                        sw2.v(null, 2131754238, x51.b0(sessionsActivity2), 2131623990, 36);
                                    } else {
                                        sw2.v(null, 2131743328, x51.b0(sessionsActivity2), 2131624012, 36);
                                    }
                                    sessionsActivity2.x0(false);
                                    return;
                                }
                                return;
                            case 1:
                                if (sessionsActivity2.getParentActivity() != null && tL_error2 == null && (tLObject2 instanceof TLRPC.TL_boolTrue)) {
                                    sw2.v(null, 2131754243, x51.b0(sessionsActivity2), 2131623990, 36);
                                    sessionsActivity2.x0(false);
                                    return;
                                }
                                return;
                            default:
                                if (sessionsActivity2.getParentActivity() != null && tL_error2 == null && (tLObject2 instanceof TLRPC.TL_boolTrue)) {
                                    sw2.v(null, 2131754243, x51.b0(sessionsActivity2), 2131623990, 36);
                                    sessionsActivity2.x0(false);
                                    return;
                                }
                                return;
                        }
                    }
                });
                for (int i2 = 0; i2 < 4; i2++) {
                    mfe h2 = mfe.h(i2);
                    if (h2.o()) {
                        h2.d = false;
                        h2.u(false);
                        kq7.w1(i2).r4(pxa.e, pxa.f);
                        ConnectionsManager.getInstance(i2).setUserId(h2.e());
                    }
                }
                return;
            default:
                an.h3(new Runnable() {
                    @Override
                    public final void run() {
                        byte b2 = r4;
                        TLObject tLObject2 = tLObject;
                        TLRPC.TL_error tL_error2 = tL_error;
                        SessionsActivity sessionsActivity2 = sessionsActivity;
                        switch (b2) {
                            case 0:
                                if (sessionsActivity2.getParentActivity() != null) {
                                    if (tL_error2 == null && (tLObject2 instanceof TLRPC.TL_boolTrue)) {
                                        sw2.v(null, 2131754238, x51.b0(sessionsActivity2), 2131623990, 36);
                                    } else {
                                        sw2.v(null, 2131743328, x51.b0(sessionsActivity2), 2131624012, 36);
                                    }
                                    sessionsActivity2.x0(false);
                                    return;
                                }
                                return;
                            case 1:
                                if (sessionsActivity2.getParentActivity() != null && tL_error2 == null && (tLObject2 instanceof TLRPC.TL_boolTrue)) {
                                    sw2.v(null, 2131754243, x51.b0(sessionsActivity2), 2131623990, 36);
                                    sessionsActivity2.x0(false);
                                    return;
                                }
                                return;
                            default:
                                if (sessionsActivity2.getParentActivity() != null && tL_error2 == null && (tLObject2 instanceof TLRPC.TL_boolTrue)) {
                                    sw2.v(null, 2131754243, x51.b0(sessionsActivity2), 2131623990, 36);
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
