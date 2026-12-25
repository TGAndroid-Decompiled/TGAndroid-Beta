package defpackage;

import java.util.ArrayList;
import java.util.Locale;
import org.telegram.tgnet.TLRPC;
import org.telegram.tgnet.tl.TL_aicompose;
import org.telegram.tgnet.tl.TL_fragment;
import org.telegram.tgnet.tl.TL_wallet;
import org.telegram.ui.Wallet.b;
import org.telegram.ui.Wallet.c;
public final class c0 implements vwc {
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
                a05 a05Var = (a05) obj3;
                TL_fragment.TL_collectibleInfo tL_collectibleInfo = (TL_fragment.TL_collectibleInfo) obj;
                TLRPC.TL_error tL_error2 = (TLRPC.TL_error) obj2;
                if (tL_collectibleInfo != null && !a05Var.L) {
                    cq7.w1(i).p4(tL_collectibleInfo.users, false);
                    cq7.w1(i).i4(tL_collectibleInfo.chats, false);
                    a05Var.k1 = tL_collectibleInfo;
                    a05Var.l1.run();
                    return;
                }
                return;
            default:
                ArrayList arrayList = (ArrayList) obj;
                jtc jtcVar = (jtc) obj2;
                ycd ycdVar = (ycd) ((zp0) obj3).c;
                if (i == 0) {
                    jtcVar.V();
                    b bVar = ycdVar.O0;
                    if (bVar != null && !bVar.c.isEmpty()) {
                        z = true;
                    } else {
                        z = false;
                    }
                    if (z) {
                        for (int i2 = 0; i2 < ycdVar.O0.c.size(); i2++) {
                            arrayList.add(ylc.i((TL_wallet.walletTransaction) ycdVar.O0.c.get(i2), ycdVar.O0.a));
                        }
                    }
                    b bVar2 = ycdVar.O0;
                    if (bVar2 != null && (bVar2.l || !bVar2.i)) {
                        arrayList.add(yrc.q(-1, 37));
                        arrayList.add(yrc.q(-2, 37));
                        arrayList.add(yrc.q(-3, 37));
                    }
                    jtcVar.U();
                    if (z) {
                        long f = ycdVar.getMessagesController().r4.D0.f();
                        if (f > 0) {
                            arrayList.add(yrc.E(uo6.V(null, null, 2131742540, c.y(f, false))));
                            return;
                        }
                        return;
                    }
                    return;
                }
                pe5 pe5Var = ycdVar.P0;
                if (pe5Var != null) {
                    ArrayList arrayList2 = pe5Var.a;
                    int size = arrayList2.size();
                    int i3 = 0;
                    while (i3 < size) {
                        Object obj4 = arrayList2.get(i3);
                        i3++;
                        TL_wallet.nftItem nftitem = (TL_wallet.nftItem) obj4;
                        if (ycdVar.t0.isEmpty() || ((str = nftitem.name) != null && str.toLowerCase(Locale.ROOT).contains(ycdVar.t0))) {
                            if (nftitem.gift != null) {
                                dfd dfdVar = ycdVar.s0;
                                int i4 = ped.b;
                                yrc M = yrc.M(ped.class);
                                M.v = 1;
                                M.H = nftitem;
                                M.I = dfdVar;
                                arrayList.add(M);
                            } else {
                                int i5 = dq2.b;
                                yrc M2 = yrc.M(dq2.class);
                                M2.H = nftitem;
                                M2.v = 1;
                                arrayList.add(M2);
                            }
                        }
                    }
                    if (arrayList.isEmpty() && !ycdVar.t0.isEmpty()) {
                        pe5 pe5Var2 = ycdVar.P0;
                        if (!pe5Var2.i && pe5Var2.g) {
                            arrayList.add(yrc.s(uo6.M0(2131747736, null)));
                        }
                    }
                    pe5 pe5Var3 = ycdVar.P0;
                    if (pe5Var3.i) {
                        for (int i6 = 0; i6 < 3; i6++) {
                            int i7 = fq2.b;
                            yrc M3 = yrc.M(fq2.class);
                            M3.v = 1;
                            M3.d = (-1) - i6;
                            arrayList.add(M3);
                        }
                        return;
                    } else if (pe5Var3.m != null) {
                        arrayList.add(yrc.e(-10001, uo6.M0(2131745613, null)));
                        return;
                    } else {
                        return;
                    }
                }
                return;
        }
    }
}
