package defpackage;

import android.os.SystemClock;
import java.util.ArrayList;
import org.telegram.tgnet.TLRPC;
public final class e8a extends ym6 {
    public static final ArrayList c0 = new ArrayList();
    public static final ArrayList d0 = new ArrayList();
    public l9a R;
    public boolean S;
    public z7a T;
    public long U;
    public long V;
    public long W;
    public k9a X;
    public d8a Y;
    public volatile int Z;
    public volatile int a0;
    public an6 b0;

    public static void I(k9a k9aVar, Runnable runnable) {
        ArrayList arrayList = new ArrayList();
        ArrayList arrayList2 = new ArrayList();
        int i = 0;
        while (true) {
            ArrayList arrayList3 = c0;
            if (i >= arrayList3.size()) {
                break;
            }
            e8a e8aVar = (e8a) arrayList3.get(i);
            if (e8aVar.X == k9aVar) {
                e8aVar.Y = new d8a(e8aVar, k9aVar);
            }
            l9a l9aVar = e8aVar.R;
            if (l9aVar != null) {
                arrayList.add(l9aVar);
                arrayList2.add(e8aVar.Y);
            }
            i++;
        }
        ArrayList arrayList4 = new ArrayList(d0);
        int size = arrayList4.size() + arrayList.size();
        if (size == 0) {
            if (runnable != null) {
                runnable.run();
                return;
            }
            return;
        }
        a8a a8aVar = new a8a(new int[]{size}, runnable, (byte) 0);
        for (int i2 = 0; i2 < arrayList.size(); i2++) {
            ((l9a) arrayList.get(i2)).l((k9a) arrayList2.get(i2), a8aVar);
        }
        for (int i3 = 0; i3 < arrayList4.size(); i3++) {
            l9a l9aVar2 = (l9a) arrayList4.get(i3);
            l9aVar2.getClass();
            if (!l9aVar2.b.post(new d9a(l9aVar2, a8aVar, (byte) 1))) {
                a8aVar.run();
            }
        }
    }

    public final void J() {
        long min;
        if (this.w) {
            return;
        }
        long elapsedRealtime = SystemClock.elapsedRealtime();
        long j = this.U;
        if (j == 0) {
            min = 4000;
        } else {
            min = Math.min(j << 1, 60000L);
        }
        this.U = min;
        this.V = min + elapsedRealtime;
        this.W = elapsedRealtime;
        n();
    }

    public final void K() {
        if (!this.w) {
            this.S = true;
            if (this.T == null && !this.I) {
                long elapsedRealtime = this.V - SystemClock.elapsedRealtime();
                if (elapsedRealtime > 0) {
                    mk4.b("[LivePlayer] rejoin in " + elapsedRealtime + " ms");
                    z7a z7aVar = new z7a(this, (byte) 0);
                    this.T = z7aVar;
                    an.i3(z7aVar, elapsedRealtime);
                    return;
                }
                J();
            }
        }
    }

    public final void L(k9a k9aVar) {
        d8a d8aVar;
        if (this.X != k9aVar) {
            this.X = k9aVar;
            if (k9aVar != null) {
                d8aVar = new d8a(this, k9aVar);
            } else {
                d8aVar = null;
            }
            this.Y = d8aVar;
            l9a l9aVar = this.R;
            if (l9aVar != null) {
                l9aVar.l(d8aVar, null);
            }
        }
    }

    @Override
    public final void a() {
        l9a l9aVar = this.R;
        if (l9aVar != null) {
            l9aVar.b.post(new gv(l9aVar, this.K, (byte) 6));
        }
    }

    @Override
    public final void d() {
        L(null);
    }

    @Override
    public final boolean q() {
        return true;
    }

    @Override
    public final void t() {
        z7a z7aVar = this.T;
        if (z7aVar != null) {
            an.r(z7aVar);
            this.T = null;
        }
        this.S = false;
        l9a l9aVar = this.R;
        if (l9aVar != null) {
            this.R = null;
            this.Y = null;
            d0.add(l9aVar);
            b8a b8aVar = new b8a(l9aVar, (byte) 0);
            if (!l9aVar.b.post(new d9a(l9aVar, b8aVar, (byte) 1))) {
                b8aVar.run();
            }
        }
        c0.remove(this);
    }

    @Override
    public final void v() {
        if (this.U != 0 && SystemClock.elapsedRealtime() - this.W >= 60000) {
            this.U = 0L;
            this.V = 0L;
        }
    }

    @Override
    public final void w(TLRPC.TL_error tL_error) {
        an.h3(new wy9(this, tL_error, (byte) 18));
    }

    @Override
    public final void x() {
        K();
    }

    @Override
    public final void y(l2c l2cVar, boolean z) {
        an.h3(new z7a(this, (byte) 1));
    }

    @Override
    public final void z(boolean z) {
        l9a l9aVar = this.R;
        if (l9aVar != null) {
            l9aVar.k(z);
        }
    }
}
