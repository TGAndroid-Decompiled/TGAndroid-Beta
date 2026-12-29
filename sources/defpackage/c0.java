package defpackage;

import java.util.ArrayList;
import java.util.Locale;
import org.telegram.tgnet.TLRPC;
import org.telegram.tgnet.tl.TL_wallet;
import org.telegram.ui.Wallet.b;
import org.telegram.ui.Wallet.c;
public final class c0 implements nbf {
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
                trb trbVar = (trb) obj;
                TLRPC.TL_error tL_error = (TLRPC.TL_error) obj2;
                if (trbVar != null) {
                    e0Var.c2[i] = trbVar;
                    e0Var.a2.O(true);
                    return;
                }
                return;
            case 1:
                xv4 xv4Var = (xv4) obj3;
                dbd dbdVar = (dbd) obj;
                TLRPC.TL_error tL_error2 = (TLRPC.TL_error) obj2;
                if (dbdVar != null && !xv4Var.L) {
                    mk7.w1(i).o4(dbdVar.users, false);
                    mk7.w1(i).h4(dbdVar.chats, false);
                    xv4Var.k1 = dbdVar;
                    xv4Var.l1.run();
                    return;
                }
                return;
            default:
                ArrayList arrayList = (ArrayList) obj;
                f8f f8fVar = (f8f) obj2;
                wrf wrfVar = (wrf) ((ap0) obj3).c;
                if (i == 0) {
                    f8fVar.V();
                    b bVar = wrfVar.O0;
                    if (bVar != null && !bVar.c.isEmpty()) {
                        z = true;
                    } else {
                        z = false;
                    }
                    if (z) {
                        for (int i2 = 0; i2 < wrfVar.O0.c.size(); i2++) {
                            arrayList.add(p0f.i((TL_wallet.walletTransaction) wrfVar.O0.c.get(i2), wrfVar.O0.a));
                        }
                    }
                    b bVar2 = wrfVar.O0;
                    if (bVar2 != null && (bVar2.l || !bVar2.i)) {
                        arrayList.add(v6f.q(-1, 37));
                        arrayList.add(v6f.q(-2, 37));
                        arrayList.add(v6f.q(-3, 37));
                    }
                    f8fVar.U();
                    if (z) {
                        long f = wrfVar.getMessagesController().r4.F0.f();
                        if (f > 0) {
                            arrayList.add(v6f.E(fj6.V(null, null, 2131742505, c.y(f, false))));
                            return;
                        }
                        return;
                    }
                    return;
                }
                ka5 ka5Var = wrfVar.P0;
                if (ka5Var != null) {
                    ArrayList arrayList2 = ka5Var.a;
                    int size = arrayList2.size();
                    int i3 = 0;
                    while (i3 < size) {
                        Object obj4 = arrayList2.get(i3);
                        i3++;
                        TL_wallet.nftItem nftitem = (TL_wallet.nftItem) obj4;
                        if (wrfVar.t0.isEmpty() || ((str = nftitem.name) != null && str.toLowerCase(Locale.ROOT).contains(wrfVar.t0))) {
                            if (nftitem.gift != null) {
                                auf aufVar = wrfVar.s0;
                                int i4 = ntf.b;
                                v6f M = v6f.M(ntf.class);
                                M.v = 1;
                                M.H = nftitem;
                                M.I = aufVar;
                                arrayList.add(M);
                            } else {
                                int i5 = jn2.b;
                                v6f M2 = v6f.M(jn2.class);
                                M2.H = nftitem;
                                M2.v = 1;
                                arrayList.add(M2);
                            }
                        }
                    }
                    if (arrayList.isEmpty() && !wrfVar.t0.isEmpty()) {
                        ka5 ka5Var2 = wrfVar.P0;
                        if (!ka5Var2.i && ka5Var2.g) {
                            arrayList.add(v6f.s(fj6.M0(2131747703, null)));
                        }
                    }
                    ka5 ka5Var3 = wrfVar.P0;
                    if (ka5Var3.i) {
                        for (int i6 = 0; i6 < 3; i6++) {
                            int i7 = ln2.b;
                            v6f M3 = v6f.M(ln2.class);
                            M3.v = 1;
                            M3.d = (-1) - i6;
                            arrayList.add(M3);
                        }
                        return;
                    } else if (ka5Var3.m != null) {
                        arrayList.add(v6f.e(-10001, fj6.M0(2131745580, null)));
                        return;
                    } else {
                        return;
                    }
                }
                return;
        }
    }
}
