package defpackage;

import java.util.ArrayList;
import java.util.Locale;
import org.telegram.tgnet.TLRPC;
import org.telegram.tgnet.tl.TL_aicompose;
import org.telegram.tgnet.tl.TL_wallet;
import org.telegram.ui.Wallet.b;
import org.telegram.ui.Wallet.c;
public final class d0 implements ggc {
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
                    f0Var.d2[i] = aicomposetoneexample;
                    f0Var.b2.O(true);
                    return;
                }
                return;
            default:
                ArrayList arrayList = (ArrayList) obj;
                jdc jdcVar = (jdc) obj2;
                zuc zucVar = (zuc) ((bn0) obj3).c;
                if (i == 0) {
                    jdcVar.V();
                    b bVar = zucVar.L0;
                    if (bVar != null && !bVar.c.isEmpty()) {
                        z = true;
                    } else {
                        z = false;
                    }
                    if (z) {
                        for (int i2 = 0; i2 < zucVar.L0.c.size(); i2++) {
                            arrayList.add(h6c.i((TL_wallet.walletTransaction) zucVar.L0.c.get(i2), zucVar.L0.a));
                        }
                    }
                    b bVar2 = zucVar.L0;
                    if (bVar2 != null && (bVar2.l || !bVar2.i)) {
                        arrayList.add(acc.q(-1, 37));
                        arrayList.add(acc.q(-2, 37));
                        arrayList.add(acc.q(-3, 37));
                    }
                    jdcVar.U();
                    if (z) {
                        long f = zucVar.getMessagesController().l4.x0.f();
                        if (f > 0) {
                            arrayList.add(acc.C(xd6.V(null, null, 2131742740, c.w(f, false))));
                            return;
                        }
                        return;
                    }
                    return;
                }
                p45 p45Var = zucVar.M0;
                if (p45Var != null) {
                    ArrayList arrayList2 = p45Var.a;
                    int size = arrayList2.size();
                    int i3 = 0;
                    while (i3 < size) {
                        Object obj4 = arrayList2.get(i3);
                        i3++;
                        TL_wallet.nftItem nftitem = (TL_wallet.nftItem) obj4;
                        if (zucVar.q0.isEmpty() || ((str = nftitem.name) != null && str.toLowerCase(Locale.ROOT).contains(zucVar.q0))) {
                            if (nftitem.gift != null) {
                                dxc dxcVar = zucVar.p0;
                                int i4 = qwc.b;
                                acc K = acc.K(qwc.class);
                                K.v = 1;
                                K.H = nftitem;
                                K.I = dxcVar;
                                arrayList.add(K);
                            } else {
                                int i5 = yl2.b;
                                acc K2 = acc.K(yl2.class);
                                K2.H = nftitem;
                                K2.v = 1;
                                arrayList.add(K2);
                            }
                        }
                    }
                    if (arrayList.isEmpty() && !zucVar.q0.isEmpty()) {
                        p45 p45Var2 = zucVar.M0;
                        if (!p45Var2.i && p45Var2.g) {
                            arrayList.add(acc.r(xd6.M0(2131747890, null)));
                        }
                    }
                    p45 p45Var3 = zucVar.M0;
                    if (p45Var3.i) {
                        for (int i6 = 0; i6 < 3; i6++) {
                            int i7 = am2.b;
                            acc K3 = acc.K(am2.class);
                            K3.v = 1;
                            K3.d = (-1) - i6;
                            arrayList.add(K3);
                        }
                        return;
                    } else if (p45Var3.m != null) {
                        arrayList.add(acc.e(-10001, xd6.M0(2131745771, null)));
                        return;
                    } else {
                        return;
                    }
                }
                return;
        }
    }
}
