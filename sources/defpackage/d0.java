package defpackage;

import java.util.ArrayList;
import java.util.Locale;
import org.telegram.tgnet.TLRPC;
import org.telegram.tgnet.tl.TL_aicompose;
import org.telegram.tgnet.tl.TL_fragment;
import org.telegram.tgnet.tl.TL_wallet;
import org.telegram.ui.Wallet.b;
import org.telegram.ui.Wallet.c;
public final class d0 implements vpc {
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
            case 1:
                cv4 cv4Var = (cv4) obj3;
                TL_fragment.TL_collectibleInfo tL_collectibleInfo = (TL_fragment.TL_collectibleInfo) obj;
                TLRPC.TL_error tL_error2 = (TLRPC.TL_error) obj2;
                if (tL_collectibleInfo != null && !cv4Var.I) {
                    pk7.u1(i).m4(tL_collectibleInfo.users, false);
                    pk7.u1(i).f4(tL_collectibleInfo.chats, false);
                    cv4Var.h1 = tL_collectibleInfo;
                    cv4Var.i1.run();
                    return;
                }
                return;
            default:
                ArrayList arrayList = (ArrayList) obj;
                jmc jmcVar = (jmc) obj2;
                s4d s4dVar = (s4d) ((io0) obj3).c;
                if (i == 0) {
                    jmcVar.V();
                    b bVar = s4dVar.L0;
                    if (bVar != null && !bVar.c.isEmpty()) {
                        z = true;
                    } else {
                        z = false;
                    }
                    if (z) {
                        for (int i2 = 0; i2 < s4dVar.L0.c.size(); i2++) {
                            arrayList.add(hfc.i((TL_wallet.walletTransaction) s4dVar.L0.c.get(i2), s4dVar.L0.a));
                        }
                    }
                    b bVar2 = s4dVar.L0;
                    if (bVar2 != null && (bVar2.l || !bVar2.i)) {
                        arrayList.add(ykc.q(-1, 37));
                        arrayList.add(ykc.q(-2, 37));
                        arrayList.add(ykc.q(-3, 37));
                    }
                    jmcVar.U();
                    if (z) {
                        long f = s4dVar.getMessagesController().n4.D0.f();
                        if (f > 0) {
                            arrayList.add(ykc.E(wi6.V(null, null, 2131742568, c.y(f, false))));
                            return;
                        }
                        return;
                    }
                    return;
                }
                e95 e95Var = s4dVar.M0;
                if (e95Var != null) {
                    ArrayList arrayList2 = e95Var.a;
                    int size = arrayList2.size();
                    int i3 = 0;
                    while (i3 < size) {
                        Object obj4 = arrayList2.get(i3);
                        i3++;
                        TL_wallet.nftItem nftitem = (TL_wallet.nftItem) obj4;
                        if (s4dVar.q0.isEmpty() || ((str = nftitem.name) != null && str.toLowerCase(Locale.ROOT).contains(s4dVar.q0))) {
                            if (nftitem.gift != null) {
                                x6d x6dVar = s4dVar.p0;
                                int i4 = k6d.b;
                                ykc M = ykc.M(k6d.class);
                                M.v = 1;
                                M.H = nftitem;
                                M.I = x6dVar;
                                arrayList.add(M);
                            } else {
                                int i5 = yn2.b;
                                ykc M2 = ykc.M(yn2.class);
                                M2.H = nftitem;
                                M2.v = 1;
                                arrayList.add(M2);
                            }
                        }
                    }
                    if (arrayList.isEmpty() && !s4dVar.q0.isEmpty()) {
                        e95 e95Var2 = s4dVar.M0;
                        if (!e95Var2.i && e95Var2.g) {
                            arrayList.add(ykc.s(wi6.M0(2131747764, null)));
                        }
                    }
                    e95 e95Var3 = s4dVar.M0;
                    if (e95Var3.i) {
                        for (int i6 = 0; i6 < 3; i6++) {
                            int i7 = ao2.b;
                            ykc M3 = ykc.M(ao2.class);
                            M3.v = 1;
                            M3.d = (-1) - i6;
                            arrayList.add(M3);
                        }
                        return;
                    } else if (e95Var3.m != null) {
                        arrayList.add(ykc.e(-10001, wi6.M0(2131745641, null)));
                        return;
                    } else {
                        return;
                    }
                }
                return;
        }
    }
}
