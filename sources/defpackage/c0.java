package defpackage;

import java.util.ArrayList;
import java.util.Locale;
import org.telegram.tgnet.TLRPC;
import org.telegram.tgnet.tl.TL_fragment;
import org.telegram.tgnet.tl.TL_wallet;
import org.telegram.ui.Wallet.b;
import org.telegram.ui.Wallet.c;
public final class c0 implements jhe {
    public final byte a;
    public final int b;
    public final Object c;

    public c0(Object obj, int i, byte b) {
        this.a = b;
        this.c = obj;
        this.b = i;
    }

    @Override
    public final void a(Object obj, Object obj2) {
        String str;
        boolean z;
        byte b = this.a;
        int i = this.b;
        Object obj3 = this.c;
        switch (b) {
            case 0:
                e0 e0Var = (e0) obj3;
                j1c j1cVar = (j1c) obj;
                TLRPC.TL_error tL_error = (TLRPC.TL_error) obj2;
                if (j1cVar != null) {
                    e0Var.c2[i] = j1cVar;
                    e0Var.a2.O(true);
                    return;
                }
                return;
            case 1:
                wz4 wz4Var = (wz4) obj3;
                TL_fragment.TL_collectibleInfo tL_collectibleInfo = (TL_fragment.TL_collectibleInfo) obj;
                TLRPC.TL_error tL_error2 = (TLRPC.TL_error) obj2;
                if (tL_collectibleInfo != null && !wz4Var.L) {
                    kq7.w1(i).q4(tL_collectibleInfo.users, false);
                    kq7.w1(i).j4(tL_collectibleInfo.chats, false);
                    wz4Var.k1 = tL_collectibleInfo;
                    wz4Var.l1.run();
                    return;
                }
                return;
            default:
                ArrayList arrayList = (ArrayList) obj;
                wde wdeVar = (wde) obj2;
                pxe pxeVar = (pxe) ((wp0) obj3).c;
                if (i == 0) {
                    wdeVar.V();
                    b bVar = pxeVar.O0;
                    if (bVar != null && !bVar.c.isEmpty()) {
                        z = true;
                    } else {
                        z = false;
                    }
                    if (z) {
                        for (int i2 = 0; i2 < pxeVar.O0.c.size(); i2++) {
                            arrayList.add(k6e.i((TL_wallet.walletTransaction) pxeVar.O0.c.get(i2), pxeVar.O0.a));
                        }
                    }
                    b bVar2 = pxeVar.O0;
                    if (bVar2 != null && (bVar2.l || !bVar2.i)) {
                        arrayList.add(lce.q(-1, 37));
                        arrayList.add(lce.q(-2, 37));
                        arrayList.add(lce.q(-3, 37));
                    }
                    wdeVar.U();
                    if (z) {
                        long f = pxeVar.getMessagesController().r4.F0.f();
                        if (f > 0) {
                            arrayList.add(lce.E(qo6.V(null, null, 2131742540, c.y(f, false))));
                            return;
                        }
                        return;
                    }
                    return;
                }
                me5 me5Var = pxeVar.P0;
                if (me5Var != null) {
                    ArrayList arrayList2 = me5Var.a;
                    int size = arrayList2.size();
                    int i3 = 0;
                    while (i3 < size) {
                        Object obj4 = arrayList2.get(i3);
                        i3++;
                        TL_wallet.nftItem nftitem = (TL_wallet.nftItem) obj4;
                        if (pxeVar.t0.isEmpty() || ((str = nftitem.name) != null && str.toLowerCase(Locale.ROOT).contains(pxeVar.t0))) {
                            if (nftitem.gift != null) {
                                uze uzeVar = pxeVar.s0;
                                int i4 = hze.b;
                                lce M = lce.M(hze.class);
                                M.v = 1;
                                M.H = nftitem;
                                M.I = uzeVar;
                                arrayList.add(M);
                            } else {
                                int i5 = xp2.b;
                                lce M2 = lce.M(xp2.class);
                                M2.H = nftitem;
                                M2.v = 1;
                                arrayList.add(M2);
                            }
                        }
                    }
                    if (arrayList.isEmpty() && !pxeVar.t0.isEmpty()) {
                        me5 me5Var2 = pxeVar.P0;
                        if (!me5Var2.i && me5Var2.g) {
                            arrayList.add(lce.s(qo6.M0(2131747736, null)));
                        }
                    }
                    me5 me5Var3 = pxeVar.P0;
                    if (me5Var3.i) {
                        for (int i6 = 0; i6 < 3; i6++) {
                            int i7 = zp2.b;
                            lce M3 = lce.M(zp2.class);
                            M3.v = 1;
                            M3.d = (-1) - i6;
                            arrayList.add(M3);
                        }
                        return;
                    } else if (me5Var3.m != null) {
                        arrayList.add(lce.e(-10001, qo6.M0(2131745613, null)));
                        return;
                    } else {
                        return;
                    }
                }
                return;
        }
    }
}
