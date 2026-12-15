package defpackage;

import java.util.ArrayList;
import org.telegram.tgnet.tl.TL_stars;
public final class d4b {
    public final o4b a;
    public i4b b;
    public i4b c;
    public i4b d;
    public z3b h;
    public z3b i;
    public z3b j;
    public z3b k;
    public TL_stars.TL_starGiftUnique l;
    public long m;
    public a1b r;
    public a1b s;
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

    public d4b(o4b o4bVar) {
        this.a = o4bVar;
        o4bVar.c.addOnAttachStateChangeListener(new id(this, (byte) 20));
    }

    public final void a() {
        this.o = false;
        this.a.c.c();
        z3b z3bVar = this.h;
        if (z3bVar != null) {
            z3bVar.a();
        }
        z3b z3bVar2 = this.i;
        if (z3bVar2 != null) {
            z3bVar2.a();
        }
        z3b z3bVar3 = this.j;
        if (z3bVar3 != null) {
            z3bVar3.a();
        }
        z3b z3bVar4 = this.k;
        if (z3bVar4 != null) {
            z3bVar4.a();
        }
        c();
    }

    public final void b() {
        if (this.o && !this.v) {
            this.v = true;
            bm.f3(new x3b(this, (byte) 1));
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
            ((b4b) obj).a();
        }
        arrayList.clear();
        this.f.clear();
        this.g.clear();
    }
}
