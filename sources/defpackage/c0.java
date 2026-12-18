package defpackage;

import java.util.ArrayList;
import java.util.Locale;
import org.telegram.tgnet.TLRPC;
import org.telegram.tgnet.tl.TL_aicompose;
import org.telegram.tgnet.tl.TL_wallet;
import org.telegram.ui.Wallet.b;
import org.telegram.ui.Wallet.c;
public final class c0 implements rvc {
    public final byte a;
    public final int b;
    public final Object c;

    public c0(Object obj, int i, byte b) {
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
                e0 e0Var = (e0) obj3;
                TL_aicompose.aiComposeToneExample aicomposetoneexample = (TL_aicompose.aiComposeToneExample) obj;
                TLRPC.TL_error tL_error = (TLRPC.TL_error) obj2;
                if (aicomposetoneexample != null) {
                    e0Var.c2[i] = aicomposetoneexample;
                    e0Var.a2.O(true);
                    return;
                }
                return;
            default:
                ArrayList arrayList = (ArrayList) obj;
                ksc kscVar = (ksc) obj2;
                vbd vbdVar = (vbd) ((ap0) obj3).c;
                if (i == 0) {
                    kscVar.V();
                    b bVar = vbdVar.O0;
                    if (bVar != null && !bVar.c.isEmpty()) {
                        z = true;
                    } else {
                        z = false;
                    }
                    if (z) {
                        for (int i2 = 0; i2 < vbdVar.O0.c.size(); i2++) {
                            arrayList.add(clc.i((TL_wallet.walletTransaction) vbdVar.O0.c.get(i2), vbdVar.O0.a));
                        }
                    }
                    b bVar2 = vbdVar.O0;
                    if (bVar2 != null && (bVar2.l || !bVar2.i)) {
                        arrayList.add(zqc.q(-1, 37));
                        arrayList.add(zqc.q(-2, 37));
                        arrayList.add(zqc.q(-3, 37));
                    }
                    kscVar.U();
                    if (z) {
                        long f = vbdVar.getMessagesController().q4.z0.f();
                        if (f > 0) {
                            arrayList.add(zqc.E(on6.V(null, null, 2131742613, c.w(f, false))));
                            return;
                        }
                        return;
                    }
                    return;
                }
                kd5 kd5Var = vbdVar.P0;
                if (kd5Var != null) {
                    ArrayList arrayList2 = kd5Var.a;
                    int size = arrayList2.size();
                    int i3 = 0;
                    while (i3 < size) {
                        Object obj4 = arrayList2.get(i3);
                        i3++;
                        TL_wallet.nftItem nftitem = (TL_wallet.nftItem) obj4;
                        if (vbdVar.t0.isEmpty() || ((str = nftitem.name) != null && str.toLowerCase(Locale.ROOT).contains(vbdVar.t0))) {
                            if (nftitem.gift != null) {
                                zdd zddVar = vbdVar.s0;
                                int i4 = ldd.b;
                                zqc M = zqc.M(ldd.class);
                                M.v = 1;
                                M.H = nftitem;
                                M.I = zddVar;
                                arrayList.add(M);
                            } else {
                                int i5 = dp2.b;
                                zqc M2 = zqc.M(dp2.class);
                                M2.H = nftitem;
                                M2.v = 1;
                                arrayList.add(M2);
                            }
                        }
                    }
                    if (arrayList.isEmpty() && !vbdVar.t0.isEmpty()) {
                        kd5 kd5Var2 = vbdVar.P0;
                        if (!kd5Var2.i && kd5Var2.g) {
                            arrayList.add(zqc.s(on6.M0(2131747777, null)));
                        }
                    }
                    kd5 kd5Var3 = vbdVar.P0;
                    if (kd5Var3.i) {
                        for (int i6 = 0; i6 < 3; i6++) {
                            int i7 = fp2.b;
                            zqc M3 = zqc.M(fp2.class);
                            M3.v = 1;
                            M3.d = (-1) - i6;
                            arrayList.add(M3);
                        }
                        return;
                    } else if (kd5Var3.m != null) {
                        arrayList.add(zqc.e(-10001, on6.M0(2131745655, null)));
                        return;
                    } else {
                        return;
                    }
                }
                return;
        }
    }
}
