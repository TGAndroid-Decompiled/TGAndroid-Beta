package defpackage;

import org.telegram.tgnet.ConnectionsManager;
import org.telegram.tgnet.RequestDelegate;
import org.telegram.tgnet.TLObject;
import org.telegram.ui.SessionsActivity;
public final class gea implements RequestDelegate {
    public final byte a;
    public final SessionsActivity b;

    public gea(SessionsActivity sessionsActivity, byte b) {
        this.a = b;
        this.b = sessionsActivity;
    }

    @Override
    public final void run(final TLObject tLObject, final jxb jxbVar) {
        byte b = this.a;
        final SessionsActivity sessionsActivity = this.b;
        switch (b) {
            case 0:
                pm.h3(new d5a(sessionsActivity, (byte) 14));
                return;
            case 1:
                pm.h3(new Runnable() {
                    @Override
                    public final void run() {
                        byte b2 = r4;
                        flb flbVar = flb.boolTrue;
                        TLObject tLObject2 = tLObject;
                        jxb jxbVar2 = jxbVar;
                        SessionsActivity sessionsActivity2 = sessionsActivity;
                        switch (b2) {
                            case 0:
                                if (sessionsActivity2.getParentActivity() != null) {
                                    if (jxbVar2 == null && loa.d(flbVar, tLObject2)) {
                                        os2.v(null, 2131754238, j41.b0(sessionsActivity2), 2131623990, 36);
                                    } else {
                                        os2.v(null, 2131743292, j41.b0(sessionsActivity2), 2131624012, 36);
                                    }
                                    sessionsActivity2.w0(false);
                                    return;
                                }
                                return;
                            case 1:
                                if (sessionsActivity2.getParentActivity() != null && jxbVar2 == null && loa.d(flbVar, tLObject2)) {
                                    os2.v(null, 2131754243, j41.b0(sessionsActivity2), 2131623990, 36);
                                    sessionsActivity2.w0(false);
                                    return;
                                }
                                return;
                            default:
                                if (sessionsActivity2.getParentActivity() != null && jxbVar2 == null && loa.d(flbVar, tLObject2)) {
                                    os2.v(null, 2131754243, j41.b0(sessionsActivity2), 2131623990, 36);
                                    sessionsActivity2.w0(false);
                                    return;
                                }
                                return;
                        }
                    }
                });
                for (int i = 0; i < 4; i++) {
                    zhf h = zhf.h(i);
                    if (h.o()) {
                        h.d = false;
                        h.u(false);
                        gg7.w1(i).p4(oia.e, oia.f);
                        ConnectionsManager.getInstance(i).setUserId(h.e());
                    }
                }
                return;
            case 2:
                pm.h3(new Runnable() {
                    @Override
                    public final void run() {
                        byte b2 = r4;
                        flb flbVar = flb.boolTrue;
                        TLObject tLObject2 = tLObject;
                        jxb jxbVar2 = jxbVar;
                        SessionsActivity sessionsActivity2 = sessionsActivity;
                        switch (b2) {
                            case 0:
                                if (sessionsActivity2.getParentActivity() != null) {
                                    if (jxbVar2 == null && loa.d(flbVar, tLObject2)) {
                                        os2.v(null, 2131754238, j41.b0(sessionsActivity2), 2131623990, 36);
                                    } else {
                                        os2.v(null, 2131743292, j41.b0(sessionsActivity2), 2131624012, 36);
                                    }
                                    sessionsActivity2.w0(false);
                                    return;
                                }
                                return;
                            case 1:
                                if (sessionsActivity2.getParentActivity() != null && jxbVar2 == null && loa.d(flbVar, tLObject2)) {
                                    os2.v(null, 2131754243, j41.b0(sessionsActivity2), 2131623990, 36);
                                    sessionsActivity2.w0(false);
                                    return;
                                }
                                return;
                            default:
                                if (sessionsActivity2.getParentActivity() != null && jxbVar2 == null && loa.d(flbVar, tLObject2)) {
                                    os2.v(null, 2131754243, j41.b0(sessionsActivity2), 2131623990, 36);
                                    sessionsActivity2.w0(false);
                                    return;
                                }
                                return;
                        }
                    }
                });
                for (int i2 = 0; i2 < 4; i2++) {
                    zhf h2 = zhf.h(i2);
                    if (h2.o()) {
                        h2.d = false;
                        h2.u(false);
                        gg7.w1(i2).p4(oia.e, oia.f);
                        ConnectionsManager.getInstance(i2).setUserId(h2.e());
                    }
                }
                return;
            default:
                pm.h3(new Runnable() {
                    @Override
                    public final void run() {
                        byte b2 = r4;
                        flb flbVar = flb.boolTrue;
                        TLObject tLObject2 = tLObject;
                        jxb jxbVar2 = jxbVar;
                        SessionsActivity sessionsActivity2 = sessionsActivity;
                        switch (b2) {
                            case 0:
                                if (sessionsActivity2.getParentActivity() != null) {
                                    if (jxbVar2 == null && loa.d(flbVar, tLObject2)) {
                                        os2.v(null, 2131754238, j41.b0(sessionsActivity2), 2131623990, 36);
                                    } else {
                                        os2.v(null, 2131743292, j41.b0(sessionsActivity2), 2131624012, 36);
                                    }
                                    sessionsActivity2.w0(false);
                                    return;
                                }
                                return;
                            case 1:
                                if (sessionsActivity2.getParentActivity() != null && jxbVar2 == null && loa.d(flbVar, tLObject2)) {
                                    os2.v(null, 2131754243, j41.b0(sessionsActivity2), 2131623990, 36);
                                    sessionsActivity2.w0(false);
                                    return;
                                }
                                return;
                            default:
                                if (sessionsActivity2.getParentActivity() != null && jxbVar2 == null && loa.d(flbVar, tLObject2)) {
                                    os2.v(null, 2131754243, j41.b0(sessionsActivity2), 2131623990, 36);
                                    sessionsActivity2.w0(false);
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
