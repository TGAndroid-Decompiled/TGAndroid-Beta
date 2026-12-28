package defpackage;

import java.util.ArrayList;
import java.util.Locale;
import org.telegram.tgnet.TLRPC;
import org.telegram.tgnet.tl.TL_wallet;
import org.telegram.ui.Wallet.b;
import org.telegram.ui.Wallet.c;
public final class c0 implements w7f {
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
                mpb mpbVar = (mpb) obj;
                TLRPC.TL_error tL_error = (TLRPC.TL_error) obj2;
                if (mpbVar != null) {
                    e0Var.c2[i] = mpbVar;
                    e0Var.a2.O(true);
                    return;
                }
                return;
            case 1:
                wv4 wv4Var = (wv4) obj3;
                j8d j8dVar = (j8d) obj;
                TLRPC.TL_error tL_error2 = (TLRPC.TL_error) obj2;
                if (j8dVar != null && !wv4Var.L) {
                    gj7.w1(i).q4(j8dVar.users, false);
                    gj7.w1(i).j4(j8dVar.chats, false);
                    wv4Var.k1 = j8dVar;
                    wv4Var.l1.run();
                    return;
                }
                return;
            default:
                ArrayList arrayList = (ArrayList) obj;
                o4f o4fVar = (o4f) obj2;
                cof cofVar = (cof) ((ap0) obj3).c;
                if (i == 0) {
                    o4fVar.V();
                    b bVar = cofVar.O0;
                    if (bVar != null && !bVar.c.isEmpty()) {
                        z = true;
                    } else {
                        z = false;
                    }
                    if (z) {
                        for (int i2 = 0; i2 < cofVar.O0.c.size(); i2++) {
                            arrayList.add(mxe.i((TL_wallet.walletTransaction) cofVar.O0.c.get(i2), cofVar.O0.a));
                        }
                    }
                    b bVar2 = cofVar.O0;
                    if (bVar2 != null && (bVar2.l || !bVar2.i)) {
                        arrayList.add(d3f.q(-1, 37));
                        arrayList.add(d3f.q(-2, 37));
                        arrayList.add(d3f.q(-3, 37));
                    }
                    o4fVar.U();
                    if (z) {
                        long f = cofVar.getMessagesController().r4.E0.f();
                        if (f > 0) {
                            arrayList.add(d3f.E(ki6.V(null, null, 2131742540, c.y(f, false))));
                            return;
                        }
                        return;
                    }
                    return;
                }
                ja5 ja5Var = cofVar.P0;
                if (ja5Var != null) {
                    ArrayList arrayList2 = ja5Var.a;
                    int size = arrayList2.size();
                    int i3 = 0;
                    while (i3 < size) {
                        Object obj4 = arrayList2.get(i3);
                        i3++;
                        TL_wallet.nftItem nftitem = (TL_wallet.nftItem) obj4;
                        if (cofVar.t0.isEmpty() || ((str = nftitem.name) != null && str.toLowerCase(Locale.ROOT).contains(cofVar.t0))) {
                            if (nftitem.gift != null) {
                                hqf hqfVar = cofVar.s0;
                                int i4 = tpf.b;
                                d3f M = d3f.M(tpf.class);
                                M.v = 1;
                                M.H = nftitem;
                                M.I = hqfVar;
                                arrayList.add(M);
                            } else {
                                int i5 = in2.b;
                                d3f M2 = d3f.M(in2.class);
                                M2.H = nftitem;
                                M2.v = 1;
                                arrayList.add(M2);
                            }
                        }
                    }
                    if (arrayList.isEmpty() && !cofVar.t0.isEmpty()) {
                        ja5 ja5Var2 = cofVar.P0;
                        if (!ja5Var2.i && ja5Var2.g) {
                            arrayList.add(d3f.s(ki6.M0(2131747736, null)));
                        }
                    }
                    ja5 ja5Var3 = cofVar.P0;
                    if (ja5Var3.i) {
                        for (int i6 = 0; i6 < 3; i6++) {
                            int i7 = kn2.b;
                            d3f M3 = d3f.M(kn2.class);
                            M3.v = 1;
                            M3.d = (-1) - i6;
                            arrayList.add(M3);
                        }
                        return;
                    } else if (ja5Var3.m != null) {
                        arrayList.add(d3f.e(-10001, ki6.M0(2131745613, null)));
                        return;
                    } else {
                        return;
                    }
                }
                return;
        }
    }
}
