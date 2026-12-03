package defpackage;

import java.util.ArrayList;
import java.util.HashSet;
import org.telegram.tgnet.ConnectionsManager;
import org.telegram.tgnet.RequestDelegate;
import org.telegram.tgnet.TLObject;
import org.telegram.tgnet.TLRPC;
import org.telegram.tgnet.tl.TL_stars;
public final class oya implements jic {
    public final byte a;
    public final q0b b;
    public final TL_stars.TL_starGiftUnique c;

    public oya(q0b q0bVar, TL_stars.TL_starGiftUnique tL_starGiftUnique, byte b) {
        this.a = b;
        this.b = q0bVar;
        this.c = tL_starGiftUnique;
    }

    @Override
    public final void a(Object obj, Object obj2) {
        TL_stars.StarGift starGift;
        switch (this.a) {
            case 0:
                final wj wjVar = (wj) obj;
                final Runnable runnable = (Runnable) obj2;
                TL_stars.StarsAmount q = wjVar.q();
                TL_stars.updateStarGiftPrice updatestargiftprice = new TL_stars.updateStarGiftPrice();
                final q0b q0bVar = this.b;
                updatestargiftprice.stargift = q0bVar.p1();
                updatestargiftprice.resell_amount = q;
                ConnectionsManager connectionsManager = ConnectionsManager.getInstance(q0bVar.a);
                final TL_stars.TL_starGiftUnique tL_starGiftUnique = this.c;
                connectionsManager.sendRequest(updatestargiftprice, new RequestDelegate() {
                    @Override
                    public final void run(TLObject tLObject, final TLRPC.TL_error tL_error) {
                        switch (r5) {
                            case 0:
                                boolean z = tLObject instanceof TLRPC.Updates;
                                final q0b q0bVar2 = q0bVar;
                                final Runnable runnable2 = runnable;
                                if (z) {
                                    ah7.s1(q0bVar2.a).Z3((TLRPC.Updates) tLObject, false);
                                    final TL_stars.TL_starGiftUnique tL_starGiftUnique2 = tL_starGiftUnique;
                                    final wj wjVar2 = wjVar;
                                    pl.e3(new Runnable() {
                                        @Override
                                        public final void run() {
                                            boolean z2;
                                            byte b = r5;
                                            xj xjVar = xj.a;
                                            xj xjVar2 = xj.b;
                                            Runnable runnable3 = runnable2;
                                            wj wjVar3 = wjVar2;
                                            TL_stars.TL_starGiftUnique tL_starGiftUnique3 = tL_starGiftUnique2;
                                            q0b q0bVar3 = q0bVar2;
                                            boolean z3 = false;
                                            switch (b) {
                                                case 0:
                                                    tL_starGiftUnique3.flags |= 16;
                                                    if (wjVar3.a == xjVar2) {
                                                        z2 = true;
                                                    } else {
                                                        z2 = false;
                                                    }
                                                    tL_starGiftUnique3.resale_ton_only = z2;
                                                    ArrayList<TL_stars.StarsAmount> arrayList = new ArrayList<>();
                                                    tL_starGiftUnique3.resell_amount = arrayList;
                                                    arrayList.add(wjVar3.e(xjVar).q());
                                                    tL_starGiftUnique3.resell_amount.add(wjVar3.e(xjVar2).q());
                                                    q0bVar3.W1.setResellPrice(wjVar3);
                                                    bz8 bz8Var = q0bVar3.e3;
                                                    if (bz8Var != null) {
                                                        bz8Var.run();
                                                    }
                                                    if (runnable3 != null) {
                                                        runnable3.run();
                                                    }
                                                    q0bVar3.j().Q(2131623990, 36, qf6.a0(null, null, 2131749972, q0bVar3.n1())).j();
                                                    return;
                                                default:
                                                    tL_starGiftUnique3.flags |= 16;
                                                    if (wjVar3.a == xjVar2) {
                                                        z3 = true;
                                                    }
                                                    tL_starGiftUnique3.resale_ton_only = z3;
                                                    ArrayList<TL_stars.StarsAmount> arrayList2 = new ArrayList<>();
                                                    tL_starGiftUnique3.resell_amount = arrayList2;
                                                    arrayList2.add(wjVar3.e(xjVar).q());
                                                    tL_starGiftUnique3.resell_amount.add(wjVar3.e(xjVar2).q());
                                                    q0bVar3.W1.setResellPrice(wjVar3);
                                                    bz8 bz8Var2 = q0bVar3.e3;
                                                    if (bz8Var2 != null) {
                                                        bz8Var2.run();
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
                                        pl.e3(new au6(q0bVar2, Long.parseLong(tL_error.text.substring(26)), runnable2, (byte) 26));
                                        return;
                                    } else {
                                        pl.e3(new Runnable() {
                                            @Override
                                            public final void run() {
                                                byte b = r4;
                                                Runnable runnable3 = runnable2;
                                                TLRPC.TL_error tL_error2 = tL_error;
                                                q0b q0bVar3 = q0bVar2;
                                                switch (b) {
                                                    case 0:
                                                        q0bVar3.j().g0(tL_error2, false);
                                                        if (runnable3 != null) {
                                                            runnable3.run();
                                                            return;
                                                        }
                                                        return;
                                                    default:
                                                        q0bVar3.j().g0(tL_error2, false);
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
                                final q0b q0bVar3 = q0bVar;
                                final Runnable runnable3 = runnable;
                                if (z2) {
                                    ah7.s1(q0bVar3.a).Z3((TLRPC.Updates) tLObject, false);
                                    final TL_stars.TL_starGiftUnique tL_starGiftUnique3 = tL_starGiftUnique;
                                    final wj wjVar3 = wjVar;
                                    pl.e3(new Runnable() {
                                        @Override
                                        public final void run() {
                                            boolean z22;
                                            byte b = r5;
                                            xj xjVar = xj.a;
                                            xj xjVar2 = xj.b;
                                            Runnable runnable32 = runnable3;
                                            wj wjVar32 = wjVar3;
                                            TL_stars.TL_starGiftUnique tL_starGiftUnique32 = tL_starGiftUnique3;
                                            q0b q0bVar32 = q0bVar3;
                                            boolean z3 = false;
                                            switch (b) {
                                                case 0:
                                                    tL_starGiftUnique32.flags |= 16;
                                                    if (wjVar32.a == xjVar2) {
                                                        z22 = true;
                                                    } else {
                                                        z22 = false;
                                                    }
                                                    tL_starGiftUnique32.resale_ton_only = z22;
                                                    ArrayList<TL_stars.StarsAmount> arrayList = new ArrayList<>();
                                                    tL_starGiftUnique32.resell_amount = arrayList;
                                                    arrayList.add(wjVar32.e(xjVar).q());
                                                    tL_starGiftUnique32.resell_amount.add(wjVar32.e(xjVar2).q());
                                                    q0bVar32.W1.setResellPrice(wjVar32);
                                                    bz8 bz8Var = q0bVar32.e3;
                                                    if (bz8Var != null) {
                                                        bz8Var.run();
                                                    }
                                                    if (runnable32 != null) {
                                                        runnable32.run();
                                                    }
                                                    q0bVar32.j().Q(2131623990, 36, qf6.a0(null, null, 2131749972, q0bVar32.n1())).j();
                                                    return;
                                                default:
                                                    tL_starGiftUnique32.flags |= 16;
                                                    if (wjVar32.a == xjVar2) {
                                                        z3 = true;
                                                    }
                                                    tL_starGiftUnique32.resale_ton_only = z3;
                                                    ArrayList<TL_stars.StarsAmount> arrayList2 = new ArrayList<>();
                                                    tL_starGiftUnique32.resell_amount = arrayList2;
                                                    arrayList2.add(wjVar32.e(xjVar).q());
                                                    tL_starGiftUnique32.resell_amount.add(wjVar32.e(xjVar2).q());
                                                    q0bVar32.W1.setResellPrice(wjVar32);
                                                    bz8 bz8Var2 = q0bVar32.e3;
                                                    if (bz8Var2 != null) {
                                                        bz8Var2.run();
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
                                    pl.e3(new Runnable() {
                                        @Override
                                        public final void run() {
                                            byte b = r4;
                                            Runnable runnable32 = runnable3;
                                            TLRPC.TL_error tL_error2 = tL_error;
                                            q0b q0bVar32 = q0bVar3;
                                            switch (b) {
                                                case 0:
                                                    q0bVar32.j().g0(tL_error2, false);
                                                    if (runnable32 != null) {
                                                        runnable32.run();
                                                        return;
                                                    }
                                                    return;
                                                default:
                                                    q0bVar32.j().g0(tL_error2, false);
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
                qic qicVar = (qic) obj;
                Boolean bool = (Boolean) obj2;
                q0b q0bVar2 = this.b;
                wi9 wi9Var = q0bVar2.N2;
                TL_stars.TL_starGiftUnique tL_starGiftUnique2 = this.c;
                if (wi9Var == null) {
                    wi9 wi9Var2 = new wi9(q0bVar2.a, tL_starGiftUnique2.gift_id);
                    q0bVar2.N2 = wi9Var2;
                    wi9Var2.a();
                }
                HashSet hashSet = new HashSet();
                int i = 0;
                while (true) {
                    nza[] nzaVarArr = q0bVar2.W1.N.n;
                    if (i < nzaVarArr.length) {
                        TL_stars.StarGift starGift2 = nzaVarArr[i].h;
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
                        xi9 xi9Var = new xi9(q0bVar2.getContext(), tL_starGiftUnique2.title, q0bVar2.N2);
                        xi9Var.X1.addAll(hashSet);
                        xi9Var.Z1.O(true);
                        xi9Var.Y1 = bool.booleanValue();
                        xi9Var.V1.set(pl.U2(qf6.G(4 - hashSet.size(), "GiftCraftSelect", new Object[0])));
                        xi9Var.W1 = new b82(qicVar, (byte) 4);
                        xi9Var.show();
                        return;
                    }
                }
            default:
                final wj wjVar2 = (wj) obj;
                final Runnable runnable2 = (Runnable) obj2;
                TL_stars.StarsAmount q2 = wjVar2.q();
                TL_stars.updateStarGiftPrice updatestargiftprice2 = new TL_stars.updateStarGiftPrice();
                final q0b q0bVar3 = this.b;
                updatestargiftprice2.stargift = q0bVar3.p1();
                updatestargiftprice2.resell_amount = q2;
                ConnectionsManager connectionsManager2 = ConnectionsManager.getInstance(q0bVar3.a);
                final TL_stars.TL_starGiftUnique tL_starGiftUnique3 = this.c;
                connectionsManager2.sendRequest(updatestargiftprice2, new RequestDelegate() {
                    @Override
                    public final void run(TLObject tLObject, final TLRPC.TL_error tL_error) {
                        switch (r5) {
                            case 0:
                                boolean z = tLObject instanceof TLRPC.Updates;
                                final q0b q0bVar22 = q0bVar3;
                                final Runnable runnable22 = runnable2;
                                if (z) {
                                    ah7.s1(q0bVar22.a).Z3((TLRPC.Updates) tLObject, false);
                                    final TL_stars.TL_starGiftUnique tL_starGiftUnique22 = tL_starGiftUnique3;
                                    final wj wjVar22 = wjVar2;
                                    pl.e3(new Runnable() {
                                        @Override
                                        public final void run() {
                                            boolean z22;
                                            byte b = r5;
                                            xj xjVar = xj.a;
                                            xj xjVar2 = xj.b;
                                            Runnable runnable32 = runnable22;
                                            wj wjVar32 = wjVar22;
                                            TL_stars.TL_starGiftUnique tL_starGiftUnique32 = tL_starGiftUnique22;
                                            q0b q0bVar32 = q0bVar22;
                                            boolean z3 = false;
                                            switch (b) {
                                                case 0:
                                                    tL_starGiftUnique32.flags |= 16;
                                                    if (wjVar32.a == xjVar2) {
                                                        z22 = true;
                                                    } else {
                                                        z22 = false;
                                                    }
                                                    tL_starGiftUnique32.resale_ton_only = z22;
                                                    ArrayList<TL_stars.StarsAmount> arrayList = new ArrayList<>();
                                                    tL_starGiftUnique32.resell_amount = arrayList;
                                                    arrayList.add(wjVar32.e(xjVar).q());
                                                    tL_starGiftUnique32.resell_amount.add(wjVar32.e(xjVar2).q());
                                                    q0bVar32.W1.setResellPrice(wjVar32);
                                                    bz8 bz8Var = q0bVar32.e3;
                                                    if (bz8Var != null) {
                                                        bz8Var.run();
                                                    }
                                                    if (runnable32 != null) {
                                                        runnable32.run();
                                                    }
                                                    q0bVar32.j().Q(2131623990, 36, qf6.a0(null, null, 2131749972, q0bVar32.n1())).j();
                                                    return;
                                                default:
                                                    tL_starGiftUnique32.flags |= 16;
                                                    if (wjVar32.a == xjVar2) {
                                                        z3 = true;
                                                    }
                                                    tL_starGiftUnique32.resale_ton_only = z3;
                                                    ArrayList<TL_stars.StarsAmount> arrayList2 = new ArrayList<>();
                                                    tL_starGiftUnique32.resell_amount = arrayList2;
                                                    arrayList2.add(wjVar32.e(xjVar).q());
                                                    tL_starGiftUnique32.resell_amount.add(wjVar32.e(xjVar2).q());
                                                    q0bVar32.W1.setResellPrice(wjVar32);
                                                    bz8 bz8Var2 = q0bVar32.e3;
                                                    if (bz8Var2 != null) {
                                                        bz8Var2.run();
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
                                        pl.e3(new au6(q0bVar22, Long.parseLong(tL_error.text.substring(26)), runnable22, (byte) 26));
                                        return;
                                    } else {
                                        pl.e3(new Runnable() {
                                            @Override
                                            public final void run() {
                                                byte b = r4;
                                                Runnable runnable32 = runnable22;
                                                TLRPC.TL_error tL_error2 = tL_error;
                                                q0b q0bVar32 = q0bVar22;
                                                switch (b) {
                                                    case 0:
                                                        q0bVar32.j().g0(tL_error2, false);
                                                        if (runnable32 != null) {
                                                            runnable32.run();
                                                            return;
                                                        }
                                                        return;
                                                    default:
                                                        q0bVar32.j().g0(tL_error2, false);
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
                                final q0b q0bVar32 = q0bVar3;
                                final Runnable runnable3 = runnable2;
                                if (z2) {
                                    ah7.s1(q0bVar32.a).Z3((TLRPC.Updates) tLObject, false);
                                    final TL_stars.TL_starGiftUnique tL_starGiftUnique32 = tL_starGiftUnique3;
                                    final wj wjVar3 = wjVar2;
                                    pl.e3(new Runnable() {
                                        @Override
                                        public final void run() {
                                            boolean z22;
                                            byte b = r5;
                                            xj xjVar = xj.a;
                                            xj xjVar2 = xj.b;
                                            Runnable runnable32 = runnable3;
                                            wj wjVar32 = wjVar3;
                                            TL_stars.TL_starGiftUnique tL_starGiftUnique322 = tL_starGiftUnique32;
                                            q0b q0bVar322 = q0bVar32;
                                            boolean z3 = false;
                                            switch (b) {
                                                case 0:
                                                    tL_starGiftUnique322.flags |= 16;
                                                    if (wjVar32.a == xjVar2) {
                                                        z22 = true;
                                                    } else {
                                                        z22 = false;
                                                    }
                                                    tL_starGiftUnique322.resale_ton_only = z22;
                                                    ArrayList<TL_stars.StarsAmount> arrayList = new ArrayList<>();
                                                    tL_starGiftUnique322.resell_amount = arrayList;
                                                    arrayList.add(wjVar32.e(xjVar).q());
                                                    tL_starGiftUnique322.resell_amount.add(wjVar32.e(xjVar2).q());
                                                    q0bVar322.W1.setResellPrice(wjVar32);
                                                    bz8 bz8Var = q0bVar322.e3;
                                                    if (bz8Var != null) {
                                                        bz8Var.run();
                                                    }
                                                    if (runnable32 != null) {
                                                        runnable32.run();
                                                    }
                                                    q0bVar322.j().Q(2131623990, 36, qf6.a0(null, null, 2131749972, q0bVar322.n1())).j();
                                                    return;
                                                default:
                                                    tL_starGiftUnique322.flags |= 16;
                                                    if (wjVar32.a == xjVar2) {
                                                        z3 = true;
                                                    }
                                                    tL_starGiftUnique322.resale_ton_only = z3;
                                                    ArrayList<TL_stars.StarsAmount> arrayList2 = new ArrayList<>();
                                                    tL_starGiftUnique322.resell_amount = arrayList2;
                                                    arrayList2.add(wjVar32.e(xjVar).q());
                                                    tL_starGiftUnique322.resell_amount.add(wjVar32.e(xjVar2).q());
                                                    q0bVar322.W1.setResellPrice(wjVar32);
                                                    bz8 bz8Var2 = q0bVar322.e3;
                                                    if (bz8Var2 != null) {
                                                        bz8Var2.run();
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
                                    pl.e3(new Runnable() {
                                        @Override
                                        public final void run() {
                                            byte b = r4;
                                            Runnable runnable32 = runnable3;
                                            TLRPC.TL_error tL_error2 = tL_error;
                                            q0b q0bVar322 = q0bVar32;
                                            switch (b) {
                                                case 0:
                                                    q0bVar322.j().g0(tL_error2, false);
                                                    if (runnable32 != null) {
                                                        runnable32.run();
                                                        return;
                                                    }
                                                    return;
                                                default:
                                                    q0bVar322.j().g0(tL_error2, false);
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
