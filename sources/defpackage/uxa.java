package defpackage;

import java.util.ArrayList;
import java.util.HashSet;
import org.telegram.tgnet.ConnectionsManager;
import org.telegram.tgnet.RequestDelegate;
import org.telegram.tgnet.TLObject;
import org.telegram.tgnet.TLRPC;
import org.telegram.tgnet.tl.TL_stars;
public final class uxa implements lhc {
    public final byte a;
    public final wza b;
    public final TL_stars.TL_starGiftUnique c;

    public uxa(wza wzaVar, TL_stars.TL_starGiftUnique tL_starGiftUnique, byte b) {
        this.a = b;
        this.b = wzaVar;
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
                final wza wzaVar = this.b;
                updatestargiftprice.stargift = wzaVar.p1();
                updatestargiftprice.resell_amount = q;
                ConnectionsManager connectionsManager = ConnectionsManager.getInstance(wzaVar.a);
                final TL_stars.TL_starGiftUnique tL_starGiftUnique = this.c;
                connectionsManager.sendRequest(updatestargiftprice, new RequestDelegate() {
                    @Override
                    public final void run(TLObject tLObject, final TLRPC.TL_error tL_error) {
                        switch (r5) {
                            case 0:
                                boolean z = tLObject instanceof TLRPC.Updates;
                                final wza wzaVar2 = wzaVar;
                                final Runnable runnable2 = runnable;
                                if (z) {
                                    fg7.s1(wzaVar2.a).Y3((TLRPC.Updates) tLObject, false);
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
                                            wza wzaVar3 = wzaVar2;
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
                                                    wzaVar3.W1.setResellPrice(njVar3);
                                                    iy8 iy8Var = wzaVar3.e3;
                                                    if (iy8Var != null) {
                                                        iy8Var.run();
                                                    }
                                                    if (runnable3 != null) {
                                                        runnable3.run();
                                                    }
                                                    wzaVar3.j().Q(2131623990, 36, ve6.a0(null, null, 2131749972, wzaVar3.n1())).j();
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
                                                    wzaVar3.W1.setResellPrice(njVar3);
                                                    iy8 iy8Var2 = wzaVar3.e3;
                                                    if (iy8Var2 != null) {
                                                        iy8Var2.run();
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
                                        gl.d3(new gt6(wzaVar2, Long.parseLong(tL_error.text.substring(26)), runnable2, (byte) 26));
                                        return;
                                    } else {
                                        gl.d3(new Runnable() {
                                            @Override
                                            public final void run() {
                                                byte b = r4;
                                                Runnable runnable3 = runnable2;
                                                TLRPC.TL_error tL_error2 = tL_error;
                                                wza wzaVar3 = wzaVar2;
                                                switch (b) {
                                                    case 0:
                                                        wzaVar3.j().g0(tL_error2, false);
                                                        if (runnable3 != null) {
                                                            runnable3.run();
                                                            return;
                                                        }
                                                        return;
                                                    default:
                                                        wzaVar3.j().g0(tL_error2, false);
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
                                final wza wzaVar3 = wzaVar;
                                final Runnable runnable3 = runnable;
                                if (z2) {
                                    fg7.s1(wzaVar3.a).Y3((TLRPC.Updates) tLObject, false);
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
                                            wza wzaVar32 = wzaVar3;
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
                                                    wzaVar32.W1.setResellPrice(njVar32);
                                                    iy8 iy8Var = wzaVar32.e3;
                                                    if (iy8Var != null) {
                                                        iy8Var.run();
                                                    }
                                                    if (runnable32 != null) {
                                                        runnable32.run();
                                                    }
                                                    wzaVar32.j().Q(2131623990, 36, ve6.a0(null, null, 2131749972, wzaVar32.n1())).j();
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
                                                    wzaVar32.W1.setResellPrice(njVar32);
                                                    iy8 iy8Var2 = wzaVar32.e3;
                                                    if (iy8Var2 != null) {
                                                        iy8Var2.run();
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
                                            wza wzaVar32 = wzaVar3;
                                            switch (b) {
                                                case 0:
                                                    wzaVar32.j().g0(tL_error2, false);
                                                    if (runnable32 != null) {
                                                        runnable32.run();
                                                        return;
                                                    }
                                                    return;
                                                default:
                                                    wzaVar32.j().g0(tL_error2, false);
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
                shc shcVar = (shc) obj;
                Boolean bool = (Boolean) obj2;
                wza wzaVar2 = this.b;
                gi9 gi9Var = wzaVar2.N2;
                TL_stars.TL_starGiftUnique tL_starGiftUnique2 = this.c;
                if (gi9Var == null) {
                    gi9 gi9Var2 = new gi9(wzaVar2.a, tL_starGiftUnique2.gift_id);
                    wzaVar2.N2 = gi9Var2;
                    gi9Var2.a();
                }
                HashSet hashSet = new HashSet();
                int i = 0;
                while (true) {
                    tya[] tyaVarArr = wzaVar2.W1.N.n;
                    if (i < tyaVarArr.length) {
                        TL_stars.StarGift starGift2 = tyaVarArr[i].h;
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
                        hi9 hi9Var = new hi9(wzaVar2.getContext(), tL_starGiftUnique2.title, wzaVar2.N2);
                        hi9Var.X1.addAll(hashSet);
                        hi9Var.Z1.O(true);
                        hi9Var.Y1 = bool.booleanValue();
                        hi9Var.V1.set(gl.T2(ve6.G(4 - hashSet.size(), "GiftCraftSelect", new Object[0])));
                        hi9Var.W1 = new n72(shcVar, (byte) 4);
                        hi9Var.show();
                        return;
                    }
                }
            default:
                final nj njVar2 = (nj) obj;
                final Runnable runnable2 = (Runnable) obj2;
                TL_stars.StarsAmount q2 = njVar2.q();
                TL_stars.updateStarGiftPrice updatestargiftprice2 = new TL_stars.updateStarGiftPrice();
                final wza wzaVar3 = this.b;
                updatestargiftprice2.stargift = wzaVar3.p1();
                updatestargiftprice2.resell_amount = q2;
                ConnectionsManager connectionsManager2 = ConnectionsManager.getInstance(wzaVar3.a);
                final TL_stars.TL_starGiftUnique tL_starGiftUnique3 = this.c;
                connectionsManager2.sendRequest(updatestargiftprice2, new RequestDelegate() {
                    @Override
                    public final void run(TLObject tLObject, final TLRPC.TL_error tL_error) {
                        switch (r5) {
                            case 0:
                                boolean z = tLObject instanceof TLRPC.Updates;
                                final wza wzaVar22 = wzaVar3;
                                final Runnable runnable22 = runnable2;
                                if (z) {
                                    fg7.s1(wzaVar22.a).Y3((TLRPC.Updates) tLObject, false);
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
                                            wza wzaVar32 = wzaVar22;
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
                                                    wzaVar32.W1.setResellPrice(njVar32);
                                                    iy8 iy8Var = wzaVar32.e3;
                                                    if (iy8Var != null) {
                                                        iy8Var.run();
                                                    }
                                                    if (runnable32 != null) {
                                                        runnable32.run();
                                                    }
                                                    wzaVar32.j().Q(2131623990, 36, ve6.a0(null, null, 2131749972, wzaVar32.n1())).j();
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
                                                    wzaVar32.W1.setResellPrice(njVar32);
                                                    iy8 iy8Var2 = wzaVar32.e3;
                                                    if (iy8Var2 != null) {
                                                        iy8Var2.run();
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
                                        gl.d3(new gt6(wzaVar22, Long.parseLong(tL_error.text.substring(26)), runnable22, (byte) 26));
                                        return;
                                    } else {
                                        gl.d3(new Runnable() {
                                            @Override
                                            public final void run() {
                                                byte b = r4;
                                                Runnable runnable32 = runnable22;
                                                TLRPC.TL_error tL_error2 = tL_error;
                                                wza wzaVar32 = wzaVar22;
                                                switch (b) {
                                                    case 0:
                                                        wzaVar32.j().g0(tL_error2, false);
                                                        if (runnable32 != null) {
                                                            runnable32.run();
                                                            return;
                                                        }
                                                        return;
                                                    default:
                                                        wzaVar32.j().g0(tL_error2, false);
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
                                final wza wzaVar32 = wzaVar3;
                                final Runnable runnable3 = runnable2;
                                if (z2) {
                                    fg7.s1(wzaVar32.a).Y3((TLRPC.Updates) tLObject, false);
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
                                            wza wzaVar322 = wzaVar32;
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
                                                    wzaVar322.W1.setResellPrice(njVar32);
                                                    iy8 iy8Var = wzaVar322.e3;
                                                    if (iy8Var != null) {
                                                        iy8Var.run();
                                                    }
                                                    if (runnable32 != null) {
                                                        runnable32.run();
                                                    }
                                                    wzaVar322.j().Q(2131623990, 36, ve6.a0(null, null, 2131749972, wzaVar322.n1())).j();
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
                                                    wzaVar322.W1.setResellPrice(njVar32);
                                                    iy8 iy8Var2 = wzaVar322.e3;
                                                    if (iy8Var2 != null) {
                                                        iy8Var2.run();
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
                                            wza wzaVar322 = wzaVar32;
                                            switch (b) {
                                                case 0:
                                                    wzaVar322.j().g0(tL_error2, false);
                                                    if (runnable32 != null) {
                                                        runnable32.run();
                                                        return;
                                                    }
                                                    return;
                                                default:
                                                    wzaVar322.j().g0(tL_error2, false);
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
