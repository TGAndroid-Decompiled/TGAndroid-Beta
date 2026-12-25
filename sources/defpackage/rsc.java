package defpackage;

import java.util.ArrayList;
import java.util.HashSet;
import org.telegram.messenger.Utilities;
import org.telegram.tgnet.tl.TL_update;
public final class rsc {
    public final int a;
    public boolean c;
    public boolean d;
    public boolean e;
    public boolean g;
    public final ArrayList b = new ArrayList();
    public final nsc f = new nsc(this, (byte) 0);

    public rsc(int i) {
        this.a = i;
        if (!this.c && !this.d) {
            this.d = true;
            qs7.a0(i).a.b(new nsc(this, (byte) 2));
        }
    }

    public final void a() {
        this.b.clear();
        d();
        v28.f(this.a).k(v28.g3, new Object[0]);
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
            qsc qscVar = (qsc) arrayList.get(i);
            if (qscVar != null && !qscVar.a && qscVar.b == tL_updateNewAuthorization.hash) {
                arrayList.remove(i);
                i--;
            }
            i++;
        }
        if (tL_updateNewAuthorization.unconfirmed) {
            arrayList.add(new qsc(this, tL_updateNewAuthorization));
        }
        v28.f(this.a).k(v28.g3, new Object[0]);
        e();
        d();
    }

    public final void c(TL_update.TL_updateNewBotConnection tL_updateNewBotConnection) {
        int i = 0;
        while (true) {
            ArrayList arrayList = this.b;
            if (i < arrayList.size()) {
                qsc qscVar = (qsc) arrayList.get(i);
                if (qscVar != null && qscVar.a && qscVar.c == tL_updateNewBotConnection.bot_id) {
                    arrayList.remove(i);
                    i--;
                }
                i++;
            } else {
                arrayList.add(new qsc(this, tL_updateNewBotConnection));
                v28.f(this.a).k(v28.g3, new Object[0]);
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
        qs7.a0(this.a).a.b(new nsc(this, (byte) 1));
    }

    public final void e() {
        nsc nscVar = this.f;
        cn.r(nscVar);
        ArrayList arrayList = this.b;
        if (!arrayList.isEmpty()) {
            int size = arrayList.size();
            int i = 0;
            long j = Long.MAX_VALUE;
            while (i < size) {
                Object obj = arrayList.get(i);
                i++;
                j = Math.min(j, ((qsc) obj).a());
            }
            if (j == Long.MAX_VALUE) {
                return;
            }
            cn.h3(nscVar, Math.max(0L, j * 1000));
        }
    }

    public final void f(boolean z, ArrayList arrayList, cxc cxcVar) {
        ArrayList arrayList2 = new ArrayList(arrayList);
        boolean[] zArr = new boolean[arrayList2.size()];
        cxc[] cxcVarArr = new cxc[arrayList2.size()];
        for (int i = 0; i < arrayList2.size(); i++) {
            cxcVarArr[i] = new q62(zArr, i, z, (qsc) arrayList2.get(i));
        }
        Utilities.B(new bo7(this, zArr, arrayList2, z, cxcVar, (byte) 25), cxcVarArr);
        if (z) {
            HashSet hashSet = new HashSet();
            for (int i2 = 0; i2 < arrayList2.size(); i2++) {
                hashSet.add(Long.valueOf(((qsc) arrayList2.get(i2)).b));
            }
            int i3 = 0;
            while (true) {
                ArrayList arrayList3 = this.b;
                if (i3 >= arrayList3.size()) {
                    break;
                }
                if (hashSet.contains(Long.valueOf(((qsc) arrayList3.get(i3)).b))) {
                    arrayList3.remove(i3);
                    i3--;
                }
                i3++;
            }
            if (!hashSet.isEmpty()) {
                d();
                v28.f(this.a).k(v28.g3, new Object[0]);
                e();
            }
        }
    }
}
