package defpackage;

import org.telegram.tgnet.ConnectionsManager;
import org.telegram.tgnet.RequestDelegate;
import org.telegram.tgnet.TLObject;
import org.telegram.tgnet.TLRPC;
import org.telegram.ui.SessionsActivity;
public final class uia implements RequestDelegate {
    public final byte a;
    public final SessionsActivity b;

    public uia(SessionsActivity sessionsActivity, byte b) {
        this.a = b;
        this.b = sessionsActivity;
    }

    @Override
    public final void run(final TLObject tLObject, final TLRPC.TL_error tL_error) {
        byte b = this.a;
        final SessionsActivity sessionsActivity = this.b;
        switch (b) {
            case 0:
                nm.h3(new i7a(sessionsActivity, (byte) 15));
                return;
            case 1:
                nm.h3(new Runnable() {
                    @Override
                    public final void run() {
                        byte b2 = r4;
                        hqb hqbVar = hqb.boolTrue;
                        TLObject tLObject2 = tLObject;
                        TLRPC.TL_error tL_error2 = tL_error;
                        SessionsActivity sessionsActivity2 = sessionsActivity;
                        switch (b2) {
                            case 0:
                                if (sessionsActivity2.getParentActivity() != null) {
                                    if (tL_error2 == null && emb.d(hqbVar, tLObject2)) {
                                        du2.v(null, 2131754238, u41.b0(sessionsActivity2), 2131623990, 36);
                                    } else {
                                        du2.v(null, 2131743328, u41.b0(sessionsActivity2), 2131624012, 36);
                                    }
                                    sessionsActivity2.x0(false);
                                    return;
                                }
                                return;
                            case 1:
                                if (sessionsActivity2.getParentActivity() != null && tL_error2 == null && emb.d(hqbVar, tLObject2)) {
                                    du2.v(null, 2131754243, u41.b0(sessionsActivity2), 2131623990, 36);
                                    sessionsActivity2.x0(false);
                                    return;
                                }
                                return;
                            default:
                                if (sessionsActivity2.getParentActivity() != null && tL_error2 == null && emb.d(hqbVar, tLObject2)) {
                                    du2.v(null, 2131754243, u41.b0(sessionsActivity2), 2131623990, 36);
                                    sessionsActivity2.x0(false);
                                    return;
                                }
                                return;
                        }
                    }
                });
                for (int i = 0; i < 4; i++) {
                    b6f h = b6f.h(i);
                    if (h.o()) {
                        h.d = false;
                        h.u(false);
                        gj7.w1(i).r4(fna.e, fna.f);
                        ConnectionsManager.getInstance(i).setUserId(h.e());
                    }
                }
                return;
            case 2:
                nm.h3(new Runnable() {
                    @Override
                    public final void run() {
                        byte b2 = r4;
                        hqb hqbVar = hqb.boolTrue;
                        TLObject tLObject2 = tLObject;
                        TLRPC.TL_error tL_error2 = tL_error;
                        SessionsActivity sessionsActivity2 = sessionsActivity;
                        switch (b2) {
                            case 0:
                                if (sessionsActivity2.getParentActivity() != null) {
                                    if (tL_error2 == null && emb.d(hqbVar, tLObject2)) {
                                        du2.v(null, 2131754238, u41.b0(sessionsActivity2), 2131623990, 36);
                                    } else {
                                        du2.v(null, 2131743328, u41.b0(sessionsActivity2), 2131624012, 36);
                                    }
                                    sessionsActivity2.x0(false);
                                    return;
                                }
                                return;
                            case 1:
                                if (sessionsActivity2.getParentActivity() != null && tL_error2 == null && emb.d(hqbVar, tLObject2)) {
                                    du2.v(null, 2131754243, u41.b0(sessionsActivity2), 2131623990, 36);
                                    sessionsActivity2.x0(false);
                                    return;
                                }
                                return;
                            default:
                                if (sessionsActivity2.getParentActivity() != null && tL_error2 == null && emb.d(hqbVar, tLObject2)) {
                                    du2.v(null, 2131754243, u41.b0(sessionsActivity2), 2131623990, 36);
                                    sessionsActivity2.x0(false);
                                    return;
                                }
                                return;
                        }
                    }
                });
                for (int i2 = 0; i2 < 4; i2++) {
                    b6f h2 = b6f.h(i2);
                    if (h2.o()) {
                        h2.d = false;
                        h2.u(false);
                        gj7.w1(i2).r4(fna.e, fna.f);
                        ConnectionsManager.getInstance(i2).setUserId(h2.e());
                    }
                }
                return;
            default:
                nm.h3(new Runnable() {
                    @Override
                    public final void run() {
                        byte b2 = r4;
                        hqb hqbVar = hqb.boolTrue;
                        TLObject tLObject2 = tLObject;
                        TLRPC.TL_error tL_error2 = tL_error;
                        SessionsActivity sessionsActivity2 = sessionsActivity;
                        switch (b2) {
                            case 0:
                                if (sessionsActivity2.getParentActivity() != null) {
                                    if (tL_error2 == null && emb.d(hqbVar, tLObject2)) {
                                        du2.v(null, 2131754238, u41.b0(sessionsActivity2), 2131623990, 36);
                                    } else {
                                        du2.v(null, 2131743328, u41.b0(sessionsActivity2), 2131624012, 36);
                                    }
                                    sessionsActivity2.x0(false);
                                    return;
                                }
                                return;
                            case 1:
                                if (sessionsActivity2.getParentActivity() != null && tL_error2 == null && emb.d(hqbVar, tLObject2)) {
                                    du2.v(null, 2131754243, u41.b0(sessionsActivity2), 2131623990, 36);
                                    sessionsActivity2.x0(false);
                                    return;
                                }
                                return;
                            default:
                                if (sessionsActivity2.getParentActivity() != null && tL_error2 == null && emb.d(hqbVar, tLObject2)) {
                                    du2.v(null, 2131754243, u41.b0(sessionsActivity2), 2131623990, 36);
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
