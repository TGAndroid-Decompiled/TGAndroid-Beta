package defpackage;

import java.util.ArrayList;
import org.telegram.tgnet.ConnectionsManager;
public final class hvf {
    public final int a;
    public boolean b;
    public boolean c;
    public String d;
    public float e;
    public boolean f;
    public boolean g;
    public j2d h;
    public boolean i;
    public k2d j;
    public int k;
    public yn1 l;
    public final ArrayList m = new ArrayList();

    public hvf(int i) {
        this.a = i;
    }

    public final void a() {
        yn1 yn1Var;
        if (!this.c) {
            this.c = true;
            if (!this.g) {
                ConnectionsManager.getInstance(this.a).cancelRequest(this.k, true);
            }
            if (!this.i && (yn1Var = this.l) != null) {
                yn1Var.run();
            }
        }
    }

    public final j2d b() {
        j2d j2dVar;
        if (!fna.r0 && (j2dVar = this.h) != null) {
            return j2dVar;
        }
        k2d k2dVar = this.j;
        if (k2dVar != null) {
            return k2dVar;
        }
        return null;
    }

    public final void c() {
        ArrayList arrayList = this.m;
        int size = arrayList.size();
        int i = 0;
        while (i < size) {
            Object obj = arrayList.get(i);
            i++;
            ((Runnable) obj).run();
        }
    }

    public final void d(cx0 cx0Var) {
        if (this.c) {
            return;
        }
        k2d k2dVar = this.j;
        if (k2dVar != null) {
            jvf.o(k2dVar);
            this.j = null;
        }
        this.i = false;
        this.d = cx0Var.getUrl();
        this.e = cx0Var.getProgress();
        this.f = cx0Var.b;
        yn1 yn1Var = this.l;
        if (yn1Var != null) {
            yn1Var.run();
        }
        this.l = jvf.e(cx0Var, new fvf(this, (byte) 1));
    }
}
