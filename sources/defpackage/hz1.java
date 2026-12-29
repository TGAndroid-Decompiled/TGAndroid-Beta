package defpackage;

import java.util.ArrayList;
import java.util.HashMap;
public final class hz1 implements Runnable {
    public final byte a;
    public final long b;
    public final int c;
    public final Object d;

    public hz1(int i, long j, dc7 dc7Var) {
        this.a = (byte) 4;
        this.b = j;
        this.c = i;
        this.d = dc7Var;
    }

    private final void a() {
        dc7 dc7Var = (dc7) this.d;
        HashMap hashMap = yo8.d;
        long j = this.b;
        ArrayList arrayList = (ArrayList) hashMap.remove(Long.valueOf(j));
        if (yo8.e.remove(Long.valueOf(j))) {
            int i = this.c;
            if (arrayList != null && !arrayList.isEmpty()) {
                int size = arrayList.size();
                int i2 = 0;
                while (i2 < size) {
                    Object obj = arrayList.get(i2);
                    i2++;
                    yo8.b(i, dc7Var, (Runnable) obj);
                }
                return;
            }
            yo8.b(i, dc7Var, null);
        }
    }

    private final void b() {
        int i;
        j5 j5Var = (j5) this.d;
        oha B = oha.B(j5Var.a);
        ArrayList arrayList = (ArrayList) B.a.get("group_" + this.b);
        if (arrayList != null && !arrayList.isEmpty()) {
            aha ahaVar = (aha) arrayList.get(0);
            dc7 dc7Var = (dc7) h50.g(1, ahaVar.x);
            ahaVar.G = dc7Var.j1();
            dc7Var.k.params.put("final", "1");
            kfd kfdVar = new kfd();
            kfdVar.messages.add(dc7Var.k);
            if (!ahaVar.I && !ahaVar.J) {
                cn7 c0 = cn7.c0(j5Var.a);
                long j = ahaVar.a;
                if (this.c != 0) {
                    i = 1;
                } else {
                    i = 0;
                }
                c0.n1(-2, 0, i, j, 0L, kfdVar, false);
            }
            B.s0(ahaVar, true);
        }
    }

    @Override
    public final void run() {
        throw new UnsupportedOperationException("Method not decompiled: defpackage.hz1.run():void");
    }

    public hz1(Object obj, int i, long j, byte b) {
        this.a = b;
        this.d = obj;
        this.c = i;
        this.b = j;
    }

    public hz1(Object obj, long j, int i, byte b) {
        this.a = b;
        this.d = obj;
        this.b = j;
        this.c = i;
    }
}
