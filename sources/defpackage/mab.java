package defpackage;

import java.util.ArrayList;
import java.util.HashSet;
import org.telegram.tgnet.ConnectionsManager;
import org.telegram.tgnet.RequestDelegate;
import org.telegram.tgnet.TLObject;
import org.telegram.tgnet.TLRPC;
import org.telegram.tgnet.tl.TL_stars;
public final class mab implements rvc {
    public final byte a;
    public final pcb b;
    public final TL_stars.TL_starGiftUnique c;

    public mab(pcb pcbVar, TL_stars.TL_starGiftUnique tL_starGiftUnique, byte b) {
        this.a = b;
        this.b = pcbVar;
        this.c = tL_starGiftUnique;
    }

    @Override
    public final void a(Object obj, Object obj2) {
        TL_stars.StarGift starGift;
        switch (this.a) {
            case 0:
                final jk jkVar = (jk) obj;
                final Runnable runnable = (Runnable) obj2;
                TL_stars.StarsAmount q = jkVar.q();
                TL_stars.updateStarGiftPrice updatestargiftprice = new TL_stars.updateStarGiftPrice();
                final pcb pcbVar = this.b;
                updatestargiftprice.stargift = pcbVar.r1();
                updatestargiftprice.resell_amount = q;
                ConnectionsManager connectionsManager = ConnectionsManager.getInstance(pcbVar.a);
                final TL_stars.TL_starGiftUnique tL_starGiftUnique = this.c;
                connectionsManager.sendRequest(updatestargiftprice, new RequestDelegate() {
                    @Override
                    public final void run(TLObject tLObject, final TLRPC.TL_error tL_error) {
                        switch (r5) {
                            case 0:
                                boolean z = tLObject instanceof TLRPC.Updates;
                                final pcb pcbVar2 = pcbVar;
                                final Runnable runnable2 = runnable;
                                if (z) {
                                    ep7.s1(pcbVar2.a).Z3((TLRPC.Updates) tLObject, false);
                                    final TL_stars.TL_starGiftUnique tL_starGiftUnique2 = tL_starGiftUnique;
                                    final jk jkVar2 = jkVar;
                                    cm.f3(new Runnable() {
                                        @Override
                                        public final void run() {
                                            boolean z2;
                                            byte b = r5;
                                            kk kkVar = kk.a;
                                            kk kkVar2 = kk.b;
                                            Runnable runnable3 = runnable2;
                                            jk jkVar3 = jkVar2;
                                            TL_stars.TL_starGiftUnique tL_starGiftUnique3 = tL_starGiftUnique2;
                                            pcb pcbVar3 = pcbVar2;
                                            boolean z3 = false;
                                            switch (b) {
                                                case 0:
                                                    tL_starGiftUnique3.flags |= 16;
                                                    if (jkVar3.a == kkVar2) {
                                                        z2 = true;
                                                    } else {
                                                        z2 = false;
                                                    }
                                                    tL_starGiftUnique3.resale_ton_only = z2;
                                                    ArrayList<TL_stars.StarsAmount> arrayList = new ArrayList<>();
                                                    tL_starGiftUnique3.resell_amount = arrayList;
                                                    arrayList.add(jkVar3.e(kkVar).q());
                                                    tL_starGiftUnique3.resell_amount.add(jkVar3.e(kkVar2).q());
                                                    pcbVar3.Z1.setResellPrice(jkVar3);
                                                    q99 q99Var = pcbVar3.m3;
                                                    if (q99Var != null) {
                                                        q99Var.run();
                                                    }
                                                    if (runnable3 != null) {
                                                        runnable3.run();
                                                    }
                                                    pcbVar3.j().Q(2131623990, 36, on6.a0(null, null, 2131749946, pcbVar3.p1())).j();
                                                    return;
                                                default:
                                                    tL_starGiftUnique3.flags |= 16;
                                                    if (jkVar3.a == kkVar2) {
                                                        z3 = true;
                                                    }
                                                    tL_starGiftUnique3.resale_ton_only = z3;
                                                    ArrayList<TL_stars.StarsAmount> arrayList2 = new ArrayList<>();
                                                    tL_starGiftUnique3.resell_amount = arrayList2;
                                                    arrayList2.add(jkVar3.e(kkVar).q());
                                                    tL_starGiftUnique3.resell_amount.add(jkVar3.e(kkVar2).q());
                                                    pcbVar3.Z1.setResellPrice(jkVar3);
                                                    q99 q99Var2 = pcbVar3.m3;
                                                    if (q99Var2 != null) {
                                                        q99Var2.run();
                                                    }
                                                    if (runnable3 != null) {
                                                        runnable3.run();
                                                        return;
                                                    }
                                                    return;
                                            }
                                        }
                                    });
                                    return;
                                } else if (tL_error != null) {
                                    if (tL_error.text.startsWith("STARGIFT_RESELL_TOO_EARLY_")) {
                                        cm.f3(new exa(pcbVar2, Long.parseLong(tL_error.text.substring(26)), runnable2, (byte) 2));
                                        return;
                                    } else {
                                        cm.f3(new Runnable() {
                                            @Override
                                            public final void run() {
                                                byte b = r4;
                                                Runnable runnable3 = runnable2;
                                                TLRPC.TL_error tL_error2 = tL_error;
                                                pcb pcbVar3 = pcbVar2;
                                                switch (b) {
                                                    case 0:
                                                        pcbVar3.j().g0(tL_error2, false);
                                                        if (runnable3 != null) {
                                                            runnable3.run();
                                                            return;
                                                        }
                                                        return;
                                                    default:
                                                        pcbVar3.j().g0(tL_error2, false);
                                                        if (runnable3 != null) {
                                                            runnable3.run();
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
                            default:
                                boolean z2 = tLObject instanceof TLRPC.Updates;
                                final pcb pcbVar3 = pcbVar;
                                final Runnable runnable3 = runnable;
                                if (z2) {
                                    ep7.s1(pcbVar3.a).Z3((TLRPC.Updates) tLObject, false);
                                    final TL_stars.TL_starGiftUnique tL_starGiftUnique3 = tL_starGiftUnique;
                                    final jk jkVar3 = jkVar;
                                    cm.f3(new Runnable() {
                                        @Override
                                        public final void run() {
                                            boolean z22;
                                            byte b = r5;
                                            kk kkVar = kk.a;
                                            kk kkVar2 = kk.b;
                                            Runnable runnable32 = runnable3;
                                            jk jkVar32 = jkVar3;
                                            TL_stars.TL_starGiftUnique tL_starGiftUnique32 = tL_starGiftUnique3;
                                            pcb pcbVar32 = pcbVar3;
                                            boolean z3 = false;
                                            switch (b) {
                                                case 0:
                                                    tL_starGiftUnique32.flags |= 16;
                                                    if (jkVar32.a == kkVar2) {
                                                        z22 = true;
                                                    } else {
                                                        z22 = false;
                                                    }
                                                    tL_starGiftUnique32.resale_ton_only = z22;
                                                    ArrayList<TL_stars.StarsAmount> arrayList = new ArrayList<>();
                                                    tL_starGiftUnique32.resell_amount = arrayList;
                                                    arrayList.add(jkVar32.e(kkVar).q());
                                                    tL_starGiftUnique32.resell_amount.add(jkVar32.e(kkVar2).q());
                                                    pcbVar32.Z1.setResellPrice(jkVar32);
                                                    q99 q99Var = pcbVar32.m3;
                                                    if (q99Var != null) {
                                                        q99Var.run();
                                                    }
                                                    if (runnable32 != null) {
                                                        runnable32.run();
                                                    }
                                                    pcbVar32.j().Q(2131623990, 36, on6.a0(null, null, 2131749946, pcbVar32.p1())).j();
                                                    return;
                                                default:
                                                    tL_starGiftUnique32.flags |= 16;
                                                    if (jkVar32.a == kkVar2) {
                                                        z3 = true;
                                                    }
                                                    tL_starGiftUnique32.resale_ton_only = z3;
                                                    ArrayList<TL_stars.StarsAmount> arrayList2 = new ArrayList<>();
                                                    tL_starGiftUnique32.resell_amount = arrayList2;
                                                    arrayList2.add(jkVar32.e(kkVar).q());
                                                    tL_starGiftUnique32.resell_amount.add(jkVar32.e(kkVar2).q());
                                                    pcbVar32.Z1.setResellPrice(jkVar32);
                                                    q99 q99Var2 = pcbVar32.m3;
                                                    if (q99Var2 != null) {
                                                        q99Var2.run();
                                                    }
                                                    if (runnable32 != null) {
                                                        runnable32.run();
                                                        return;
                                                    }
                                                    return;
                                            }
                                        }
                                    });
                                    return;
                                } else if (tL_error != null) {
                                    cm.f3(new Runnable() {
                                        @Override
                                        public final void run() {
                                            byte b = r4;
                                            Runnable runnable32 = runnable3;
                                            TLRPC.TL_error tL_error2 = tL_error;
                                            pcb pcbVar32 = pcbVar3;
                                            switch (b) {
                                                case 0:
                                                    pcbVar32.j().g0(tL_error2, false);
                                                    if (runnable32 != null) {
                                                        runnable32.run();
                                                        return;
                                                    }
                                                    return;
                                                default:
                                                    pcbVar32.j().g0(tL_error2, false);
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
                        }
                    }
                });
                return;
            case 1:
                yvc yvcVar = (yvc) obj;
                Boolean bool = (Boolean) obj2;
                pcb pcbVar2 = this.b;
                gt9 gt9Var = pcbVar2.V2;
                TL_stars.TL_starGiftUnique tL_starGiftUnique2 = this.c;
                if (gt9Var == null) {
                    gt9 gt9Var2 = new gt9(pcbVar2.a, tL_starGiftUnique2.gift_id);
                    pcbVar2.V2 = gt9Var2;
                    gt9Var2.a();
                }
                HashSet hashSet = new HashSet();
                int i = 0;
                while (true) {
                    mbb[] mbbVarArr = pcbVar2.Z1.Q.n;
                    if (i < mbbVarArr.length) {
                        TL_stars.StarGift starGift2 = mbbVarArr[i].r;
                        if (starGift2 != null) {
                            starGift = starGift2;
                        } else {
                            starGift = null;
                        }
                        if (starGift != null) {
                            if (starGift2 == null) {
                                starGift2 = null;
                            }
                            hashSet.add(Long.valueOf(starGift2.id));
                        }
                        i++;
                    } else {
                        ht9 ht9Var = new ht9(pcbVar2.getContext(), tL_starGiftUnique2.title, pcbVar2.V2);
                        ht9Var.e2.addAll(hashSet);
                        ht9Var.g2.O(true);
                        ht9Var.f2 = bool.booleanValue();
                        ht9Var.Y1.set(cm.V2(on6.G(4 - hashSet.size(), "GiftCraftSelect", new Object[0])));
                        ht9Var.c2 = new j92(yvcVar, (byte) 4);
                        ht9Var.d2 = new kq1(pcbVar2, yvcVar, (byte) 2);
                        ht9Var.a2 = new h9b(pcbVar2, (byte) 0);
                        ht9Var.b2 = new u8b(pcbVar2, (byte) 6);
                        ht9Var.show();
                        return;
                    }
                }
            default:
                final jk jkVar2 = (jk) obj;
                final Runnable runnable2 = (Runnable) obj2;
                TL_stars.StarsAmount q2 = jkVar2.q();
                TL_stars.updateStarGiftPrice updatestargiftprice2 = new TL_stars.updateStarGiftPrice();
                final pcb pcbVar3 = this.b;
                updatestargiftprice2.stargift = pcbVar3.r1();
                updatestargiftprice2.resell_amount = q2;
                ConnectionsManager connectionsManager2 = ConnectionsManager.getInstance(pcbVar3.a);
                final TL_stars.TL_starGiftUnique tL_starGiftUnique3 = this.c;
                connectionsManager2.sendRequest(updatestargiftprice2, new RequestDelegate() {
                    @Override
                    public final void run(TLObject tLObject, final TLRPC.TL_error tL_error) {
                        switch (r5) {
                            case 0:
                                boolean z = tLObject instanceof TLRPC.Updates;
                                final pcb pcbVar22 = pcbVar3;
                                final Runnable runnable22 = runnable2;
                                if (z) {
                                    ep7.s1(pcbVar22.a).Z3((TLRPC.Updates) tLObject, false);
                                    final TL_stars.TL_starGiftUnique tL_starGiftUnique22 = tL_starGiftUnique3;
                                    final jk jkVar22 = jkVar2;
                                    cm.f3(new Runnable() {
                                        @Override
                                        public final void run() {
                                            boolean z22;
                                            byte b = r5;
                                            kk kkVar = kk.a;
                                            kk kkVar2 = kk.b;
                                            Runnable runnable32 = runnable22;
                                            jk jkVar32 = jkVar22;
                                            TL_stars.TL_starGiftUnique tL_starGiftUnique32 = tL_starGiftUnique22;
                                            pcb pcbVar32 = pcbVar22;
                                            boolean z3 = false;
                                            switch (b) {
                                                case 0:
                                                    tL_starGiftUnique32.flags |= 16;
                                                    if (jkVar32.a == kkVar2) {
                                                        z22 = true;
                                                    } else {
                                                        z22 = false;
                                                    }
                                                    tL_starGiftUnique32.resale_ton_only = z22;
                                                    ArrayList<TL_stars.StarsAmount> arrayList = new ArrayList<>();
                                                    tL_starGiftUnique32.resell_amount = arrayList;
                                                    arrayList.add(jkVar32.e(kkVar).q());
                                                    tL_starGiftUnique32.resell_amount.add(jkVar32.e(kkVar2).q());
                                                    pcbVar32.Z1.setResellPrice(jkVar32);
                                                    q99 q99Var = pcbVar32.m3;
                                                    if (q99Var != null) {
                                                        q99Var.run();
                                                    }
                                                    if (runnable32 != null) {
                                                        runnable32.run();
                                                    }
                                                    pcbVar32.j().Q(2131623990, 36, on6.a0(null, null, 2131749946, pcbVar32.p1())).j();
                                                    return;
                                                default:
                                                    tL_starGiftUnique32.flags |= 16;
                                                    if (jkVar32.a == kkVar2) {
                                                        z3 = true;
                                                    }
                                                    tL_starGiftUnique32.resale_ton_only = z3;
                                                    ArrayList<TL_stars.StarsAmount> arrayList2 = new ArrayList<>();
                                                    tL_starGiftUnique32.resell_amount = arrayList2;
                                                    arrayList2.add(jkVar32.e(kkVar).q());
                                                    tL_starGiftUnique32.resell_amount.add(jkVar32.e(kkVar2).q());
                                                    pcbVar32.Z1.setResellPrice(jkVar32);
                                                    q99 q99Var2 = pcbVar32.m3;
                                                    if (q99Var2 != null) {
                                                        q99Var2.run();
                                                    }
                                                    if (runnable32 != null) {
                                                        runnable32.run();
                                                        return;
                                                    }
                                                    return;
                                            }
                                        }
                                    });
                                    return;
                                } else if (tL_error != null) {
                                    if (tL_error.text.startsWith("STARGIFT_RESELL_TOO_EARLY_")) {
                                        cm.f3(new exa(pcbVar22, Long.parseLong(tL_error.text.substring(26)), runnable22, (byte) 2));
                                        return;
                                    } else {
                                        cm.f3(new Runnable() {
                                            @Override
                                            public final void run() {
                                                byte b = r4;
                                                Runnable runnable32 = runnable22;
                                                TLRPC.TL_error tL_error2 = tL_error;
                                                pcb pcbVar32 = pcbVar22;
                                                switch (b) {
                                                    case 0:
                                                        pcbVar32.j().g0(tL_error2, false);
                                                        if (runnable32 != null) {
                                                            runnable32.run();
                                                            return;
                                                        }
                                                        return;
                                                    default:
                                                        pcbVar32.j().g0(tL_error2, false);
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
                            default:
                                boolean z2 = tLObject instanceof TLRPC.Updates;
                                final pcb pcbVar32 = pcbVar3;
                                final Runnable runnable3 = runnable2;
                                if (z2) {
                                    ep7.s1(pcbVar32.a).Z3((TLRPC.Updates) tLObject, false);
                                    final TL_stars.TL_starGiftUnique tL_starGiftUnique32 = tL_starGiftUnique3;
                                    final jk jkVar3 = jkVar2;
                                    cm.f3(new Runnable() {
                                        @Override
                                        public final void run() {
                                            boolean z22;
                                            byte b = r5;
                                            kk kkVar = kk.a;
                                            kk kkVar2 = kk.b;
                                            Runnable runnable32 = runnable3;
                                            jk jkVar32 = jkVar3;
                                            TL_stars.TL_starGiftUnique tL_starGiftUnique322 = tL_starGiftUnique32;
                                            pcb pcbVar322 = pcbVar32;
                                            boolean z3 = false;
                                            switch (b) {
                                                case 0:
                                                    tL_starGiftUnique322.flags |= 16;
                                                    if (jkVar32.a == kkVar2) {
                                                        z22 = true;
                                                    } else {
                                                        z22 = false;
                                                    }
                                                    tL_starGiftUnique322.resale_ton_only = z22;
                                                    ArrayList<TL_stars.StarsAmount> arrayList = new ArrayList<>();
                                                    tL_starGiftUnique322.resell_amount = arrayList;
                                                    arrayList.add(jkVar32.e(kkVar).q());
                                                    tL_starGiftUnique322.resell_amount.add(jkVar32.e(kkVar2).q());
                                                    pcbVar322.Z1.setResellPrice(jkVar32);
                                                    q99 q99Var = pcbVar322.m3;
                                                    if (q99Var != null) {
                                                        q99Var.run();
                                                    }
                                                    if (runnable32 != null) {
                                                        runnable32.run();
                                                    }
                                                    pcbVar322.j().Q(2131623990, 36, on6.a0(null, null, 2131749946, pcbVar322.p1())).j();
                                                    return;
                                                default:
                                                    tL_starGiftUnique322.flags |= 16;
                                                    if (jkVar32.a == kkVar2) {
                                                        z3 = true;
                                                    }
                                                    tL_starGiftUnique322.resale_ton_only = z3;
                                                    ArrayList<TL_stars.StarsAmount> arrayList2 = new ArrayList<>();
                                                    tL_starGiftUnique322.resell_amount = arrayList2;
                                                    arrayList2.add(jkVar32.e(kkVar).q());
                                                    tL_starGiftUnique322.resell_amount.add(jkVar32.e(kkVar2).q());
                                                    pcbVar322.Z1.setResellPrice(jkVar32);
                                                    q99 q99Var2 = pcbVar322.m3;
                                                    if (q99Var2 != null) {
                                                        q99Var2.run();
                                                    }
                                                    if (runnable32 != null) {
                                                        runnable32.run();
                                                        return;
                                                    }
                                                    return;
                                            }
                                        }
                                    });
                                    return;
                                } else if (tL_error != null) {
                                    cm.f3(new Runnable() {
                                        @Override
                                        public final void run() {
                                            byte b = r4;
                                            Runnable runnable32 = runnable3;
                                            TLRPC.TL_error tL_error2 = tL_error;
                                            pcb pcbVar322 = pcbVar32;
                                            switch (b) {
                                                case 0:
                                                    pcbVar322.j().g0(tL_error2, false);
                                                    if (runnable32 != null) {
                                                        runnable32.run();
                                                        return;
                                                    }
                                                    return;
                                                default:
                                                    pcbVar322.j().g0(tL_error2, false);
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
                        }
                    }
                });
                return;
        }
    }
}
