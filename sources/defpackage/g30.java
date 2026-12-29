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

    public g30(j40 j40Var, boolean z, dc7 dc7Var, boolean z2, Runnable runnable, long j, TLRPC.Document document) {
        this.e = j40Var;
        this.b = z;
        this.f = dc7Var;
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
                dc7 dc7Var = (dc7) obj3;
                final Runnable runnable = (Runnable) obj2;
                TLRPC.Document document = (TLRPC.Document) obj;
                final boolean z = this.c;
                if (tL_error != null) {
                    if (rh4.r(tL_error.text)) {
                        if (!this.b && dc7Var.j1() >= 0) {
                            if (dc7.E0(dc7Var.k) >= 0) {
                                final int j1 = dc7Var.j1();
                                y1e y1eVar = new y1e();
                                y1eVar.id.add(mk7.l1(j1));
                                ConnectionsManager.getInstance(j40Var.a).sendRequest(y1eVar, new RequestDelegate() {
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
                                                if (tLObject2 instanceof ifd) {
                                                    ifd ifdVar = (ifd) tLObject2;
                                                    int i2 = 0;
                                                    while (true) {
                                                        if (i2 < ifdVar.messages.size()) {
                                                            if (ifdVar.messages.get(i2).id == i) {
                                                                message = ifdVar.messages.get(i2);
                                                            } else {
                                                                i2++;
                                                            }
                                                        }
                                                    }
                                                    if (message != null) {
                                                        j40Var2.H0(new dc7(j40Var2.a, message, false, true), z2, runnable2, true);
                                                        return;
                                                    } else {
                                                        nm.h3(new Runnable() {
                                                            @Override
                                                            public final void run() {
                                                                byte b3 = r2;
                                                                j40 j40Var3 = j40Var2;
                                                                switch (b3) {
                                                                    case 0:
                                                                        new v41((FrameLayout) j40Var3.b, j40Var3.K0).t(fj6.a0(null, null, 2131743293, "CLIENT_MESSAGE_NOT_FOUND"), null).j();
                                                                        return;
                                                                    default:
                                                                        new v41((FrameLayout) j40Var3.b, j40Var3.K0).t(fj6.a0(null, null, 2131743293, "CLIENT_MESSAGE_NOT_FOUND"), null).j();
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
                                                if (tLObject2 instanceof ifd) {
                                                    ifd ifdVar2 = (ifd) tLObject2;
                                                    int i3 = 0;
                                                    while (true) {
                                                        if (i3 < ifdVar2.messages.size()) {
                                                            if (ifdVar2.messages.get(i3).id == i) {
                                                                message = ifdVar2.messages.get(i3);
                                                            } else {
                                                                i3++;
                                                            }
                                                        }
                                                    }
                                                    if (message != null) {
                                                        j40Var2.H0(new dc7(j40Var2.a, message, false, true), z2, runnable2, true);
                                                        return;
                                                    } else {
                                                        nm.h3(new Runnable() {
                                                            @Override
                                                            public final void run() {
                                                                byte b3 = r2;
                                                                j40 j40Var3 = j40Var2;
                                                                switch (b3) {
                                                                    case 0:
                                                                        new v41((FrameLayout) j40Var3.b, j40Var3.K0).t(fj6.a0(null, null, 2131743293, "CLIENT_MESSAGE_NOT_FOUND"), null).j();
                                                                        return;
                                                                    default:
                                                                        new v41((FrameLayout) j40Var3.b, j40Var3.K0).t(fj6.a0(null, null, 2131743293, "CLIENT_MESSAGE_NOT_FOUND"), null).j();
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
                            final int j12 = dc7Var.j1();
                            std stdVar = new std();
                            stdVar.channel = mk7.w1(j40Var.a).j1(-dc7.E0(dc7Var.k));
                            stdVar.id.add(mk7.l1(j12));
                            ConnectionsManager.getInstance(j40Var.a).sendRequest(stdVar, new RequestDelegate() {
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
                                            if (tLObject2 instanceof ifd) {
                                                ifd ifdVar = (ifd) tLObject2;
                                                int i2 = 0;
                                                while (true) {
                                                    if (i2 < ifdVar.messages.size()) {
                                                        if (ifdVar.messages.get(i2).id == i) {
                                                            message = ifdVar.messages.get(i2);
                                                        } else {
                                                            i2++;
                                                        }
                                                    }
                                                }
                                                if (message != null) {
                                                    j40Var2.H0(new dc7(j40Var2.a, message, false, true), z2, runnable2, true);
                                                    return;
                                                } else {
                                                    nm.h3(new Runnable() {
                                                        @Override
                                                        public final void run() {
                                                            byte b3 = r2;
                                                            j40 j40Var3 = j40Var2;
                                                            switch (b3) {
                                                                case 0:
                                                                    new v41((FrameLayout) j40Var3.b, j40Var3.K0).t(fj6.a0(null, null, 2131743293, "CLIENT_MESSAGE_NOT_FOUND"), null).j();
                                                                    return;
                                                                default:
                                                                    new v41((FrameLayout) j40Var3.b, j40Var3.K0).t(fj6.a0(null, null, 2131743293, "CLIENT_MESSAGE_NOT_FOUND"), null).j();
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
                                            if (tLObject2 instanceof ifd) {
                                                ifd ifdVar2 = (ifd) tLObject2;
                                                int i3 = 0;
                                                while (true) {
                                                    if (i3 < ifdVar2.messages.size()) {
                                                        if (ifdVar2.messages.get(i3).id == i) {
                                                            message = ifdVar2.messages.get(i3);
                                                        } else {
                                                            i3++;
                                                        }
                                                    }
                                                }
                                                if (message != null) {
                                                    j40Var2.H0(new dc7(j40Var2.a, message, false, true), z2, runnable2, true);
                                                    return;
                                                } else {
                                                    nm.h3(new Runnable() {
                                                        @Override
                                                        public final void run() {
                                                            byte b3 = r2;
                                                            j40 j40Var3 = j40Var2;
                                                            switch (b3) {
                                                                case 0:
                                                                    new v41((FrameLayout) j40Var3.b, j40Var3.K0).t(fj6.a0(null, null, 2131743293, "CLIENT_MESSAGE_NOT_FOUND"), null).j();
                                                                    return;
                                                                default:
                                                                    new v41((FrameLayout) j40Var3.b, j40Var3.K0).t(fj6.a0(null, null, 2131743293, "CLIENT_MESSAGE_NOT_FOUND"), null).j();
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
                nm.h3(new lg2(j40Var, this.d, z, document, runnable));
                return;
            default:
                final rt8 rt8Var = (rt8) callback;
                final mk7 mk7Var = (mk7) obj3;
                final fud fudVar = (fud) obj2;
                final ConnectionsManager connectionsManager = (ConnectionsManager) obj;
                final boolean z2 = this.b;
                final boolean z3 = this.c;
                final long j = this.d;
                nm.h3(new Runnable() {
                    @Override
                    public final void run() {
                        throw new UnsupportedOperationException("Method not decompiled: defpackage.qt8.run():void");
                    }
                });
                return;
        }
    }

    public g30(rt8 rt8Var, mk7 mk7Var, boolean z, fud fudVar, boolean z2, long j, ConnectionsManager connectionsManager) {
        this.e = rt8Var;
        this.f = mk7Var;
        this.b = z;
        this.g = fudVar;
        this.c = z2;
        this.d = j;
        this.h = connectionsManager;
    }
}
