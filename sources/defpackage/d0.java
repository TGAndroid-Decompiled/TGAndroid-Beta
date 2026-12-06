package defpackage;

import java.util.ArrayList;
import java.util.Locale;
import org.telegram.tgnet.TLRPC;
import org.telegram.tgnet.tl.TL_aicompose;
import org.telegram.tgnet.tl.TL_wallet;
import org.telegram.ui.Wallet.b;
import org.telegram.ui.Wallet.c;
public final class d0 implements fkc {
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
                hhc hhcVar = (hhc) obj2;
                wyc wycVar = (wyc) ((eo0) obj3).c;
                if (i == 0) {
                    hhcVar.V();
                    b bVar = wycVar.L0;
                    if (bVar != null && !bVar.c.isEmpty()) {
                        z = true;
                    } else {
                        z = false;
                    }
                    if (z) {
                        for (int i2 = 0; i2 < wycVar.L0.c.size(); i2++) {
                            arrayList.add(bac.i((TL_wallet.walletTransaction) wycVar.L0.c.get(i2), wycVar.L0.a));
                        }
                    }
                    b bVar2 = wycVar.L0;
                    if (bVar2 != null && (bVar2.l || !bVar2.i)) {
                        arrayList.add(yfc.q(-1, 37));
                        arrayList.add(yfc.q(-2, 37));
                        arrayList.add(yfc.q(-3, 37));
                    }
                    hhcVar.U();
                    if (z) {
                        long f = wycVar.getMessagesController().n4.z0.f();
                        if (f > 0) {
                            arrayList.add(yfc.D(fg6.V(null, null, 2131742690, c.w(f, false))));
                            return;
                        }
                        return;
                    }
                    return;
                }
                w65 w65Var = wycVar.M0;
                if (w65Var != null) {
                    ArrayList arrayList2 = w65Var.a;
                    int size = arrayList2.size();
                    int i3 = 0;
                    while (i3 < size) {
                        Object obj4 = arrayList2.get(i3);
                        i3++;
                        TL_wallet.nftItem nftitem = (TL_wallet.nftItem) obj4;
                        if (wycVar.q0.isEmpty() || ((str = nftitem.name) != null && str.toLowerCase(Locale.ROOT).contains(wycVar.q0))) {
                            if (nftitem.gift != null) {
                                a1d a1dVar = wycVar.p0;
                                int i4 = n0d.b;
                                yfc L = yfc.L(n0d.class);
                                L.v = 1;
                                L.H = nftitem;
                                L.I = a1dVar;
                                arrayList.add(L);
                            } else {
                                int i5 = jn2.b;
                                yfc L2 = yfc.L(jn2.class);
                                L2.H = nftitem;
                                L2.v = 1;
                                arrayList.add(L2);
                            }
                        }
                    }
                    if (arrayList.isEmpty() && !wycVar.q0.isEmpty()) {
                        w65 w65Var2 = wycVar.M0;
                        if (!w65Var2.i && w65Var2.g) {
                            arrayList.add(yfc.s(fg6.M0(2131747846, null)));
                        }
                    }
                    w65 w65Var3 = wycVar.M0;
                    if (w65Var3.i) {
                        for (int i6 = 0; i6 < 3; i6++) {
                            int i7 = ln2.b;
                            yfc L3 = yfc.L(ln2.class);
                            L3.v = 1;
                            L3.d = (-1) - i6;
                            arrayList.add(L3);
                        }
                        return;
                    } else if (w65Var3.m != null) {
                        arrayList.add(yfc.e(-10001, fg6.M0(2131745724, null)));
                        return;
                    } else {
                        return;
                    }
                }
                return;
        }
    }
}
