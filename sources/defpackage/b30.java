package defpackage;

import android.view.KeyEvent;
import android.widget.FrameLayout;
import org.telegram.tgnet.ConnectionsManager;
import org.telegram.tgnet.RequestDelegate;
import org.telegram.tgnet.TLObject;
import org.telegram.tgnet.TLRPC;
public final class b30 implements RequestDelegate {
    public final byte a = 0;
    public final boolean b;
    public final boolean c;
    public final long d;
    public final KeyEvent.Callback e;
    public final Object f;
    public final Object g;
    public final Object h;

    public b30(e40 e40Var, boolean z, z77 z77Var, boolean z2, Runnable runnable, long j, TLRPC.Document document) {
        this.e = e40Var;
        this.b = z;
        this.f = z77Var;
        this.c = z2;
        this.g = runnable;
        this.d = j;
        this.h = document;
    }

    @Override
    public final void run(final TLObject tLObject, final jxb jxbVar) {
        byte b = this.a;
        Object obj = this.h;
        Object obj2 = this.g;
        Object obj3 = this.f;
        KeyEvent.Callback callback = this.e;
        switch (b) {
            case 0:
                final e40 e40Var = (e40) callback;
                z77 z77Var = (z77) obj3;
                final Runnable runnable = (Runnable) obj2;
                TLRPC.Document document = (TLRPC.Document) obj;
                final boolean z = this.c;
                if (jxbVar != null) {
                    if (nf4.r(jxbVar.text)) {
                        if (!this.b && z77Var.j1() >= 0) {
                            if (z77.E0(z77Var.k) >= 0) {
                                final int j1 = z77Var.j1();
                                zae zaeVar = new zae();
                                zaeVar.id.add(gg7.l1(j1));
                                ConnectionsManager.getInstance(e40Var.a).sendRequest(zaeVar, new RequestDelegate() {
                                    @Override
                                    public final void run(TLObject tLObject2, jxb jxbVar2) {
                                        byte b2 = r5;
                                        fac facVar = null;
                                        Runnable runnable2 = runnable;
                                        boolean z2 = z;
                                        int i = j1;
                                        final e40 e40Var2 = e40Var;
                                        switch (b2) {
                                            case 0:
                                                if (tLObject2 instanceof pnd) {
                                                    pnd pndVar = (pnd) tLObject2;
                                                    int i2 = 0;
                                                    while (true) {
                                                        if (i2 < pndVar.messages.size()) {
                                                            if (pndVar.messages.get(i2).id == i) {
                                                                facVar = pndVar.messages.get(i2);
                                                            } else {
                                                                i2++;
                                                            }
                                                        }
                                                    }
                                                    if (facVar != null) {
                                                        e40Var2.H0(new z77(e40Var2.a, facVar, false, true), z2, runnable2, true);
                                                        return;
                                                    } else {
                                                        pm.h3(new Runnable() {
                                                            @Override
                                                            public final void run() {
                                                                byte b3 = r2;
                                                                e40 e40Var3 = e40Var2;
                                                                switch (b3) {
                                                                    case 0:
                                                                        new j41((FrameLayout) e40Var3.b, e40Var3.K0).t(rf6.a0(null, null, 2131743291, "CLIENT_MESSAGE_NOT_FOUND"), null).j();
                                                                        return;
                                                                    default:
                                                                        new j41((FrameLayout) e40Var3.b, e40Var3.K0).t(rf6.a0(null, null, 2131743291, "CLIENT_MESSAGE_NOT_FOUND"), null).j();
                                                                        return;
                                                                }
                                                            }
                                                        });
                                                        return;
                                                    }
                                                } else if (jxbVar2 != null) {
                                                    pm.h3(new c30(e40Var2, jxbVar2, (byte) 3));
                                                    return;
                                                } else {
                                                    return;
                                                }
                                            default:
                                                if (tLObject2 instanceof pnd) {
                                                    pnd pndVar2 = (pnd) tLObject2;
                                                    int i3 = 0;
                                                    while (true) {
                                                        if (i3 < pndVar2.messages.size()) {
                                                            if (pndVar2.messages.get(i3).id == i) {
                                                                facVar = pndVar2.messages.get(i3);
                                                            } else {
                                                                i3++;
                                                            }
                                                        }
                                                    }
                                                    if (facVar != null) {
                                                        e40Var2.H0(new z77(e40Var2.a, facVar, false, true), z2, runnable2, true);
                                                        return;
                                                    } else {
                                                        pm.h3(new Runnable() {
                                                            @Override
                                                            public final void run() {
                                                                byte b3 = r2;
                                                                e40 e40Var3 = e40Var2;
                                                                switch (b3) {
                                                                    case 0:
                                                                        new j41((FrameLayout) e40Var3.b, e40Var3.K0).t(rf6.a0(null, null, 2131743291, "CLIENT_MESSAGE_NOT_FOUND"), null).j();
                                                                        return;
                                                                    default:
                                                                        new j41((FrameLayout) e40Var3.b, e40Var3.K0).t(rf6.a0(null, null, 2131743291, "CLIENT_MESSAGE_NOT_FOUND"), null).j();
                                                                        return;
                                                                }
                                                            }
                                                        });
                                                        return;
                                                    }
                                                } else if (jxbVar2 != null) {
                                                    pm.h3(new c30(e40Var2, jxbVar2, (byte) 2));
                                                    return;
                                                } else {
                                                    return;
                                                }
                                        }
                                    }
                                });
                                return;
                            }
                            final int j12 = z77Var.j1();
                            u2e u2eVar = new u2e();
                            u2eVar.channel = gg7.w1(e40Var.a).j1(-z77.E0(z77Var.k));
                            u2eVar.id.add(gg7.l1(j12));
                            ConnectionsManager.getInstance(e40Var.a).sendRequest(u2eVar, new RequestDelegate() {
                                @Override
                                public final void run(TLObject tLObject2, jxb jxbVar2) {
                                    byte b2 = r5;
                                    fac facVar = null;
                                    Runnable runnable2 = runnable;
                                    boolean z2 = z;
                                    int i = j12;
                                    final e40 e40Var2 = e40Var;
                                    switch (b2) {
                                        case 0:
                                            if (tLObject2 instanceof pnd) {
                                                pnd pndVar = (pnd) tLObject2;
                                                int i2 = 0;
                                                while (true) {
                                                    if (i2 < pndVar.messages.size()) {
                                                        if (pndVar.messages.get(i2).id == i) {
                                                            facVar = pndVar.messages.get(i2);
                                                        } else {
                                                            i2++;
                                                        }
                                                    }
                                                }
                                                if (facVar != null) {
                                                    e40Var2.H0(new z77(e40Var2.a, facVar, false, true), z2, runnable2, true);
                                                    return;
                                                } else {
                                                    pm.h3(new Runnable() {
                                                        @Override
                                                        public final void run() {
                                                            byte b3 = r2;
                                                            e40 e40Var3 = e40Var2;
                                                            switch (b3) {
                                                                case 0:
                                                                    new j41((FrameLayout) e40Var3.b, e40Var3.K0).t(rf6.a0(null, null, 2131743291, "CLIENT_MESSAGE_NOT_FOUND"), null).j();
                                                                    return;
                                                                default:
                                                                    new j41((FrameLayout) e40Var3.b, e40Var3.K0).t(rf6.a0(null, null, 2131743291, "CLIENT_MESSAGE_NOT_FOUND"), null).j();
                                                                    return;
                                                            }
                                                        }
                                                    });
                                                    return;
                                                }
                                            } else if (jxbVar2 != null) {
                                                pm.h3(new c30(e40Var2, jxbVar2, (byte) 3));
                                                return;
                                            } else {
                                                return;
                                            }
                                        default:
                                            if (tLObject2 instanceof pnd) {
                                                pnd pndVar2 = (pnd) tLObject2;
                                                int i3 = 0;
                                                while (true) {
                                                    if (i3 < pndVar2.messages.size()) {
                                                        if (pndVar2.messages.get(i3).id == i) {
                                                            facVar = pndVar2.messages.get(i3);
                                                        } else {
                                                            i3++;
                                                        }
                                                    }
                                                }
                                                if (facVar != null) {
                                                    e40Var2.H0(new z77(e40Var2.a, facVar, false, true), z2, runnable2, true);
                                                    return;
                                                } else {
                                                    pm.h3(new Runnable() {
                                                        @Override
                                                        public final void run() {
                                                            byte b3 = r2;
                                                            e40 e40Var3 = e40Var2;
                                                            switch (b3) {
                                                                case 0:
                                                                    new j41((FrameLayout) e40Var3.b, e40Var3.K0).t(rf6.a0(null, null, 2131743291, "CLIENT_MESSAGE_NOT_FOUND"), null).j();
                                                                    return;
                                                                default:
                                                                    new j41((FrameLayout) e40Var3.b, e40Var3.K0).t(rf6.a0(null, null, 2131743291, "CLIENT_MESSAGE_NOT_FOUND"), null).j();
                                                                    return;
                                                            }
                                                        }
                                                    });
                                                    return;
                                                }
                                            } else if (jxbVar2 != null) {
                                                pm.h3(new c30(e40Var2, jxbVar2, (byte) 2));
                                                return;
                                            } else {
                                                return;
                                            }
                                    }
                                }
                            });
                            return;
                        }
                        pm.h3(new c30(e40Var, jxbVar, (byte) 0));
                        return;
                    }
                    pm.h3(new c30(e40Var, jxbVar, (byte) 1));
                }
                pm.h3(new ef2(e40Var, this.d, z, document, runnable));
                return;
            default:
                final uo8 uo8Var = (uo8) callback;
                final gg7 gg7Var = (gg7) obj3;
                final h3e h3eVar = (h3e) obj2;
                final ConnectionsManager connectionsManager = (ConnectionsManager) obj;
                final boolean z2 = this.b;
                final boolean z3 = this.c;
                final long j = this.d;
                pm.h3(new Runnable() {
                    @Override
                    public final void run() {
                        throw new UnsupportedOperationException("Method not decompiled: defpackage.to8.run():void");
                    }
                });
                return;
        }
    }

    public b30(uo8 uo8Var, gg7 gg7Var, boolean z, h3e h3eVar, boolean z2, long j, ConnectionsManager connectionsManager) {
        this.e = uo8Var;
        this.f = gg7Var;
        this.b = z;
        this.g = h3eVar;
        this.c = z2;
        this.d = j;
        this.h = connectionsManager;
    }
}
