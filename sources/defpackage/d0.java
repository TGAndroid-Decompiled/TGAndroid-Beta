package defpackage;

import java.util.ArrayList;
import java.util.Locale;
import org.telegram.tgnet.TLRPC;
import org.telegram.tgnet.tl.TL_aicompose;
import org.telegram.tgnet.tl.TL_wallet;
import org.telegram.ui.Wallet.b;
import org.telegram.ui.Wallet.c;
public final class d0 implements yjc {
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
                ahc ahcVar = (ahc) obj2;
                pyc pycVar = (pyc) ((zn0) obj3).c;
                if (i == 0) {
                    ahcVar.V();
                    b bVar = pycVar.L0;
                    if (bVar != null && !bVar.c.isEmpty()) {
                        z = true;
                    } else {
                        z = false;
                    }
                    if (z) {
                        for (int i2 = 0; i2 < pycVar.L0.c.size(); i2++) {
                            arrayList.add(v9c.i((TL_wallet.walletTransaction) pycVar.L0.c.get(i2), pycVar.L0.a));
                        }
                    }
                    b bVar2 = pycVar.L0;
                    if (bVar2 != null && (bVar2.l || !bVar2.i)) {
                        arrayList.add(rfc.q(-1, 37));
                        arrayList.add(rfc.q(-2, 37));
                        arrayList.add(rfc.q(-3, 37));
                    }
                    ahcVar.U();
                    if (z) {
                        long f = pycVar.getMessagesController().n4.z0.f();
                        if (f > 0) {
                            arrayList.add(rfc.D(ag6.V(null, null, 2131742689, c.w(f, false))));
                            return;
                        }
                        return;
                    }
                    return;
                }
                q65 q65Var = pycVar.M0;
                if (q65Var != null) {
                    ArrayList arrayList2 = q65Var.a;
                    int size = arrayList2.size();
                    int i3 = 0;
                    while (i3 < size) {
                        Object obj4 = arrayList2.get(i3);
                        i3++;
                        TL_wallet.nftItem nftitem = (TL_wallet.nftItem) obj4;
                        if (pycVar.q0.isEmpty() || ((str = nftitem.name) != null && str.toLowerCase(Locale.ROOT).contains(pycVar.q0))) {
                            if (nftitem.gift != null) {
                                t0d t0dVar = pycVar.p0;
                                int i4 = g0d.b;
                                rfc L = rfc.L(g0d.class);
                                L.v = 1;
                                L.H = nftitem;
                                L.I = t0dVar;
                                arrayList.add(L);
                            } else {
                                int i5 = fn2.b;
                                rfc L2 = rfc.L(fn2.class);
                                L2.H = nftitem;
                                L2.v = 1;
                                arrayList.add(L2);
                            }
                        }
                    }
                    if (arrayList.isEmpty() && !pycVar.q0.isEmpty()) {
                        q65 q65Var2 = pycVar.M0;
                        if (!q65Var2.i && q65Var2.g) {
                            arrayList.add(rfc.s(ag6.M0(2131747845, null)));
                        }
                    }
                    q65 q65Var3 = pycVar.M0;
                    if (q65Var3.i) {
                        for (int i6 = 0; i6 < 3; i6++) {
                            int i7 = hn2.b;
                            rfc L3 = rfc.L(hn2.class);
                            L3.v = 1;
                            L3.d = (-1) - i6;
                            arrayList.add(L3);
                        }
                        return;
                    } else if (q65Var3.m != null) {
                        arrayList.add(rfc.e(-10001, ag6.M0(2131745723, null)));
                        return;
                    } else {
                        return;
                    }
                }
                return;
        }
    }
}
