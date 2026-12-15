package defpackage;

import java.util.ArrayList;
import java.util.Locale;
import org.telegram.tgnet.TLRPC;
import org.telegram.tgnet.tl.TL_aicompose;
import org.telegram.tgnet.tl.TL_wallet;
import org.telegram.ui.Wallet.b;
import org.telegram.ui.Wallet.c;
public final class d0 implements vmc {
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
                vjc vjcVar = (vjc) obj2;
                m1d m1dVar = (m1d) ((ko0) obj3).c;
                if (i == 0) {
                    vjcVar.V();
                    b bVar = m1dVar.L0;
                    if (bVar != null && !bVar.c.isEmpty()) {
                        z = true;
                    } else {
                        z = false;
                    }
                    if (z) {
                        for (int i2 = 0; i2 < m1dVar.L0.c.size(); i2++) {
                            arrayList.add(tcc.i((TL_wallet.walletTransaction) m1dVar.L0.c.get(i2), m1dVar.L0.a));
                        }
                    }
                    b bVar2 = m1dVar.L0;
                    if (bVar2 != null && (bVar2.l || !bVar2.i)) {
                        arrayList.add(kic.q(-1, 37));
                        arrayList.add(kic.q(-2, 37));
                        arrayList.add(kic.q(-3, 37));
                    }
                    vjcVar.U();
                    if (z) {
                        long f = m1dVar.getMessagesController().n4.y0.f();
                        if (f > 0) {
                            arrayList.add(kic.E(ki6.V(null, null, 2131742650, c.w(f, false))));
                            return;
                        }
                        return;
                    }
                    return;
                }
                w85 w85Var = m1dVar.M0;
                if (w85Var != null) {
                    ArrayList arrayList2 = w85Var.a;
                    int size = arrayList2.size();
                    int i3 = 0;
                    while (i3 < size) {
                        Object obj4 = arrayList2.get(i3);
                        i3++;
                        TL_wallet.nftItem nftitem = (TL_wallet.nftItem) obj4;
                        if (m1dVar.q0.isEmpty() || ((str = nftitem.name) != null && str.toLowerCase(Locale.ROOT).contains(m1dVar.q0))) {
                            if (nftitem.gift != null) {
                                r3d r3dVar = m1dVar.p0;
                                int i4 = e3d.b;
                                kic M = kic.M(e3d.class);
                                M.v = 1;
                                M.H = nftitem;
                                M.I = r3dVar;
                                arrayList.add(M);
                            } else {
                                int i5 = ao2.b;
                                kic M2 = kic.M(ao2.class);
                                M2.H = nftitem;
                                M2.v = 1;
                                arrayList.add(M2);
                            }
                        }
                    }
                    if (arrayList.isEmpty() && !m1dVar.q0.isEmpty()) {
                        w85 w85Var2 = m1dVar.M0;
                        if (!w85Var2.i && w85Var2.g) {
                            arrayList.add(kic.s(ki6.M0(2131747813, null)));
                        }
                    }
                    w85 w85Var3 = m1dVar.M0;
                    if (w85Var3.i) {
                        for (int i6 = 0; i6 < 3; i6++) {
                            int i7 = co2.b;
                            kic M3 = kic.M(co2.class);
                            M3.v = 1;
                            M3.d = (-1) - i6;
                            arrayList.add(M3);
                        }
                        return;
                    } else if (w85Var3.m != null) {
                        arrayList.add(kic.e(-10001, ki6.M0(2131745691, null)));
                        return;
                    } else {
                        return;
                    }
                }
                return;
        }
    }
}
