package defpackage;

import java.util.ArrayList;
import java.util.Locale;
import org.telegram.tgnet.TLRPC;
import org.telegram.tgnet.tl.TL_aicompose;
import org.telegram.tgnet.tl.TL_wallet;
import org.telegram.ui.Wallet.b;
import org.telegram.ui.Wallet.c;
public final class d0 implements jmc {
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
                kjc kjcVar = (kjc) obj2;
                z0d z0dVar = (z0d) ((ko0) obj3).c;
                if (i == 0) {
                    kjcVar.V();
                    b bVar = z0dVar.L0;
                    if (bVar != null && !bVar.c.isEmpty()) {
                        z = true;
                    } else {
                        z = false;
                    }
                    if (z) {
                        for (int i2 = 0; i2 < z0dVar.L0.c.size(); i2++) {
                            arrayList.add(icc.i((TL_wallet.walletTransaction) z0dVar.L0.c.get(i2), z0dVar.L0.a));
                        }
                    }
                    b bVar2 = z0dVar.L0;
                    if (bVar2 != null && (bVar2.l || !bVar2.i)) {
                        arrayList.add(zhc.q(-1, 37));
                        arrayList.add(zhc.q(-2, 37));
                        arrayList.add(zhc.q(-3, 37));
                    }
                    kjcVar.U();
                    if (z) {
                        long f = z0dVar.getMessagesController().n4.y0.f();
                        if (f > 0) {
                            arrayList.add(zhc.E(fi6.V(null, null, 2131742650, c.w(f, false))));
                            return;
                        }
                        return;
                    }
                    return;
                }
                r85 r85Var = z0dVar.M0;
                if (r85Var != null) {
                    ArrayList arrayList2 = r85Var.a;
                    int size = arrayList2.size();
                    int i3 = 0;
                    while (i3 < size) {
                        Object obj4 = arrayList2.get(i3);
                        i3++;
                        TL_wallet.nftItem nftitem = (TL_wallet.nftItem) obj4;
                        if (z0dVar.q0.isEmpty() || ((str = nftitem.name) != null && str.toLowerCase(Locale.ROOT).contains(z0dVar.q0))) {
                            if (nftitem.gift != null) {
                                e3d e3dVar = z0dVar.p0;
                                int i4 = r2d.b;
                                zhc M = zhc.M(r2d.class);
                                M.v = 1;
                                M.H = nftitem;
                                M.I = e3dVar;
                                arrayList.add(M);
                            } else {
                                int i5 = ao2.b;
                                zhc M2 = zhc.M(ao2.class);
                                M2.H = nftitem;
                                M2.v = 1;
                                arrayList.add(M2);
                            }
                        }
                    }
                    if (arrayList.isEmpty() && !z0dVar.q0.isEmpty()) {
                        r85 r85Var2 = z0dVar.M0;
                        if (!r85Var2.i && r85Var2.g) {
                            arrayList.add(zhc.s(fi6.M0(2131747813, null)));
                        }
                    }
                    r85 r85Var3 = z0dVar.M0;
                    if (r85Var3.i) {
                        for (int i6 = 0; i6 < 3; i6++) {
                            int i7 = co2.b;
                            zhc M3 = zhc.M(co2.class);
                            M3.v = 1;
                            M3.d = (-1) - i6;
                            arrayList.add(M3);
                        }
                        return;
                    } else if (r85Var3.m != null) {
                        arrayList.add(zhc.e(-10001, fi6.M0(2131745691, null)));
                        return;
                    } else {
                        return;
                    }
                }
                return;
        }
    }
}
