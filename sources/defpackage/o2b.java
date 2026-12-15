package defpackage;

import java.util.ArrayList;
import java.util.HashSet;
import org.telegram.tgnet.ConnectionsManager;
import org.telegram.tgnet.RequestDelegate;
import org.telegram.tgnet.TLObject;
import org.telegram.tgnet.TLRPC;
import org.telegram.tgnet.tl.TL_stars;
public final class o2b implements smc {
    public final byte a;
    public final t4b b;
    public final TL_stars.TL_starGiftUnique c;

    public o2b(t4b t4bVar, TL_stars.TL_starGiftUnique tL_starGiftUnique, byte b) {
        this.a = b;
        this.b = t4bVar;
        this.c = tL_starGiftUnique;
    }

    @Override
    public final void a(Object obj, Object obj2) {
        TL_stars.StarGift starGift;
        switch (this.a) {
            case 0:
                final ik ikVar = (ik) obj;
                final Runnable runnable = (Runnable) obj2;
                TL_stars.StarsAmount q = ikVar.q();
                TL_stars.updateStarGiftPrice updatestargiftprice = new TL_stars.updateStarGiftPrice();
                final t4b t4bVar = this.b;
                updatestargiftprice.stargift = t4bVar.q1();
                updatestargiftprice.resell_amount = q;
                ConnectionsManager connectionsManager = ConnectionsManager.getInstance(t4bVar.a);
                final TL_stars.TL_starGiftUnique tL_starGiftUnique = this.c;
                connectionsManager.sendRequest(updatestargiftprice, new RequestDelegate() {
                    @Override
                    public final void run(TLObject tLObject, final TLRPC.TL_error tL_error) {
                        switch (r5) {
                            case 0:
                                boolean z = tLObject instanceof TLRPC.Updates;
                                final t4b t4bVar2 = t4bVar;
                                final Runnable runnable2 = runnable;
                                if (z) {
                                    mj7.s1(t4bVar2.a).Z3((TLRPC.Updates) tLObject, false);
                                    final TL_stars.TL_starGiftUnique tL_starGiftUnique2 = tL_starGiftUnique;
                                    final ik ikVar2 = ikVar;
                                    bm.f3(new Runnable() {
                                        @Override
                                        public final void run() {
                                            boolean z2;
                                            byte b = r5;
                                            jk jkVar = jk.a;
                                            jk jkVar2 = jk.b;
                                            Runnable runnable3 = runnable2;
                                            ik ikVar3 = ikVar2;
                                            TL_stars.TL_starGiftUnique tL_starGiftUnique3 = tL_starGiftUnique2;
                                            t4b t4bVar3 = t4bVar2;
                                            boolean z3 = false;
                                            switch (b) {
                                                case 0:
                                                    tL_starGiftUnique3.flags |= 16;
                                                    if (ikVar3.a == jkVar2) {
                                                        z2 = true;
                                                    } else {
                                                        z2 = false;
                                                    }
                                                    tL_starGiftUnique3.resale_ton_only = z2;
                                                    ArrayList<TL_stars.StarsAmount> arrayList = new ArrayList<>();
                                                    tL_starGiftUnique3.resell_amount = arrayList;
                                                    arrayList.add(ikVar3.e(jkVar).q());
                                                    tL_starGiftUnique3.resell_amount.add(ikVar3.e(jkVar2).q());
                                                    t4bVar3.W1.setResellPrice(ikVar3);
                                                    w29 w29Var = t4bVar3.i3;
                                                    if (w29Var != null) {
                                                        w29Var.run();
                                                    }
                                                    if (runnable3 != null) {
                                                        runnable3.run();
                                                    }
                                                    t4bVar3.j().Q(2131623990, 36, ii6.a0(null, null, 2131749970, t4bVar3.o1())).j();
                                                    return;
                                                default:
                                                    tL_starGiftUnique3.flags |= 16;
                                                    if (ikVar3.a == jkVar2) {
                                                        z3 = true;
                                                    }
                                                    tL_starGiftUnique3.resale_ton_only = z3;
                                                    ArrayList<TL_stars.StarsAmount> arrayList2 = new ArrayList<>();
                                                    tL_starGiftUnique3.resell_amount = arrayList2;
                                                    arrayList2.add(ikVar3.e(jkVar).q());
                                                    tL_starGiftUnique3.resell_amount.add(ikVar3.e(jkVar2).q());
                                                    t4bVar3.W1.setResellPrice(ikVar3);
                                                    w29 w29Var2 = t4bVar3.i3;
                                                    if (w29Var2 != null) {
                                                        w29Var2.run();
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
                                        bm.f3(new iw6(t4bVar2, Long.parseLong(tL_error.text.substring(26)), runnable2, (byte) 27));
                                        return;
                                    } else {
                                        bm.f3(new Runnable() {
                                            @Override
                                            public final void run() {
                                                byte b = r4;
                                                Runnable runnable3 = runnable2;
                                                TLRPC.TL_error tL_error2 = tL_error;
                                                t4b t4bVar3 = t4bVar2;
                                                switch (b) {
                                                    case 0:
                                                        t4bVar3.j().g0(tL_error2, false);
                                                        if (runnable3 != null) {
                                                            runnable3.run();
                                                            return;
                                                        }
                                                        return;
                                                    default:
                                                        t4bVar3.j().g0(tL_error2, false);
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
                                final t4b t4bVar3 = t4bVar;
                                final Runnable runnable3 = runnable;
                                if (z2) {
                                    mj7.s1(t4bVar3.a).Z3((TLRPC.Updates) tLObject, false);
                                    final TL_stars.TL_starGiftUnique tL_starGiftUnique3 = tL_starGiftUnique;
                                    final ik ikVar3 = ikVar;
                                    bm.f3(new Runnable() {
                                        @Override
                                        public final void run() {
                                            boolean z22;
                                            byte b = r5;
                                            jk jkVar = jk.a;
                                            jk jkVar2 = jk.b;
                                            Runnable runnable32 = runnable3;
                                            ik ikVar32 = ikVar3;
                                            TL_stars.TL_starGiftUnique tL_starGiftUnique32 = tL_starGiftUnique3;
                                            t4b t4bVar32 = t4bVar3;
                                            boolean z3 = false;
                                            switch (b) {
                                                case 0:
                                                    tL_starGiftUnique32.flags |= 16;
                                                    if (ikVar32.a == jkVar2) {
                                                        z22 = true;
                                                    } else {
                                                        z22 = false;
                                                    }
                                                    tL_starGiftUnique32.resale_ton_only = z22;
                                                    ArrayList<TL_stars.StarsAmount> arrayList = new ArrayList<>();
                                                    tL_starGiftUnique32.resell_amount = arrayList;
                                                    arrayList.add(ikVar32.e(jkVar).q());
                                                    tL_starGiftUnique32.resell_amount.add(ikVar32.e(jkVar2).q());
                                                    t4bVar32.W1.setResellPrice(ikVar32);
                                                    w29 w29Var = t4bVar32.i3;
                                                    if (w29Var != null) {
                                                        w29Var.run();
                                                    }
                                                    if (runnable32 != null) {
                                                        runnable32.run();
                                                    }
                                                    t4bVar32.j().Q(2131623990, 36, ii6.a0(null, null, 2131749970, t4bVar32.o1())).j();
                                                    return;
                                                default:
                                                    tL_starGiftUnique32.flags |= 16;
                                                    if (ikVar32.a == jkVar2) {
                                                        z3 = true;
                                                    }
                                                    tL_starGiftUnique32.resale_ton_only = z3;
                                                    ArrayList<TL_stars.StarsAmount> arrayList2 = new ArrayList<>();
                                                    tL_starGiftUnique32.resell_amount = arrayList2;
                                                    arrayList2.add(ikVar32.e(jkVar).q());
                                                    tL_starGiftUnique32.resell_amount.add(ikVar32.e(jkVar2).q());
                                                    t4bVar32.W1.setResellPrice(ikVar32);
                                                    w29 w29Var2 = t4bVar32.i3;
                                                    if (w29Var2 != null) {
                                                        w29Var2.run();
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
                                    bm.f3(new Runnable() {
                                        @Override
                                        public final void run() {
                                            byte b = r4;
                                            Runnable runnable32 = runnable3;
                                            TLRPC.TL_error tL_error2 = tL_error;
                                            t4b t4bVar32 = t4bVar3;
                                            switch (b) {
                                                case 0:
                                                    t4bVar32.j().g0(tL_error2, false);
                                                    if (runnable32 != null) {
                                                        runnable32.run();
                                                        return;
                                                    }
                                                    return;
                                                default:
                                                    t4bVar32.j().g0(tL_error2, false);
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
                zmc zmcVar = (zmc) obj;
                Boolean bool = (Boolean) obj2;
                t4b t4bVar2 = this.b;
                gm9 gm9Var = t4bVar2.R2;
                TL_stars.TL_starGiftUnique tL_starGiftUnique2 = this.c;
                if (gm9Var == null) {
                    gm9 gm9Var2 = new gm9(t4bVar2.a, tL_starGiftUnique2.gift_id);
                    t4bVar2.R2 = gm9Var2;
                    gm9Var2.a();
                }
                HashSet hashSet = new HashSet();
                int i = 0;
                while (true) {
                    p3b[] p3bVarArr = t4bVar2.W1.N.n;
                    if (i < p3bVarArr.length) {
                        TL_stars.StarGift starGift2 = p3bVarArr[i].r;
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
                        hm9 hm9Var = new hm9(t4bVar2.getContext(), tL_starGiftUnique2.title, t4bVar2.R2);
                        hm9Var.b2.addAll(hashSet);
                        hm9Var.d2.O(true);
                        hm9Var.c2 = bool.booleanValue();
                        hm9Var.V1.set(bm.V2(ii6.G(4 - hashSet.size(), "GiftCraftSelect", new Object[0])));
                        hm9Var.Z1 = new g82(zmcVar, (byte) 4);
                        hm9Var.a2 = new op1(t4bVar2, zmcVar, (byte) 2);
                        hm9Var.X1 = new m1b(t4bVar2, (byte) 0);
                        hm9Var.Y1 = new b1b(t4bVar2, (byte) 5);
                        hm9Var.show();
                        return;
                    }
                }
            default:
                final ik ikVar2 = (ik) obj;
                final Runnable runnable2 = (Runnable) obj2;
                TL_stars.StarsAmount q2 = ikVar2.q();
                TL_stars.updateStarGiftPrice updatestargiftprice2 = new TL_stars.updateStarGiftPrice();
                final t4b t4bVar3 = this.b;
                updatestargiftprice2.stargift = t4bVar3.q1();
                updatestargiftprice2.resell_amount = q2;
                ConnectionsManager connectionsManager2 = ConnectionsManager.getInstance(t4bVar3.a);
                final TL_stars.TL_starGiftUnique tL_starGiftUnique3 = this.c;
                connectionsManager2.sendRequest(updatestargiftprice2, new RequestDelegate() {
                    @Override
                    public final void run(TLObject tLObject, final TLRPC.TL_error tL_error) {
                        switch (r5) {
                            case 0:
                                boolean z = tLObject instanceof TLRPC.Updates;
                                final t4b t4bVar22 = t4bVar3;
                                final Runnable runnable22 = runnable2;
                                if (z) {
                                    mj7.s1(t4bVar22.a).Z3((TLRPC.Updates) tLObject, false);
                                    final TL_stars.TL_starGiftUnique tL_starGiftUnique22 = tL_starGiftUnique3;
                                    final ik ikVar22 = ikVar2;
                                    bm.f3(new Runnable() {
                                        @Override
                                        public final void run() {
                                            boolean z22;
                                            byte b = r5;
                                            jk jkVar = jk.a;
                                            jk jkVar2 = jk.b;
                                            Runnable runnable32 = runnable22;
                                            ik ikVar32 = ikVar22;
                                            TL_stars.TL_starGiftUnique tL_starGiftUnique32 = tL_starGiftUnique22;
                                            t4b t4bVar32 = t4bVar22;
                                            boolean z3 = false;
                                            switch (b) {
                                                case 0:
                                                    tL_starGiftUnique32.flags |= 16;
                                                    if (ikVar32.a == jkVar2) {
                                                        z22 = true;
                                                    } else {
                                                        z22 = false;
                                                    }
                                                    tL_starGiftUnique32.resale_ton_only = z22;
                                                    ArrayList<TL_stars.StarsAmount> arrayList = new ArrayList<>();
                                                    tL_starGiftUnique32.resell_amount = arrayList;
                                                    arrayList.add(ikVar32.e(jkVar).q());
                                                    tL_starGiftUnique32.resell_amount.add(ikVar32.e(jkVar2).q());
                                                    t4bVar32.W1.setResellPrice(ikVar32);
                                                    w29 w29Var = t4bVar32.i3;
                                                    if (w29Var != null) {
                                                        w29Var.run();
                                                    }
                                                    if (runnable32 != null) {
                                                        runnable32.run();
                                                    }
                                                    t4bVar32.j().Q(2131623990, 36, ii6.a0(null, null, 2131749970, t4bVar32.o1())).j();
                                                    return;
                                                default:
                                                    tL_starGiftUnique32.flags |= 16;
                                                    if (ikVar32.a == jkVar2) {
                                                        z3 = true;
                                                    }
                                                    tL_starGiftUnique32.resale_ton_only = z3;
                                                    ArrayList<TL_stars.StarsAmount> arrayList2 = new ArrayList<>();
                                                    tL_starGiftUnique32.resell_amount = arrayList2;
                                                    arrayList2.add(ikVar32.e(jkVar).q());
                                                    tL_starGiftUnique32.resell_amount.add(ikVar32.e(jkVar2).q());
                                                    t4bVar32.W1.setResellPrice(ikVar32);
                                                    w29 w29Var2 = t4bVar32.i3;
                                                    if (w29Var2 != null) {
                                                        w29Var2.run();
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
                                        bm.f3(new iw6(t4bVar22, Long.parseLong(tL_error.text.substring(26)), runnable22, (byte) 27));
                                        return;
                                    } else {
                                        bm.f3(new Runnable() {
                                            @Override
                                            public final void run() {
                                                byte b = r4;
                                                Runnable runnable32 = runnable22;
                                                TLRPC.TL_error tL_error2 = tL_error;
                                                t4b t4bVar32 = t4bVar22;
                                                switch (b) {
                                                    case 0:
                                                        t4bVar32.j().g0(tL_error2, false);
                                                        if (runnable32 != null) {
                                                            runnable32.run();
                                                            return;
                                                        }
                                                        return;
                                                    default:
                                                        t4bVar32.j().g0(tL_error2, false);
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
                                final t4b t4bVar32 = t4bVar3;
                                final Runnable runnable3 = runnable2;
                                if (z2) {
                                    mj7.s1(t4bVar32.a).Z3((TLRPC.Updates) tLObject, false);
                                    final TL_stars.TL_starGiftUnique tL_starGiftUnique32 = tL_starGiftUnique3;
                                    final ik ikVar3 = ikVar2;
                                    bm.f3(new Runnable() {
                                        @Override
                                        public final void run() {
                                            boolean z22;
                                            byte b = r5;
                                            jk jkVar = jk.a;
                                            jk jkVar2 = jk.b;
                                            Runnable runnable32 = runnable3;
                                            ik ikVar32 = ikVar3;
                                            TL_stars.TL_starGiftUnique tL_starGiftUnique322 = tL_starGiftUnique32;
                                            t4b t4bVar322 = t4bVar32;
                                            boolean z3 = false;
                                            switch (b) {
                                                case 0:
                                                    tL_starGiftUnique322.flags |= 16;
                                                    if (ikVar32.a == jkVar2) {
                                                        z22 = true;
                                                    } else {
                                                        z22 = false;
                                                    }
                                                    tL_starGiftUnique322.resale_ton_only = z22;
                                                    ArrayList<TL_stars.StarsAmount> arrayList = new ArrayList<>();
                                                    tL_starGiftUnique322.resell_amount = arrayList;
                                                    arrayList.add(ikVar32.e(jkVar).q());
                                                    tL_starGiftUnique322.resell_amount.add(ikVar32.e(jkVar2).q());
                                                    t4bVar322.W1.setResellPrice(ikVar32);
                                                    w29 w29Var = t4bVar322.i3;
                                                    if (w29Var != null) {
                                                        w29Var.run();
                                                    }
                                                    if (runnable32 != null) {
                                                        runnable32.run();
                                                    }
                                                    t4bVar322.j().Q(2131623990, 36, ii6.a0(null, null, 2131749970, t4bVar322.o1())).j();
                                                    return;
                                                default:
                                                    tL_starGiftUnique322.flags |= 16;
                                                    if (ikVar32.a == jkVar2) {
                                                        z3 = true;
                                                    }
                                                    tL_starGiftUnique322.resale_ton_only = z3;
                                                    ArrayList<TL_stars.StarsAmount> arrayList2 = new ArrayList<>();
                                                    tL_starGiftUnique322.resell_amount = arrayList2;
                                                    arrayList2.add(ikVar32.e(jkVar).q());
                                                    tL_starGiftUnique322.resell_amount.add(ikVar32.e(jkVar2).q());
                                                    t4bVar322.W1.setResellPrice(ikVar32);
                                                    w29 w29Var2 = t4bVar322.i3;
                                                    if (w29Var2 != null) {
                                                        w29Var2.run();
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
                                    bm.f3(new Runnable() {
                                        @Override
                                        public final void run() {
                                            byte b = r4;
                                            Runnable runnable32 = runnable3;
                                            TLRPC.TL_error tL_error2 = tL_error;
                                            t4b t4bVar322 = t4bVar32;
                                            switch (b) {
                                                case 0:
                                                    t4bVar322.j().g0(tL_error2, false);
                                                    if (runnable32 != null) {
                                                        runnable32.run();
                                                        return;
                                                    }
                                                    return;
                                                default:
                                                    t4bVar322.j().g0(tL_error2, false);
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
