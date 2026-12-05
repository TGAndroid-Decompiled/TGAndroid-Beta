package defpackage;

import java.util.ArrayList;
import org.telegram.tgnet.tl.TL_stars;
public final class p1b {
    public final z1b a;
    public u1b b;
    public u1b c;
    public u1b d;
    public l1b h;
    public l1b i;
    public l1b j;
    public l1b k;
    public TL_stars.TL_starGiftUnique l;
    public long m;
    public pya r;
    public pya s;
    public float t;
    public boolean u;
    public boolean v;
    public final ArrayList e = new ArrayList();
    public final ArrayList f = new ArrayList();
    public final ArrayList g = new ArrayList();
    public float n = 0.0f;
    public boolean o = false;
    public boolean p = false;
    public boolean q = false;

    public p1b(z1b z1bVar) {
        this.a = z1bVar;
        z1bVar.c.addOnAttachStateChangeListener(new fd(this, (byte) 21));
    }

    public final void a() {
        this.o = false;
        this.a.c.c();
        l1b l1bVar = this.h;
        if (l1bVar != null) {
            l1bVar.a();
        }
        l1b l1bVar2 = this.i;
        if (l1bVar2 != null) {
            l1bVar2.a();
        }
        l1b l1bVar3 = this.j;
        if (l1bVar3 != null) {
            l1bVar3.a();
        }
        l1b l1bVar4 = this.k;
        if (l1bVar4 != null) {
            l1bVar4.a();
        }
        c();
    }

    public final void b() {
        if (this.o && !this.v) {
            this.v = true;
            pl.e3(new j1b(this, (byte) 1));
        }
    }

    public final void c() {
        if (this.o) {
            return;
        }
        ArrayList arrayList = this.e;
        int size = arrayList.size();
        int i = 0;
        while (i < size) {
            Object obj = arrayList.get(i);
            i++;
            ((n1b) obj).a();
        }
        arrayList.clear();
        this.f.clear();
        this.g.clear();
    }
}
