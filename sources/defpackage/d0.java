package defpackage;

import java.util.ArrayList;
import java.util.Locale;
import org.telegram.tgnet.TLRPC;
import org.telegram.tgnet.tl.TL_aicompose;
import org.telegram.tgnet.tl.TL_wallet;
import org.telegram.ui.Wallet.b;
import org.telegram.ui.Wallet.c;
public final class d0 implements qkc {
    public final byte a;
    public final int b;
    public final Object c;

    public d0(Object obj, int i, byte b) {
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
                f0 f0Var = (f0) obj3;
                TL_aicompose.aiComposeToneExample aicomposetoneexample = (TL_aicompose.aiComposeToneExample) obj;
                TLRPC.TL_error tL_error = (TLRPC.TL_error) obj2;
                if (aicomposetoneexample != null) {
                    f0Var.Z1[i] = aicomposetoneexample;
                    f0Var.X1.O(true);
                    return;
                }
                return;
            default:
                ArrayList arrayList = (ArrayList) obj;
                rhc rhcVar = (rhc) obj2;
                hzc hzcVar = (hzc) ((ko0) obj3).c;
                if (i == 0) {
                    rhcVar.V();
                    b bVar = hzcVar.L0;
                    if (bVar != null && !bVar.c.isEmpty()) {
                        z = true;
                    } else {
                        z = false;
                    }
                    if (z) {
                        for (int i2 = 0; i2 < hzcVar.L0.c.size(); i2++) {
                            arrayList.add(pac.i((TL_wallet.walletTransaction) hzcVar.L0.c.get(i2), hzcVar.L0.a));
                        }
                    }
                    b bVar2 = hzcVar.L0;
                    if (bVar2 != null && (bVar2.l || !bVar2.i)) {
                        arrayList.add(ggc.q(-1, 37));
                        arrayList.add(ggc.q(-2, 37));
                        arrayList.add(ggc.q(-3, 37));
                    }
                    rhcVar.U();
                    if (z) {
                        long f = hzcVar.getMessagesController().n4.y0.f();
                        if (f > 0) {
                            arrayList.add(ggc.D(jh6.V(null, null, 2131742667, c.w(f, false))));
                            return;
                        }
                        return;
                    }
                    return;
                }
                b85 b85Var = hzcVar.M0;
                if (b85Var != null) {
                    ArrayList arrayList2 = b85Var.a;
                    int size = arrayList2.size();
                    int i3 = 0;
                    while (i3 < size) {
                        Object obj4 = arrayList2.get(i3);
                        i3++;
                        TL_wallet.nftItem nftitem = (TL_wallet.nftItem) obj4;
                        if (hzcVar.q0.isEmpty() || ((str = nftitem.name) != null && str.toLowerCase(Locale.ROOT).contains(hzcVar.q0))) {
                            if (nftitem.gift != null) {
                                k1d k1dVar = hzcVar.p0;
                                int i4 = x0d.b;
                                ggc L = ggc.L(x0d.class);
                                L.v = 1;
                                L.H = nftitem;
                                L.I = k1dVar;
                                arrayList.add(L);
                            } else {
                                int i5 = on2.b;
                                ggc L2 = ggc.L(on2.class);
                                L2.H = nftitem;
                                L2.v = 1;
                                arrayList.add(L2);
                            }
                        }
                    }
                    if (arrayList.isEmpty() && !hzcVar.q0.isEmpty()) {
                        b85 b85Var2 = hzcVar.M0;
                        if (!b85Var2.i && b85Var2.g) {
                            arrayList.add(ggc.s(jh6.M0(2131747829, null)));
                        }
                    }
                    b85 b85Var3 = hzcVar.M0;
                    if (b85Var3.i) {
                        for (int i6 = 0; i6 < 3; i6++) {
                            int i7 = qn2.b;
                            ggc L3 = ggc.L(qn2.class);
                            L3.v = 1;
                            L3.d = (-1) - i6;
                            arrayList.add(L3);
                        }
                        return;
                    } else if (b85Var3.m != null) {
                        arrayList.add(ggc.e(-10001, jh6.M0(2131745707, null)));
                        return;
                    } else {
                        return;
                    }
                }
                return;
        }
    }
}
