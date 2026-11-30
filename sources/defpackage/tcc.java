package defpackage;

import java.util.ArrayList;
import java.util.HashSet;
import org.telegram.messenger.Utilities;
import org.telegram.tgnet.tl.TL_update;
public final class tcc {
    public final int a;
    public boolean c;
    public boolean d;
    public boolean e;
    public boolean g;
    public final ArrayList b = new ArrayList();
    public final pcc f = new pcc(this, (byte) 0);

    public tcc(int i) {
        this.a = i;
        if (!this.c && !this.d) {
            this.d = true;
            uh7.a0(i).a.c(new pcc(this, (byte) 2));
        }
    }

    public final void a() {
        this.b.clear();
        d();
        lq7.f(this.a).k(lq7.e3, new Object[0]);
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
            scc sccVar = (scc) arrayList.get(i);
            if (sccVar != null && !sccVar.a && sccVar.b == tL_updateNewAuthorization.hash) {
                arrayList.remove(i);
                i--;
            }
            i++;
        }
        if (tL_updateNewAuthorization.unconfirmed) {
            arrayList.add(new scc(this, tL_updateNewAuthorization));
        }
        lq7.f(this.a).k(lq7.e3, new Object[0]);
        e();
        d();
    }

    public final void c(TL_update.TL_updateNewBotConnection tL_updateNewBotConnection) {
        int i = 0;
        while (true) {
            ArrayList arrayList = this.b;
            if (i < arrayList.size()) {
                scc sccVar = (scc) arrayList.get(i);
                if (sccVar != null && sccVar.a && sccVar.c == tL_updateNewBotConnection.bot_id) {
                    arrayList.remove(i);
                    i--;
                }
                i++;
            } else {
                arrayList.add(new scc(this, tL_updateNewBotConnection));
                lq7.f(this.a).k(lq7.e3, new Object[0]);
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
        uh7.a0(this.a).a.c(new pcc(this, (byte) 1));
    }

    public final void e() {
        pcc pccVar = this.f;
        hl.r(pccVar);
        ArrayList arrayList = this.b;
        if (!arrayList.isEmpty()) {
            int size = arrayList.size();
            int i = 0;
            long j = Long.MAX_VALUE;
            while (i < size) {
                Object obj = arrayList.get(i);
                i++;
                j = Math.min(j, ((scc) obj).a());
            }
            if (j == Long.MAX_VALUE) {
                return;
            }
            hl.e3(pccVar, Math.max(0L, j * 1000));
        }
    }

    public final void f(boolean z, ArrayList arrayList, ngc ngcVar) {
        ArrayList arrayList2 = new ArrayList(arrayList);
        boolean[] zArr = new boolean[arrayList2.size()];
        ngc[] ngcVarArr = new ngc[arrayList2.size()];
        for (int i = 0; i < arrayList2.size(); i++) {
            ngcVarArr[i] = new l32(zArr, i, z, (scc) arrayList2.get(i));
        }
        Utilities.B(new fd7(this, zArr, arrayList2, z, ngcVar, (byte) 24), ngcVarArr);
        if (z) {
            HashSet hashSet = new HashSet();
            for (int i2 = 0; i2 < arrayList2.size(); i2++) {
                hashSet.add(Long.valueOf(((scc) arrayList2.get(i2)).b));
            }
            int i3 = 0;
            while (true) {
                ArrayList arrayList3 = this.b;
                if (i3 >= arrayList3.size()) {
                    break;
                }
                if (hashSet.contains(Long.valueOf(((scc) arrayList3.get(i3)).b))) {
                    arrayList3.remove(i3);
                    i3--;
                }
                i3++;
            }
            if (!hashSet.isEmpty()) {
                d();
                lq7.f(this.a).k(lq7.e3, new Object[0]);
                e();
            }
        }
    }
}
