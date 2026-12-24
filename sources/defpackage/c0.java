package defpackage;

import java.util.ArrayList;
import java.util.Locale;
import org.telegram.tgnet.TLRPC;
import org.telegram.tgnet.tl.TL_aicompose;
import org.telegram.tgnet.tl.TL_fragment;
import org.telegram.tgnet.tl.TL_wallet;
import org.telegram.ui.Wallet.b;
import org.telegram.ui.Wallet.c;
public final class c0 implements dyc {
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
                TL_aicompose.aiComposeToneExample aicomposetoneexample = (TL_aicompose.aiComposeToneExample) obj;
                TLRPC.TL_error tL_error = (TLRPC.TL_error) obj2;
                if (aicomposetoneexample != null) {
                    e0Var.c2[i] = aicomposetoneexample;
                    e0Var.a2.O(true);
                    return;
                }
                return;
            case 1:
                c05 c05Var = (c05) obj3;
                TL_fragment.TL_collectibleInfo tL_collectibleInfo = (TL_fragment.TL_collectibleInfo) obj;
                TLRPC.TL_error tL_error2 = (TLRPC.TL_error) obj2;
                if (tL_collectibleInfo != null && !c05Var.L) {
                    pq7.v1(i).o4(tL_collectibleInfo.users, false);
                    pq7.v1(i).h4(tL_collectibleInfo.chats, false);
                    c05Var.k1 = tL_collectibleInfo;
                    c05Var.l1.run();
                    return;
                }
                return;
            default:
                ArrayList arrayList = (ArrayList) obj;
                suc sucVar = (suc) obj2;
                ied iedVar = (ied) ((aq0) obj3).c;
                if (i == 0) {
                    sucVar.V();
                    b bVar = iedVar.O0;
                    if (bVar != null && !bVar.c.isEmpty()) {
                        z = true;
                    } else {
                        z = false;
                    }
                    if (z) {
                        for (int i2 = 0; i2 < iedVar.O0.c.size(); i2++) {
                            arrayList.add(gnc.i((TL_wallet.walletTransaction) iedVar.O0.c.get(i2), iedVar.O0.a));
                        }
                    }
                    b bVar2 = iedVar.O0;
                    if (bVar2 != null && (bVar2.l || !bVar2.i)) {
                        arrayList.add(htc.q(-1, 37));
                        arrayList.add(htc.q(-2, 37));
                        arrayList.add(htc.q(-3, 37));
                    }
                    sucVar.U();
                    if (z) {
                        long f = iedVar.getMessagesController().r4.D0.f();
                        if (f > 0) {
                            arrayList.add(htc.E(xo6.V(null, null, 2131742537, c.y(f, false))));
                            return;
                        }
                        return;
                    }
                    return;
                }
                te5 te5Var = iedVar.P0;
                if (te5Var != null) {
                    ArrayList arrayList2 = te5Var.a;
                    int size = arrayList2.size();
                    int i3 = 0;
                    while (i3 < size) {
                        Object obj4 = arrayList2.get(i3);
                        i3++;
                        TL_wallet.nftItem nftitem = (TL_wallet.nftItem) obj4;
                        if (iedVar.t0.isEmpty() || ((str = nftitem.name) != null && str.toLowerCase(Locale.ROOT).contains(iedVar.t0))) {
                            if (nftitem.gift != null) {
                                mgd mgdVar = iedVar.s0;
                                int i4 = zfd.b;
                                htc M = htc.M(zfd.class);
                                M.v = 1;
                                M.H = nftitem;
                                M.I = mgdVar;
                                arrayList.add(M);
                            } else {
                                int i5 = fq2.b;
                                htc M2 = htc.M(fq2.class);
                                M2.H = nftitem;
                                M2.v = 1;
                                arrayList.add(M2);
                            }
                        }
                    }
                    if (arrayList.isEmpty() && !iedVar.t0.isEmpty()) {
                        te5 te5Var2 = iedVar.P0;
                        if (!te5Var2.i && te5Var2.g) {
                            arrayList.add(htc.s(xo6.M0(2131747733, null)));
                        }
                    }
                    te5 te5Var3 = iedVar.P0;
                    if (te5Var3.i) {
                        for (int i6 = 0; i6 < 3; i6++) {
                            int i7 = hq2.b;
                            htc M3 = htc.M(hq2.class);
                            M3.v = 1;
                            M3.d = (-1) - i6;
                            arrayList.add(M3);
                        }
                        return;
                    } else if (te5Var3.m != null) {
                        arrayList.add(htc.e(-10001, xo6.M0(2131745610, null)));
                        return;
                    } else {
                        return;
                    }
                }
                return;
        }
    }
}
