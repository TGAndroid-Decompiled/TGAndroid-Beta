package defpackage;

import java.util.ArrayList;
import java.util.Locale;
import org.telegram.tgnet.TLRPC;
import org.telegram.tgnet.tl.TL_aicompose;
import org.telegram.tgnet.tl.TL_wallet;
import org.telegram.ui.Wallet.b;
import org.telegram.ui.Wallet.c;
public final class d0 implements jic {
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
                lfc lfcVar = (lfc) obj2;
                ywc ywcVar = (ywc) ((zn0) obj3).c;
                if (i == 0) {
                    lfcVar.V();
                    b bVar = ywcVar.L0;
                    if (bVar != null && !bVar.c.isEmpty()) {
                        z = true;
                    } else {
                        z = false;
                    }
                    if (z) {
                        for (int i2 = 0; i2 < ywcVar.L0.c.size(); i2++) {
                            arrayList.add(h8c.i((TL_wallet.walletTransaction) ywcVar.L0.c.get(i2), ywcVar.L0.a));
                        }
                    }
                    b bVar2 = ywcVar.L0;
                    if (bVar2 != null && (bVar2.l || !bVar2.i)) {
                        arrayList.add(cec.q(-1, 37));
                        arrayList.add(cec.q(-2, 37));
                        arrayList.add(cec.q(-3, 37));
                    }
                    lfcVar.U();
                    if (z) {
                        long f = ywcVar.getMessagesController().n4.y0.f();
                        if (f > 0) {
                            arrayList.add(cec.D(qf6.V(null, null, 2131742732, c.w(f, false))));
                            return;
                        }
                        return;
                    }
                    return;
                }
                i65 i65Var = ywcVar.M0;
                if (i65Var != null) {
                    ArrayList arrayList2 = i65Var.a;
                    int size = arrayList2.size();
                    int i3 = 0;
                    while (i3 < size) {
                        Object obj4 = arrayList2.get(i3);
                        i3++;
                        TL_wallet.nftItem nftitem = (TL_wallet.nftItem) obj4;
                        if (ywcVar.q0.isEmpty() || ((str = nftitem.name) != null && str.toLowerCase(Locale.ROOT).contains(ywcVar.q0))) {
                            if (nftitem.gift != null) {
                                ezc ezcVar = ywcVar.p0;
                                int i4 = ryc.b;
                                cec L = cec.L(ryc.class);
                                L.v = 1;
                                L.H = nftitem;
                                L.I = ezcVar;
                                arrayList.add(L);
                            } else {
                                int i5 = gn2.b;
                                cec L2 = cec.L(gn2.class);
                                L2.H = nftitem;
                                L2.v = 1;
                                arrayList.add(L2);
                            }
                        }
                    }
                    if (arrayList.isEmpty() && !ywcVar.q0.isEmpty()) {
                        i65 i65Var2 = ywcVar.M0;
                        if (!i65Var2.i && i65Var2.g) {
                            arrayList.add(cec.s(qf6.M0(2131747885, null)));
                        }
                    }
                    i65 i65Var3 = ywcVar.M0;
                    if (i65Var3.i) {
                        for (int i6 = 0; i6 < 3; i6++) {
                            int i7 = in2.b;
                            cec L3 = cec.L(in2.class);
                            L3.v = 1;
                            L3.d = (-1) - i6;
                            arrayList.add(L3);
                        }
                        return;
                    } else if (i65Var3.m != null) {
                        arrayList.add(cec.e(-10001, qf6.M0(2131745764, null)));
                        return;
                    } else {
                        return;
                    }
                }
                return;
        }
    }
}
