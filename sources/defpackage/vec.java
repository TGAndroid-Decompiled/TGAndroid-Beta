package defpackage;

import java.util.ArrayList;
import java.util.HashSet;
import org.telegram.messenger.Utilities;
import org.telegram.tgnet.tl.TL_update;
public final class vec {
    public final int a;
    public boolean c;
    public boolean d;
    public boolean e;
    public boolean g;
    public final ArrayList b = new ArrayList();
    public final rec f = new rec(this, (byte) 0);

    public vec(int i) {
        this.a = i;
        if (!this.c && !this.d) {
            this.d = true;
            pj7.a0(i).a.c(new rec(this, (byte) 2));
        }
    }

    public final void a() {
        this.b.clear();
        d();
        es7.f(this.a).k(es7.e3, new Object[0]);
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
            uec uecVar = (uec) arrayList.get(i);
            if (uecVar != null && !uecVar.a && uecVar.b == tL_updateNewAuthorization.hash) {
                arrayList.remove(i);
                i--;
            }
            i++;
        }
        if (tL_updateNewAuthorization.unconfirmed) {
            arrayList.add(new uec(this, tL_updateNewAuthorization));
        }
        es7.f(this.a).k(es7.e3, new Object[0]);
        e();
        d();
    }

    public final void c(TL_update.TL_updateNewBotConnection tL_updateNewBotConnection) {
        int i = 0;
        while (true) {
            ArrayList arrayList = this.b;
            if (i < arrayList.size()) {
                uec uecVar = (uec) arrayList.get(i);
                if (uecVar != null && uecVar.a && uecVar.c == tL_updateNewBotConnection.bot_id) {
                    arrayList.remove(i);
                    i--;
                }
                i++;
            } else {
                arrayList.add(new uec(this, tL_updateNewBotConnection));
                es7.f(this.a).k(es7.e3, new Object[0]);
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
        pj7.a0(this.a).a.c(new rec(this, (byte) 1));
    }

    public final void e() {
        rec recVar = this.f;
        ol.r(recVar);
        ArrayList arrayList = this.b;
        if (!arrayList.isEmpty()) {
            int size = arrayList.size();
            int i = 0;
            long j = Long.MAX_VALUE;
            while (i < size) {
                Object obj = arrayList.get(i);
                i++;
                j = Math.min(j, ((uec) obj).a());
            }
            if (j == Long.MAX_VALUE) {
                return;
            }
            ol.e3(recVar, Math.max(0L, j * 1000));
        }
    }

    public final void f(boolean z, ArrayList arrayList, qic qicVar) {
        ArrayList arrayList2 = new ArrayList(arrayList);
        boolean[] zArr = new boolean[arrayList2.size()];
        qic[] qicVarArr = new qic[arrayList2.size()];
        for (int i = 0; i < arrayList2.size(); i++) {
            qicVarArr[i] = new o42(zArr, i, z, (uec) arrayList2.get(i));
        }
        Utilities.B(new ze7(this, zArr, arrayList2, z, qicVar, (byte) 24), qicVarArr);
        if (z) {
            HashSet hashSet = new HashSet();
            for (int i2 = 0; i2 < arrayList2.size(); i2++) {
                hashSet.add(Long.valueOf(((uec) arrayList2.get(i2)).b));
            }
            int i3 = 0;
            while (true) {
                ArrayList arrayList3 = this.b;
                if (i3 >= arrayList3.size()) {
                    break;
                }
                if (hashSet.contains(Long.valueOf(((uec) arrayList3.get(i3)).b))) {
                    arrayList3.remove(i3);
                    i3--;
                }
                i3++;
            }
            if (!hashSet.isEmpty()) {
                d();
                es7.f(this.a).k(es7.e3, new Object[0]);
                e();
            }
        }
    }
}
