package defpackage;

import java.util.ArrayList;
import java.util.HashSet;
import org.telegram.tgnet.ConnectionsManager;
import org.telegram.tgnet.RequestDelegate;
import org.telegram.tgnet.TLObject;
import org.telegram.tgnet.TLRPC;
import org.telegram.tgnet.tl.TL_stars;
public final class a1b implements qkc {
    public final byte a;
    public final d3b b;
    public final TL_stars.TL_starGiftUnique c;

    public a1b(d3b d3bVar, TL_stars.TL_starGiftUnique tL_starGiftUnique, byte b) {
        this.a = b;
        this.b = d3bVar;
        this.c = tL_starGiftUnique;
    }

    @Override
    public final void a(Object obj, Object obj2) {
        TL_stars.StarGift starGift;
        switch (this.a) {
            case 0:
                final hk hkVar = (hk) obj;
                final Runnable runnable = (Runnable) obj2;
                TL_stars.StarsAmount q = hkVar.q();
                TL_stars.updateStarGiftPrice updatestargiftprice = new TL_stars.updateStarGiftPrice();
                final d3b d3bVar = this.b;
                updatestargiftprice.stargift = d3bVar.q1();
                updatestargiftprice.resell_amount = q;
                ConnectionsManager connectionsManager = ConnectionsManager.getInstance(d3bVar.a);
                final TL_stars.TL_starGiftUnique tL_starGiftUnique = this.c;
                connectionsManager.sendRequest(updatestargiftprice, new RequestDelegate() {
                    @Override
                    public final void run(TLObject tLObject, final TLRPC.TL_error tL_error) {
                        switch (r5) {
                            case 0:
                                boolean z = tLObject instanceof TLRPC.Updates;
                                final d3b d3bVar2 = d3bVar;
                                final Runnable runnable2 = runnable;
                                if (z) {
                                    li7.s1(d3bVar2.a).Z3((TLRPC.Updates) tLObject, false);
                                    final TL_stars.TL_starGiftUnique tL_starGiftUnique2 = tL_starGiftUnique;
                                    final hk hkVar2 = hkVar;
                                    am.f3(new Runnable() {
                                        @Override
                                        public final void run() {
                                            boolean z2;
                                            byte b = r5;
                                            ik ikVar = ik.a;
                                            ik ikVar2 = ik.b;
                                            Runnable runnable3 = runnable2;
                                            hk hkVar3 = hkVar2;
                                            TL_stars.TL_starGiftUnique tL_starGiftUnique3 = tL_starGiftUnique2;
                                            d3b d3bVar3 = d3bVar2;
                                            boolean z3 = false;
                                            switch (b) {
                                                case 0:
                                                    tL_starGiftUnique3.flags |= 16;
                                                    if (hkVar3.a == ikVar2) {
                                                        z2 = true;
                                                    } else {
                                                        z2 = false;
                                                    }
                                                    tL_starGiftUnique3.resale_ton_only = z2;
                                                    ArrayList<TL_stars.StarsAmount> arrayList = new ArrayList<>();
                                                    tL_starGiftUnique3.resell_amount = arrayList;
                                                    arrayList.add(hkVar3.e(ikVar).q());
                                                    tL_starGiftUnique3.resell_amount.add(hkVar3.e(ikVar2).q());
                                                    d3bVar3.W1.setResellPrice(hkVar3);
                                                    p19 p19Var = d3bVar3.i3;
                                                    if (p19Var != null) {
                                                        p19Var.run();
                                                    }
                                                    if (runnable3 != null) {
                                                        runnable3.run();
                                                    }
                                                    d3bVar3.j().Q(2131623990, 36, jh6.a0(null, null, 2131749974, d3bVar3.o1())).j();
                                                    return;
                                                default:
                                                    tL_starGiftUnique3.flags |= 16;
                                                    if (hkVar3.a == ikVar2) {
                                                        z3 = true;
                                                    }
                                                    tL_starGiftUnique3.resale_ton_only = z3;
                                                    ArrayList<TL_stars.StarsAmount> arrayList2 = new ArrayList<>();
                                                    tL_starGiftUnique3.resell_amount = arrayList2;
                                                    arrayList2.add(hkVar3.e(ikVar).q());
                                                    tL_starGiftUnique3.resell_amount.add(hkVar3.e(ikVar2).q());
                                                    d3bVar3.W1.setResellPrice(hkVar3);
                                                    p19 p19Var2 = d3bVar3.i3;
                                                    if (p19Var2 != null) {
                                                        p19Var2.run();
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
                                        am.f3(new jv6(d3bVar2, Long.parseLong(tL_error.text.substring(26)), runnable2, (byte) 26));
                                        return;
                                    } else {
                                        am.f3(new Runnable() {
                                            @Override
                                            public final void run() {
                                                byte b = r4;
                                                Runnable runnable3 = runnable2;
                                                TLRPC.TL_error tL_error2 = tL_error;
                                                d3b d3bVar3 = d3bVar2;
                                                switch (b) {
                                                    case 0:
                                                        d3bVar3.j().g0(tL_error2, false);
                                                        if (runnable3 != null) {
                                                            runnable3.run();
                                                            return;
                                                        }
                                                        return;
                                                    default:
                                                        d3bVar3.j().g0(tL_error2, false);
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
                                final d3b d3bVar3 = d3bVar;
                                final Runnable runnable3 = runnable;
                                if (z2) {
                                    li7.s1(d3bVar3.a).Z3((TLRPC.Updates) tLObject, false);
                                    final TL_stars.TL_starGiftUnique tL_starGiftUnique3 = tL_starGiftUnique;
                                    final hk hkVar3 = hkVar;
                                    am.f3(new Runnable() {
                                        @Override
                                        public final void run() {
                                            boolean z22;
                                            byte b = r5;
                                            ik ikVar = ik.a;
                                            ik ikVar2 = ik.b;
                                            Runnable runnable32 = runnable3;
                                            hk hkVar32 = hkVar3;
                                            TL_stars.TL_starGiftUnique tL_starGiftUnique32 = tL_starGiftUnique3;
                                            d3b d3bVar32 = d3bVar3;
                                            boolean z3 = false;
                                            switch (b) {
                                                case 0:
                                                    tL_starGiftUnique32.flags |= 16;
                                                    if (hkVar32.a == ikVar2) {
                                                        z22 = true;
                                                    } else {
                                                        z22 = false;
                                                    }
                                                    tL_starGiftUnique32.resale_ton_only = z22;
                                                    ArrayList<TL_stars.StarsAmount> arrayList = new ArrayList<>();
                                                    tL_starGiftUnique32.resell_amount = arrayList;
                                                    arrayList.add(hkVar32.e(ikVar).q());
                                                    tL_starGiftUnique32.resell_amount.add(hkVar32.e(ikVar2).q());
                                                    d3bVar32.W1.setResellPrice(hkVar32);
                                                    p19 p19Var = d3bVar32.i3;
                                                    if (p19Var != null) {
                                                        p19Var.run();
                                                    }
                                                    if (runnable32 != null) {
                                                        runnable32.run();
                                                    }
                                                    d3bVar32.j().Q(2131623990, 36, jh6.a0(null, null, 2131749974, d3bVar32.o1())).j();
                                                    return;
                                                default:
                                                    tL_starGiftUnique32.flags |= 16;
                                                    if (hkVar32.a == ikVar2) {
                                                        z3 = true;
                                                    }
                                                    tL_starGiftUnique32.resale_ton_only = z3;
                                                    ArrayList<TL_stars.StarsAmount> arrayList2 = new ArrayList<>();
                                                    tL_starGiftUnique32.resell_amount = arrayList2;
                                                    arrayList2.add(hkVar32.e(ikVar).q());
                                                    tL_starGiftUnique32.resell_amount.add(hkVar32.e(ikVar2).q());
                                                    d3bVar32.W1.setResellPrice(hkVar32);
                                                    p19 p19Var2 = d3bVar32.i3;
                                                    if (p19Var2 != null) {
                                                        p19Var2.run();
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
                                    am.f3(new Runnable() {
                                        @Override
                                        public final void run() {
                                            byte b = r4;
                                            Runnable runnable32 = runnable3;
                                            TLRPC.TL_error tL_error2 = tL_error;
                                            d3b d3bVar32 = d3bVar3;
                                            switch (b) {
                                                case 0:
                                                    d3bVar32.j().g0(tL_error2, false);
                                                    if (runnable32 != null) {
                                                        runnable32.run();
                                                        return;
                                                    }
                                                    return;
                                                default:
                                                    d3bVar32.j().g0(tL_error2, false);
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
                xkc xkcVar = (xkc) obj;
                Boolean bool = (Boolean) obj2;
                d3b d3bVar2 = this.b;
                zk9 zk9Var = d3bVar2.R2;
                TL_stars.TL_starGiftUnique tL_starGiftUnique2 = this.c;
                if (zk9Var == null) {
                    zk9 zk9Var2 = new zk9(d3bVar2.a, tL_starGiftUnique2.gift_id);
                    d3bVar2.R2 = zk9Var2;
                    zk9Var2.a();
                }
                HashSet hashSet = new HashSet();
                int i = 0;
                while (true) {
                    z1b[] z1bVarArr = d3bVar2.W1.N.n;
                    if (i < z1bVarArr.length) {
                        TL_stars.StarGift starGift2 = z1bVarArr[i].h;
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
                        al9 al9Var = new al9(d3bVar2.getContext(), tL_starGiftUnique2.title, d3bVar2.R2);
                        al9Var.X1.addAll(hashSet);
                        al9Var.Z1.O(true);
                        al9Var.Y1 = bool.booleanValue();
                        al9Var.V1.set(am.V2(jh6.G(4 - hashSet.size(), "GiftCraftSelect", new Object[0])));
                        al9Var.W1 = new g82(xkcVar, (byte) 4);
                        al9Var.show();
                        return;
                    }
                }
            default:
                final hk hkVar2 = (hk) obj;
                final Runnable runnable2 = (Runnable) obj2;
                TL_stars.StarsAmount q2 = hkVar2.q();
                TL_stars.updateStarGiftPrice updatestargiftprice2 = new TL_stars.updateStarGiftPrice();
                final d3b d3bVar3 = this.b;
                updatestargiftprice2.stargift = d3bVar3.q1();
                updatestargiftprice2.resell_amount = q2;
                ConnectionsManager connectionsManager2 = ConnectionsManager.getInstance(d3bVar3.a);
                final TL_stars.TL_starGiftUnique tL_starGiftUnique3 = this.c;
                connectionsManager2.sendRequest(updatestargiftprice2, new RequestDelegate() {
                    @Override
                    public final void run(TLObject tLObject, final TLRPC.TL_error tL_error) {
                        switch (r5) {
                            case 0:
                                boolean z = tLObject instanceof TLRPC.Updates;
                                final d3b d3bVar22 = d3bVar3;
                                final Runnable runnable22 = runnable2;
                                if (z) {
                                    li7.s1(d3bVar22.a).Z3((TLRPC.Updates) tLObject, false);
                                    final TL_stars.TL_starGiftUnique tL_starGiftUnique22 = tL_starGiftUnique3;
                                    final hk hkVar22 = hkVar2;
                                    am.f3(new Runnable() {
                                        @Override
                                        public final void run() {
                                            boolean z22;
                                            byte b = r5;
                                            ik ikVar = ik.a;
                                            ik ikVar2 = ik.b;
                                            Runnable runnable32 = runnable22;
                                            hk hkVar32 = hkVar22;
                                            TL_stars.TL_starGiftUnique tL_starGiftUnique32 = tL_starGiftUnique22;
                                            d3b d3bVar32 = d3bVar22;
                                            boolean z3 = false;
                                            switch (b) {
                                                case 0:
                                                    tL_starGiftUnique32.flags |= 16;
                                                    if (hkVar32.a == ikVar2) {
                                                        z22 = true;
                                                    } else {
                                                        z22 = false;
                                                    }
                                                    tL_starGiftUnique32.resale_ton_only = z22;
                                                    ArrayList<TL_stars.StarsAmount> arrayList = new ArrayList<>();
                                                    tL_starGiftUnique32.resell_amount = arrayList;
                                                    arrayList.add(hkVar32.e(ikVar).q());
                                                    tL_starGiftUnique32.resell_amount.add(hkVar32.e(ikVar2).q());
                                                    d3bVar32.W1.setResellPrice(hkVar32);
                                                    p19 p19Var = d3bVar32.i3;
                                                    if (p19Var != null) {
                                                        p19Var.run();
                                                    }
                                                    if (runnable32 != null) {
                                                        runnable32.run();
                                                    }
                                                    d3bVar32.j().Q(2131623990, 36, jh6.a0(null, null, 2131749974, d3bVar32.o1())).j();
                                                    return;
                                                default:
                                                    tL_starGiftUnique32.flags |= 16;
                                                    if (hkVar32.a == ikVar2) {
                                                        z3 = true;
                                                    }
                                                    tL_starGiftUnique32.resale_ton_only = z3;
                                                    ArrayList<TL_stars.StarsAmount> arrayList2 = new ArrayList<>();
                                                    tL_starGiftUnique32.resell_amount = arrayList2;
                                                    arrayList2.add(hkVar32.e(ikVar).q());
                                                    tL_starGiftUnique32.resell_amount.add(hkVar32.e(ikVar2).q());
                                                    d3bVar32.W1.setResellPrice(hkVar32);
                                                    p19 p19Var2 = d3bVar32.i3;
                                                    if (p19Var2 != null) {
                                                        p19Var2.run();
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
                                        am.f3(new jv6(d3bVar22, Long.parseLong(tL_error.text.substring(26)), runnable22, (byte) 26));
                                        return;
                                    } else {
                                        am.f3(new Runnable() {
                                            @Override
                                            public final void run() {
                                                byte b = r4;
                                                Runnable runnable32 = runnable22;
                                                TLRPC.TL_error tL_error2 = tL_error;
                                                d3b d3bVar32 = d3bVar22;
                                                switch (b) {
                                                    case 0:
                                                        d3bVar32.j().g0(tL_error2, false);
                                                        if (runnable32 != null) {
                                                            runnable32.run();
                                                            return;
                                                        }
                                                        return;
                                                    default:
                                                        d3bVar32.j().g0(tL_error2, false);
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
                                final d3b d3bVar32 = d3bVar3;
                                final Runnable runnable3 = runnable2;
                                if (z2) {
                                    li7.s1(d3bVar32.a).Z3((TLRPC.Updates) tLObject, false);
                                    final TL_stars.TL_starGiftUnique tL_starGiftUnique32 = tL_starGiftUnique3;
                                    final hk hkVar3 = hkVar2;
                                    am.f3(new Runnable() {
                                        @Override
                                        public final void run() {
                                            boolean z22;
                                            byte b = r5;
                                            ik ikVar = ik.a;
                                            ik ikVar2 = ik.b;
                                            Runnable runnable32 = runnable3;
                                            hk hkVar32 = hkVar3;
                                            TL_stars.TL_starGiftUnique tL_starGiftUnique322 = tL_starGiftUnique32;
                                            d3b d3bVar322 = d3bVar32;
                                            boolean z3 = false;
                                            switch (b) {
                                                case 0:
                                                    tL_starGiftUnique322.flags |= 16;
                                                    if (hkVar32.a == ikVar2) {
                                                        z22 = true;
                                                    } else {
                                                        z22 = false;
                                                    }
                                                    tL_starGiftUnique322.resale_ton_only = z22;
                                                    ArrayList<TL_stars.StarsAmount> arrayList = new ArrayList<>();
                                                    tL_starGiftUnique322.resell_amount = arrayList;
                                                    arrayList.add(hkVar32.e(ikVar).q());
                                                    tL_starGiftUnique322.resell_amount.add(hkVar32.e(ikVar2).q());
                                                    d3bVar322.W1.setResellPrice(hkVar32);
                                                    p19 p19Var = d3bVar322.i3;
                                                    if (p19Var != null) {
                                                        p19Var.run();
                                                    }
                                                    if (runnable32 != null) {
                                                        runnable32.run();
                                                    }
                                                    d3bVar322.j().Q(2131623990, 36, jh6.a0(null, null, 2131749974, d3bVar322.o1())).j();
                                                    return;
                                                default:
                                                    tL_starGiftUnique322.flags |= 16;
                                                    if (hkVar32.a == ikVar2) {
                                                        z3 = true;
                                                    }
                                                    tL_starGiftUnique322.resale_ton_only = z3;
                                                    ArrayList<TL_stars.StarsAmount> arrayList2 = new ArrayList<>();
                                                    tL_starGiftUnique322.resell_amount = arrayList2;
                                                    arrayList2.add(hkVar32.e(ikVar).q());
                                                    tL_starGiftUnique322.resell_amount.add(hkVar32.e(ikVar2).q());
                                                    d3bVar322.W1.setResellPrice(hkVar32);
                                                    p19 p19Var2 = d3bVar322.i3;
                                                    if (p19Var2 != null) {
                                                        p19Var2.run();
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
                                    am.f3(new Runnable() {
                                        @Override
                                        public final void run() {
                                            byte b = r4;
                                            Runnable runnable32 = runnable3;
                                            TLRPC.TL_error tL_error2 = tL_error;
                                            d3b d3bVar322 = d3bVar32;
                                            switch (b) {
                                                case 0:
                                                    d3bVar322.j().g0(tL_error2, false);
                                                    if (runnable32 != null) {
                                                        runnable32.run();
                                                        return;
                                                    }
                                                    return;
                                                default:
                                                    d3bVar322.j().g0(tL_error2, false);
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
