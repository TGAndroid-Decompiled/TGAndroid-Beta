package defpackage;

import java.util.ArrayList;
import java.util.Locale;
import org.telegram.tgnet.tl.TL_wallet;
import org.telegram.ui.Wallet.b;
import org.telegram.ui.Wallet.c;
public final class c0 implements rjf {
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
                jkb jkbVar = (jkb) obj;
                jxb jxbVar = (jxb) obj2;
                if (jkbVar != null) {
                    e0Var.c2[i] = jkbVar;
                    e0Var.a2.O(true);
                    return;
                }
                return;
            case 1:
                jt4 jt4Var = (jt4) obj3;
                gjd gjdVar = (gjd) obj;
                jxb jxbVar2 = (jxb) obj2;
                if (gjdVar != null && !jt4Var.L) {
                    gg7.w1(i).o4(gjdVar.users, false);
                    gg7.w1(i).h4(gjdVar.chats, false);
                    jt4Var.k1 = gjdVar;
                    jt4Var.l1.run();
                    return;
                }
                return;
            default:
                ArrayList arrayList = (ArrayList) obj;
                kgf kgfVar = (kgf) obj2;
                wzf wzfVar = (wzf) ((to0) obj3).c;
                if (i == 0) {
                    kgfVar.V();
                    b bVar = wzfVar.O0;
                    if (bVar != null && !bVar.c.isEmpty()) {
                        z = true;
                    } else {
                        z = false;
                    }
                    if (z) {
                        for (int i2 = 0; i2 < wzfVar.O0.c.size(); i2++) {
                            arrayList.add(z8f.i((TL_wallet.walletTransaction) wzfVar.O0.c.get(i2), wzfVar.O0.a));
                        }
                    }
                    b bVar2 = wzfVar.O0;
                    if (bVar2 != null && (bVar2.l || !bVar2.i)) {
                        arrayList.add(aff.q(-1, 37));
                        arrayList.add(aff.q(-2, 37));
                        arrayList.add(aff.q(-3, 37));
                    }
                    kgfVar.U();
                    if (z) {
                        long f = wzfVar.getMessagesController().r4.F0.f();
                        if (f > 0) {
                            arrayList.add(aff.E(rf6.V(null, null, 2131742503, c.y(f, false))));
                            return;
                        }
                        return;
                    }
                    return;
                }
                q75 q75Var = wzfVar.P0;
                if (q75Var != null) {
                    ArrayList arrayList2 = q75Var.a;
                    int size = arrayList2.size();
                    int i3 = 0;
                    while (i3 < size) {
                        Object obj4 = arrayList2.get(i3);
                        i3++;
                        wud wudVar = (wud) obj4;
                        if (wzfVar.t0.isEmpty() || ((str = wudVar.name) != null && str.toLowerCase(Locale.ROOT).contains(wzfVar.t0))) {
                            if (wudVar.gift != null) {
                                y1g y1gVar = wzfVar.s0;
                                int i4 = n1g.b;
                                aff M = aff.M(n1g.class);
                                M.v = 1;
                                M.H = wudVar;
                                M.I = y1gVar;
                                arrayList.add(M);
                            } else {
                                int i5 = vl2.b;
                                aff M2 = aff.M(vl2.class);
                                M2.H = wudVar;
                                M2.v = 1;
                                arrayList.add(M2);
                            }
                        }
                    }
                    if (arrayList.isEmpty() && !wzfVar.t0.isEmpty()) {
                        q75 q75Var2 = wzfVar.P0;
                        if (!q75Var2.i && q75Var2.g) {
                            arrayList.add(aff.s(rf6.M0(2131747703, null)));
                        }
                    }
                    q75 q75Var3 = wzfVar.P0;
                    if (q75Var3.i) {
                        for (int i6 = 0; i6 < 3; i6++) {
                            int i7 = xl2.b;
                            aff M3 = aff.M(xl2.class);
                            M3.v = 1;
                            M3.d = (-1) - i6;
                            arrayList.add(M3);
                        }
                        return;
                    } else if (q75Var3.m != null) {
                        arrayList.add(aff.e(-10001, rf6.M0(2131745580, null)));
                        return;
                    } else {
                        return;
                    }
                }
                return;
        }
    }
}
