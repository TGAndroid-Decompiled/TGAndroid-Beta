package defpackage;

import java.util.ArrayList;
import java.util.HashSet;
import org.telegram.tgnet.ConnectionsManager;
import org.telegram.tgnet.RequestDelegate;
import org.telegram.tgnet.TLObject;
import org.telegram.tgnet.TLRPC;
import org.telegram.tgnet.tl.TL_stars;
public final class qwa implements ggc {
    public final byte a;
    public final sya b;
    public final TL_stars.TL_starGiftUnique c;

    public qwa(sya syaVar, TL_stars.TL_starGiftUnique tL_starGiftUnique, byte b) {
        this.a = b;
        this.b = syaVar;
        this.c = tL_starGiftUnique;
    }

    @Override
    public final void a(Object obj, Object obj2) {
        TL_stars.StarGift starGift;
        switch (this.a) {
            case 0:
                final oj ojVar = (oj) obj;
                final Runnable runnable = (Runnable) obj2;
                TL_stars.StarsAmount q = ojVar.q();
                TL_stars.updateStarGiftPrice updatestargiftprice = new TL_stars.updateStarGiftPrice();
                final sya syaVar = this.b;
                updatestargiftprice.stargift = syaVar.v1();
                updatestargiftprice.resell_amount = q;
                ConnectionsManager connectionsManager = ConnectionsManager.getInstance(syaVar.a);
                final TL_stars.TL_starGiftUnique tL_starGiftUnique = this.c;
                connectionsManager.sendRequest(updatestargiftprice, new RequestDelegate() {
                    @Override
                    public final void run(TLObject tLObject, final TLRPC.TL_error tL_error) {
                        switch (r5) {
                            case 0:
                                boolean z = tLObject instanceof TLRPC.Updates;
                                final sya syaVar2 = syaVar;
                                final Runnable runnable2 = runnable;
                                if (z) {
                                    ef7.s1(syaVar2.a).Y3((TLRPC.Updates) tLObject, false);
                                    final TL_stars.TL_starGiftUnique tL_starGiftUnique2 = tL_starGiftUnique;
                                    final oj ojVar2 = ojVar;
                                    hl.d3(new Runnable() {
                                        @Override
                                        public final void run() {
                                            boolean z2;
                                            byte b = r5;
                                            pj pjVar = pj.a;
                                            pj pjVar2 = pj.b;
                                            Runnable runnable3 = runnable2;
                                            oj ojVar3 = ojVar2;
                                            TL_stars.TL_starGiftUnique tL_starGiftUnique3 = tL_starGiftUnique2;
                                            sya syaVar3 = syaVar2;
                                            boolean z3 = false;
                                            switch (b) {
                                                case 0:
                                                    tL_starGiftUnique3.flags |= 16;
                                                    if (ojVar3.a == pjVar2) {
                                                        z2 = true;
                                                    } else {
                                                        z2 = false;
                                                    }
                                                    tL_starGiftUnique3.resale_ton_only = z2;
                                                    ArrayList<TL_stars.StarsAmount> arrayList = new ArrayList<>();
                                                    tL_starGiftUnique3.resell_amount = arrayList;
                                                    arrayList.add(ojVar3.e(pjVar).q());
                                                    tL_starGiftUnique3.resell_amount.add(ojVar3.e(pjVar2).q());
                                                    syaVar3.a2.setResellPrice(ojVar3);
                                                    fx8 fx8Var = syaVar3.i3;
                                                    if (fx8Var != null) {
                                                        fx8Var.run();
                                                    }
                                                    if (runnable3 != null) {
                                                        runnable3.run();
                                                    }
                                                    syaVar3.j().Q(2131623990, 36, xd6.a0(null, null, 2131749972, syaVar3.t1())).j();
                                                    return;
                                                default:
                                                    tL_starGiftUnique3.flags |= 16;
                                                    if (ojVar3.a == pjVar2) {
                                                        z3 = true;
                                                    }
                                                    tL_starGiftUnique3.resale_ton_only = z3;
                                                    ArrayList<TL_stars.StarsAmount> arrayList2 = new ArrayList<>();
                                                    tL_starGiftUnique3.resell_amount = arrayList2;
                                                    arrayList2.add(ojVar3.e(pjVar).q());
                                                    tL_starGiftUnique3.resell_amount.add(ojVar3.e(pjVar2).q());
                                                    syaVar3.a2.setResellPrice(ojVar3);
                                                    fx8 fx8Var2 = syaVar3.i3;
                                                    if (fx8Var2 != null) {
                                                        fx8Var2.run();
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
                                        hl.d3(new is6(syaVar2, Long.parseLong(tL_error.text.substring(26)), runnable2, (byte) 26));
                                        return;
                                    } else {
                                        hl.d3(new Runnable() {
                                            @Override
                                            public final void run() {
                                                byte b = r4;
                                                Runnable runnable3 = runnable2;
                                                TLRPC.TL_error tL_error2 = tL_error;
                                                sya syaVar3 = syaVar2;
                                                switch (b) {
                                                    case 0:
                                                        syaVar3.j().g0(tL_error2, false);
                                                        if (runnable3 != null) {
                                                            runnable3.run();
                                                            return;
                                                        }
                                                        return;
                                                    default:
                                                        syaVar3.j().g0(tL_error2, false);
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
                                final sya syaVar3 = syaVar;
                                final Runnable runnable3 = runnable;
                                if (z2) {
                                    ef7.s1(syaVar3.a).Y3((TLRPC.Updates) tLObject, false);
                                    final TL_stars.TL_starGiftUnique tL_starGiftUnique3 = tL_starGiftUnique;
                                    final oj ojVar3 = ojVar;
                                    hl.d3(new Runnable() {
                                        @Override
                                        public final void run() {
                                            boolean z22;
                                            byte b = r5;
                                            pj pjVar = pj.a;
                                            pj pjVar2 = pj.b;
                                            Runnable runnable32 = runnable3;
                                            oj ojVar32 = ojVar3;
                                            TL_stars.TL_starGiftUnique tL_starGiftUnique32 = tL_starGiftUnique3;
                                            sya syaVar32 = syaVar3;
                                            boolean z3 = false;
                                            switch (b) {
                                                case 0:
                                                    tL_starGiftUnique32.flags |= 16;
                                                    if (ojVar32.a == pjVar2) {
                                                        z22 = true;
                                                    } else {
                                                        z22 = false;
                                                    }
                                                    tL_starGiftUnique32.resale_ton_only = z22;
                                                    ArrayList<TL_stars.StarsAmount> arrayList = new ArrayList<>();
                                                    tL_starGiftUnique32.resell_amount = arrayList;
                                                    arrayList.add(ojVar32.e(pjVar).q());
                                                    tL_starGiftUnique32.resell_amount.add(ojVar32.e(pjVar2).q());
                                                    syaVar32.a2.setResellPrice(ojVar32);
                                                    fx8 fx8Var = syaVar32.i3;
                                                    if (fx8Var != null) {
                                                        fx8Var.run();
                                                    }
                                                    if (runnable32 != null) {
                                                        runnable32.run();
                                                    }
                                                    syaVar32.j().Q(2131623990, 36, xd6.a0(null, null, 2131749972, syaVar32.t1())).j();
                                                    return;
                                                default:
                                                    tL_starGiftUnique32.flags |= 16;
                                                    if (ojVar32.a == pjVar2) {
                                                        z3 = true;
                                                    }
                                                    tL_starGiftUnique32.resale_ton_only = z3;
                                                    ArrayList<TL_stars.StarsAmount> arrayList2 = new ArrayList<>();
                                                    tL_starGiftUnique32.resell_amount = arrayList2;
                                                    arrayList2.add(ojVar32.e(pjVar).q());
                                                    tL_starGiftUnique32.resell_amount.add(ojVar32.e(pjVar2).q());
                                                    syaVar32.a2.setResellPrice(ojVar32);
                                                    fx8 fx8Var2 = syaVar32.i3;
                                                    if (fx8Var2 != null) {
                                                        fx8Var2.run();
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
                                    hl.d3(new Runnable() {
                                        @Override
                                        public final void run() {
                                            byte b = r4;
                                            Runnable runnable32 = runnable3;
                                            TLRPC.TL_error tL_error2 = tL_error;
                                            sya syaVar32 = syaVar3;
                                            switch (b) {
                                                case 0:
                                                    syaVar32.j().g0(tL_error2, false);
                                                    if (runnable32 != null) {
                                                        runnable32.run();
                                                        return;
                                                    }
                                                    return;
                                                default:
                                                    syaVar32.j().g0(tL_error2, false);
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
                ngc ngcVar = (ngc) obj;
                Boolean bool = (Boolean) obj2;
                sya syaVar2 = this.b;
                ch9 ch9Var = syaVar2.R2;
                TL_stars.TL_starGiftUnique tL_starGiftUnique2 = this.c;
                if (ch9Var == null) {
                    ch9 ch9Var2 = new ch9(syaVar2.a, tL_starGiftUnique2.gift_id);
                    syaVar2.R2 = ch9Var2;
                    ch9Var2.a();
                }
                HashSet hashSet = new HashSet();
                int i = 0;
                while (true) {
                    pxa[] pxaVarArr = syaVar2.a2.N.n;
                    if (i < pxaVarArr.length) {
                        TL_stars.StarGift starGift2 = pxaVarArr[i].h;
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
                        dh9 dh9Var = new dh9(syaVar2.getContext(), tL_starGiftUnique2.title, syaVar2.R2);
                        dh9Var.b2.addAll(hashSet);
                        dh9Var.d2.O(true);
                        dh9Var.c2 = bool.booleanValue();
                        dh9Var.Z1.set(hl.T2(xd6.G(4 - hashSet.size(), "GiftCraftSelect", new Object[0])));
                        dh9Var.a2 = new t62(ngcVar, (byte) 4);
                        dh9Var.show();
                        return;
                    }
                }
            default:
                final oj ojVar2 = (oj) obj;
                final Runnable runnable2 = (Runnable) obj2;
                TL_stars.StarsAmount q2 = ojVar2.q();
                TL_stars.updateStarGiftPrice updatestargiftprice2 = new TL_stars.updateStarGiftPrice();
                final sya syaVar3 = this.b;
                updatestargiftprice2.stargift = syaVar3.v1();
                updatestargiftprice2.resell_amount = q2;
                ConnectionsManager connectionsManager2 = ConnectionsManager.getInstance(syaVar3.a);
                final TL_stars.TL_starGiftUnique tL_starGiftUnique3 = this.c;
                connectionsManager2.sendRequest(updatestargiftprice2, new RequestDelegate() {
                    @Override
                    public final void run(TLObject tLObject, final TLRPC.TL_error tL_error) {
                        switch (r5) {
                            case 0:
                                boolean z = tLObject instanceof TLRPC.Updates;
                                final sya syaVar22 = syaVar3;
                                final Runnable runnable22 = runnable2;
                                if (z) {
                                    ef7.s1(syaVar22.a).Y3((TLRPC.Updates) tLObject, false);
                                    final TL_stars.TL_starGiftUnique tL_starGiftUnique22 = tL_starGiftUnique3;
                                    final oj ojVar22 = ojVar2;
                                    hl.d3(new Runnable() {
                                        @Override
                                        public final void run() {
                                            boolean z22;
                                            byte b = r5;
                                            pj pjVar = pj.a;
                                            pj pjVar2 = pj.b;
                                            Runnable runnable32 = runnable22;
                                            oj ojVar32 = ojVar22;
                                            TL_stars.TL_starGiftUnique tL_starGiftUnique32 = tL_starGiftUnique22;
                                            sya syaVar32 = syaVar22;
                                            boolean z3 = false;
                                            switch (b) {
                                                case 0:
                                                    tL_starGiftUnique32.flags |= 16;
                                                    if (ojVar32.a == pjVar2) {
                                                        z22 = true;
                                                    } else {
                                                        z22 = false;
                                                    }
                                                    tL_starGiftUnique32.resale_ton_only = z22;
                                                    ArrayList<TL_stars.StarsAmount> arrayList = new ArrayList<>();
                                                    tL_starGiftUnique32.resell_amount = arrayList;
                                                    arrayList.add(ojVar32.e(pjVar).q());
                                                    tL_starGiftUnique32.resell_amount.add(ojVar32.e(pjVar2).q());
                                                    syaVar32.a2.setResellPrice(ojVar32);
                                                    fx8 fx8Var = syaVar32.i3;
                                                    if (fx8Var != null) {
                                                        fx8Var.run();
                                                    }
                                                    if (runnable32 != null) {
                                                        runnable32.run();
                                                    }
                                                    syaVar32.j().Q(2131623990, 36, xd6.a0(null, null, 2131749972, syaVar32.t1())).j();
                                                    return;
                                                default:
                                                    tL_starGiftUnique32.flags |= 16;
                                                    if (ojVar32.a == pjVar2) {
                                                        z3 = true;
                                                    }
                                                    tL_starGiftUnique32.resale_ton_only = z3;
                                                    ArrayList<TL_stars.StarsAmount> arrayList2 = new ArrayList<>();
                                                    tL_starGiftUnique32.resell_amount = arrayList2;
                                                    arrayList2.add(ojVar32.e(pjVar).q());
                                                    tL_starGiftUnique32.resell_amount.add(ojVar32.e(pjVar2).q());
                                                    syaVar32.a2.setResellPrice(ojVar32);
                                                    fx8 fx8Var2 = syaVar32.i3;
                                                    if (fx8Var2 != null) {
                                                        fx8Var2.run();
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
                                        hl.d3(new is6(syaVar22, Long.parseLong(tL_error.text.substring(26)), runnable22, (byte) 26));
                                        return;
                                    } else {
                                        hl.d3(new Runnable() {
                                            @Override
                                            public final void run() {
                                                byte b = r4;
                                                Runnable runnable32 = runnable22;
                                                TLRPC.TL_error tL_error2 = tL_error;
                                                sya syaVar32 = syaVar22;
                                                switch (b) {
                                                    case 0:
                                                        syaVar32.j().g0(tL_error2, false);
                                                        if (runnable32 != null) {
                                                            runnable32.run();
                                                            return;
                                                        }
                                                        return;
                                                    default:
                                                        syaVar32.j().g0(tL_error2, false);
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
                                final sya syaVar32 = syaVar3;
                                final Runnable runnable3 = runnable2;
                                if (z2) {
                                    ef7.s1(syaVar32.a).Y3((TLRPC.Updates) tLObject, false);
                                    final TL_stars.TL_starGiftUnique tL_starGiftUnique32 = tL_starGiftUnique3;
                                    final oj ojVar3 = ojVar2;
                                    hl.d3(new Runnable() {
                                        @Override
                                        public final void run() {
                                            boolean z22;
                                            byte b = r5;
                                            pj pjVar = pj.a;
                                            pj pjVar2 = pj.b;
                                            Runnable runnable32 = runnable3;
                                            oj ojVar32 = ojVar3;
                                            TL_stars.TL_starGiftUnique tL_starGiftUnique322 = tL_starGiftUnique32;
                                            sya syaVar322 = syaVar32;
                                            boolean z3 = false;
                                            switch (b) {
                                                case 0:
                                                    tL_starGiftUnique322.flags |= 16;
                                                    if (ojVar32.a == pjVar2) {
                                                        z22 = true;
                                                    } else {
                                                        z22 = false;
                                                    }
                                                    tL_starGiftUnique322.resale_ton_only = z22;
                                                    ArrayList<TL_stars.StarsAmount> arrayList = new ArrayList<>();
                                                    tL_starGiftUnique322.resell_amount = arrayList;
                                                    arrayList.add(ojVar32.e(pjVar).q());
                                                    tL_starGiftUnique322.resell_amount.add(ojVar32.e(pjVar2).q());
                                                    syaVar322.a2.setResellPrice(ojVar32);
                                                    fx8 fx8Var = syaVar322.i3;
                                                    if (fx8Var != null) {
                                                        fx8Var.run();
                                                    }
                                                    if (runnable32 != null) {
                                                        runnable32.run();
                                                    }
                                                    syaVar322.j().Q(2131623990, 36, xd6.a0(null, null, 2131749972, syaVar322.t1())).j();
                                                    return;
                                                default:
                                                    tL_starGiftUnique322.flags |= 16;
                                                    if (ojVar32.a == pjVar2) {
                                                        z3 = true;
                                                    }
                                                    tL_starGiftUnique322.resale_ton_only = z3;
                                                    ArrayList<TL_stars.StarsAmount> arrayList2 = new ArrayList<>();
                                                    tL_starGiftUnique322.resell_amount = arrayList2;
                                                    arrayList2.add(ojVar32.e(pjVar).q());
                                                    tL_starGiftUnique322.resell_amount.add(ojVar32.e(pjVar2).q());
                                                    syaVar322.a2.setResellPrice(ojVar32);
                                                    fx8 fx8Var2 = syaVar322.i3;
                                                    if (fx8Var2 != null) {
                                                        fx8Var2.run();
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
                                    hl.d3(new Runnable() {
                                        @Override
                                        public final void run() {
                                            byte b = r4;
                                            Runnable runnable32 = runnable3;
                                            TLRPC.TL_error tL_error2 = tL_error;
                                            sya syaVar322 = syaVar32;
                                            switch (b) {
                                                case 0:
                                                    syaVar322.j().g0(tL_error2, false);
                                                    if (runnable32 != null) {
                                                        runnable32.run();
                                                        return;
                                                    }
                                                    return;
                                                default:
                                                    syaVar322.j().g0(tL_error2, false);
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
