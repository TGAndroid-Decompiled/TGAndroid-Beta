package defpackage;

import java.util.ArrayList;
import java.util.HashSet;
import org.telegram.messenger.Utilities;
import org.telegram.tgnet.tl.TL_update;
public final class sic {
    public final int a;
    public boolean c;
    public boolean d;
    public boolean e;
    public boolean g;
    public final ArrayList b = new ArrayList();
    public final oic f = new oic(this, (byte) 0);

    public sic(int i) {
        this.a = i;
        if (!this.c && !this.d) {
            this.d = true;
            wl7.a0(i).a.b(new oic(this, (byte) 2));
        }
    }

    public final void a() {
        this.b.clear();
        d();
        ov7.f(this.a).k(ov7.g3, new Object[0]);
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
            ric ricVar = (ric) arrayList.get(i);
            if (ricVar != null && !ricVar.a && ricVar.b == tL_updateNewAuthorization.hash) {
                arrayList.remove(i);
                i--;
            }
            i++;
        }
        if (tL_updateNewAuthorization.unconfirmed) {
            arrayList.add(new ric(this, tL_updateNewAuthorization));
        }
        ov7.f(this.a).k(ov7.g3, new Object[0]);
        e();
        d();
    }

    public final void c(TL_update.TL_updateNewBotConnection tL_updateNewBotConnection) {
        int i = 0;
        while (true) {
            ArrayList arrayList = this.b;
            if (i < arrayList.size()) {
                ric ricVar = (ric) arrayList.get(i);
                if (ricVar != null && ricVar.a && ricVar.c == tL_updateNewBotConnection.bot_id) {
                    arrayList.remove(i);
                    i--;
                }
                i++;
            } else {
                arrayList.add(new ric(this, tL_updateNewBotConnection));
                ov7.f(this.a).k(ov7.g3, new Object[0]);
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
        wl7.a0(this.a).a.b(new oic(this, (byte) 1));
    }

    public final void e() {
        oic oicVar = this.f;
        bm.r(oicVar);
        ArrayList arrayList = this.b;
        if (!arrayList.isEmpty()) {
            int size = arrayList.size();
            int i = 0;
            long j = Long.MAX_VALUE;
            while (i < size) {
                Object obj = arrayList.get(i);
                i++;
                j = Math.min(j, ((ric) obj).a());
            }
            if (j == Long.MAX_VALUE) {
                return;
            }
            bm.g3(oicVar, Math.max(0L, j * 1000));
        }
    }

    public final void f(boolean z, ArrayList arrayList, qmc qmcVar) {
        ArrayList arrayList2 = new ArrayList(arrayList);
        boolean[] zArr = new boolean[arrayList2.size()];
        qmc[] qmcVarArr = new qmc[arrayList2.size()];
        for (int i = 0; i < arrayList2.size(); i++) {
            qmcVarArr[i] = new t42(zArr, i, z, (ric) arrayList2.get(i));
        }
        Utilities.B(new fh7(this, zArr, arrayList2, z, qmcVar, (byte) 24), qmcVarArr);
        if (z) {
            HashSet hashSet = new HashSet();
            for (int i2 = 0; i2 < arrayList2.size(); i2++) {
                hashSet.add(Long.valueOf(((ric) arrayList2.get(i2)).b));
            }
            int i3 = 0;
            while (true) {
                ArrayList arrayList3 = this.b;
                if (i3 >= arrayList3.size()) {
                    break;
                }
                if (hashSet.contains(Long.valueOf(((ric) arrayList3.get(i3)).b))) {
                    arrayList3.remove(i3);
                    i3--;
                }
                i3++;
            }
            if (!hashSet.isEmpty()) {
                d();
                ov7.f(this.a).k(ov7.g3, new Object[0]);
                e();
            }
        }
    }
}
