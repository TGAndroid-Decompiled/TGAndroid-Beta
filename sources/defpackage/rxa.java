package defpackage;

import java.util.ArrayList;
import java.util.HashSet;
import org.telegram.tgnet.ConnectionsManager;
import org.telegram.tgnet.RequestDelegate;
import org.telegram.tgnet.TLObject;
import org.telegram.tgnet.TLRPC;
import org.telegram.tgnet.tl.TL_stars;
public final class rxa implements ihc {
    public final byte a;
    public final tza b;
    public final TL_stars.TL_starGiftUnique c;

    public rxa(tza tzaVar, TL_stars.TL_starGiftUnique tL_starGiftUnique, byte b) {
        this.a = b;
        this.b = tzaVar;
        this.c = tL_starGiftUnique;
    }

    @Override
    public final void a(Object obj, Object obj2) {
        TL_stars.StarGift starGift;
        switch (this.a) {
            case 0:
                final nj njVar = (nj) obj;
                final Runnable runnable = (Runnable) obj2;
                TL_stars.StarsAmount q = njVar.q();
                TL_stars.updateStarGiftPrice updatestargiftprice = new TL_stars.updateStarGiftPrice();
                final tza tzaVar = this.b;
                updatestargiftprice.stargift = tzaVar.p1();
                updatestargiftprice.resell_amount = q;
                ConnectionsManager connectionsManager = ConnectionsManager.getInstance(tzaVar.a);
                final TL_stars.TL_starGiftUnique tL_starGiftUnique = this.c;
                connectionsManager.sendRequest(updatestargiftprice, new RequestDelegate() {
                    @Override
                    public final void run(TLObject tLObject, final TLRPC.TL_error tL_error) {
                        switch (r5) {
                            case 0:
                                boolean z = tLObject instanceof TLRPC.Updates;
                                final tza tzaVar2 = tzaVar;
                                final Runnable runnable2 = runnable;
                                if (z) {
                                    fg7.s1(tzaVar2.a).Y3((TLRPC.Updates) tLObject, false);
                                    final TL_stars.TL_starGiftUnique tL_starGiftUnique2 = tL_starGiftUnique;
                                    final nj njVar2 = njVar;
                                    gl.d3(new Runnable() {
                                        @Override
                                        public final void run() {
                                            boolean z2;
                                            byte b = r5;
                                            oj ojVar = oj.a;
                                            oj ojVar2 = oj.b;
                                            Runnable runnable3 = runnable2;
                                            nj njVar3 = njVar2;
                                            TL_stars.TL_starGiftUnique tL_starGiftUnique3 = tL_starGiftUnique2;
                                            tza tzaVar3 = tzaVar2;
                                            boolean z3 = false;
                                            switch (b) {
                                                case 0:
                                                    tL_starGiftUnique3.flags |= 16;
                                                    if (njVar3.a == ojVar2) {
                                                        z2 = true;
                                                    } else {
                                                        z2 = false;
                                                    }
                                                    tL_starGiftUnique3.resale_ton_only = z2;
                                                    ArrayList<TL_stars.StarsAmount> arrayList = new ArrayList<>();
                                                    tL_starGiftUnique3.resell_amount = arrayList;
                                                    arrayList.add(njVar3.e(ojVar).q());
                                                    tL_starGiftUnique3.resell_amount.add(njVar3.e(ojVar2).q());
                                                    tzaVar3.W1.setResellPrice(njVar3);
                                                    fy8 fy8Var = tzaVar3.e3;
                                                    if (fy8Var != null) {
                                                        fy8Var.run();
                                                    }
                                                    if (runnable3 != null) {
                                                        runnable3.run();
                                                    }
                                                    tzaVar3.j().Q(2131623990, 36, ue6.a0(null, null, 2131749972, tzaVar3.n1())).j();
                                                    return;
                                                default:
                                                    tL_starGiftUnique3.flags |= 16;
                                                    if (njVar3.a == ojVar2) {
                                                        z3 = true;
                                                    }
                                                    tL_starGiftUnique3.resale_ton_only = z3;
                                                    ArrayList<TL_stars.StarsAmount> arrayList2 = new ArrayList<>();
                                                    tL_starGiftUnique3.resell_amount = arrayList2;
                                                    arrayList2.add(njVar3.e(ojVar).q());
                                                    tL_starGiftUnique3.resell_amount.add(njVar3.e(ojVar2).q());
                                                    tzaVar3.W1.setResellPrice(njVar3);
                                                    fy8 fy8Var2 = tzaVar3.e3;
                                                    if (fy8Var2 != null) {
                                                        fy8Var2.run();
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
                                        gl.d3(new ft6(tzaVar2, Long.parseLong(tL_error.text.substring(26)), runnable2, (byte) 26));
                                        return;
                                    } else {
                                        gl.d3(new Runnable() {
                                            @Override
                                            public final void run() {
                                                byte b = r4;
                                                Runnable runnable3 = runnable2;
                                                TLRPC.TL_error tL_error2 = tL_error;
                                                tza tzaVar3 = tzaVar2;
                                                switch (b) {
                                                    case 0:
                                                        tzaVar3.j().g0(tL_error2, false);
                                                        if (runnable3 != null) {
                                                            runnable3.run();
                                                            return;
                                                        }
                                                        return;
                                                    default:
                                                        tzaVar3.j().g0(tL_error2, false);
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
                                final tza tzaVar3 = tzaVar;
                                final Runnable runnable3 = runnable;
                                if (z2) {
                                    fg7.s1(tzaVar3.a).Y3((TLRPC.Updates) tLObject, false);
                                    final TL_stars.TL_starGiftUnique tL_starGiftUnique3 = tL_starGiftUnique;
                                    final nj njVar3 = njVar;
                                    gl.d3(new Runnable() {
                                        @Override
                                        public final void run() {
                                            boolean z22;
                                            byte b = r5;
                                            oj ojVar = oj.a;
                                            oj ojVar2 = oj.b;
                                            Runnable runnable32 = runnable3;
                                            nj njVar32 = njVar3;
                                            TL_stars.TL_starGiftUnique tL_starGiftUnique32 = tL_starGiftUnique3;
                                            tza tzaVar32 = tzaVar3;
                                            boolean z3 = false;
                                            switch (b) {
                                                case 0:
                                                    tL_starGiftUnique32.flags |= 16;
                                                    if (njVar32.a == ojVar2) {
                                                        z22 = true;
                                                    } else {
                                                        z22 = false;
                                                    }
                                                    tL_starGiftUnique32.resale_ton_only = z22;
                                                    ArrayList<TL_stars.StarsAmount> arrayList = new ArrayList<>();
                                                    tL_starGiftUnique32.resell_amount = arrayList;
                                                    arrayList.add(njVar32.e(ojVar).q());
                                                    tL_starGiftUnique32.resell_amount.add(njVar32.e(ojVar2).q());
                                                    tzaVar32.W1.setResellPrice(njVar32);
                                                    fy8 fy8Var = tzaVar32.e3;
                                                    if (fy8Var != null) {
                                                        fy8Var.run();
                                                    }
                                                    if (runnable32 != null) {
                                                        runnable32.run();
                                                    }
                                                    tzaVar32.j().Q(2131623990, 36, ue6.a0(null, null, 2131749972, tzaVar32.n1())).j();
                                                    return;
                                                default:
                                                    tL_starGiftUnique32.flags |= 16;
                                                    if (njVar32.a == ojVar2) {
                                                        z3 = true;
                                                    }
                                                    tL_starGiftUnique32.resale_ton_only = z3;
                                                    ArrayList<TL_stars.StarsAmount> arrayList2 = new ArrayList<>();
                                                    tL_starGiftUnique32.resell_amount = arrayList2;
                                                    arrayList2.add(njVar32.e(ojVar).q());
                                                    tL_starGiftUnique32.resell_amount.add(njVar32.e(ojVar2).q());
                                                    tzaVar32.W1.setResellPrice(njVar32);
                                                    fy8 fy8Var2 = tzaVar32.e3;
                                                    if (fy8Var2 != null) {
                                                        fy8Var2.run();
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
                                    gl.d3(new Runnable() {
                                        @Override
                                        public final void run() {
                                            byte b = r4;
                                            Runnable runnable32 = runnable3;
                                            TLRPC.TL_error tL_error2 = tL_error;
                                            tza tzaVar32 = tzaVar3;
                                            switch (b) {
                                                case 0:
                                                    tzaVar32.j().g0(tL_error2, false);
                                                    if (runnable32 != null) {
                                                        runnable32.run();
                                                        return;
                                                    }
                                                    return;
                                                default:
                                                    tzaVar32.j().g0(tL_error2, false);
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
                phc phcVar = (phc) obj;
                Boolean bool = (Boolean) obj2;
                tza tzaVar2 = this.b;
                di9 di9Var = tzaVar2.N2;
                TL_stars.TL_starGiftUnique tL_starGiftUnique2 = this.c;
                if (di9Var == null) {
                    di9 di9Var2 = new di9(tzaVar2.a, tL_starGiftUnique2.gift_id);
                    tzaVar2.N2 = di9Var2;
                    di9Var2.a();
                }
                HashSet hashSet = new HashSet();
                int i = 0;
                while (true) {
                    qya[] qyaVarArr = tzaVar2.W1.N.n;
                    if (i < qyaVarArr.length) {
                        TL_stars.StarGift starGift2 = qyaVarArr[i].h;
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
                        ei9 ei9Var = new ei9(tzaVar2.getContext(), tL_starGiftUnique2.title, tzaVar2.N2);
                        ei9Var.X1.addAll(hashSet);
                        ei9Var.Z1.O(true);
                        ei9Var.Y1 = bool.booleanValue();
                        ei9Var.V1.set(gl.T2(ue6.G(4 - hashSet.size(), "GiftCraftSelect", new Object[0])));
                        ei9Var.W1 = new n72(phcVar, (byte) 4);
                        ei9Var.show();
                        return;
                    }
                }
            default:
                final nj njVar2 = (nj) obj;
                final Runnable runnable2 = (Runnable) obj2;
                TL_stars.StarsAmount q2 = njVar2.q();
                TL_stars.updateStarGiftPrice updatestargiftprice2 = new TL_stars.updateStarGiftPrice();
                final tza tzaVar3 = this.b;
                updatestargiftprice2.stargift = tzaVar3.p1();
                updatestargiftprice2.resell_amount = q2;
                ConnectionsManager connectionsManager2 = ConnectionsManager.getInstance(tzaVar3.a);
                final TL_stars.TL_starGiftUnique tL_starGiftUnique3 = this.c;
                connectionsManager2.sendRequest(updatestargiftprice2, new RequestDelegate() {
                    @Override
                    public final void run(TLObject tLObject, final TLRPC.TL_error tL_error) {
                        switch (r5) {
                            case 0:
                                boolean z = tLObject instanceof TLRPC.Updates;
                                final tza tzaVar22 = tzaVar3;
                                final Runnable runnable22 = runnable2;
                                if (z) {
                                    fg7.s1(tzaVar22.a).Y3((TLRPC.Updates) tLObject, false);
                                    final TL_stars.TL_starGiftUnique tL_starGiftUnique22 = tL_starGiftUnique3;
                                    final nj njVar22 = njVar2;
                                    gl.d3(new Runnable() {
                                        @Override
                                        public final void run() {
                                            boolean z22;
                                            byte b = r5;
                                            oj ojVar = oj.a;
                                            oj ojVar2 = oj.b;
                                            Runnable runnable32 = runnable22;
                                            nj njVar32 = njVar22;
                                            TL_stars.TL_starGiftUnique tL_starGiftUnique32 = tL_starGiftUnique22;
                                            tza tzaVar32 = tzaVar22;
                                            boolean z3 = false;
                                            switch (b) {
                                                case 0:
                                                    tL_starGiftUnique32.flags |= 16;
                                                    if (njVar32.a == ojVar2) {
                                                        z22 = true;
                                                    } else {
                                                        z22 = false;
                                                    }
                                                    tL_starGiftUnique32.resale_ton_only = z22;
                                                    ArrayList<TL_stars.StarsAmount> arrayList = new ArrayList<>();
                                                    tL_starGiftUnique32.resell_amount = arrayList;
                                                    arrayList.add(njVar32.e(ojVar).q());
                                                    tL_starGiftUnique32.resell_amount.add(njVar32.e(ojVar2).q());
                                                    tzaVar32.W1.setResellPrice(njVar32);
                                                    fy8 fy8Var = tzaVar32.e3;
                                                    if (fy8Var != null) {
                                                        fy8Var.run();
                                                    }
                                                    if (runnable32 != null) {
                                                        runnable32.run();
                                                    }
                                                    tzaVar32.j().Q(2131623990, 36, ue6.a0(null, null, 2131749972, tzaVar32.n1())).j();
                                                    return;
                                                default:
                                                    tL_starGiftUnique32.flags |= 16;
                                                    if (njVar32.a == ojVar2) {
                                                        z3 = true;
                                                    }
                                                    tL_starGiftUnique32.resale_ton_only = z3;
                                                    ArrayList<TL_stars.StarsAmount> arrayList2 = new ArrayList<>();
                                                    tL_starGiftUnique32.resell_amount = arrayList2;
                                                    arrayList2.add(njVar32.e(ojVar).q());
                                                    tL_starGiftUnique32.resell_amount.add(njVar32.e(ojVar2).q());
                                                    tzaVar32.W1.setResellPrice(njVar32);
                                                    fy8 fy8Var2 = tzaVar32.e3;
                                                    if (fy8Var2 != null) {
                                                        fy8Var2.run();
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
                                        gl.d3(new ft6(tzaVar22, Long.parseLong(tL_error.text.substring(26)), runnable22, (byte) 26));
                                        return;
                                    } else {
                                        gl.d3(new Runnable() {
                                            @Override
                                            public final void run() {
                                                byte b = r4;
                                                Runnable runnable32 = runnable22;
                                                TLRPC.TL_error tL_error2 = tL_error;
                                                tza tzaVar32 = tzaVar22;
                                                switch (b) {
                                                    case 0:
                                                        tzaVar32.j().g0(tL_error2, false);
                                                        if (runnable32 != null) {
                                                            runnable32.run();
                                                            return;
                                                        }
                                                        return;
                                                    default:
                                                        tzaVar32.j().g0(tL_error2, false);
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
                                final tza tzaVar32 = tzaVar3;
                                final Runnable runnable3 = runnable2;
                                if (z2) {
                                    fg7.s1(tzaVar32.a).Y3((TLRPC.Updates) tLObject, false);
                                    final TL_stars.TL_starGiftUnique tL_starGiftUnique32 = tL_starGiftUnique3;
                                    final nj njVar3 = njVar2;
                                    gl.d3(new Runnable() {
                                        @Override
                                        public final void run() {
                                            boolean z22;
                                            byte b = r5;
                                            oj ojVar = oj.a;
                                            oj ojVar2 = oj.b;
                                            Runnable runnable32 = runnable3;
                                            nj njVar32 = njVar3;
                                            TL_stars.TL_starGiftUnique tL_starGiftUnique322 = tL_starGiftUnique32;
                                            tza tzaVar322 = tzaVar32;
                                            boolean z3 = false;
                                            switch (b) {
                                                case 0:
                                                    tL_starGiftUnique322.flags |= 16;
                                                    if (njVar32.a == ojVar2) {
                                                        z22 = true;
                                                    } else {
                                                        z22 = false;
                                                    }
                                                    tL_starGiftUnique322.resale_ton_only = z22;
                                                    ArrayList<TL_stars.StarsAmount> arrayList = new ArrayList<>();
                                                    tL_starGiftUnique322.resell_amount = arrayList;
                                                    arrayList.add(njVar32.e(ojVar).q());
                                                    tL_starGiftUnique322.resell_amount.add(njVar32.e(ojVar2).q());
                                                    tzaVar322.W1.setResellPrice(njVar32);
                                                    fy8 fy8Var = tzaVar322.e3;
                                                    if (fy8Var != null) {
                                                        fy8Var.run();
                                                    }
                                                    if (runnable32 != null) {
                                                        runnable32.run();
                                                    }
                                                    tzaVar322.j().Q(2131623990, 36, ue6.a0(null, null, 2131749972, tzaVar322.n1())).j();
                                                    return;
                                                default:
                                                    tL_starGiftUnique322.flags |= 16;
                                                    if (njVar32.a == ojVar2) {
                                                        z3 = true;
                                                    }
                                                    tL_starGiftUnique322.resale_ton_only = z3;
                                                    ArrayList<TL_stars.StarsAmount> arrayList2 = new ArrayList<>();
                                                    tL_starGiftUnique322.resell_amount = arrayList2;
                                                    arrayList2.add(njVar32.e(ojVar).q());
                                                    tL_starGiftUnique322.resell_amount.add(njVar32.e(ojVar2).q());
                                                    tzaVar322.W1.setResellPrice(njVar32);
                                                    fy8 fy8Var2 = tzaVar322.e3;
                                                    if (fy8Var2 != null) {
                                                        fy8Var2.run();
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
                                    gl.d3(new Runnable() {
                                        @Override
                                        public final void run() {
                                            byte b = r4;
                                            Runnable runnable32 = runnable3;
                                            TLRPC.TL_error tL_error2 = tL_error;
                                            tza tzaVar322 = tzaVar32;
                                            switch (b) {
                                                case 0:
                                                    tzaVar322.j().g0(tL_error2, false);
                                                    if (runnable32 != null) {
                                                        runnable32.run();
                                                        return;
                                                    }
                                                    return;
                                                default:
                                                    tzaVar322.j().g0(tL_error2, false);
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
