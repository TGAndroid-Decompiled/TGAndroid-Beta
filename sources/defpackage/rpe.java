package defpackage;

import java.util.ArrayList;
import org.telegram.tgnet.ConnectionsManager;
import org.telegram.tgnet.TLMethod;
import org.telegram.tgnet.tl.TL_stories;
public class rpe {
    public static long g;
    public final npb a;
    public final int b;
    public final long c;
    public int d;
    public boolean e;
    public final g8e f = new g8e(this, (byte) 24);

    public rpe(int i, long j, npb npbVar) {
        this.b = i;
        this.a = npbVar;
        this.c = j;
    }

    public void a(ArrayList arrayList) {
        TL_stories.PeerStories x = this.a.x(this.c);
        if (x != null && x.stories != null) {
            int i = 0;
            while (i < x.stories.size()) {
                i = qz6.f(x.stories.get(i).id, i, 1, arrayList);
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
        an.r(this.f);
        ConnectionsManager.getInstance(this.b).cancelRequest(this.d, false);
        this.d = 0;
    }

    public final void c() {
        if (!this.e) {
            return;
        }
        long currentTimeMillis = 10000 - (System.currentTimeMillis() - g);
        if (currentTimeMillis > 0) {
            g8e g8eVar = this.f;
            an.r(g8eVar);
            an.i3(g8eVar, currentTimeMillis);
            return;
        }
        if (this.d == 0) {
            ?? tLMethod = new TLMethod();
            tLMethod.id = new ArrayList<>();
            a(tLMethod.id);
            if (!tLMethod.id.isEmpty()) {
                int i = this.b;
                tLMethod.peer = kq7.w1(i).n1(this.c);
                this.d = ConnectionsManager.getInstance(i).sendRequest(tLMethod, new x3b(this, tLMethod, (byte) 28));
                return;
            }
        }
        this.d = 0;
        this.e = false;
    }

    public boolean d(ArrayList arrayList, bqc bqcVar) {
        if (bqcVar != null && bqcVar.views != null) {
            long j = this.c;
            npb npbVar = this.a;
            TL_stories.PeerStories x = npbVar.x(j);
            if (x != null && !x.stories.isEmpty()) {
                for (int i = 0; i < bqcVar.views.size(); i++) {
                    for (int i2 = 0; i2 < x.stories.size(); i2++) {
                        if (x.stories.get(i2).id == ((Integer) arrayList.get(i)).intValue()) {
                            x.stories.get(i2).views = bqcVar.views.get(i);
                        }
                    }
                }
                ypb ypbVar = npbVar.k;
                ypbVar.b.a.b(new xpb(ypbVar, x, (byte) 0));
                return true;
            }
        }
        return false;
    }
}
