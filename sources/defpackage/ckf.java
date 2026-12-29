package defpackage;

import java.util.ArrayList;
import org.telegram.tgnet.ConnectionsManager;
import org.telegram.tgnet.TLMethod;
public class ckf {
    public static long g;
    public final xfb a;
    public final int b;
    public final long c;
    public int d;
    public boolean e;
    public final zff f = new zff(this, (byte) 5);

    public ckf(int i, long j, xfb xfbVar) {
        this.b = i;
        this.a = xfbVar;
        this.c = j;
    }

    public void a(ArrayList arrayList) {
        flc x = this.a.x(this.c);
        if (x != null && x.stories != null) {
            int i = 0;
            while (i < x.stories.size()) {
                i = zt6.g(x.stories.get(i).id, i, 1, arrayList);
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
            zff zffVar = this.f;
            nm.r(zffVar);
            nm.i3(zffVar, currentTimeMillis);
            return;
        }
        if (this.d == 0) {
            ?? tLMethod = new TLMethod();
            tLMethod.id = new ArrayList<>();
            a(tLMethod.id);
            if (!tLMethod.id.isEmpty()) {
                int i = this.b;
                tLMethod.peer = mk7.w1(i).n1(this.c);
                this.d = ConnectionsManager.getInstance(i).sendRequest(tLMethod, new sua(this, tLMethod, (byte) 28));
                return;
            }
        }
        this.d = 0;
        this.e = false;
    }

    public boolean d(ArrayList arrayList, qkd qkdVar) {
        if (qkdVar != null && qkdVar.views != null) {
            long j = this.c;
            xfb xfbVar = this.a;
            flc x = xfbVar.x(j);
            if (x != null && !x.stories.isEmpty()) {
                for (int i = 0; i < qkdVar.views.size(); i++) {
                    for (int i2 = 0; i2 < x.stories.size(); i2++) {
                        if (x.stories.get(i2).id == ((Integer) arrayList.get(i)).intValue()) {
                            x.stories.get(i2).views = qkdVar.views.get(i);
                        }
                    }
                }
                igb igbVar = xfbVar.k;
                igbVar.b.a.b(new hgb(igbVar, x, (byte) 0));
                return true;
            }
        }
        return false;
    }
}
