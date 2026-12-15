package defpackage;

import java.util.ArrayList;
import java.util.Locale;
import org.telegram.tgnet.TLRPC;
import org.telegram.tgnet.tl.TL_aicompose;
import org.telegram.tgnet.tl.TL_wallet;
import org.telegram.ui.Wallet.b;
import org.telegram.ui.Wallet.c;
public final class d0 implements smc {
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
                tjc tjcVar = (tjc) obj2;
                k1d k1dVar = (k1d) ((ko0) obj3).c;
                if (i == 0) {
                    tjcVar.V();
                    b bVar = k1dVar.L0;
                    if (bVar != null && !bVar.c.isEmpty()) {
                        z = true;
                    } else {
                        z = false;
                    }
                    if (z) {
                        for (int i2 = 0; i2 < k1dVar.L0.c.size(); i2++) {
                            arrayList.add(rcc.i((TL_wallet.walletTransaction) k1dVar.L0.c.get(i2), k1dVar.L0.a));
                        }
                    }
                    b bVar2 = k1dVar.L0;
                    if (bVar2 != null && (bVar2.l || !bVar2.i)) {
                        arrayList.add(iic.q(-1, 37));
                        arrayList.add(iic.q(-2, 37));
                        arrayList.add(iic.q(-3, 37));
                    }
                    tjcVar.U();
                    if (z) {
                        long f = k1dVar.getMessagesController().n4.y0.f();
                        if (f > 0) {
                            arrayList.add(iic.E(ii6.V(null, null, 2131742650, c.w(f, false))));
                            return;
                        }
                        return;
                    }
                    return;
                }
                u85 u85Var = k1dVar.M0;
                if (u85Var != null) {
                    ArrayList arrayList2 = u85Var.a;
                    int size = arrayList2.size();
                    int i3 = 0;
                    while (i3 < size) {
                        Object obj4 = arrayList2.get(i3);
                        i3++;
                        TL_wallet.nftItem nftitem = (TL_wallet.nftItem) obj4;
                        if (k1dVar.q0.isEmpty() || ((str = nftitem.name) != null && str.toLowerCase(Locale.ROOT).contains(k1dVar.q0))) {
                            if (nftitem.gift != null) {
                                p3d p3dVar = k1dVar.p0;
                                int i4 = c3d.b;
                                iic M = iic.M(c3d.class);
                                M.v = 1;
                                M.H = nftitem;
                                M.I = p3dVar;
                                arrayList.add(M);
                            } else {
                                int i5 = ao2.b;
                                iic M2 = iic.M(ao2.class);
                                M2.H = nftitem;
                                M2.v = 1;
                                arrayList.add(M2);
                            }
                        }
                    }
                    if (arrayList.isEmpty() && !k1dVar.q0.isEmpty()) {
                        u85 u85Var2 = k1dVar.M0;
                        if (!u85Var2.i && u85Var2.g) {
                            arrayList.add(iic.s(ii6.M0(2131747813, null)));
                        }
                    }
                    u85 u85Var3 = k1dVar.M0;
                    if (u85Var3.i) {
                        for (int i6 = 0; i6 < 3; i6++) {
                            int i7 = co2.b;
                            iic M3 = iic.M(co2.class);
                            M3.v = 1;
                            M3.d = (-1) - i6;
                            arrayList.add(M3);
                        }
                        return;
                    } else if (u85Var3.m != null) {
                        arrayList.add(iic.e(-10001, ii6.M0(2131745691, null)));
                        return;
                    } else {
                        return;
                    }
                }
                return;
        }
    }
}
