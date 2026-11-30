package defpackage;

import java.util.ArrayList;
import java.util.HashSet;
import org.telegram.messenger.Utilities;
import org.telegram.tgnet.tl.TL_update;
public final class mbc {
    public final int a;
    public boolean c;
    public boolean d;
    public boolean e;
    public boolean g;
    public final ArrayList b = new ArrayList();
    public final ibc f = new ibc(this, (byte) 0);

    public mbc(int i) {
        this.a = i;
        if (!this.c && !this.d) {
            this.d = true;
            rg7.a0(i).a.c(new ibc(this, (byte) 2));
        }
    }

    public final void a() {
        this.b.clear();
        d();
        ep7.f(this.a).k(ep7.f3, new Object[0]);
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
            lbc lbcVar = (lbc) arrayList.get(i);
            if (lbcVar != null && !lbcVar.a && lbcVar.b == tL_updateNewAuthorization.hash) {
                arrayList.remove(i);
                i--;
            }
            i++;
        }
        if (tL_updateNewAuthorization.unconfirmed) {
            arrayList.add(new lbc(this, tL_updateNewAuthorization));
        }
        ep7.f(this.a).k(ep7.f3, new Object[0]);
        e();
        d();
    }

    public final void c(TL_update.TL_updateNewBotConnection tL_updateNewBotConnection) {
        int i = 0;
        while (true) {
            ArrayList arrayList = this.b;
            if (i < arrayList.size()) {
                lbc lbcVar = (lbc) arrayList.get(i);
                if (lbcVar != null && lbcVar.a && lbcVar.c == tL_updateNewBotConnection.bot_id) {
                    arrayList.remove(i);
                    i--;
                }
                i++;
            } else {
                arrayList.add(new lbc(this, tL_updateNewBotConnection));
                ep7.f(this.a).k(ep7.f3, new Object[0]);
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
        rg7.a0(this.a).a.c(new ibc(this, (byte) 1));
    }

    public final void e() {
        ibc ibcVar = this.f;
        gl.r(ibcVar);
        ArrayList arrayList = this.b;
        if (!arrayList.isEmpty()) {
            int size = arrayList.size();
            int i = 0;
            long j = Long.MAX_VALUE;
            while (i < size) {
                Object obj = arrayList.get(i);
                i++;
                j = Math.min(j, ((lbc) obj).a());
            }
            if (j == Long.MAX_VALUE) {
                return;
            }
            gl.e3(ibcVar, Math.max(0L, j * 1000));
        }
    }

    public final void f(boolean z, ArrayList arrayList, gfc gfcVar) {
        ArrayList arrayList2 = new ArrayList(arrayList);
        boolean[] zArr = new boolean[arrayList2.size()];
        gfc[] gfcVarArr = new gfc[arrayList2.size()];
        for (int i = 0; i < arrayList2.size(); i++) {
            gfcVarArr[i] = new l32(zArr, i, z, (lbc) arrayList2.get(i));
        }
        Utilities.B(new dc7(this, zArr, arrayList2, z, gfcVar, (byte) 24), gfcVarArr);
        if (z) {
            HashSet hashSet = new HashSet();
            for (int i2 = 0; i2 < arrayList2.size(); i2++) {
                hashSet.add(Long.valueOf(((lbc) arrayList2.get(i2)).b));
            }
            int i3 = 0;
            while (true) {
                ArrayList arrayList3 = this.b;
                if (i3 >= arrayList3.size()) {
                    break;
                }
                if (hashSet.contains(Long.valueOf(((lbc) arrayList3.get(i3)).b))) {
                    arrayList3.remove(i3);
                    i3--;
                }
                i3++;
            }
            if (!hashSet.isEmpty()) {
                d();
                ep7.f(this.a).k(ep7.f3, new Object[0]);
                e();
            }
        }
    }
}
