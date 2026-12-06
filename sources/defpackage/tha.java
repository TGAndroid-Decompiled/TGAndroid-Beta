package defpackage;

import org.telegram.tgnet.ConnectionsManager;
import org.telegram.tgnet.RequestDelegate;
import org.telegram.tgnet.TLObject;
import org.telegram.tgnet.TLRPC;
import org.telegram.ui.SessionsActivity;
public final class tha implements RequestDelegate {
    public final byte a;
    public final SessionsActivity b;

    public tha(SessionsActivity sessionsActivity, byte b) {
        this.a = b;
        this.b = sessionsActivity;
    }

    @Override
    public final void run(final TLObject tLObject, final TLRPC.TL_error tL_error) {
        byte b = this.a;
        final SessionsActivity sessionsActivity = this.b;
        switch (b) {
            case 0:
                ul.e3(new lx9(sessionsActivity, (byte) 26));
                return;
            case 1:
                ul.e3(new Runnable() {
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
                                        gu2.u(null, 2131754270, h41.b0(sessionsActivity2), 2131623990, 36);
                                    } else {
                                        gu2.u(null, 2131743476, h41.b0(sessionsActivity2), 2131624012, 36);
                                    }
                                    sessionsActivity2.p0(false);
                                    return;
                                }
                                return;
                            case 1:
                                if (sessionsActivity2.getParentActivity() != null && tL_error2 == null && (tLObject2 instanceof TLRPC.TL_boolTrue)) {
                                    gu2.u(null, 2131754275, h41.b0(sessionsActivity2), 2131623990, 36);
                                    sessionsActivity2.p0(false);
                                    return;
                                }
                                return;
                            default:
                                if (sessionsActivity2.getParentActivity() != null && tL_error2 == null && (tLObject2 instanceof TLRPC.TL_boolTrue)) {
                                    gu2.u(null, 2131754275, h41.b0(sessionsActivity2), 2131623990, 36);
                                    sessionsActivity2.p0(false);
                                    return;
                                }
                                return;
                        }
                    }
                });
                for (int i = 0; i < 4; i++) {
                    uic h = uic.h(i);
                    if (h.o()) {
                        h.d = false;
                        h.u(false);
                        qh7.s1(i).l4(fma.e, fma.f);
                        ConnectionsManager.getInstance(i).setUserId(h.e());
                    }
                }
                return;
            case 2:
                ul.e3(new Runnable() {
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
                                        gu2.u(null, 2131754270, h41.b0(sessionsActivity2), 2131623990, 36);
                                    } else {
                                        gu2.u(null, 2131743476, h41.b0(sessionsActivity2), 2131624012, 36);
                                    }
                                    sessionsActivity2.p0(false);
                                    return;
                                }
                                return;
                            case 1:
                                if (sessionsActivity2.getParentActivity() != null && tL_error2 == null && (tLObject2 instanceof TLRPC.TL_boolTrue)) {
                                    gu2.u(null, 2131754275, h41.b0(sessionsActivity2), 2131623990, 36);
                                    sessionsActivity2.p0(false);
                                    return;
                                }
                                return;
                            default:
                                if (sessionsActivity2.getParentActivity() != null && tL_error2 == null && (tLObject2 instanceof TLRPC.TL_boolTrue)) {
                                    gu2.u(null, 2131754275, h41.b0(sessionsActivity2), 2131623990, 36);
                                    sessionsActivity2.p0(false);
                                    return;
                                }
                                return;
                        }
                    }
                });
                for (int i2 = 0; i2 < 4; i2++) {
                    uic h2 = uic.h(i2);
                    if (h2.o()) {
                        h2.d = false;
                        h2.u(false);
                        qh7.s1(i2).l4(fma.e, fma.f);
                        ConnectionsManager.getInstance(i2).setUserId(h2.e());
                    }
                }
                return;
            default:
                ul.e3(new Runnable() {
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
                                        gu2.u(null, 2131754270, h41.b0(sessionsActivity2), 2131623990, 36);
                                    } else {
                                        gu2.u(null, 2131743476, h41.b0(sessionsActivity2), 2131624012, 36);
                                    }
                                    sessionsActivity2.p0(false);
                                    return;
                                }
                                return;
                            case 1:
                                if (sessionsActivity2.getParentActivity() != null && tL_error2 == null && (tLObject2 instanceof TLRPC.TL_boolTrue)) {
                                    gu2.u(null, 2131754275, h41.b0(sessionsActivity2), 2131623990, 36);
                                    sessionsActivity2.p0(false);
                                    return;
                                }
                                return;
                            default:
                                if (sessionsActivity2.getParentActivity() != null && tL_error2 == null && (tLObject2 instanceof TLRPC.TL_boolTrue)) {
                                    gu2.u(null, 2131754275, h41.b0(sessionsActivity2), 2131623990, 36);
                                    sessionsActivity2.p0(false);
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
