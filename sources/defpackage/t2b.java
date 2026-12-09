package defpackage;

import java.util.ArrayList;
import org.telegram.tgnet.tl.TL_stars;
public final class t2b {
    public final d3b a;
    public y2b b;
    public y2b c;
    public y2b d;
    public p2b h;
    public p2b i;
    public p2b j;
    public p2b k;
    public TL_stars.TL_starGiftUnique l;
    public long m;
    public tza r;
    public tza s;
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

    public t2b(d3b d3bVar) {
        this.a = d3bVar;
        d3bVar.c.addOnAttachStateChangeListener(new id(this, (byte) 20));
    }

    public final void a() {
        this.o = false;
        this.a.c.c();
        p2b p2bVar = this.h;
        if (p2bVar != null) {
            p2bVar.a();
        }
        p2b p2bVar2 = this.i;
        if (p2bVar2 != null) {
            p2bVar2.a();
        }
        p2b p2bVar3 = this.j;
        if (p2bVar3 != null) {
            p2bVar3.a();
        }
        p2b p2bVar4 = this.k;
        if (p2bVar4 != null) {
            p2bVar4.a();
        }
        c();
    }

    public final void b() {
        if (this.o && !this.v) {
            this.v = true;
            bm.f3(new n2b(this, (byte) 1));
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
            ((r2b) obj).a();
        }
        arrayList.clear();
        this.f.clear();
        this.g.clear();
    }
}
