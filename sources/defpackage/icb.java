package defpackage;

import java.util.ArrayList;
import java.util.HashSet;
import org.telegram.tgnet.ConnectionsManager;
import org.telegram.tgnet.RequestDelegate;
import org.telegram.tgnet.TLObject;
import org.telegram.tgnet.TLRPC;
import org.telegram.tgnet.tl.TL_stars;
import org.telegram.tlgen.TLMethod_payments_updateStarGiftPrice;
public final class icb implements dyc {
    public final byte a;
    public final meb b;
    public final TL_stars.TL_starGiftUnique c;

    public icb(meb mebVar, TL_stars.TL_starGiftUnique tL_starGiftUnique, byte b) {
        this.a = b;
        this.b = mebVar;
        this.c = tL_starGiftUnique;
    }

    @Override
    public final void a(Object obj, Object obj2) {
        TL_stars.StarGift starGift;
        switch (this.a) {
            case 0:
                final jl jlVar = (jl) obj;
                final Runnable runnable = (Runnable) obj2;
                TL_stars.StarsAmount q = jlVar.q();
                TLMethod_payments_updateStarGiftPrice tLMethod_payments_updateStarGiftPrice = new TLMethod_payments_updateStarGiftPrice();
                final meb mebVar = this.b;
                tLMethod_payments_updateStarGiftPrice.stargift = mebVar.t1();
                tLMethod_payments_updateStarGiftPrice.resell_amount = q;
                ConnectionsManager connectionsManager = ConnectionsManager.getInstance(mebVar.a);
                final TL_stars.TL_starGiftUnique tL_starGiftUnique = this.c;
                connectionsManager.sendRequest(tLMethod_payments_updateStarGiftPrice, new RequestDelegate() {
                    @Override
                    public final void run(TLObject tLObject, final TLRPC.TL_error tL_error) {
                        switch (r5) {
                            case 0:
                                boolean z = tLObject instanceof TLRPC.Updates;
                                final meb mebVar2 = mebVar;
                                final Runnable runnable2 = runnable;
                                if (z) {
                                    pq7.v1(mebVar2.a).d4((TLRPC.Updates) tLObject, false);
                                    final TL_stars.TL_starGiftUnique tL_starGiftUnique2 = tL_starGiftUnique;
                                    final jl jlVar2 = jlVar;
                                    cn.g3(new Runnable() {
                                        @Override
                                        public final void run() {
                                            boolean z2;
                                            byte b = r5;
                                            kl klVar = kl.a;
                                            kl klVar2 = kl.b;
                                            Runnable runnable3 = runnable2;
                                            jl jlVar3 = jlVar2;
                                            TL_stars.TL_starGiftUnique tL_starGiftUnique3 = tL_starGiftUnique2;
                                            meb mebVar3 = mebVar2;
                                            boolean z3 = false;
                                            switch (b) {
                                                case 0:
                                                    tL_starGiftUnique3.flags |= 16;
                                                    if (jlVar3.a == klVar2) {
                                                        z3 = true;
                                                    }
                                                    tL_starGiftUnique3.resale_ton_only = z3;
                                                    ArrayList<TL_stars.StarsAmount> arrayList = new ArrayList<>();
                                                    tL_starGiftUnique3.resell_amount = arrayList;
                                                    arrayList.add(jlVar3.e(klVar).q());
                                                    tL_starGiftUnique3.resell_amount.add(jlVar3.e(klVar2).q());
                                                    mebVar3.Z1.setResellPrice(jlVar3);
                                                    eb9 eb9Var = mebVar3.o3;
                                                    if (eb9Var != null) {
                                                        eb9Var.run();
                                                    }
                                                    if (runnable3 != null) {
                                                        runnable3.run();
                                                        return;
                                                    }
                                                    return;
                                                default:
                                                    tL_starGiftUnique3.flags |= 16;
                                                    if (jlVar3.a == klVar2) {
                                                        z2 = true;
                                                    } else {
                                                        z2 = false;
                                                    }
                                                    tL_starGiftUnique3.resale_ton_only = z2;
                                                    ArrayList<TL_stars.StarsAmount> arrayList2 = new ArrayList<>();
                                                    tL_starGiftUnique3.resell_amount = arrayList2;
                                                    arrayList2.add(jlVar3.e(klVar).q());
                                                    tL_starGiftUnique3.resell_amount.add(jlVar3.e(klVar2).q());
                                                    mebVar3.Z1.setResellPrice(jlVar3);
                                                    eb9 eb9Var2 = mebVar3.o3;
                                                    if (eb9Var2 != null) {
                                                        eb9Var2.run();
                                                    }
                                                    if (runnable3 != null) {
                                                        runnable3.run();
                                                    }
                                                    mebVar3.j().Q(2131623990, 36, xo6.a0(null, null, 2131749900, mebVar3.r1())).j();
                                                    return;
                                            }
                                        }
                                    });
                                    return;
                                } else if (tL_error != null) {
                                    cn.g3(new Runnable() {
                                        @Override
                                        public final void run() {
                                            byte b = r4;
                                            Runnable runnable3 = runnable2;
                                            TLRPC.TL_error tL_error2 = tL_error;
                                            meb mebVar3 = mebVar2;
                                            switch (b) {
                                                case 0:
                                                    mebVar3.j().g0(tL_error2, false);
                                                    if (runnable3 != null) {
                                                        runnable3.run();
                                                        return;
                                                    }
                                                    return;
                                                default:
                                                    mebVar3.j().g0(tL_error2, false);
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
                                boolean z2 = tLObject instanceof TLRPC.Updates;
                                final meb mebVar3 = mebVar;
                                final Runnable runnable3 = runnable;
                                if (z2) {
                                    pq7.v1(mebVar3.a).d4((TLRPC.Updates) tLObject, false);
                                    final TL_stars.TL_starGiftUnique tL_starGiftUnique3 = tL_starGiftUnique;
                                    final jl jlVar3 = jlVar;
                                    cn.g3(new Runnable() {
                                        @Override
                                        public final void run() {
                                            boolean z22;
                                            byte b = r5;
                                            kl klVar = kl.a;
                                            kl klVar2 = kl.b;
                                            Runnable runnable32 = runnable3;
                                            jl jlVar32 = jlVar3;
                                            TL_stars.TL_starGiftUnique tL_starGiftUnique32 = tL_starGiftUnique3;
                                            meb mebVar32 = mebVar3;
                                            boolean z3 = false;
                                            switch (b) {
                                                case 0:
                                                    tL_starGiftUnique32.flags |= 16;
                                                    if (jlVar32.a == klVar2) {
                                                        z3 = true;
                                                    }
                                                    tL_starGiftUnique32.resale_ton_only = z3;
                                                    ArrayList<TL_stars.StarsAmount> arrayList = new ArrayList<>();
                                                    tL_starGiftUnique32.resell_amount = arrayList;
                                                    arrayList.add(jlVar32.e(klVar).q());
                                                    tL_starGiftUnique32.resell_amount.add(jlVar32.e(klVar2).q());
                                                    mebVar32.Z1.setResellPrice(jlVar32);
                                                    eb9 eb9Var = mebVar32.o3;
                                                    if (eb9Var != null) {
                                                        eb9Var.run();
                                                    }
                                                    if (runnable32 != null) {
                                                        runnable32.run();
                                                        return;
                                                    }
                                                    return;
                                                default:
                                                    tL_starGiftUnique32.flags |= 16;
                                                    if (jlVar32.a == klVar2) {
                                                        z22 = true;
                                                    } else {
                                                        z22 = false;
                                                    }
                                                    tL_starGiftUnique32.resale_ton_only = z22;
                                                    ArrayList<TL_stars.StarsAmount> arrayList2 = new ArrayList<>();
                                                    tL_starGiftUnique32.resell_amount = arrayList2;
                                                    arrayList2.add(jlVar32.e(klVar).q());
                                                    tL_starGiftUnique32.resell_amount.add(jlVar32.e(klVar2).q());
                                                    mebVar32.Z1.setResellPrice(jlVar32);
                                                    eb9 eb9Var2 = mebVar32.o3;
                                                    if (eb9Var2 != null) {
                                                        eb9Var2.run();
                                                    }
                                                    if (runnable32 != null) {
                                                        runnable32.run();
                                                    }
                                                    mebVar32.j().Q(2131623990, 36, xo6.a0(null, null, 2131749900, mebVar32.r1())).j();
                                                    return;
                                            }
                                        }
                                    });
                                    return;
                                } else if (tL_error != null) {
                                    if (tL_error.text.startsWith("STARGIFT_RESELL_TOO_EARLY_")) {
                                        cn.g3(new wya(mebVar3, Long.parseLong(tL_error.text.substring(26)), runnable3, (byte) 2));
                                        return;
                                    } else {
                                        cn.g3(new Runnable() {
                                            @Override
                                            public final void run() {
                                                byte b = r4;
                                                Runnable runnable32 = runnable3;
                                                TLRPC.TL_error tL_error2 = tL_error;
                                                meb mebVar32 = mebVar3;
                                                switch (b) {
                                                    case 0:
                                                        mebVar32.j().g0(tL_error2, false);
                                                        if (runnable32 != null) {
                                                            runnable32.run();
                                                            return;
                                                        }
                                                        return;
                                                    default:
                                                        mebVar32.j().g0(tL_error2, false);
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
                kyc kycVar = (kyc) obj;
                Boolean bool = (Boolean) obj2;
                meb mebVar2 = this.b;
                xu9 xu9Var = mebVar2.X2;
                TL_stars.TL_starGiftUnique tL_starGiftUnique2 = this.c;
                if (xu9Var == null) {
                    xu9 xu9Var2 = new xu9(mebVar2.a, tL_starGiftUnique2.gift_id);
                    mebVar2.X2 = xu9Var2;
                    xu9Var2.a();
                }
                HashSet hashSet = new HashSet();
                int i = 0;
                while (true) {
                    jdb[] jdbVarArr = mebVar2.Z1.Q.n;
                    if (i < jdbVarArr.length) {
                        TL_stars.StarGift starGift2 = jdbVarArr[i].r;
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
                        yu9 yu9Var = new yu9(mebVar2.getContext(), tL_starGiftUnique2.title, mebVar2.X2);
                        yu9Var.e2.addAll(hashSet);
                        yu9Var.g2.O(true);
                        yu9Var.f2 = bool.booleanValue();
                        yu9Var.Y1.set(cn.W2(xo6.G(4 - hashSet.size(), "GiftCraftSelect", new Object[0])));
                        yu9Var.c2 = new ga2(kycVar, (byte) 4);
                        yu9Var.d2 = new gr1(mebVar2, kycVar, (byte) 2);
                        yu9Var.a2 = new cbb(mebVar2, (byte) 1);
                        yu9Var.b2 = new tab(mebVar2, (byte) 5);
                        yu9Var.show();
                        return;
                    }
                }
            default:
                final jl jlVar2 = (jl) obj;
                final Runnable runnable2 = (Runnable) obj2;
                TL_stars.StarsAmount q2 = jlVar2.q();
                TLMethod_payments_updateStarGiftPrice tLMethod_payments_updateStarGiftPrice2 = new TLMethod_payments_updateStarGiftPrice();
                final meb mebVar3 = this.b;
                tLMethod_payments_updateStarGiftPrice2.stargift = mebVar3.t1();
                tLMethod_payments_updateStarGiftPrice2.resell_amount = q2;
                ConnectionsManager connectionsManager2 = ConnectionsManager.getInstance(mebVar3.a);
                final TL_stars.TL_starGiftUnique tL_starGiftUnique3 = this.c;
                connectionsManager2.sendRequest(tLMethod_payments_updateStarGiftPrice2, new RequestDelegate() {
                    @Override
                    public final void run(TLObject tLObject, final TLRPC.TL_error tL_error) {
                        switch (r5) {
                            case 0:
                                boolean z = tLObject instanceof TLRPC.Updates;
                                final meb mebVar22 = mebVar3;
                                final Runnable runnable22 = runnable2;
                                if (z) {
                                    pq7.v1(mebVar22.a).d4((TLRPC.Updates) tLObject, false);
                                    final TL_stars.TL_starGiftUnique tL_starGiftUnique22 = tL_starGiftUnique3;
                                    final jl jlVar22 = jlVar2;
                                    cn.g3(new Runnable() {
                                        @Override
                                        public final void run() {
                                            boolean z22;
                                            byte b = r5;
                                            kl klVar = kl.a;
                                            kl klVar2 = kl.b;
                                            Runnable runnable32 = runnable22;
                                            jl jlVar32 = jlVar22;
                                            TL_stars.TL_starGiftUnique tL_starGiftUnique32 = tL_starGiftUnique22;
                                            meb mebVar32 = mebVar22;
                                            boolean z3 = false;
                                            switch (b) {
                                                case 0:
                                                    tL_starGiftUnique32.flags |= 16;
                                                    if (jlVar32.a == klVar2) {
                                                        z3 = true;
                                                    }
                                                    tL_starGiftUnique32.resale_ton_only = z3;
                                                    ArrayList<TL_stars.StarsAmount> arrayList = new ArrayList<>();
                                                    tL_starGiftUnique32.resell_amount = arrayList;
                                                    arrayList.add(jlVar32.e(klVar).q());
                                                    tL_starGiftUnique32.resell_amount.add(jlVar32.e(klVar2).q());
                                                    mebVar32.Z1.setResellPrice(jlVar32);
                                                    eb9 eb9Var = mebVar32.o3;
                                                    if (eb9Var != null) {
                                                        eb9Var.run();
                                                    }
                                                    if (runnable32 != null) {
                                                        runnable32.run();
                                                        return;
                                                    }
                                                    return;
                                                default:
                                                    tL_starGiftUnique32.flags |= 16;
                                                    if (jlVar32.a == klVar2) {
                                                        z22 = true;
                                                    } else {
                                                        z22 = false;
                                                    }
                                                    tL_starGiftUnique32.resale_ton_only = z22;
                                                    ArrayList<TL_stars.StarsAmount> arrayList2 = new ArrayList<>();
                                                    tL_starGiftUnique32.resell_amount = arrayList2;
                                                    arrayList2.add(jlVar32.e(klVar).q());
                                                    tL_starGiftUnique32.resell_amount.add(jlVar32.e(klVar2).q());
                                                    mebVar32.Z1.setResellPrice(jlVar32);
                                                    eb9 eb9Var2 = mebVar32.o3;
                                                    if (eb9Var2 != null) {
                                                        eb9Var2.run();
                                                    }
                                                    if (runnable32 != null) {
                                                        runnable32.run();
                                                    }
                                                    mebVar32.j().Q(2131623990, 36, xo6.a0(null, null, 2131749900, mebVar32.r1())).j();
                                                    return;
                                            }
                                        }
                                    });
                                    return;
                                } else if (tL_error != null) {
                                    cn.g3(new Runnable() {
                                        @Override
                                        public final void run() {
                                            byte b = r4;
                                            Runnable runnable32 = runnable22;
                                            TLRPC.TL_error tL_error2 = tL_error;
                                            meb mebVar32 = mebVar22;
                                            switch (b) {
                                                case 0:
                                                    mebVar32.j().g0(tL_error2, false);
                                                    if (runnable32 != null) {
                                                        runnable32.run();
                                                        return;
                                                    }
                                                    return;
                                                default:
                                                    mebVar32.j().g0(tL_error2, false);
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
                                boolean z2 = tLObject instanceof TLRPC.Updates;
                                final meb mebVar32 = mebVar3;
                                final Runnable runnable3 = runnable2;
                                if (z2) {
                                    pq7.v1(mebVar32.a).d4((TLRPC.Updates) tLObject, false);
                                    final TL_stars.TL_starGiftUnique tL_starGiftUnique32 = tL_starGiftUnique3;
                                    final jl jlVar3 = jlVar2;
                                    cn.g3(new Runnable() {
                                        @Override
                                        public final void run() {
                                            boolean z22;
                                            byte b = r5;
                                            kl klVar = kl.a;
                                            kl klVar2 = kl.b;
                                            Runnable runnable32 = runnable3;
                                            jl jlVar32 = jlVar3;
                                            TL_stars.TL_starGiftUnique tL_starGiftUnique322 = tL_starGiftUnique32;
                                            meb mebVar322 = mebVar32;
                                            boolean z3 = false;
                                            switch (b) {
                                                case 0:
                                                    tL_starGiftUnique322.flags |= 16;
                                                    if (jlVar32.a == klVar2) {
                                                        z3 = true;
                                                    }
                                                    tL_starGiftUnique322.resale_ton_only = z3;
                                                    ArrayList<TL_stars.StarsAmount> arrayList = new ArrayList<>();
                                                    tL_starGiftUnique322.resell_amount = arrayList;
                                                    arrayList.add(jlVar32.e(klVar).q());
                                                    tL_starGiftUnique322.resell_amount.add(jlVar32.e(klVar2).q());
                                                    mebVar322.Z1.setResellPrice(jlVar32);
                                                    eb9 eb9Var = mebVar322.o3;
                                                    if (eb9Var != null) {
                                                        eb9Var.run();
                                                    }
                                                    if (runnable32 != null) {
                                                        runnable32.run();
                                                        return;
                                                    }
                                                    return;
                                                default:
                                                    tL_starGiftUnique322.flags |= 16;
                                                    if (jlVar32.a == klVar2) {
                                                        z22 = true;
                                                    } else {
                                                        z22 = false;
                                                    }
                                                    tL_starGiftUnique322.resale_ton_only = z22;
                                                    ArrayList<TL_stars.StarsAmount> arrayList2 = new ArrayList<>();
                                                    tL_starGiftUnique322.resell_amount = arrayList2;
                                                    arrayList2.add(jlVar32.e(klVar).q());
                                                    tL_starGiftUnique322.resell_amount.add(jlVar32.e(klVar2).q());
                                                    mebVar322.Z1.setResellPrice(jlVar32);
                                                    eb9 eb9Var2 = mebVar322.o3;
                                                    if (eb9Var2 != null) {
                                                        eb9Var2.run();
                                                    }
                                                    if (runnable32 != null) {
                                                        runnable32.run();
                                                    }
                                                    mebVar322.j().Q(2131623990, 36, xo6.a0(null, null, 2131749900, mebVar322.r1())).j();
                                                    return;
                                            }
                                        }
                                    });
                                    return;
                                } else if (tL_error != null) {
                                    if (tL_error.text.startsWith("STARGIFT_RESELL_TOO_EARLY_")) {
                                        cn.g3(new wya(mebVar32, Long.parseLong(tL_error.text.substring(26)), runnable3, (byte) 2));
                                        return;
                                    } else {
                                        cn.g3(new Runnable() {
                                            @Override
                                            public final void run() {
                                                byte b = r4;
                                                Runnable runnable32 = runnable3;
                                                TLRPC.TL_error tL_error2 = tL_error;
                                                meb mebVar322 = mebVar32;
                                                switch (b) {
                                                    case 0:
                                                        mebVar322.j().g0(tL_error2, false);
                                                        if (runnable32 != null) {
                                                            runnable32.run();
                                                            return;
                                                        }
                                                        return;
                                                    default:
                                                        mebVar322.j().g0(tL_error2, false);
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
        }
    }
}
