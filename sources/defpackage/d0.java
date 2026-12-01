package defpackage;

import java.util.ArrayList;
import java.util.Locale;
import org.telegram.tgnet.TLRPC;
import org.telegram.tgnet.tl.TL_aicompose;
import org.telegram.tgnet.tl.TL_wallet;
import org.telegram.ui.Wallet.b;
import org.telegram.ui.Wallet.c;
public final class d0 implements ihc {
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
                lec lecVar = (lec) obj2;
                zvc zvcVar = (zvc) ((mn0) obj3).c;
                if (i == 0) {
                    lecVar.V();
                    b bVar = zvcVar.L0;
                    if (bVar != null && !bVar.c.isEmpty()) {
                        z = true;
                    } else {
                        z = false;
                    }
                    if (z) {
                        for (int i2 = 0; i2 < zvcVar.L0.c.size(); i2++) {
                            arrayList.add(j7c.i((TL_wallet.walletTransaction) zvcVar.L0.c.get(i2), zvcVar.L0.a));
                        }
                    }
                    b bVar2 = zvcVar.L0;
                    if (bVar2 != null && (bVar2.l || !bVar2.i)) {
                        arrayList.add(cdc.q(-1, 37));
                        arrayList.add(cdc.q(-2, 37));
                        arrayList.add(cdc.q(-3, 37));
                    }
                    lecVar.U();
                    if (z) {
                        long f = zvcVar.getMessagesController().l4.x0.f();
                        if (f > 0) {
                            arrayList.add(cdc.C(ue6.V(null, null, 2131742740, c.w(f, false))));
                            return;
                        }
                        return;
                    }
                    return;
                }
                m55 m55Var = zvcVar.M0;
                if (m55Var != null) {
                    ArrayList arrayList2 = m55Var.a;
                    int size = arrayList2.size();
                    int i3 = 0;
                    while (i3 < size) {
                        Object obj4 = arrayList2.get(i3);
                        i3++;
                        TL_wallet.nftItem nftitem = (TL_wallet.nftItem) obj4;
                        if (zvcVar.q0.isEmpty() || ((str = nftitem.name) != null && str.toLowerCase(Locale.ROOT).contains(zvcVar.q0))) {
                            if (nftitem.gift != null) {
                                eyc eycVar = zvcVar.p0;
                                int i4 = rxc.b;
                                cdc K = cdc.K(rxc.class);
                                K.v = 1;
                                K.H = nftitem;
                                K.I = eycVar;
                                arrayList.add(K);
                            } else {
                                int i5 = rm2.b;
                                cdc K2 = cdc.K(rm2.class);
                                K2.H = nftitem;
                                K2.v = 1;
                                arrayList.add(K2);
                            }
                        }
                    }
                    if (arrayList.isEmpty() && !zvcVar.q0.isEmpty()) {
                        m55 m55Var2 = zvcVar.M0;
                        if (!m55Var2.i && m55Var2.g) {
                            arrayList.add(cdc.r(ue6.M0(2131747890, null)));
                        }
                    }
                    m55 m55Var3 = zvcVar.M0;
                    if (m55Var3.i) {
                        for (int i6 = 0; i6 < 3; i6++) {
                            int i7 = tm2.b;
                            cdc K3 = cdc.K(tm2.class);
                            K3.v = 1;
                            K3.d = (-1) - i6;
                            arrayList.add(K3);
                        }
                        return;
                    } else if (m55Var3.m != null) {
                        arrayList.add(cdc.e(-10001, ue6.M0(2131745771, null)));
                        return;
                    } else {
                        return;
                    }
                }
                return;
        }
    }
}
