package defpackage;

import android.view.KeyEvent;
import android.widget.FrameLayout;
import org.telegram.tgnet.ConnectionsManager;
import org.telegram.tgnet.RequestDelegate;
import org.telegram.tgnet.TLObject;
import org.telegram.tgnet.TLRPC;
public final class g30 implements RequestDelegate {
    public final byte a = 0;
    public final boolean b;
    public final boolean c;
    public final long d;
    public final KeyEvent.Callback e;
    public final Object f;
    public final Object g;
    public final Object h;

    public g30(j40 j40Var, boolean z, xa7 xa7Var, boolean z2, Runnable runnable, long j, TLRPC.Document document) {
        this.e = j40Var;
        this.b = z;
        this.f = xa7Var;
        this.c = z2;
        this.g = runnable;
        this.d = j;
        this.h = document;
    }

    @Override
    public final void run(final TLObject tLObject, final TLRPC.TL_error tL_error) {
        byte b = this.a;
        Object obj = this.h;
        Object obj2 = this.g;
        Object obj3 = this.f;
        KeyEvent.Callback callback = this.e;
        switch (b) {
            case 0:
                final j40 j40Var = (j40) callback;
                xa7 xa7Var = (xa7) obj3;
                final Runnable runnable = (Runnable) obj2;
                TLRPC.Document document = (TLRPC.Document) obj;
                final boolean z = this.c;
                if (tL_error != null) {
                    if (qh4.r(tL_error.text)) {
                        if (!this.b && xa7Var.j1() >= 0) {
                            if (xa7.E0(xa7Var.k) >= 0) {
                                final int j1 = xa7Var.j1();
                                bzd bzdVar = new bzd();
                                bzdVar.id.add(gj7.l1(j1));
                                ConnectionsManager.getInstance(j40Var.a).sendRequest(bzdVar, new RequestDelegate() {
                                    @Override
                                    public final void run(TLObject tLObject2, TLRPC.TL_error tL_error2) {
                                        byte b2 = r5;
                                        TLRPC.Message message = null;
                                        Runnable runnable2 = runnable;
                                        boolean z2 = z;
                                        int i = j1;
                                        final j40 j40Var2 = j40Var;
                                        switch (b2) {
                                            case 0:
                                                if (tLObject2 instanceof pcd) {
                                                    pcd pcdVar = (pcd) tLObject2;
                                                    int i2 = 0;
                                                    while (true) {
                                                        if (i2 < pcdVar.messages.size()) {
                                                            if (pcdVar.messages.get(i2).id == i) {
                                                                message = pcdVar.messages.get(i2);
                                                            } else {
                                                                i2++;
                                                            }
                                                        }
                                                    }
                                                    if (message != null) {
                                                        j40Var2.H0(new xa7(j40Var2.a, message, false, true), z2, runnable2, true);
                                                        return;
                                                    } else {
                                                        nm.h3(new Runnable() {
                                                            @Override
                                                            public final void run() {
                                                                byte b3 = r2;
                                                                j40 j40Var3 = j40Var2;
                                                                switch (b3) {
                                                                    case 0:
                                                                        new u41((FrameLayout) j40Var3.b, j40Var3.K0).t(ki6.a0(null, null, 2131743327, "CLIENT_MESSAGE_NOT_FOUND"), null).j();
                                                                        return;
                                                                    default:
                                                                        new u41((FrameLayout) j40Var3.b, j40Var3.K0).t(ki6.a0(null, null, 2131743327, "CLIENT_MESSAGE_NOT_FOUND"), null).j();
                                                                        return;
                                                                }
                                                            }
                                                        });
                                                        return;
                                                    }
                                                } else if (tL_error2 != null) {
                                                    nm.h3(new h30(j40Var2, tL_error2, (byte) 3));
                                                    return;
                                                } else {
                                                    return;
                                                }
                                            default:
                                                if (tLObject2 instanceof pcd) {
                                                    pcd pcdVar2 = (pcd) tLObject2;
                                                    int i3 = 0;
                                                    while (true) {
                                                        if (i3 < pcdVar2.messages.size()) {
                                                            if (pcdVar2.messages.get(i3).id == i) {
                                                                message = pcdVar2.messages.get(i3);
                                                            } else {
                                                                i3++;
                                                            }
                                                        }
                                                    }
                                                    if (message != null) {
                                                        j40Var2.H0(new xa7(j40Var2.a, message, false, true), z2, runnable2, true);
                                                        return;
                                                    } else {
                                                        nm.h3(new Runnable() {
                                                            @Override
                                                            public final void run() {
                                                                byte b3 = r2;
                                                                j40 j40Var3 = j40Var2;
                                                                switch (b3) {
                                                                    case 0:
                                                                        new u41((FrameLayout) j40Var3.b, j40Var3.K0).t(ki6.a0(null, null, 2131743327, "CLIENT_MESSAGE_NOT_FOUND"), null).j();
                                                                        return;
                                                                    default:
                                                                        new u41((FrameLayout) j40Var3.b, j40Var3.K0).t(ki6.a0(null, null, 2131743327, "CLIENT_MESSAGE_NOT_FOUND"), null).j();
                                                                        return;
                                                                }
                                                            }
                                                        });
                                                        return;
                                                    }
                                                } else if (tL_error2 != null) {
                                                    nm.h3(new h30(j40Var2, tL_error2, (byte) 2));
                                                    return;
                                                } else {
                                                    return;
                                                }
                                        }
                                    }
                                });
                                return;
                            }
                            final int j12 = xa7Var.j1();
                            xqd xqdVar = new xqd();
                            xqdVar.channel = gj7.w1(j40Var.a).j1(-xa7.E0(xa7Var.k));
                            xqdVar.id.add(gj7.l1(j12));
                            ConnectionsManager.getInstance(j40Var.a).sendRequest(xqdVar, new RequestDelegate() {
                                @Override
                                public final void run(TLObject tLObject2, TLRPC.TL_error tL_error2) {
                                    byte b2 = r5;
                                    TLRPC.Message message = null;
                                    Runnable runnable2 = runnable;
                                    boolean z2 = z;
                                    int i = j12;
                                    final j40 j40Var2 = j40Var;
                                    switch (b2) {
                                        case 0:
                                            if (tLObject2 instanceof pcd) {
                                                pcd pcdVar = (pcd) tLObject2;
                                                int i2 = 0;
                                                while (true) {
                                                    if (i2 < pcdVar.messages.size()) {
                                                        if (pcdVar.messages.get(i2).id == i) {
                                                            message = pcdVar.messages.get(i2);
                                                        } else {
                                                            i2++;
                                                        }
                                                    }
                                                }
                                                if (message != null) {
                                                    j40Var2.H0(new xa7(j40Var2.a, message, false, true), z2, runnable2, true);
                                                    return;
                                                } else {
                                                    nm.h3(new Runnable() {
                                                        @Override
                                                        public final void run() {
                                                            byte b3 = r2;
                                                            j40 j40Var3 = j40Var2;
                                                            switch (b3) {
                                                                case 0:
                                                                    new u41((FrameLayout) j40Var3.b, j40Var3.K0).t(ki6.a0(null, null, 2131743327, "CLIENT_MESSAGE_NOT_FOUND"), null).j();
                                                                    return;
                                                                default:
                                                                    new u41((FrameLayout) j40Var3.b, j40Var3.K0).t(ki6.a0(null, null, 2131743327, "CLIENT_MESSAGE_NOT_FOUND"), null).j();
                                                                    return;
                                                            }
                                                        }
                                                    });
                                                    return;
                                                }
                                            } else if (tL_error2 != null) {
                                                nm.h3(new h30(j40Var2, tL_error2, (byte) 3));
                                                return;
                                            } else {
                                                return;
                                            }
                                        default:
                                            if (tLObject2 instanceof pcd) {
                                                pcd pcdVar2 = (pcd) tLObject2;
                                                int i3 = 0;
                                                while (true) {
                                                    if (i3 < pcdVar2.messages.size()) {
                                                        if (pcdVar2.messages.get(i3).id == i) {
                                                            message = pcdVar2.messages.get(i3);
                                                        } else {
                                                            i3++;
                                                        }
                                                    }
                                                }
                                                if (message != null) {
                                                    j40Var2.H0(new xa7(j40Var2.a, message, false, true), z2, runnable2, true);
                                                    return;
                                                } else {
                                                    nm.h3(new Runnable() {
                                                        @Override
                                                        public final void run() {
                                                            byte b3 = r2;
                                                            j40 j40Var3 = j40Var2;
                                                            switch (b3) {
                                                                case 0:
                                                                    new u41((FrameLayout) j40Var3.b, j40Var3.K0).t(ki6.a0(null, null, 2131743327, "CLIENT_MESSAGE_NOT_FOUND"), null).j();
                                                                    return;
                                                                default:
                                                                    new u41((FrameLayout) j40Var3.b, j40Var3.K0).t(ki6.a0(null, null, 2131743327, "CLIENT_MESSAGE_NOT_FOUND"), null).j();
                                                                    return;
                                                            }
                                                        }
                                                    });
                                                    return;
                                                }
                                            } else if (tL_error2 != null) {
                                                nm.h3(new h30(j40Var2, tL_error2, (byte) 2));
                                                return;
                                            } else {
                                                return;
                                            }
                                    }
                                }
                            });
                            return;
                        }
                        nm.h3(new h30(j40Var, tL_error, (byte) 0));
                        return;
                    }
                    nm.h3(new h30(j40Var, tL_error, (byte) 1));
                }
                nm.h3(new kg2(j40Var, this.d, z, document, runnable));
                return;
            default:
                final zr8 zr8Var = (zr8) callback;
                final gj7 gj7Var = (gj7) obj3;
                final krd krdVar = (krd) obj2;
                final ConnectionsManager connectionsManager = (ConnectionsManager) obj;
                final boolean z2 = this.b;
                final boolean z3 = this.c;
                final long j = this.d;
                nm.h3(new Runnable() {
                    @Override
                    public final void run() {
                        throw new UnsupportedOperationException("Method not decompiled: defpackage.yr8.run():void");
                    }
                });
                return;
        }
    }

    public g30(zr8 zr8Var, gj7 gj7Var, boolean z, krd krdVar, boolean z2, long j, ConnectionsManager connectionsManager) {
        this.e = zr8Var;
        this.f = gj7Var;
        this.b = z;
        this.g = krdVar;
        this.c = z2;
        this.d = j;
        this.h = connectionsManager;
    }
}
