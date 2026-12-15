package defpackage;

import java.util.ArrayList;
import java.util.HashSet;
import org.telegram.messenger.Utilities;
import org.telegram.tgnet.tl.TL_update;
public final class djc {
    public final int a;
    public boolean c;
    public boolean d;
    public boolean e;
    public boolean g;
    public final ArrayList b = new ArrayList();
    public final zic f = new zic(this, (byte) 0);

    public djc(int i) {
        this.a = i;
        if (!this.c && !this.d) {
            this.d = true;
            cm7.a0(i).a.b(new zic(this, (byte) 2));
        }
    }

    public final void a() {
        this.b.clear();
        d();
        uv7.f(this.a).k(uv7.g3, new Object[0]);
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
            cjc cjcVar = (cjc) arrayList.get(i);
            if (cjcVar != null && !cjcVar.a && cjcVar.b == tL_updateNewAuthorization.hash) {
                arrayList.remove(i);
                i--;
            }
            i++;
        }
        if (tL_updateNewAuthorization.unconfirmed) {
            arrayList.add(new cjc(this, tL_updateNewAuthorization));
        }
        uv7.f(this.a).k(uv7.g3, new Object[0]);
        e();
        d();
    }

    public final void c(TL_update.TL_updateNewBotConnection tL_updateNewBotConnection) {
        int i = 0;
        while (true) {
            ArrayList arrayList = this.b;
            if (i < arrayList.size()) {
                cjc cjcVar = (cjc) arrayList.get(i);
                if (cjcVar != null && cjcVar.a && cjcVar.c == tL_updateNewBotConnection.bot_id) {
                    arrayList.remove(i);
                    i--;
                }
                i++;
            } else {
                arrayList.add(new cjc(this, tL_updateNewBotConnection));
                uv7.f(this.a).k(uv7.g3, new Object[0]);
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
        cm7.a0(this.a).a.b(new zic(this, (byte) 1));
    }

    public final void e() {
        zic zicVar = this.f;
        bm.r(zicVar);
        ArrayList arrayList = this.b;
        if (!arrayList.isEmpty()) {
            int size = arrayList.size();
            int i = 0;
            long j = Long.MAX_VALUE;
            while (i < size) {
                Object obj = arrayList.get(i);
                i++;
                j = Math.min(j, ((cjc) obj).a());
            }
            if (j == Long.MAX_VALUE) {
                return;
            }
            bm.g3(zicVar, Math.max(0L, j * 1000));
        }
    }

    public final void f(boolean z, ArrayList arrayList, cnc cncVar) {
        ArrayList arrayList2 = new ArrayList(arrayList);
        boolean[] zArr = new boolean[arrayList2.size()];
        cnc[] cncVarArr = new cnc[arrayList2.size()];
        for (int i = 0; i < arrayList2.size(); i++) {
            cncVarArr[i] = new t42(zArr, i, z, (cjc) arrayList2.get(i));
        }
        Utilities.B(new lh7(this, zArr, arrayList2, z, cncVar, (byte) 24), cncVarArr);
        if (z) {
            HashSet hashSet = new HashSet();
            for (int i2 = 0; i2 < arrayList2.size(); i2++) {
                hashSet.add(Long.valueOf(((cjc) arrayList2.get(i2)).b));
            }
            int i3 = 0;
            while (true) {
                ArrayList arrayList3 = this.b;
                if (i3 >= arrayList3.size()) {
                    break;
                }
                if (hashSet.contains(Long.valueOf(((cjc) arrayList3.get(i3)).b))) {
                    arrayList3.remove(i3);
                    i3--;
                }
                i3++;
            }
            if (!hashSet.isEmpty()) {
                d();
                uv7.f(this.a).k(uv7.g3, new Object[0]);
                e();
            }
        }
    }
}
