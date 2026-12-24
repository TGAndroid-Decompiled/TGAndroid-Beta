package defpackage;

import java.util.ArrayList;
import java.util.HashSet;
import org.telegram.messenger.Utilities;
import org.telegram.tgnet.tl.TL_update;
public final class auc {
    public final int a;
    public boolean c;
    public boolean d;
    public boolean e;
    public boolean g;
    public final ArrayList b = new ArrayList();
    public final wtc f = new wtc(this, (byte) 0);

    public auc(int i) {
        this.a = i;
        if (!this.c && !this.d) {
            this.d = true;
            et7.a0(i).a.b(new wtc(this, (byte) 2));
        }
    }

    public final void a() {
        this.b.clear();
        d();
        j38.f(this.a).k(j38.g3, new Object[0]);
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
            ztc ztcVar = (ztc) arrayList.get(i);
            if (ztcVar != null && !ztcVar.a && ztcVar.b == tL_updateNewAuthorization.hash) {
                arrayList.remove(i);
                i--;
            }
            i++;
        }
        if (tL_updateNewAuthorization.unconfirmed) {
            arrayList.add(new ztc(this, tL_updateNewAuthorization));
        }
        j38.f(this.a).k(j38.g3, new Object[0]);
        e();
        d();
    }

    public final void c(TL_update.TL_updateNewBotConnection tL_updateNewBotConnection) {
        int i = 0;
        while (true) {
            ArrayList arrayList = this.b;
            if (i < arrayList.size()) {
                ztc ztcVar = (ztc) arrayList.get(i);
                if (ztcVar != null && ztcVar.a && ztcVar.c == tL_updateNewBotConnection.bot_id) {
                    arrayList.remove(i);
                    i--;
                }
                i++;
            } else {
                arrayList.add(new ztc(this, tL_updateNewBotConnection));
                j38.f(this.a).k(j38.g3, new Object[0]);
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
        et7.a0(this.a).a.b(new wtc(this, (byte) 1));
    }

    public final void e() {
        wtc wtcVar = this.f;
        cn.r(wtcVar);
        ArrayList arrayList = this.b;
        if (!arrayList.isEmpty()) {
            int size = arrayList.size();
            int i = 0;
            long j = Long.MAX_VALUE;
            while (i < size) {
                Object obj = arrayList.get(i);
                i++;
                j = Math.min(j, ((ztc) obj).a());
            }
            if (j == Long.MAX_VALUE) {
                return;
            }
            cn.h3(wtcVar, Math.max(0L, j * 1000));
        }
    }

    public final void f(boolean z, ArrayList arrayList, kyc kycVar) {
        ArrayList arrayList2 = new ArrayList(arrayList);
        boolean[] zArr = new boolean[arrayList2.size()];
        kyc[] kycVarArr = new kyc[arrayList2.size()];
        for (int i = 0; i < arrayList2.size(); i++) {
            kycVarArr[i] = new s62(zArr, i, z, (ztc) arrayList2.get(i));
        }
        Utilities.B(new oo7(this, zArr, arrayList2, z, kycVar, (byte) 25), kycVarArr);
        if (z) {
            HashSet hashSet = new HashSet();
            for (int i2 = 0; i2 < arrayList2.size(); i2++) {
                hashSet.add(Long.valueOf(((ztc) arrayList2.get(i2)).b));
            }
            int i3 = 0;
            while (true) {
                ArrayList arrayList3 = this.b;
                if (i3 >= arrayList3.size()) {
                    break;
                }
                if (hashSet.contains(Long.valueOf(((ztc) arrayList3.get(i3)).b))) {
                    arrayList3.remove(i3);
                    i3--;
                }
                i3++;
            }
            if (!hashSet.isEmpty()) {
                d();
                j38.f(this.a).k(j38.g3, new Object[0]);
                e();
            }
        }
    }
}
