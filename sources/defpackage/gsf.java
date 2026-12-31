package defpackage;

import java.util.ArrayList;
import org.telegram.tgnet.ConnectionsManager;
import org.telegram.tgnet.TLMethod;
public class gsf {
    public static long g;
    public final t8b a;
    public final int b;
    public final long c;
    public int d;
    public boolean e;
    public final tof f = new tof(this, (byte) 2);

    public gsf(int i, long j, t8b t8bVar) {
        this.b = i;
        this.a = t8bVar;
        this.c = j;
    }

    public void a(ArrayList arrayList) {
        qnc x = this.a.x(this.c);
        if (x != null && x.stories != null) {
            int i = 0;
            while (i < x.stories.size()) {
                i = zo6.h(x.stories.get(i).id, i, 1, arrayList);
            }
        }
    }

    public final void b(boolean z) {
        if (this.e == z) {
            return;
        }
        if (z) {
            this.e = true;
            c();
            return;
        }
        this.e = false;
        pm.r(this.f);
        ConnectionsManager.getInstance(this.b).cancelRequest(this.d, false);
        this.d = 0;
    }

    public final void c() {
        if (!this.e) {
            return;
        }
        long currentTimeMillis = 10000 - (System.currentTimeMillis() - g);
        if (currentTimeMillis > 0) {
            tof tofVar = this.f;
            pm.r(tofVar);
            pm.i3(tofVar, currentTimeMillis);
            return;
        }
        if (this.d == 0) {
            ?? tLMethod = new TLMethod();
            tLMethod.id = new ArrayList<>();
            a(tLMethod.id);
            if (!tLMethod.id.isEmpty()) {
                int i = this.b;
                tLMethod.peer = gg7.w1(i).n1(this.c);
                this.d = ConnectionsManager.getInstance(i).sendRequest(tLMethod, new boa(this, tLMethod, (byte) 28));
                return;
            }
        }
        this.d = 0;
        this.e = false;
    }

    public boolean d(ArrayList arrayList, ktd ktdVar) {
        if (ktdVar != null && ktdVar.views != null) {
            long j = this.c;
            t8b t8bVar = this.a;
            qnc x = t8bVar.x(j);
            if (x != null && !x.stories.isEmpty()) {
                for (int i = 0; i < ktdVar.views.size(); i++) {
                    for (int i2 = 0; i2 < x.stories.size(); i2++) {
                        if (x.stories.get(i2).id == ((Integer) arrayList.get(i)).intValue()) {
                            x.stories.get(i2).views = ktdVar.views.get(i);
                        }
                    }
                }
                e9b e9bVar = t8bVar.k;
                e9bVar.b.a.b(new d9b(e9bVar, x, (byte) 0));
                return true;
            }
        }
        return false;
    }
}
