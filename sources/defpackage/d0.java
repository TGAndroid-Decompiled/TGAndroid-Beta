package defpackage;

import java.util.ArrayList;
import java.util.Locale;
import org.telegram.tgnet.TLRPC;
import org.telegram.tgnet.tl.TL_aicompose;
import org.telegram.tgnet.tl.TL_wallet;
import org.telegram.ui.Wallet.b;
import org.telegram.ui.Wallet.c;
public final class d0 implements zkc {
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
                bic bicVar = (bic) obj2;
                ozc ozcVar = (ozc) ((jo0) obj3).c;
                if (i == 0) {
                    bicVar.V();
                    b bVar = ozcVar.L0;
                    if (bVar != null && !bVar.c.isEmpty()) {
                        z = true;
                    } else {
                        z = false;
                    }
                    if (z) {
                        for (int i2 = 0; i2 < ozcVar.L0.c.size(); i2++) {
                            arrayList.add(vac.i((TL_wallet.walletTransaction) ozcVar.L0.c.get(i2), ozcVar.L0.a));
                        }
                    }
                    b bVar2 = ozcVar.L0;
                    if (bVar2 != null && (bVar2.l || !bVar2.i)) {
                        arrayList.add(sgc.q(-1, 37));
                        arrayList.add(sgc.q(-2, 37));
                        arrayList.add(sgc.q(-3, 37));
                    }
                    bicVar.U();
                    if (z) {
                        long f = ozcVar.getMessagesController().n4.z0.f();
                        if (f > 0) {
                            arrayList.add(sgc.D(kh6.V(null, null, 2131742681, c.w(f, false))));
                            return;
                        }
                        return;
                    }
                    return;
                }
                c85 c85Var = ozcVar.M0;
                if (c85Var != null) {
                    ArrayList arrayList2 = c85Var.a;
                    int size = arrayList2.size();
                    int i3 = 0;
                    while (i3 < size) {
                        Object obj4 = arrayList2.get(i3);
                        i3++;
                        TL_wallet.nftItem nftitem = (TL_wallet.nftItem) obj4;
                        if (ozcVar.q0.isEmpty() || ((str = nftitem.name) != null && str.toLowerCase(Locale.ROOT).contains(ozcVar.q0))) {
                            if (nftitem.gift != null) {
                                t1d t1dVar = ozcVar.p0;
                                int i4 = g1d.b;
                                sgc L = sgc.L(g1d.class);
                                L.v = 1;
                                L.H = nftitem;
                                L.I = t1dVar;
                                arrayList.add(L);
                            } else {
                                int i5 = on2.b;
                                sgc L2 = sgc.L(on2.class);
                                L2.H = nftitem;
                                L2.v = 1;
                                arrayList.add(L2);
                            }
                        }
                    }
                    if (arrayList.isEmpty() && !ozcVar.q0.isEmpty()) {
                        c85 c85Var2 = ozcVar.M0;
                        if (!c85Var2.i && c85Var2.g) {
                            arrayList.add(sgc.s(kh6.M0(2131747837, null)));
                        }
                    }
                    c85 c85Var3 = ozcVar.M0;
                    if (c85Var3.i) {
                        for (int i6 = 0; i6 < 3; i6++) {
                            int i7 = qn2.b;
                            sgc L3 = sgc.L(qn2.class);
                            L3.v = 1;
                            L3.d = (-1) - i6;
                            arrayList.add(L3);
                        }
                        return;
                    } else if (c85Var3.m != null) {
                        arrayList.add(sgc.e(-10001, kh6.M0(2131745715, null)));
                        return;
                    } else {
                        return;
                    }
                }
                return;
        }
    }
}
