package defpackage;

import java.util.ArrayList;
import java.util.HashSet;
import org.telegram.tgnet.ConnectionsManager;
import org.telegram.tgnet.RequestDelegate;
import org.telegram.tgnet.TLMethod;
import org.telegram.tgnet.TLObject;
import org.telegram.tgnet.TLRPC;
import org.telegram.tgnet.tl.TL_stars;
public final class s2b implements nbf {
    public final byte a;
    public final v4b b;
    public final TL_stars.TL_starGiftUnique c;

    public s2b(v4b v4bVar, TL_stars.TL_starGiftUnique tL_starGiftUnique, byte b) {
        this.a = b;
        this.b = v4bVar;
        this.c = tL_starGiftUnique;
    }

    @Override
    public final void a(Object obj, Object obj2) {
        TL_stars.StarGift starGift;
        switch (this.a) {
            case 0:
                final uk ukVar = (uk) obj;
                final Runnable runnable = (Runnable) obj2;
                TL_stars.StarsAmount q = ukVar.q();
                ?? tLMethod = new TLMethod();
                final v4b v4bVar = this.b;
                tLMethod.stargift = v4bVar.t1();
                tLMethod.resell_amount = q;
                ConnectionsManager connectionsManager = ConnectionsManager.getInstance(v4bVar.a);
                final TL_stars.TL_starGiftUnique tL_starGiftUnique = this.c;
                connectionsManager.sendRequest(tLMethod, new RequestDelegate() {
                    @Override
                    public final void run(TLObject tLObject, final TLRPC.TL_error tL_error) {
                        switch (r5) {
                            case 0:
                                boolean z = tLObject instanceof y1d;
                                final v4b v4bVar2 = v4bVar;
                                final Runnable runnable2 = runnable;
                                if (z) {
                                    mk7.w1(v4bVar2.a).d4((y1d) tLObject, false);
                                    final TL_stars.TL_starGiftUnique tL_starGiftUnique2 = tL_starGiftUnique;
                                    final uk ukVar2 = ukVar;
                                    nm.h3(new Runnable() {
                                        @Override
                                        public final void run() {
                                            boolean z2;
                                            byte b = r5;
                                            vk vkVar = vk.a;
                                            vk vkVar2 = vk.b;
                                            Runnable runnable3 = runnable2;
                                            uk ukVar3 = ukVar2;
                                            TL_stars.TL_starGiftUnique tL_starGiftUnique3 = tL_starGiftUnique2;
                                            v4b v4bVar3 = v4bVar2;
                                            boolean z3 = false;
                                            switch (b) {
                                                case 0:
                                                    tL_starGiftUnique3.flags |= 16;
                                                    if (ukVar3.a == vkVar2) {
                                                        z3 = true;
                                                    }
                                                    tL_starGiftUnique3.resale_ton_only = z3;
                                                    ArrayList<TL_stars.StarsAmount> arrayList = new ArrayList<>();
                                                    tL_starGiftUnique3.resell_amount = arrayList;
                                                    arrayList.add(ukVar3.e(vkVar).q());
                                                    tL_starGiftUnique3.resell_amount.add(ukVar3.e(vkVar2).q());
                                                    v4bVar3.Z1.setResellPrice(ukVar3);
                                                    y39 y39Var = v4bVar3.o3;
                                                    if (y39Var != null) {
                                                        y39Var.run();
                                                    }
                                                    if (runnable3 != null) {
                                                        runnable3.run();
                                                        return;
                                                    }
                                                    return;
                                                default:
                                                    tL_starGiftUnique3.flags |= 16;
                                                    if (ukVar3.a == vkVar2) {
                                                        z2 = true;
                                                    } else {
                                                        z2 = false;
                                                    }
                                                    tL_starGiftUnique3.resale_ton_only = z2;
                                                    ArrayList<TL_stars.StarsAmount> arrayList2 = new ArrayList<>();
                                                    tL_starGiftUnique3.resell_amount = arrayList2;
                                                    arrayList2.add(ukVar3.e(vkVar).q());
                                                    tL_starGiftUnique3.resell_amount.add(ukVar3.e(vkVar2).q());
                                                    v4bVar3.Z1.setResellPrice(ukVar3);
                                                    y39 y39Var2 = v4bVar3.o3;
                                                    if (y39Var2 != null) {
                                                        y39Var2.run();
                                                    }
                                                    if (runnable3 != null) {
                                                        runnable3.run();
                                                    }
                                                    v4bVar3.i().Q(2131623990, 36, fj6.a0(null, null, 2131749899, v4bVar3.r1())).j();
                                                    return;
                                            }
                                        }
                                    });
                                    return;
                                } else if (tL_error != null) {
                                    nm.h3(new Runnable() {
                                        @Override
                                        public final void run() {
                                            byte b = r4;
                                            Runnable runnable3 = runnable2;
                                            TLRPC.TL_error tL_error2 = tL_error;
                                            v4b v4bVar3 = v4bVar2;
                                            switch (b) {
                                                case 0:
                                                    v4bVar3.i().g0(tL_error2, false);
                                                    if (runnable3 != null) {
                                                        runnable3.run();
                                                        return;
                                                    }
                                                    return;
                                                default:
                                                    v4bVar3.i().g0(tL_error2, false);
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
                                boolean z2 = tLObject instanceof y1d;
                                final v4b v4bVar3 = v4bVar;
                                final Runnable runnable3 = runnable;
                                if (z2) {
                                    mk7.w1(v4bVar3.a).d4((y1d) tLObject, false);
                                    final TL_stars.TL_starGiftUnique tL_starGiftUnique3 = tL_starGiftUnique;
                                    final uk ukVar3 = ukVar;
                                    nm.h3(new Runnable() {
                                        @Override
                                        public final void run() {
                                            boolean z22;
                                            byte b = r5;
                                            vk vkVar = vk.a;
                                            vk vkVar2 = vk.b;
                                            Runnable runnable32 = runnable3;
                                            uk ukVar32 = ukVar3;
                                            TL_stars.TL_starGiftUnique tL_starGiftUnique32 = tL_starGiftUnique3;
                                            v4b v4bVar32 = v4bVar3;
                                            boolean z3 = false;
                                            switch (b) {
                                                case 0:
                                                    tL_starGiftUnique32.flags |= 16;
                                                    if (ukVar32.a == vkVar2) {
                                                        z3 = true;
                                                    }
                                                    tL_starGiftUnique32.resale_ton_only = z3;
                                                    ArrayList<TL_stars.StarsAmount> arrayList = new ArrayList<>();
                                                    tL_starGiftUnique32.resell_amount = arrayList;
                                                    arrayList.add(ukVar32.e(vkVar).q());
                                                    tL_starGiftUnique32.resell_amount.add(ukVar32.e(vkVar2).q());
                                                    v4bVar32.Z1.setResellPrice(ukVar32);
                                                    y39 y39Var = v4bVar32.o3;
                                                    if (y39Var != null) {
                                                        y39Var.run();
                                                    }
                                                    if (runnable32 != null) {
                                                        runnable32.run();
                                                        return;
                                                    }
                                                    return;
                                                default:
                                                    tL_starGiftUnique32.flags |= 16;
                                                    if (ukVar32.a == vkVar2) {
                                                        z22 = true;
                                                    } else {
                                                        z22 = false;
                                                    }
                                                    tL_starGiftUnique32.resale_ton_only = z22;
                                                    ArrayList<TL_stars.StarsAmount> arrayList2 = new ArrayList<>();
                                                    tL_starGiftUnique32.resell_amount = arrayList2;
                                                    arrayList2.add(ukVar32.e(vkVar).q());
                                                    tL_starGiftUnique32.resell_amount.add(ukVar32.e(vkVar2).q());
                                                    v4bVar32.Z1.setResellPrice(ukVar32);
                                                    y39 y39Var2 = v4bVar32.o3;
                                                    if (y39Var2 != null) {
                                                        y39Var2.run();
                                                    }
                                                    if (runnable32 != null) {
                                                        runnable32.run();
                                                    }
                                                    v4bVar32.i().Q(2131623990, 36, fj6.a0(null, null, 2131749899, v4bVar32.r1())).j();
                                                    return;
                                            }
                                        }
                                    });
                                    return;
                                } else if (tL_error != null) {
                                    if (tL_error.text.startsWith("STARGIFT_RESELL_TOO_EARLY_")) {
                                        nm.h3(new l3a(v4bVar3, Long.parseLong(tL_error.text.substring(26)), runnable3, (byte) 3));
                                        return;
                                    } else {
                                        nm.h3(new Runnable() {
                                            @Override
                                            public final void run() {
                                                byte b = r4;
                                                Runnable runnable32 = runnable3;
                                                TLRPC.TL_error tL_error2 = tL_error;
                                                v4b v4bVar32 = v4bVar3;
                                                switch (b) {
                                                    case 0:
                                                        v4bVar32.i().g0(tL_error2, false);
                                                        if (runnable32 != null) {
                                                            runnable32.run();
                                                            return;
                                                        }
                                                        return;
                                                    default:
                                                        v4bVar32.i().g0(tL_error2, false);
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
                ubf ubfVar = (ubf) obj;
                Boolean bool = (Boolean) obj2;
                v4b v4bVar2 = this.b;
                fn9 fn9Var = v4bVar2.X2;
                TL_stars.TL_starGiftUnique tL_starGiftUnique2 = this.c;
                if (fn9Var == null) {
                    fn9 fn9Var2 = new fn9(v4bVar2.a, tL_starGiftUnique2.gift_id);
                    v4bVar2.X2 = fn9Var2;
                    fn9Var2.a();
                }
                HashSet hashSet = new HashSet();
                int i = 0;
                while (true) {
                    s3b[] s3bVarArr = v4bVar2.Z1.Q.n;
                    if (i < s3bVarArr.length) {
                        TL_stars.StarGift starGift2 = s3bVarArr[i].r;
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
                        gn9 gn9Var = new gn9(v4bVar2.getContext(), tL_starGiftUnique2.title, v4bVar2.X2);
                        gn9Var.e2.addAll(hashSet);
                        gn9Var.g2.O(true);
                        gn9Var.f2 = bool.booleanValue();
                        gn9Var.Y1.set(nm.X2(fj6.G(4 - hashSet.size(), "GiftCraftSelect", new Object[0])));
                        gn9Var.c2 = new a82(ubfVar, (byte) 4);
                        gn9Var.d2 = new tp1(v4bVar2, ubfVar, (byte) 2);
                        gn9Var.a2 = new m1b(v4bVar2, (byte) 1);
                        gn9Var.b2 = new f1b(v4bVar2, (byte) 5);
                        gn9Var.show();
                        return;
                    }
                }
            default:
                final uk ukVar2 = (uk) obj;
                final Runnable runnable2 = (Runnable) obj2;
                TL_stars.StarsAmount q2 = ukVar2.q();
                ?? tLMethod2 = new TLMethod();
                final v4b v4bVar3 = this.b;
                tLMethod2.stargift = v4bVar3.t1();
                tLMethod2.resell_amount = q2;
                ConnectionsManager connectionsManager2 = ConnectionsManager.getInstance(v4bVar3.a);
                final TL_stars.TL_starGiftUnique tL_starGiftUnique3 = this.c;
                connectionsManager2.sendRequest(tLMethod2, new RequestDelegate() {
                    @Override
                    public final void run(TLObject tLObject, final TLRPC.TL_error tL_error) {
                        switch (r5) {
                            case 0:
                                boolean z = tLObject instanceof y1d;
                                final v4b v4bVar22 = v4bVar3;
                                final Runnable runnable22 = runnable2;
                                if (z) {
                                    mk7.w1(v4bVar22.a).d4((y1d) tLObject, false);
                                    final TL_stars.TL_starGiftUnique tL_starGiftUnique22 = tL_starGiftUnique3;
                                    final uk ukVar22 = ukVar2;
                                    nm.h3(new Runnable() {
                                        @Override
                                        public final void run() {
                                            boolean z22;
                                            byte b = r5;
                                            vk vkVar = vk.a;
                                            vk vkVar2 = vk.b;
                                            Runnable runnable32 = runnable22;
                                            uk ukVar32 = ukVar22;
                                            TL_stars.TL_starGiftUnique tL_starGiftUnique32 = tL_starGiftUnique22;
                                            v4b v4bVar32 = v4bVar22;
                                            boolean z3 = false;
                                            switch (b) {
                                                case 0:
                                                    tL_starGiftUnique32.flags |= 16;
                                                    if (ukVar32.a == vkVar2) {
                                                        z3 = true;
                                                    }
                                                    tL_starGiftUnique32.resale_ton_only = z3;
                                                    ArrayList<TL_stars.StarsAmount> arrayList = new ArrayList<>();
                                                    tL_starGiftUnique32.resell_amount = arrayList;
                                                    arrayList.add(ukVar32.e(vkVar).q());
                                                    tL_starGiftUnique32.resell_amount.add(ukVar32.e(vkVar2).q());
                                                    v4bVar32.Z1.setResellPrice(ukVar32);
                                                    y39 y39Var = v4bVar32.o3;
                                                    if (y39Var != null) {
                                                        y39Var.run();
                                                    }
                                                    if (runnable32 != null) {
                                                        runnable32.run();
                                                        return;
                                                    }
                                                    return;
                                                default:
                                                    tL_starGiftUnique32.flags |= 16;
                                                    if (ukVar32.a == vkVar2) {
                                                        z22 = true;
                                                    } else {
                                                        z22 = false;
                                                    }
                                                    tL_starGiftUnique32.resale_ton_only = z22;
                                                    ArrayList<TL_stars.StarsAmount> arrayList2 = new ArrayList<>();
                                                    tL_starGiftUnique32.resell_amount = arrayList2;
                                                    arrayList2.add(ukVar32.e(vkVar).q());
                                                    tL_starGiftUnique32.resell_amount.add(ukVar32.e(vkVar2).q());
                                                    v4bVar32.Z1.setResellPrice(ukVar32);
                                                    y39 y39Var2 = v4bVar32.o3;
                                                    if (y39Var2 != null) {
                                                        y39Var2.run();
                                                    }
                                                    if (runnable32 != null) {
                                                        runnable32.run();
                                                    }
                                                    v4bVar32.i().Q(2131623990, 36, fj6.a0(null, null, 2131749899, v4bVar32.r1())).j();
                                                    return;
                                            }
                                        }
                                    });
                                    return;
                                } else if (tL_error != null) {
                                    nm.h3(new Runnable() {
                                        @Override
                                        public final void run() {
                                            byte b = r4;
                                            Runnable runnable32 = runnable22;
                                            TLRPC.TL_error tL_error2 = tL_error;
                                            v4b v4bVar32 = v4bVar22;
                                            switch (b) {
                                                case 0:
                                                    v4bVar32.i().g0(tL_error2, false);
                                                    if (runnable32 != null) {
                                                        runnable32.run();
                                                        return;
                                                    }
                                                    return;
                                                default:
                                                    v4bVar32.i().g0(tL_error2, false);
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
                                boolean z2 = tLObject instanceof y1d;
                                final v4b v4bVar32 = v4bVar3;
                                final Runnable runnable3 = runnable2;
                                if (z2) {
                                    mk7.w1(v4bVar32.a).d4((y1d) tLObject, false);
                                    final TL_stars.TL_starGiftUnique tL_starGiftUnique32 = tL_starGiftUnique3;
                                    final uk ukVar3 = ukVar2;
                                    nm.h3(new Runnable() {
                                        @Override
                                        public final void run() {
                                            boolean z22;
                                            byte b = r5;
                                            vk vkVar = vk.a;
                                            vk vkVar2 = vk.b;
                                            Runnable runnable32 = runnable3;
                                            uk ukVar32 = ukVar3;
                                            TL_stars.TL_starGiftUnique tL_starGiftUnique322 = tL_starGiftUnique32;
                                            v4b v4bVar322 = v4bVar32;
                                            boolean z3 = false;
                                            switch (b) {
                                                case 0:
                                                    tL_starGiftUnique322.flags |= 16;
                                                    if (ukVar32.a == vkVar2) {
                                                        z3 = true;
                                                    }
                                                    tL_starGiftUnique322.resale_ton_only = z3;
                                                    ArrayList<TL_stars.StarsAmount> arrayList = new ArrayList<>();
                                                    tL_starGiftUnique322.resell_amount = arrayList;
                                                    arrayList.add(ukVar32.e(vkVar).q());
                                                    tL_starGiftUnique322.resell_amount.add(ukVar32.e(vkVar2).q());
                                                    v4bVar322.Z1.setResellPrice(ukVar32);
                                                    y39 y39Var = v4bVar322.o3;
                                                    if (y39Var != null) {
                                                        y39Var.run();
                                                    }
                                                    if (runnable32 != null) {
                                                        runnable32.run();
                                                        return;
                                                    }
                                                    return;
                                                default:
                                                    tL_starGiftUnique322.flags |= 16;
                                                    if (ukVar32.a == vkVar2) {
                                                        z22 = true;
                                                    } else {
                                                        z22 = false;
                                                    }
                                                    tL_starGiftUnique322.resale_ton_only = z22;
                                                    ArrayList<TL_stars.StarsAmount> arrayList2 = new ArrayList<>();
                                                    tL_starGiftUnique322.resell_amount = arrayList2;
                                                    arrayList2.add(ukVar32.e(vkVar).q());
                                                    tL_starGiftUnique322.resell_amount.add(ukVar32.e(vkVar2).q());
                                                    v4bVar322.Z1.setResellPrice(ukVar32);
                                                    y39 y39Var2 = v4bVar322.o3;
                                                    if (y39Var2 != null) {
                                                        y39Var2.run();
                                                    }
                                                    if (runnable32 != null) {
                                                        runnable32.run();
                                                    }
                                                    v4bVar322.i().Q(2131623990, 36, fj6.a0(null, null, 2131749899, v4bVar322.r1())).j();
                                                    return;
                                            }
                                        }
                                    });
                                    return;
                                } else if (tL_error != null) {
                                    if (tL_error.text.startsWith("STARGIFT_RESELL_TOO_EARLY_")) {
                                        nm.h3(new l3a(v4bVar32, Long.parseLong(tL_error.text.substring(26)), runnable3, (byte) 3));
                                        return;
                                    } else {
                                        nm.h3(new Runnable() {
                                            @Override
                                            public final void run() {
                                                byte b = r4;
                                                Runnable runnable32 = runnable3;
                                                TLRPC.TL_error tL_error2 = tL_error;
                                                v4b v4bVar322 = v4bVar32;
                                                switch (b) {
                                                    case 0:
                                                        v4bVar322.i().g0(tL_error2, false);
                                                        if (runnable32 != null) {
                                                            runnable32.run();
                                                            return;
                                                        }
                                                        return;
                                                    default:
                                                        v4bVar322.i().g0(tL_error2, false);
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
