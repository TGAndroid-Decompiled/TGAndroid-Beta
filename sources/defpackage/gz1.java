package defpackage;

import java.util.ArrayList;
import java.util.HashMap;
public final class gz1 implements Runnable {
    public final byte a;
    public final long b;
    public final int c;
    public final Object d;

    public gz1(int i, long j, xa7 xa7Var) {
        this.a = (byte) 4;
        this.b = j;
        this.c = i;
        this.d = xa7Var;
    }

    private final void a() {
        xa7 xa7Var = (xa7) this.d;
        HashMap hashMap = gn8.d;
        long j = this.b;
        ArrayList arrayList = (ArrayList) hashMap.remove(Long.valueOf(j));
        if (gn8.e.remove(Long.valueOf(j))) {
            int i = this.c;
            if (arrayList != null && !arrayList.isEmpty()) {
                int size = arrayList.size();
                int i2 = 0;
                while (i2 < size) {
                    Object obj = arrayList.get(i2);
                    i2++;
                    gn8.b(i, xa7Var, (Runnable) obj);
                }
                return;
            }
            gn8.b(i, xa7Var, null);
        }
    }

    private final void b() {
        int i;
        j5 j5Var = (j5) this.d;
        vfa B = vfa.B(j5Var.a);
        ArrayList arrayList = (ArrayList) B.a.get("group_" + this.b);
        if (arrayList != null && !arrayList.isEmpty()) {
            hfa hfaVar = (hfa) arrayList.get(0);
            xa7 xa7Var = (xa7) h50.g(1, hfaVar.x);
            hfaVar.G = xa7Var.j1();
            xa7Var.k.params.put("final", "1");
            rcd rcdVar = new rcd();
            rcdVar.messages.add(xa7Var.k);
            if (!hfaVar.I && !hfaVar.J) {
                xl7 b0 = xl7.b0(j5Var.a);
                long j = hfaVar.a;
                if (this.c != 0) {
                    i = 1;
                } else {
                    i = 0;
                }
                b0.m1(-2, 0, i, j, 0L, rcdVar, false);
            }
            B.s0(hfaVar, true);
        }
    }

    @Override
    public final void run() {
        throw new UnsupportedOperationException("Method not decompiled: defpackage.gz1.run():void");
    }

    public gz1(Object obj, int i, long j, byte b) {
        this.a = b;
        this.d = obj;
        this.c = i;
        this.b = j;
    }

    public gz1(Object obj, long j, int i, byte b) {
        this.a = b;
        this.d = obj;
        this.b = j;
        this.c = i;
    }
}
