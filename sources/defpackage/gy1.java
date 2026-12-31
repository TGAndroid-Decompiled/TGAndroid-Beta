package defpackage;

import java.util.ArrayList;
import java.util.HashMap;
public final class gy1 implements Runnable {
    public final byte a;
    public final long b;
    public final int c;
    public final Object d;

    public gy1(int i, long j, z77 z77Var) {
        this.a = (byte) 4;
        this.b = j;
        this.c = i;
        this.d = z77Var;
    }

    private final void a() {
        z77 z77Var = (z77) this.d;
        HashMap hashMap = ek8.d;
        long j = this.b;
        ArrayList arrayList = (ArrayList) hashMap.remove(Long.valueOf(j));
        if (ek8.e.remove(Long.valueOf(j))) {
            int i = this.c;
            if (arrayList != null && !arrayList.isEmpty()) {
                int size = arrayList.size();
                int i2 = 0;
                while (i2 < size) {
                    Object obj = arrayList.get(i2);
                    i2++;
                    ek8.b(i, z77Var, (Runnable) obj);
                }
                return;
            }
            ek8.b(i, z77Var, null);
        }
    }

    private final void b() {
        int i;
        l5 l5Var = (l5) this.d;
        hba B = hba.B(l5Var.a);
        ArrayList arrayList = (ArrayList) B.a.get("group_" + this.b);
        if (arrayList != null && !arrayList.isEmpty()) {
            waa waaVar = (waa) arrayList.get(0);
            z77 z77Var = (z77) c50.g(1, waaVar.x);
            waaVar.G = z77Var.j1();
            z77Var.k.params.put("final", "1");
            rnd rndVar = new rnd();
            rndVar.messages.add(z77Var.k);
            if (!waaVar.I && !waaVar.J) {
                wi7 c0 = wi7.c0(l5Var.a);
                long j = waaVar.a;
                if (this.c != 0) {
                    i = 1;
                } else {
                    i = 0;
                }
                c0.n1(-2, 0, i, j, 0L, rndVar, false);
            }
            B.s0(waaVar, true);
        }
    }

    @Override
    public final void run() {
        throw new UnsupportedOperationException("Method not decompiled: defpackage.gy1.run():void");
    }

    public gy1(Object obj, int i, long j, byte b) {
        this.a = b;
        this.d = obj;
        this.c = i;
        this.b = j;
    }

    public gy1(Object obj, long j, int i, byte b) {
        this.a = b;
        this.d = obj;
        this.b = j;
        this.c = i;
    }
}
