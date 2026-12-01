package defpackage;

import java.util.ArrayList;
import java.util.Locale;
import org.telegram.tgnet.TLRPC;
import org.telegram.tgnet.tl.TL_aicompose;
import org.telegram.tgnet.tl.TL_wallet;
import org.telegram.ui.Wallet.b;
import org.telegram.ui.Wallet.c;
public final class d0 implements lhc {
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
                oec oecVar = (oec) obj2;
                cwc cwcVar = (cwc) ((mn0) obj3).c;
                if (i == 0) {
                    oecVar.V();
                    b bVar = cwcVar.L0;
                    if (bVar != null && !bVar.c.isEmpty()) {
                        z = true;
                    } else {
                        z = false;
                    }
                    if (z) {
                        for (int i2 = 0; i2 < cwcVar.L0.c.size(); i2++) {
                            arrayList.add(m7c.i((TL_wallet.walletTransaction) cwcVar.L0.c.get(i2), cwcVar.L0.a));
                        }
                    }
                    b bVar2 = cwcVar.L0;
                    if (bVar2 != null && (bVar2.l || !bVar2.i)) {
                        arrayList.add(fdc.q(-1, 37));
                        arrayList.add(fdc.q(-2, 37));
                        arrayList.add(fdc.q(-3, 37));
                    }
                    oecVar.U();
                    if (z) {
                        long f = cwcVar.getMessagesController().l4.x0.f();
                        if (f > 0) {
                            arrayList.add(fdc.D(ve6.V(null, null, 2131742740, c.w(f, false))));
                            return;
                        }
                        return;
                    }
                    return;
                }
                n55 n55Var = cwcVar.M0;
                if (n55Var != null) {
                    ArrayList arrayList2 = n55Var.a;
                    int size = arrayList2.size();
                    int i3 = 0;
                    while (i3 < size) {
                        Object obj4 = arrayList2.get(i3);
                        i3++;
                        TL_wallet.nftItem nftitem = (TL_wallet.nftItem) obj4;
                        if (cwcVar.q0.isEmpty() || ((str = nftitem.name) != null && str.toLowerCase(Locale.ROOT).contains(cwcVar.q0))) {
                            if (nftitem.gift != null) {
                                hyc hycVar = cwcVar.p0;
                                int i4 = uxc.b;
                                fdc L = fdc.L(uxc.class);
                                L.v = 1;
                                L.H = nftitem;
                                L.I = hycVar;
                                arrayList.add(L);
                            } else {
                                int i5 = rm2.b;
                                fdc L2 = fdc.L(rm2.class);
                                L2.H = nftitem;
                                L2.v = 1;
                                arrayList.add(L2);
                            }
                        }
                    }
                    if (arrayList.isEmpty() && !cwcVar.q0.isEmpty()) {
                        n55 n55Var2 = cwcVar.M0;
                        if (!n55Var2.i && n55Var2.g) {
                            arrayList.add(fdc.s(ve6.M0(2131747890, null)));
                        }
                    }
                    n55 n55Var3 = cwcVar.M0;
                    if (n55Var3.i) {
                        for (int i6 = 0; i6 < 3; i6++) {
                            int i7 = tm2.b;
                            fdc L3 = fdc.L(tm2.class);
                            L3.v = 1;
                            L3.d = (-1) - i6;
                            arrayList.add(L3);
                        }
                        return;
                    } else if (n55Var3.m != null) {
                        arrayList.add(fdc.e(-10001, ve6.M0(2131745771, null)));
                        return;
                    } else {
                        return;
                    }
                }
                return;
        }
    }
}
