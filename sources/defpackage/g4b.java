package defpackage;

import java.util.ArrayList;
import org.telegram.tgnet.tl.TL_stars;
public final class g4b {
    public final r4b a;
    public l4b b;
    public l4b c;
    public l4b d;
    public c4b h;
    public c4b i;
    public c4b j;
    public c4b k;
    public TL_stars.TL_starGiftUnique l;
    public long m;
    public d1b r;
    public d1b s;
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

    public g4b(r4b r4bVar) {
        this.a = r4bVar;
        r4bVar.c.addOnAttachStateChangeListener(new id(this, (byte) 20));
    }

    public final void a() {
        this.o = false;
        this.a.c.c();
        c4b c4bVar = this.h;
        if (c4bVar != null) {
            c4bVar.a();
        }
        c4b c4bVar2 = this.i;
        if (c4bVar2 != null) {
            c4bVar2.a();
        }
        c4b c4bVar3 = this.j;
        if (c4bVar3 != null) {
            c4bVar3.a();
        }
        c4b c4bVar4 = this.k;
        if (c4bVar4 != null) {
            c4bVar4.a();
        }
        c();
    }

    public final void b() {
        if (this.o && !this.v) {
            this.v = true;
            bm.f3(new a4b(this, (byte) 1));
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
            ((e4b) obj).a();
        }
        arrayList.clear();
        this.f.clear();
        this.g.clear();
    }
}
