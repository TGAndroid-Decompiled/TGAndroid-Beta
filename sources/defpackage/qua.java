package defpackage;

import java.util.ArrayList;
import java.util.HashSet;
import org.telegram.tgnet.ConnectionsManager;
import org.telegram.tgnet.RequestDelegate;
import org.telegram.tgnet.TLMethod;
import org.telegram.tgnet.TLObject;
public final class qua implements rjf {
    public final byte a;
    public final zxa b;
    public final nxc c;

    public qua(zxa zxaVar, nxc nxcVar, byte b) {
        this.a = b;
        this.b = zxaVar;
        this.c = nxcVar;
    }

    @Override
    public final void a(Object obj, Object obj2) {
        fwc fwcVar;
        switch (this.a) {
            case 0:
                final wk wkVar = (wk) obj;
                final Runnable runnable = (Runnable) obj2;
                xxc q = wkVar.q();
                ?? tLMethod = new TLMethod();
                final zxa zxaVar = this.b;
                tLMethod.stargift = zxaVar.u1();
                tLMethod.resell_amount = q;
                ConnectionsManager connectionsManager = ConnectionsManager.getInstance(zxaVar.a);
                final nxc nxcVar = this.c;
                connectionsManager.sendRequest(tLMethod, new RequestDelegate() {
                    @Override
                    public final void run(TLObject tLObject, final jxb jxbVar) {
                        switch (r5) {
                            case 0:
                                boolean z = tLObject instanceof g8d;
                                final zxa zxaVar2 = zxaVar;
                                final Runnable runnable2 = runnable;
                                if (z) {
                                    gg7.w1(zxaVar2.a).d4((g8d) tLObject, false);
                                    final nxc nxcVar2 = nxcVar;
                                    final wk wkVar2 = wkVar;
                                    pm.h3(new Runnable() {
                                        @Override
                                        public final void run() {
                                            boolean z2;
                                            byte b = r5;
                                            xk xkVar = xk.a;
                                            xk xkVar2 = xk.b;
                                            Runnable runnable3 = runnable2;
                                            wk wkVar3 = wkVar2;
                                            nxc nxcVar3 = nxcVar2;
                                            zxa zxaVar3 = zxaVar2;
                                            boolean z3 = false;
                                            switch (b) {
                                                case 0:
                                                    nxcVar3.flags |= 16;
                                                    if (wkVar3.a == xkVar2) {
                                                        z3 = true;
                                                    }
                                                    nxcVar3.resale_ton_only = z3;
                                                    ArrayList<xxc> arrayList = new ArrayList<>();
                                                    nxcVar3.resell_amount = arrayList;
                                                    arrayList.add(wkVar3.e(xkVar).q());
                                                    nxcVar3.resell_amount.add(wkVar3.e(xkVar2).q());
                                                    zxaVar3.Z1.setResellPrice(wkVar3);
                                                    sy8 sy8Var = zxaVar3.o3;
                                                    if (sy8Var != null) {
                                                        sy8Var.run();
                                                    }
                                                    if (runnable3 != null) {
                                                        runnable3.run();
                                                        return;
                                                    }
                                                    return;
                                                default:
                                                    nxcVar3.flags |= 16;
                                                    if (wkVar3.a == xkVar2) {
                                                        z2 = true;
                                                    } else {
                                                        z2 = false;
                                                    }
                                                    nxcVar3.resale_ton_only = z2;
                                                    ArrayList<xxc> arrayList2 = new ArrayList<>();
                                                    nxcVar3.resell_amount = arrayList2;
                                                    arrayList2.add(wkVar3.e(xkVar).q());
                                                    nxcVar3.resell_amount.add(wkVar3.e(xkVar2).q());
                                                    zxaVar3.Z1.setResellPrice(wkVar3);
                                                    sy8 sy8Var2 = zxaVar3.o3;
                                                    if (sy8Var2 != null) {
                                                        sy8Var2.run();
                                                    }
                                                    if (runnable3 != null) {
                                                        runnable3.run();
                                                    }
                                                    zxaVar3.j().Q(2131623990, 36, rf6.a0(null, null, 2131749899, zxaVar3.s1())).j();
                                                    return;
                                            }
                                        }
                                    });
                                    return;
                                } else if (jxbVar != null) {
                                    pm.h3(new Runnable() {
                                        @Override
                                        public final void run() {
                                            byte b = r4;
                                            Runnable runnable3 = runnable2;
                                            jxb jxbVar2 = jxbVar;
                                            zxa zxaVar3 = zxaVar2;
                                            switch (b) {
                                                case 0:
                                                    zxaVar3.j().f0(jxbVar2, false);
                                                    if (runnable3 != null) {
                                                        runnable3.run();
                                                        return;
                                                    }
                                                    return;
                                                default:
                                                    zxaVar3.j().f0(jxbVar2, false);
                                                    if (runnable3 != null) {
                                                        runnable3.run();
                                                        return;
                                                    }
                                                    return;
                                            }
                                        }
                                    });
                                    return;
                                } else {
                                    return;
                                }
                            default:
                                boolean z2 = tLObject instanceof g8d;
                                final zxa zxaVar3 = zxaVar;
                                final Runnable runnable3 = runnable;
                                if (z2) {
                                    gg7.w1(zxaVar3.a).d4((g8d) tLObject, false);
                                    final nxc nxcVar3 = nxcVar;
                                    final wk wkVar3 = wkVar;
                                    pm.h3(new Runnable() {
                                        @Override
                                        public final void run() {
                                            boolean z22;
                                            byte b = r5;
                                            xk xkVar = xk.a;
                                            xk xkVar2 = xk.b;
                                            Runnable runnable32 = runnable3;
                                            wk wkVar32 = wkVar3;
                                            nxc nxcVar32 = nxcVar3;
                                            zxa zxaVar32 = zxaVar3;
                                            boolean z3 = false;
                                            switch (b) {
                                                case 0:
                                                    nxcVar32.flags |= 16;
                                                    if (wkVar32.a == xkVar2) {
                                                        z3 = true;
                                                    }
                                                    nxcVar32.resale_ton_only = z3;
                                                    ArrayList<xxc> arrayList = new ArrayList<>();
                                                    nxcVar32.resell_amount = arrayList;
                                                    arrayList.add(wkVar32.e(xkVar).q());
                                                    nxcVar32.resell_amount.add(wkVar32.e(xkVar2).q());
                                                    zxaVar32.Z1.setResellPrice(wkVar32);
                                                    sy8 sy8Var = zxaVar32.o3;
                                                    if (sy8Var != null) {
                                                        sy8Var.run();
                                                    }
                                                    if (runnable32 != null) {
                                                        runnable32.run();
                                                        return;
                                                    }
                                                    return;
                                                default:
                                                    nxcVar32.flags |= 16;
                                                    if (wkVar32.a == xkVar2) {
                                                        z22 = true;
                                                    } else {
                                                        z22 = false;
                                                    }
                                                    nxcVar32.resale_ton_only = z22;
                                                    ArrayList<xxc> arrayList2 = new ArrayList<>();
                                                    nxcVar32.resell_amount = arrayList2;
                                                    arrayList2.add(wkVar32.e(xkVar).q());
                                                    nxcVar32.resell_amount.add(wkVar32.e(xkVar2).q());
                                                    zxaVar32.Z1.setResellPrice(wkVar32);
                                                    sy8 sy8Var2 = zxaVar32.o3;
                                                    if (sy8Var2 != null) {
                                                        sy8Var2.run();
                                                    }
                                                    if (runnable32 != null) {
                                                        runnable32.run();
                                                    }
                                                    zxaVar32.j().Q(2131623990, 36, rf6.a0(null, null, 2131749899, zxaVar32.s1())).j();
                                                    return;
                                            }
                                        }
                                    });
                                    return;
                                } else if (jxbVar != null) {
                                    if (jxbVar.text.startsWith("STARGIFT_RESELL_TOO_EARLY_")) {
                                        pm.h3(new nx9(zxaVar3, Long.parseLong(jxbVar.text.substring(26)), runnable3, (byte) 3));
                                        return;
                                    } else {
                                        pm.h3(new Runnable() {
                                            @Override
                                            public final void run() {
                                                byte b = r4;
                                                Runnable runnable32 = runnable3;
                                                jxb jxbVar2 = jxbVar;
                                                zxa zxaVar32 = zxaVar3;
                                                switch (b) {
                                                    case 0:
                                                        zxaVar32.j().f0(jxbVar2, false);
                                                        if (runnable32 != null) {
                                                            runnable32.run();
                                                            return;
                                                        }
                                                        return;
                                                    default:
                                                        zxaVar32.j().f0(jxbVar2, false);
                                                        if (runnable32 != null) {
                                                            runnable32.run();
                                                            return;
                                                        }
                                                        return;
                                                }
                                            }
                                        });
                                        return;
                                    }
                                } else {
                                    return;
                                }
                        }
                    }
                });
                return;
            case 1:
                final wk wkVar2 = (wk) obj;
                final Runnable runnable2 = (Runnable) obj2;
                xxc q2 = wkVar2.q();
                ?? tLMethod2 = new TLMethod();
                final zxa zxaVar2 = this.b;
                tLMethod2.stargift = zxaVar2.u1();
                tLMethod2.resell_amount = q2;
                ConnectionsManager connectionsManager2 = ConnectionsManager.getInstance(zxaVar2.a);
                final nxc nxcVar2 = this.c;
                connectionsManager2.sendRequest(tLMethod2, new RequestDelegate() {
                    @Override
                    public final void run(TLObject tLObject, final jxb jxbVar) {
                        switch (r5) {
                            case 0:
                                boolean z = tLObject instanceof g8d;
                                final zxa zxaVar22 = zxaVar2;
                                final Runnable runnable22 = runnable2;
                                if (z) {
                                    gg7.w1(zxaVar22.a).d4((g8d) tLObject, false);
                                    final nxc nxcVar22 = nxcVar2;
                                    final wk wkVar22 = wkVar2;
                                    pm.h3(new Runnable() {
                                        @Override
                                        public final void run() {
                                            boolean z22;
                                            byte b = r5;
                                            xk xkVar = xk.a;
                                            xk xkVar2 = xk.b;
                                            Runnable runnable32 = runnable22;
                                            wk wkVar32 = wkVar22;
                                            nxc nxcVar32 = nxcVar22;
                                            zxa zxaVar32 = zxaVar22;
                                            boolean z3 = false;
                                            switch (b) {
                                                case 0:
                                                    nxcVar32.flags |= 16;
                                                    if (wkVar32.a == xkVar2) {
                                                        z3 = true;
                                                    }
                                                    nxcVar32.resale_ton_only = z3;
                                                    ArrayList<xxc> arrayList = new ArrayList<>();
                                                    nxcVar32.resell_amount = arrayList;
                                                    arrayList.add(wkVar32.e(xkVar).q());
                                                    nxcVar32.resell_amount.add(wkVar32.e(xkVar2).q());
                                                    zxaVar32.Z1.setResellPrice(wkVar32);
                                                    sy8 sy8Var = zxaVar32.o3;
                                                    if (sy8Var != null) {
                                                        sy8Var.run();
                                                    }
                                                    if (runnable32 != null) {
                                                        runnable32.run();
                                                        return;
                                                    }
                                                    return;
                                                default:
                                                    nxcVar32.flags |= 16;
                                                    if (wkVar32.a == xkVar2) {
                                                        z22 = true;
                                                    } else {
                                                        z22 = false;
                                                    }
                                                    nxcVar32.resale_ton_only = z22;
                                                    ArrayList<xxc> arrayList2 = new ArrayList<>();
                                                    nxcVar32.resell_amount = arrayList2;
                                                    arrayList2.add(wkVar32.e(xkVar).q());
                                                    nxcVar32.resell_amount.add(wkVar32.e(xkVar2).q());
                                                    zxaVar32.Z1.setResellPrice(wkVar32);
                                                    sy8 sy8Var2 = zxaVar32.o3;
                                                    if (sy8Var2 != null) {
                                                        sy8Var2.run();
                                                    }
                                                    if (runnable32 != null) {
                                                        runnable32.run();
                                                    }
                                                    zxaVar32.j().Q(2131623990, 36, rf6.a0(null, null, 2131749899, zxaVar32.s1())).j();
                                                    return;
                                            }
                                        }
                                    });
                                    return;
                                } else if (jxbVar != null) {
                                    pm.h3(new Runnable() {
                                        @Override
                                        public final void run() {
                                            byte b = r4;
                                            Runnable runnable32 = runnable22;
                                            jxb jxbVar2 = jxbVar;
                                            zxa zxaVar32 = zxaVar22;
                                            switch (b) {
                                                case 0:
                                                    zxaVar32.j().f0(jxbVar2, false);
                                                    if (runnable32 != null) {
                                                        runnable32.run();
                                                        return;
                                                    }
                                                    return;
                                                default:
                                                    zxaVar32.j().f0(jxbVar2, false);
                                                    if (runnable32 != null) {
                                                        runnable32.run();
                                                        return;
                                                    }
                                                    return;
                                            }
                                        }
                                    });
                                    return;
                                } else {
                                    return;
                                }
                            default:
                                boolean z2 = tLObject instanceof g8d;
                                final zxa zxaVar3 = zxaVar2;
                                final Runnable runnable3 = runnable2;
                                if (z2) {
                                    gg7.w1(zxaVar3.a).d4((g8d) tLObject, false);
                                    final nxc nxcVar3 = nxcVar2;
                                    final wk wkVar3 = wkVar2;
                                    pm.h3(new Runnable() {
                                        @Override
                                        public final void run() {
                                            boolean z22;
                                            byte b = r5;
                                            xk xkVar = xk.a;
                                            xk xkVar2 = xk.b;
                                            Runnable runnable32 = runnable3;
                                            wk wkVar32 = wkVar3;
                                            nxc nxcVar32 = nxcVar3;
                                            zxa zxaVar32 = zxaVar3;
                                            boolean z3 = false;
                                            switch (b) {
                                                case 0:
                                                    nxcVar32.flags |= 16;
                                                    if (wkVar32.a == xkVar2) {
                                                        z3 = true;
                                                    }
                                                    nxcVar32.resale_ton_only = z3;
                                                    ArrayList<xxc> arrayList = new ArrayList<>();
                                                    nxcVar32.resell_amount = arrayList;
                                                    arrayList.add(wkVar32.e(xkVar).q());
                                                    nxcVar32.resell_amount.add(wkVar32.e(xkVar2).q());
                                                    zxaVar32.Z1.setResellPrice(wkVar32);
                                                    sy8 sy8Var = zxaVar32.o3;
                                                    if (sy8Var != null) {
                                                        sy8Var.run();
                                                    }
                                                    if (runnable32 != null) {
                                                        runnable32.run();
                                                        return;
                                                    }
                                                    return;
                                                default:
                                                    nxcVar32.flags |= 16;
                                                    if (wkVar32.a == xkVar2) {
                                                        z22 = true;
                                                    } else {
                                                        z22 = false;
                                                    }
                                                    nxcVar32.resale_ton_only = z22;
                                                    ArrayList<xxc> arrayList2 = new ArrayList<>();
                                                    nxcVar32.resell_amount = arrayList2;
                                                    arrayList2.add(wkVar32.e(xkVar).q());
                                                    nxcVar32.resell_amount.add(wkVar32.e(xkVar2).q());
                                                    zxaVar32.Z1.setResellPrice(wkVar32);
                                                    sy8 sy8Var2 = zxaVar32.o3;
                                                    if (sy8Var2 != null) {
                                                        sy8Var2.run();
                                                    }
                                                    if (runnable32 != null) {
                                                        runnable32.run();
                                                    }
                                                    zxaVar32.j().Q(2131623990, 36, rf6.a0(null, null, 2131749899, zxaVar32.s1())).j();
                                                    return;
                                            }
                                        }
                                    });
                                    return;
                                } else if (jxbVar != null) {
                                    if (jxbVar.text.startsWith("STARGIFT_RESELL_TOO_EARLY_")) {
                                        pm.h3(new nx9(zxaVar3, Long.parseLong(jxbVar.text.substring(26)), runnable3, (byte) 3));
                                        return;
                                    } else {
                                        pm.h3(new Runnable() {
                                            @Override
                                            public final void run() {
                                                byte b = r4;
                                                Runnable runnable32 = runnable3;
                                                jxb jxbVar2 = jxbVar;
                                                zxa zxaVar32 = zxaVar3;
                                                switch (b) {
                                                    case 0:
                                                        zxaVar32.j().f0(jxbVar2, false);
                                                        if (runnable32 != null) {
                                                            runnable32.run();
                                                            return;
                                                        }
                                                        return;
                                                    default:
                                                        zxaVar32.j().f0(jxbVar2, false);
                                                        if (runnable32 != null) {
                                                            runnable32.run();
                                                            return;
                                                        }
                                                        return;
                                                }
                                            }
                                        });
                                        return;
                                    }
                                } else {
                                    return;
                                }
                        }
                    }
                });
                return;
            default:
                yjf yjfVar = (yjf) obj;
                Boolean bool = (Boolean) obj2;
                zxa zxaVar3 = this.b;
                sh9 sh9Var = zxaVar3.X2;
                nxc nxcVar3 = this.c;
                if (sh9Var == null) {
                    sh9 sh9Var2 = new sh9(zxaVar3.a, nxcVar3.gift_id);
                    zxaVar3.X2 = sh9Var2;
                    sh9Var2.a();
                }
                HashSet hashSet = new HashSet();
                int i = 0;
                while (true) {
                    ywa[] ywaVarArr = zxaVar3.Z1.Q.n;
                    if (i < ywaVarArr.length) {
                        fwc fwcVar2 = ywaVarArr[i].r;
                        if (fwcVar2 != null) {
                            fwcVar = fwcVar2;
                        } else {
                            fwcVar = null;
                        }
                        if (fwcVar != null) {
                            if (fwcVar2 == null) {
                                fwcVar2 = null;
                            }
                            hashSet.add(Long.valueOf(fwcVar2.id));
                        }
                        i++;
                    } else {
                        th9 th9Var = new th9(zxaVar3.getContext(), nxcVar3.title, zxaVar3.X2);
                        th9Var.e2.addAll(hashSet);
                        th9Var.g2.O(true);
                        th9Var.f2 = bool.booleanValue();
                        th9Var.Y1.set(pm.X2(rf6.G(4 - hashSet.size(), "GiftCraftSelect", new Object[0])));
                        th9Var.c2 = new v62(yjfVar, (byte) 4);
                        th9Var.d2 = new bp1(zxaVar3, yjfVar, (byte) 2);
                        th9Var.a2 = new yua(zxaVar3, (byte) 0);
                        th9Var.b2 = new rua(zxaVar3, (byte) 1);
                        th9Var.show();
                        return;
                    }
                }
        }
    }
}
