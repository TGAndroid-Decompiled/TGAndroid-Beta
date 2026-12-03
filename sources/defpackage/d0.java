package defpackage;

import java.util.ArrayList;
import java.util.Locale;
import org.telegram.tgnet.TLRPC;
import org.telegram.tgnet.tl.TL_aicompose;
import org.telegram.tgnet.tl.TL_wallet;
import org.telegram.ui.Wallet.b;
import org.telegram.ui.Wallet.c;
public final class d0 implements iic {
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
                kfc kfcVar = (kfc) obj2;
                xwc xwcVar = (xwc) ((yn0) obj3).c;
                if (i == 0) {
                    kfcVar.V();
                    b bVar = xwcVar.L0;
                    if (bVar != null && !bVar.c.isEmpty()) {
                        z = true;
                    } else {
                        z = false;
                    }
                    if (z) {
                        for (int i2 = 0; i2 < xwcVar.L0.c.size(); i2++) {
                            arrayList.add(g8c.i((TL_wallet.walletTransaction) xwcVar.L0.c.get(i2), xwcVar.L0.a));
                        }
                    }
                    b bVar2 = xwcVar.L0;
                    if (bVar2 != null && (bVar2.l || !bVar2.i)) {
                        arrayList.add(bec.q(-1, 37));
                        arrayList.add(bec.q(-2, 37));
                        arrayList.add(bec.q(-3, 37));
                    }
                    kfcVar.U();
                    if (z) {
                        long f = xwcVar.getMessagesController().l4.y0.f();
                        if (f > 0) {
                            arrayList.add(bec.D(of6.V(null, null, 2131742734, c.w(f, false))));
                            return;
                        }
                        return;
                    }
                    return;
                }
                g65 g65Var = xwcVar.M0;
                if (g65Var != null) {
                    ArrayList arrayList2 = g65Var.a;
                    int size = arrayList2.size();
                    int i3 = 0;
                    while (i3 < size) {
                        Object obj4 = arrayList2.get(i3);
                        i3++;
                        TL_wallet.nftItem nftitem = (TL_wallet.nftItem) obj4;
                        if (xwcVar.q0.isEmpty() || ((str = nftitem.name) != null && str.toLowerCase(Locale.ROOT).contains(xwcVar.q0))) {
                            if (nftitem.gift != null) {
                                dzc dzcVar = xwcVar.p0;
                                int i4 = qyc.b;
                                bec L = bec.L(qyc.class);
                                L.v = 1;
                                L.H = nftitem;
                                L.I = dzcVar;
                                arrayList.add(L);
                            } else {
                                int i5 = fn2.b;
                                bec L2 = bec.L(fn2.class);
                                L2.H = nftitem;
                                L2.v = 1;
                                arrayList.add(L2);
                            }
                        }
                    }
                    if (arrayList.isEmpty() && !xwcVar.q0.isEmpty()) {
                        g65 g65Var2 = xwcVar.M0;
                        if (!g65Var2.i && g65Var2.g) {
                            arrayList.add(bec.s(of6.M0(2131747885, null)));
                        }
                    }
                    g65 g65Var3 = xwcVar.M0;
                    if (g65Var3.i) {
                        for (int i6 = 0; i6 < 3; i6++) {
                            int i7 = hn2.b;
                            bec L3 = bec.L(hn2.class);
                            L3.v = 1;
                            L3.d = (-1) - i6;
                            arrayList.add(L3);
                        }
                        return;
                    } else if (g65Var3.m != null) {
                        arrayList.add(bec.e(-10001, of6.M0(2131745766, null)));
                        return;
                    } else {
                        return;
                    }
                }
                return;
        }
    }
}
