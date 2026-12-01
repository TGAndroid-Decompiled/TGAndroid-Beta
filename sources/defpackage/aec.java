package defpackage;

import java.util.ArrayList;
import java.util.HashSet;
import org.telegram.messenger.Utilities;
import org.telegram.tgnet.tl.TL_update;
public final class aec {
    public final int a;
    public boolean c;
    public boolean d;
    public boolean e;
    public boolean g;
    public final ArrayList b = new ArrayList();
    public final wdc f = new wdc(this, (byte) 0);

    public aec(int i) {
        this.a = i;
        if (!this.c && !this.d) {
            this.d = true;
            vi7.a0(i).a.c(new wdc(this, (byte) 2));
        }
    }

    public final void a() {
        this.b.clear();
        d();
        or7.f(this.a).k(or7.e3, new Object[0]);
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
            zdc zdcVar = (zdc) arrayList.get(i);
            if (zdcVar != null && !zdcVar.a && zdcVar.b == tL_updateNewAuthorization.hash) {
                arrayList.remove(i);
                i--;
            }
            i++;
        }
        if (tL_updateNewAuthorization.unconfirmed) {
            arrayList.add(new zdc(this, tL_updateNewAuthorization));
        }
        or7.f(this.a).k(or7.e3, new Object[0]);
        e();
        d();
    }

    public final void c(TL_update.TL_updateNewBotConnection tL_updateNewBotConnection) {
        int i = 0;
        while (true) {
            ArrayList arrayList = this.b;
            if (i < arrayList.size()) {
                zdc zdcVar = (zdc) arrayList.get(i);
                if (zdcVar != null && zdcVar.a && zdcVar.c == tL_updateNewBotConnection.bot_id) {
                    arrayList.remove(i);
                    i--;
                }
                i++;
            } else {
                arrayList.add(new zdc(this, tL_updateNewBotConnection));
                or7.f(this.a).k(or7.e3, new Object[0]);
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
        vi7.a0(this.a).a.c(new wdc(this, (byte) 1));
    }

    public final void e() {
        wdc wdcVar = this.f;
        gl.r(wdcVar);
        ArrayList arrayList = this.b;
        if (!arrayList.isEmpty()) {
            int size = arrayList.size();
            int i = 0;
            long j = Long.MAX_VALUE;
            while (i < size) {
                Object obj = arrayList.get(i);
                i++;
                j = Math.min(j, ((zdc) obj).a());
            }
            if (j == Long.MAX_VALUE) {
                return;
            }
            gl.e3(wdcVar, Math.max(0L, j * 1000));
        }
    }

    public final void f(boolean z, ArrayList arrayList, vhc vhcVar) {
        ArrayList arrayList2 = new ArrayList(arrayList);
        boolean[] zArr = new boolean[arrayList2.size()];
        vhc[] vhcVarArr = new vhc[arrayList2.size()];
        for (int i = 0; i < arrayList2.size(); i++) {
            vhcVarArr[i] = new b42(zArr, i, z, (zdc) arrayList2.get(i));
        }
        Utilities.B(new ge7(this, zArr, arrayList2, z, vhcVar, (byte) 24), vhcVarArr);
        if (z) {
            HashSet hashSet = new HashSet();
            for (int i2 = 0; i2 < arrayList2.size(); i2++) {
                hashSet.add(Long.valueOf(((zdc) arrayList2.get(i2)).b));
            }
            int i3 = 0;
            while (true) {
                ArrayList arrayList3 = this.b;
                if (i3 >= arrayList3.size()) {
                    break;
                }
                if (hashSet.contains(Long.valueOf(((zdc) arrayList3.get(i3)).b))) {
                    arrayList3.remove(i3);
                    i3--;
                }
                i3++;
            }
            if (!hashSet.isEmpty()) {
                d();
                or7.f(this.a).k(or7.e3, new Object[0]);
                e();
            }
        }
    }
}
