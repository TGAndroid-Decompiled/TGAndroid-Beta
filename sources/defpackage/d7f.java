package defpackage;

import android.app.Activity;
import java.util.ArrayList;
public final class d7f {
    public final Activity a;
    public final int b;
    public final wv4 c;
    public final String d;
    public final j8d e;
    public final wie f;
    public final ArrayList g = new ArrayList();
    public final ArrayList h = new ArrayList();
    public final ArrayList i = new ArrayList();
    public final long j;
    public final qzc k;
    public boolean l;
    public y6f m;
    public joe n;
    public u41 o;
    public boolean p;

    public d7f(Activity activity, int i, wv4 wv4Var, String str, j8d j8dVar, wie wieVar) {
        long n;
        ArrayList arrayList;
        this.a = activity;
        this.b = i;
        this.c = wv4Var;
        this.d = str;
        this.e = j8dVar;
        this.f = wieVar;
        cic cicVar = j8dVar.assigned_to;
        if (cicVar == null) {
            n = 0;
        } else {
            n = fj3.n(cicVar);
        }
        this.j = n;
        gj7 w1 = gj7.w1(i);
        ArrayList arrayList2 = w1.y;
        int size = arrayList2.size();
        int i2 = 0;
        while (i2 < size) {
            Object obj = arrayList2.get(i2);
            i2++;
            yxb yxbVar = (yxb) obj;
            if (fj3.y(yxbVar.id)) {
                b(w1.O0(Long.valueOf(-yxbVar.id)));
            }
        }
        long j = this.j;
        int i3 = (j > 0L ? 1 : (j == 0L ? 0 : -1));
        if (i3 < 0) {
            tub O0 = w1.O0(Long.valueOf(-j));
            if (O0 != null && !this.g.contains(O0) && !this.h.contains(O0)) {
                if (pe2.V(O0)) {
                    arrayList = this.g;
                } else {
                    arrayList = this.h;
                }
                arrayList.add(0, O0);
            }
        } else if (i3 > 0 && j != b6f.h(i).e()) {
            qzc b2 = w1.b2(Long.valueOf(this.j));
            if (b2 != null && b2.bot) {
                this.i.add(b2);
            } else {
                this.k = b2;
            }
        }
    }

    public final void a(ewf ewfVar) {
        boolean z;
        ArrayList arrayList = (ArrayList) ewfVar.d;
        int size = arrayList.size();
        int i = 0;
        while (i < size) {
            Object obj = arrayList.get(i);
            i++;
            b(gj7.w1(this.b).O0(Long.valueOf(((tub) obj).id)));
        }
        ArrayList arrayList2 = (ArrayList) ewfVar.c;
        int size2 = arrayList2.size();
        int i2 = 0;
        while (i2 < size2) {
            Object obj2 = arrayList2.get(i2);
            i2++;
            qzc qzcVar = (qzc) obj2;
            ArrayList arrayList3 = this.i;
            int size3 = arrayList3.size();
            boolean z2 = false;
            int i3 = 0;
            while (i3 < size3) {
                Object obj3 = arrayList3.get(i3);
                i3++;
                if (((qzc) obj3).id == qzcVar.id) {
                    z = true;
                } else {
                    z = false;
                }
                z2 |= z;
            }
            if (!z2) {
                arrayList3.add(qzcVar);
            }
        }
    }

    public final void b(tub tubVar) {
        ArrayList arrayList;
        if (tubVar != null && pe2.T(tubVar) && !pe2.r0(tubVar) && pe2.t0(tubVar) && !pe2.p0(tubVar)) {
            if (tubVar.creator || tubVar.admin_rights != null) {
                if (pe2.V(tubVar)) {
                    arrayList = this.g;
                } else {
                    arrayList = this.h;
                }
                int size = arrayList.size();
                int i = 0;
                while (i < size) {
                    Object obj = arrayList.get(i);
                    i++;
                    if (((tub) obj).id == tubVar.id) {
                        return;
                    }
                }
                arrayList.add(tubVar);
            }
        }
    }
}
