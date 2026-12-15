package defpackage;

import java.util.ArrayList;
import java.util.HashSet;
import org.telegram.tgnet.ConnectionsManager;
import org.telegram.tgnet.RequestDelegate;
import org.telegram.tgnet.TLObject;
import org.telegram.tgnet.TLRPC;
import org.telegram.tgnet.tl.TL_stars;
public final class n2b implements qmc {
    public final byte a;
    public final s4b b;
    public final TL_stars.TL_starGiftUnique c;

    public n2b(s4b s4bVar, TL_stars.TL_starGiftUnique tL_starGiftUnique, byte b) {
        this.a = b;
        this.b = s4bVar;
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
                final s4b s4bVar = this.b;
                updatestargiftprice.stargift = s4bVar.q1();
                updatestargiftprice.resell_amount = q;
                ConnectionsManager connectionsManager = ConnectionsManager.getInstance(s4bVar.a);
                final TL_stars.TL_starGiftUnique tL_starGiftUnique = this.c;
                connectionsManager.sendRequest(updatestargiftprice, new RequestDelegate() {
                    @Override
                    public final void run(TLObject tLObject, final TLRPC.TL_error tL_error) {
                        switch (r5) {
                            case 0:
                                boolean z = tLObject instanceof TLRPC.Updates;
                                final s4b s4bVar2 = s4bVar;
                                final Runnable runnable2 = runnable;
                                if (z) {
                                    lj7.s1(s4bVar2.a).Z3((TLRPC.Updates) tLObject, false);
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
                                            s4b s4bVar3 = s4bVar2;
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
                                                    s4bVar3.W1.setResellPrice(ikVar3);
                                                    v29 v29Var = s4bVar3.i3;
                                                    if (v29Var != null) {
                                                        v29Var.run();
                                                    }
                                                    if (runnable3 != null) {
                                                        runnable3.run();
                                                    }
                                                    s4bVar3.j().Q(2131623990, 36, hi6.a0(null, null, 2131749970, s4bVar3.o1())).j();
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
                                                    s4bVar3.W1.setResellPrice(ikVar3);
                                                    v29 v29Var2 = s4bVar3.i3;
                                                    if (v29Var2 != null) {
                                                        v29Var2.run();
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
                                        bm.f3(new hw6(s4bVar2, Long.parseLong(tL_error.text.substring(26)), runnable2, (byte) 27));
                                        return;
                                    } else {
                                        bm.f3(new Runnable() {
                                            @Override
                                            public final void run() {
                                                byte b = r4;
                                                Runnable runnable3 = runnable2;
                                                TLRPC.TL_error tL_error2 = tL_error;
                                                s4b s4bVar3 = s4bVar2;
                                                switch (b) {
                                                    case 0:
                                                        s4bVar3.j().g0(tL_error2, false);
                                                        if (runnable3 != null) {
                                                            runnable3.run();
                                                            return;
                                                        }
                                                        return;
                                                    default:
                                                        s4bVar3.j().g0(tL_error2, false);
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
                                final s4b s4bVar3 = s4bVar;
                                final Runnable runnable3 = runnable;
                                if (z2) {
                                    lj7.s1(s4bVar3.a).Z3((TLRPC.Updates) tLObject, false);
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
                                            s4b s4bVar32 = s4bVar3;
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
                                                    s4bVar32.W1.setResellPrice(ikVar32);
                                                    v29 v29Var = s4bVar32.i3;
                                                    if (v29Var != null) {
                                                        v29Var.run();
                                                    }
                                                    if (runnable32 != null) {
                                                        runnable32.run();
                                                    }
                                                    s4bVar32.j().Q(2131623990, 36, hi6.a0(null, null, 2131749970, s4bVar32.o1())).j();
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
                                                    s4bVar32.W1.setResellPrice(ikVar32);
                                                    v29 v29Var2 = s4bVar32.i3;
                                                    if (v29Var2 != null) {
                                                        v29Var2.run();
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
                                            s4b s4bVar32 = s4bVar3;
                                            switch (b) {
                                                case 0:
                                                    s4bVar32.j().g0(tL_error2, false);
                                                    if (runnable32 != null) {
                                                        runnable32.run();
                                                        return;
                                                    }
                                                    return;
                                                default:
                                                    s4bVar32.j().g0(tL_error2, false);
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
                xmc xmcVar = (xmc) obj;
                Boolean bool = (Boolean) obj2;
                s4b s4bVar2 = this.b;
                fm9 fm9Var = s4bVar2.R2;
                TL_stars.TL_starGiftUnique tL_starGiftUnique2 = this.c;
                if (fm9Var == null) {
                    fm9 fm9Var2 = new fm9(s4bVar2.a, tL_starGiftUnique2.gift_id);
                    s4bVar2.R2 = fm9Var2;
                    fm9Var2.a();
                }
                HashSet hashSet = new HashSet();
                int i = 0;
                while (true) {
                    o3b[] o3bVarArr = s4bVar2.W1.N.n;
                    if (i < o3bVarArr.length) {
                        TL_stars.StarGift starGift2 = o3bVarArr[i].r;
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
                        gm9 gm9Var = new gm9(s4bVar2.getContext(), tL_starGiftUnique2.title, s4bVar2.R2);
                        gm9Var.b2.addAll(hashSet);
                        gm9Var.d2.O(true);
                        gm9Var.c2 = bool.booleanValue();
                        gm9Var.V1.set(bm.V2(hi6.G(4 - hashSet.size(), "GiftCraftSelect", new Object[0])));
                        gm9Var.Z1 = new g82(xmcVar, (byte) 4);
                        gm9Var.a2 = new op1(s4bVar2, xmcVar, (byte) 2);
                        gm9Var.X1 = new l1b(s4bVar2, (byte) 0);
                        gm9Var.Y1 = new a1b(s4bVar2, (byte) 5);
                        gm9Var.show();
                        return;
                    }
                }
            default:
                final ik ikVar2 = (ik) obj;
                final Runnable runnable2 = (Runnable) obj2;
                TL_stars.StarsAmount q2 = ikVar2.q();
                TL_stars.updateStarGiftPrice updatestargiftprice2 = new TL_stars.updateStarGiftPrice();
                final s4b s4bVar3 = this.b;
                updatestargiftprice2.stargift = s4bVar3.q1();
                updatestargiftprice2.resell_amount = q2;
                ConnectionsManager connectionsManager2 = ConnectionsManager.getInstance(s4bVar3.a);
                final TL_stars.TL_starGiftUnique tL_starGiftUnique3 = this.c;
                connectionsManager2.sendRequest(updatestargiftprice2, new RequestDelegate() {
                    @Override
                    public final void run(TLObject tLObject, final TLRPC.TL_error tL_error) {
                        switch (r5) {
                            case 0:
                                boolean z = tLObject instanceof TLRPC.Updates;
                                final s4b s4bVar22 = s4bVar3;
                                final Runnable runnable22 = runnable2;
                                if (z) {
                                    lj7.s1(s4bVar22.a).Z3((TLRPC.Updates) tLObject, false);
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
                                            s4b s4bVar32 = s4bVar22;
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
                                                    s4bVar32.W1.setResellPrice(ikVar32);
                                                    v29 v29Var = s4bVar32.i3;
                                                    if (v29Var != null) {
                                                        v29Var.run();
                                                    }
                                                    if (runnable32 != null) {
                                                        runnable32.run();
                                                    }
                                                    s4bVar32.j().Q(2131623990, 36, hi6.a0(null, null, 2131749970, s4bVar32.o1())).j();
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
                                                    s4bVar32.W1.setResellPrice(ikVar32);
                                                    v29 v29Var2 = s4bVar32.i3;
                                                    if (v29Var2 != null) {
                                                        v29Var2.run();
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
                                        bm.f3(new hw6(s4bVar22, Long.parseLong(tL_error.text.substring(26)), runnable22, (byte) 27));
                                        return;
                                    } else {
                                        bm.f3(new Runnable() {
                                            @Override
                                            public final void run() {
                                                byte b = r4;
                                                Runnable runnable32 = runnable22;
                                                TLRPC.TL_error tL_error2 = tL_error;
                                                s4b s4bVar32 = s4bVar22;
                                                switch (b) {
                                                    case 0:
                                                        s4bVar32.j().g0(tL_error2, false);
                                                        if (runnable32 != null) {
                                                            runnable32.run();
                                                            return;
                                                        }
                                                        return;
                                                    default:
                                                        s4bVar32.j().g0(tL_error2, false);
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
                                final s4b s4bVar32 = s4bVar3;
                                final Runnable runnable3 = runnable2;
                                if (z2) {
                                    lj7.s1(s4bVar32.a).Z3((TLRPC.Updates) tLObject, false);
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
                                            s4b s4bVar322 = s4bVar32;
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
                                                    s4bVar322.W1.setResellPrice(ikVar32);
                                                    v29 v29Var = s4bVar322.i3;
                                                    if (v29Var != null) {
                                                        v29Var.run();
                                                    }
                                                    if (runnable32 != null) {
                                                        runnable32.run();
                                                    }
                                                    s4bVar322.j().Q(2131623990, 36, hi6.a0(null, null, 2131749970, s4bVar322.o1())).j();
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
                                                    s4bVar322.W1.setResellPrice(ikVar32);
                                                    v29 v29Var2 = s4bVar322.i3;
                                                    if (v29Var2 != null) {
                                                        v29Var2.run();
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
                                            s4b s4bVar322 = s4bVar32;
                                            switch (b) {
                                                case 0:
                                                    s4bVar322.j().g0(tL_error2, false);
                                                    if (runnable32 != null) {
                                                        runnable32.run();
                                                        return;
                                                    }
                                                    return;
                                                default:
                                                    s4bVar322.j().g0(tL_error2, false);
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
