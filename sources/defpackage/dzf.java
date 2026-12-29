package defpackage;

import java.util.ArrayList;
import org.telegram.tgnet.ConnectionsManager;
public final class dzf {
    public final int a;
    public boolean b;
    public boolean c;
    public String d;
    public float e;
    public boolean f;
    public boolean g;
    public d5d h;
    public boolean i;
    public e5d j;
    public int k;
    public zn1 l;
    public final ArrayList m = new ArrayList();

    public dzf(int i) {
        this.a = i;
    }

    public final void a() {
        zn1 zn1Var;
        if (!this.c) {
            this.c = true;
            if (!this.g) {
                ConnectionsManager.getInstance(this.a).cancelRequest(this.k, true);
            }
            if (!this.i && (zn1Var = this.l) != null) {
                zn1Var.run();
            }
        }
    }

    public final d5d b() {
        d5d d5dVar;
        if (!apa.r0 && (d5dVar = this.h) != null) {
            return d5dVar;
        }
        e5d e5dVar = this.j;
        if (e5dVar != null) {
            return e5dVar;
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

    public final void d(dx0 dx0Var) {
        if (this.c) {
            return;
        }
        e5d e5dVar = this.j;
        if (e5dVar != null) {
            fzf.o(e5dVar);
            this.j = null;
        }
        this.i = false;
        this.d = dx0Var.getUrl();
        this.e = dx0Var.getProgress();
        this.f = dx0Var.b;
        zn1 zn1Var = this.l;
        if (zn1Var != null) {
            zn1Var.run();
        }
        this.l = fzf.e(dx0Var, new czf(this, (byte) 1));
    }
}
