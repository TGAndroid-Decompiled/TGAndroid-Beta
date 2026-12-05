package defpackage;

import java.util.ArrayList;
import java.util.HashSet;
import org.telegram.messenger.Utilities;
import org.telegram.tgnet.tl.TL_update;
public final class kgc {
    public final int a;
    public boolean c;
    public boolean d;
    public boolean e;
    public boolean g;
    public final ArrayList b = new ArrayList();
    public final ggc f = new ggc(this, (byte) 0);

    public kgc(int i) {
        this.a = i;
        if (!this.c && !this.d) {
            this.d = true;
            ak7.a0(i).a.b(new ggc(this, (byte) 2));
        }
    }

    public final void a() {
        this.b.clear();
        d();
        rt7.f(this.a).k(rt7.g3, new Object[0]);
        e();
    }

    public final void b(TL_update.TL_updateNewAuthorization tL_updateNewAuthorization) {
        ArrayList arrayList;
        int i = 0;
        while (true) {
            arrayList = this.b;
            if (i >= arrayList.size()) {
                break;
            }
            jgc jgcVar = (jgc) arrayList.get(i);
            if (jgcVar != null && !jgcVar.a && jgcVar.b == tL_updateNewAuthorization.hash) {
                arrayList.remove(i);
                i--;
            }
            i++;
        }
        if (tL_updateNewAuthorization.unconfirmed) {
            arrayList.add(new jgc(this, tL_updateNewAuthorization));
        }
        rt7.f(this.a).k(rt7.g3, new Object[0]);
        e();
        d();
    }

    public final void c(TL_update.TL_updateNewBotConnection tL_updateNewBotConnection) {
        int i = 0;
        while (true) {
            ArrayList arrayList = this.b;
            if (i < arrayList.size()) {
                jgc jgcVar = (jgc) arrayList.get(i);
                if (jgcVar != null && jgcVar.a && jgcVar.c == tL_updateNewBotConnection.bot_id) {
                    arrayList.remove(i);
                    i--;
                }
                i++;
            } else {
                arrayList.add(new jgc(this, tL_updateNewBotConnection));
                rt7.f(this.a).k(rt7.g3, new Object[0]);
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
        ak7.a0(this.a).a.b(new ggc(this, (byte) 1));
    }

    public final void e() {
        ggc ggcVar = this.f;
        pl.r(ggcVar);
        ArrayList arrayList = this.b;
        if (!arrayList.isEmpty()) {
            int size = arrayList.size();
            int i = 0;
            long j = Long.MAX_VALUE;
            while (i < size) {
                Object obj = arrayList.get(i);
                i++;
                j = Math.min(j, ((jgc) obj).a());
            }
            if (j == Long.MAX_VALUE) {
                return;
            }
            pl.f3(ggcVar, Math.max(0L, j * 1000));
        }
    }

    public final void f(boolean z, ArrayList arrayList, fkc fkcVar) {
        ArrayList arrayList2 = new ArrayList(arrayList);
        boolean[] zArr = new boolean[arrayList2.size()];
        fkc[] fkcVarArr = new fkc[arrayList2.size()];
        for (int i = 0; i < arrayList2.size(); i++) {
            fkcVarArr[i] = new o42(zArr, i, z, (jgc) arrayList2.get(i));
        }
        Utilities.B(new kf7(this, zArr, arrayList2, z, fkcVar, (byte) 24), fkcVarArr);
        if (z) {
            HashSet hashSet = new HashSet();
            for (int i2 = 0; i2 < arrayList2.size(); i2++) {
                hashSet.add(Long.valueOf(((jgc) arrayList2.get(i2)).b));
            }
            int i3 = 0;
            while (true) {
                ArrayList arrayList3 = this.b;
                if (i3 >= arrayList3.size()) {
                    break;
                }
                if (hashSet.contains(Long.valueOf(((jgc) arrayList3.get(i3)).b))) {
                    arrayList3.remove(i3);
                    i3--;
                }
                i3++;
            }
            if (!hashSet.isEmpty()) {
                d();
                rt7.f(this.a).k(rt7.g3, new Object[0]);
                e();
            }
        }
    }
}
