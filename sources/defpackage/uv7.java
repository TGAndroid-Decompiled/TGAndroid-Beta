package defpackage;

import android.content.Context;
import android.graphics.Bitmap;
import android.util.SparseArray;
import android.view.Surface;
import androidx.media3.effect.DefaultVideoFrameProcessor$Factory$Builder;
import java.util.ArrayDeque;
import java.util.List;
import java.util.concurrent.Executor;
import java.util.concurrent.Executors;
import java.util.concurrent.ScheduledExecutorService;
import java.util.concurrent.TimeUnit;
public final class uv7 implements dzc {
    public final Context a;
    public final rp2 b;
    public final lu4 c;
    public final czc d;
    public final Executor e;
    public final SparseArray f;
    public final ScheduledExecutorService g;
    public final ui3 h;
    public final ArrayDeque i;
    public final SparseArray j;
    public final boolean k;
    public List l;
    public jsf m;
    public wi3 n;
    public mi3 o;
    public h4b p;
    public boolean q;
    public boolean r;
    public long s;
    public volatile boolean t;

    public uv7(Context context, ui3 ui3Var, rp2 rp2Var, czc czcVar, Executor executor, boolean z) {
        nif.f(wz8.B(ui3Var));
        this.a = context;
        this.b = rp2Var;
        this.d = czcVar;
        this.e = executor;
        this.k = z;
        this.s = -9223372036854775807L;
        this.f = new SparseArray();
        String str = ovc.a;
        ScheduledExecutorService newSingleThreadScheduledExecutor = Executors.newSingleThreadScheduledExecutor(new hv2("Effect:MultipleInputVideoGraph:Thread", (byte) 2));
        this.g = newSingleThreadScheduledExecutor;
        lu4 lu4Var = new lu4((byte) 14);
        this.c = lu4Var;
        DefaultVideoFrameProcessor$Factory$Builder b = ui3Var.b();
        b.b = lu4Var;
        b.a = newSingleThreadScheduledExecutor;
        this.h = b.build();
        this.i = new ArrayDeque();
        this.j = new SparseArray();
        this.p = h4b.c;
        xu4 xu4Var = uz5.b;
        this.l = hp9.e;
        this.m = jsf.e;
    }

    public final tyc a(int i) {
        boolean z;
        String str = ovc.a;
        SparseArray sparseArray = this.f;
        if (sparseArray.indexOfKey(i) >= 0) {
            z = true;
        } else {
            z = false;
        }
        nif.q(z);
        return (tyc) sparseArray.get(i);
    }

    public final void b() {
        boolean z;
        pac pacVar = (pac) this.i.peek();
        if (pacVar != null) {
            wi3 wi3Var = this.n;
            wi3Var.getClass();
            l85 l85Var = pacVar.a;
            int i = l85Var.c;
            int i2 = l85Var.d;
            h4b h4bVar = this.p;
            if (i != h4bVar.a || i2 != h4bVar.b) {
                dw4 dw4Var = new dw4();
                dw4Var.K = this.b;
                dw4Var.z = i;
                dw4Var.A = i2;
                wi3Var.h(3, 0L, new ew4(dw4Var), this.l);
                this.p = new h4b(i, i2);
            }
            int i3 = pacVar.a.a;
            long j = pacVar.b;
            nif.q(!wi3Var.x);
            kv2 kv2Var = wi3Var.m;
            synchronized (kv2Var) {
                z = kv2Var.b;
            }
            if (z && !wi3Var.y) {
                pu2 pu2Var = (pu2) wi3Var.f.j;
                pu2Var.getClass();
                pu2Var.j(i3, j);
                this.i.remove();
                if (this.q && this.i.isEmpty()) {
                    wi3Var.k();
                }
            }
        }
    }

    @Override
    public final void d() {
        throw new UnsupportedOperationException();
    }

    @Override
    public final void e() {
        boolean z;
        boolean z2 = false;
        if (this.f.size() == 0 && this.o == null && this.n == null && !this.r) {
            z = true;
        } else {
            z = false;
        }
        nif.q(z);
        wi3 c = this.h.c(this.a, this.b, this.k, bu3.a, new hn4(this, (byte) 20));
        this.n = c;
        rv7 rv7Var = new rv7(this);
        SparseArray sparseArray = (SparseArray) c.f.h;
        if (sparseArray.indexOfKey(3) >= 0) {
            z2 = true;
        }
        nif.q(z2);
        ((s16) sparseArray.get(3)).a.p(rv7Var);
        mi3 mi3Var = new mi3(this.a, this.c, this.g, new kn4(this), new rv7(this));
        this.o = mi3Var;
        mi3Var.k = this.m;
    }

