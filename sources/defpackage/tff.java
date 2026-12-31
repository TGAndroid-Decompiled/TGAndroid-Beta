package defpackage;

import java.util.ArrayList;
import java.util.HashSet;
import org.telegram.messenger.Utilities;
public final class tff {
    public final int a;
    public boolean c;
    public boolean d;
    public boolean e;
    public boolean g;
    public final ArrayList b = new ArrayList();
    public final pff f = new pff(this, (byte) 0);

    public tff(int i) {
        this.a = i;
        if (!this.c && !this.d) {
            this.d = true;
            wi7.c0(i).a.b(new pff(this, (byte) 2));
        }
    }

    public final void a() {
        this.b.clear();
        d();
        ws7.f(this.a).k(ws7.g3, new Object[0]);
        e();
    }

    public final void b(c5d c5dVar) {
        ArrayList arrayList;
        int i = 0;
        while (true) {
            arrayList = this.b;
            if (i >= arrayList.size()) {
                break;
            }
            sff sffVar = (sff) arrayList.get(i);
            if (sffVar != null && !sffVar.a && sffVar.b == c5dVar.hash) {
                arrayList.remove(i);
                i--;
            }
            i++;
        }
        if (c5dVar.unconfirmed) {
            arrayList.add(new sff(this, c5dVar));
        }
        ws7.f(this.a).k(ws7.g3, new Object[0]);
        e();
        d();
    }

    public final void c(d5d d5dVar) {
        int i = 0;
        while (true) {
            ArrayList arrayList = this.b;
            if (i < arrayList.size()) {
                sff sffVar = (sff) arrayList.get(i);
                if (sffVar != null && sffVar.a && sffVar.c == d5dVar.bot_id) {
                    arrayList.remove(i);
                    i--;
                }
                i++;
            } else {
                arrayList.add(new sff(this, d5dVar));
                ws7.f(this.a).k(ws7.g3, new Object[0]);
                e();
                d();
                return;
            }
        }
    }

    public final void d() {
        if (this.g) {
            return;
        }
        if (this.d) {
            this.e = true;
            return;
        }
        this.g = true;
        wi7.c0(this.a).a.b(new pff(this, (byte) 1));
    }

    public final void e() {
        pff pffVar = this.f;
        pm.r(pffVar);
        ArrayList arrayList = this.b;
        if (!arrayList.isEmpty()) {
            int size = arrayList.size();
            int i = 0;
            long j = Long.MAX_VALUE;
            while (i < size) {
                Object obj = arrayList.get(i);
                i++;
                j = Math.min(j, ((sff) obj).a());
            }
            if (j == Long.MAX_VALUE) {
                return;
            }
            pm.i3(pffVar, Math.max(0L, j * 1000));
        }
    }

    public final void f(boolean z, ArrayList arrayList, yjf yjfVar) {
        ArrayList arrayList2 = new ArrayList(arrayList);
        boolean[] zArr = new boolean[arrayList2.size()];
        yjf[] yjfVarArr = new yjf[arrayList2.size()];
        for (int i = 0; i < arrayList2.size(); i++) {
            yjfVarArr[i] = new k32(zArr, i, z, (sff) arrayList2.get(i));
        }
        Utilities.C(new sd7(this, zArr, arrayList2, z, yjfVar, (byte) 25), yjfVarArr);
        if (z) {
            HashSet hashSet = new HashSet();
            for (int i2 = 0; i2 < arrayList2.size(); i2++) {
                hashSet.add(Long.valueOf(((sff) arrayList2.get(i2)).b));
            }
            int i3 = 0;
            while (true) {
                ArrayList arrayList3 = this.b;
                if (i3 >= arrayList3.size()) {
                    break;
                }
                if (hashSet.contains(Long.valueOf(((sff) arrayList3.get(i3)).b))) {
                    arrayList3.remove(i3);
                    i3--;
                }
                i3++;
            }
            if (!hashSet.isEmpty()) {
                d();
                ws7.f(this.a).k(ws7.g3, new Object[0]);
                e();
            }
        }
    }
}
