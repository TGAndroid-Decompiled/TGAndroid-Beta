package defpackage;

import java.util.ArrayList;
import org.telegram.tgnet.ConnectionsManager;
import org.telegram.tgnet.TLMethod;
public class fgf {
    public static long g;
    public final deb a;
    public final int b;
    public final long c;
    public int d;
    public boolean e;
    public final dwe f = new dwe(this, (byte) 27);

    public fgf(int i, long j, deb debVar) {
        this.b = i;
        this.a = debVar;
        this.c = j;
    }

    public void a(ArrayList arrayList) {
        nic x = this.a.x(this.c);
        if (x != null && x.stories != null) {
            int i = 0;
            while (i < x.stories.size()) {
                i = ss6.g(x.stories.get(i).id, i, 1, arrayList);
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
        nm.r(this.f);
        ConnectionsManager.getInstance(this.b).cancelRequest(this.d, false);
        this.d = 0;
    }

    public final void c() {
        if (!this.e) {
            return;
        }
        long currentTimeMillis = 10000 - (System.currentTimeMillis() - g);
        if (currentTimeMillis > 0) {
            dwe dweVar = this.f;
            nm.r(dweVar);
            nm.i3(dweVar, currentTimeMillis);
            return;
        }
        if (this.d == 0) {
            ?? tLMethod = new TLMethod();
            tLMethod.id = new ArrayList<>();
            a(tLMethod.id);
            if (!tLMethod.id.isEmpty()) {
                int i = this.b;
                tLMethod.peer = gj7.w1(i).n1(this.c);
                this.d = ConnectionsManager.getInstance(i).sendRequest(tLMethod, new ata(this, tLMethod, (byte) 27));
                return;
            }
        }
        this.d = 0;
        this.e = false;
    }

    public boolean d(ArrayList arrayList, whd whdVar) {
        if (whdVar != null && whdVar.views != null) {
            long j = this.c;
            deb debVar = this.a;
            nic x = debVar.x(j);
            if (x != null && !x.stories.isEmpty()) {
                for (int i = 0; i < whdVar.views.size(); i++) {
                    for (int i2 = 0; i2 < x.stories.size(); i2++) {
                        if (x.stories.get(i2).id == ((Integer) arrayList.get(i)).intValue()) {
                            x.stories.get(i2).views = whdVar.views.get(i);
                        }
                    }
                }
                peb pebVar = debVar.k;
                pebVar.b.a.b(new neb(pebVar, x, (byte) 0));
                return true;
            }
        }
        return false;
    }
}