    @Override
    public final boolean f(int i) {
        return ((wi3) a(i)).g();
    }

    @Override
    public final void flush() {
        int i = 0;
        while (true) {
            SparseArray sparseArray = this.f;
            if (i < sparseArray.size()) {
                ((wi3) ((tyc) sparseArray.get(sparseArray.keyAt(i)))).e();
                i++;
            } else {
                return;
            }
        }
    }

    @Override
    public final int g(int i) {
        pu2 pu2Var = (pu2) ((wi3) a(i)).f.j;
        if (pu2Var != null) {
            return pu2Var.g();
        }
        return 0;
    }

    @Override
    public final void h(List list) {
        this.l = list;
    }

    @Override
    public final void i(int i) {
        boolean z;
        SparseArray sparseArray = this.f;
        String str = ovc.a;
        if (sparseArray.indexOfKey(i) >= 0) {
            z = true;
        } else {
            z = false;
        }
        nif.q(!z);
        mi3 mi3Var = this.o;
        mi3Var.getClass();
        synchronized (mi3Var) {
            nif.q(!ovc.l(mi3Var.f, i));
            mi3Var.f.put(i, new li3());
            if (mi3Var.o == -1) {
                mi3Var.o = i;
            }
        }
        DefaultVideoFrameProcessor$Factory$Builder b = this.h.b();
        b.c = new rh(this, i, (byte) 17);
        b.d = (byte) 2;
        this.f.put(i, b.build().c(this.a, this.b, true, this.e, new rd(this, i, (byte) 9)));
    }

    @Override
    public final Surface j(int i) {
        boolean z;
        SparseArray sparseArray = (SparseArray) ((wi3) a(i)).f.h;
        String str = ovc.a;
        if (sparseArray.indexOfKey(1) >= 0) {
            z = true;
        } else {
            z = false;
        }
        nif.q(z);
        return ((s16) sparseArray.get(1)).a.f();
    }

    @Override
    public final void k(long j) {
        wi3 wi3Var = this.n;
        wi3Var.getClass();
        nif.p("Calling this method is not allowed when renderFramesAutomatically is enabled", !wi3Var.j);
        wi3Var.g.g(new hi3(wi3Var, j, (byte) 1));
    }

    @Override
    public final void l(int i, int i2, ew4 ew4Var, List list, long j) {
        ((wi3) a(i)).h(i2, j, ew4Var, list);
    }

    @Override
    public final void m(jsf jsfVar) {
        this.m = jsfVar;
        mi3 mi3Var = this.o;
        if (mi3Var != null) {
            mi3Var.k = jsfVar;
        }
    }

    @Override
    public final boolean n(int i, Bitmap bitmap, gx2 gx2Var) {
        return ((wi3) a(i)).f(bitmap, gx2Var);
    }

    @Override
    public final boolean o() {
        return this.t;
    }

    @Override
    public final void p(dyb dybVar) {
        wi3 wi3Var = this.n;
        wi3Var.getClass();
        wi3Var.j(dybVar);
    }

    @Override
    public final void q(int i) {
        ((wi3) a(i)).k();
    }

    @Override
    public final void release() {
        if (this.r) {
            return;
        }
        for (int i = 0; i < this.f.size(); i++) {
            SparseArray sparseArray = this.f;
            ((wi3) ((tyc) sparseArray.get(sparseArray.keyAt(i)))).i();
        }
        mi3 mi3Var = this.o;
        if (mi3Var != null) {
            synchronized (mi3Var) {
                try {
                    mi3Var.e.e(new ii3(mi3Var, (byte) 0));
                } catch (InterruptedException e) {
                    Thread.currentThread().interrupt();
                    throw new IllegalStateException(e);
                }
            }
            this.o = null;
        }
        wi3 wi3Var = this.n;
        if (wi3Var != null) {
            wi3Var.i();
            this.n = null;
        }
        this.g.submit(new vf7(this, (byte) 8));
        this.g.shutdown();
        try {
            this.g.awaitTermination(1000L, TimeUnit.MILLISECONDS);
        } catch (InterruptedException unused) {
            Thread.currentThread().interrupt();
            v0e.d("MultiInputVG", "Thread interrupted while waiting for executor service termination");
        }
        this.r = true;
    }
}
