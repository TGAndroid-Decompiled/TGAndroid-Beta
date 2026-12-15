package defpackage;

import java.util.ArrayList;
import org.telegram.tgnet.tl.TL_stars;
public final class a4b {
    public final l4b a;
    public f4b b;
    public f4b c;
    public f4b d;
    public w3b h;
    public w3b i;
    public w3b j;
    public w3b k;
    public TL_stars.TL_starGiftUnique l;
    public long m;
    public x0b r;
    public x0b s;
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

    public a4b(l4b l4bVar) {
        this.a = l4bVar;
        l4bVar.c.addOnAttachStateChangeListener(new id(this, (byte) 20));
    }

    public final void a() {
        this.o = false;
        this.a.c.c();
        w3b w3bVar = this.h;
        if (w3bVar != null) {
            w3bVar.a();
        }
        w3b w3bVar2 = this.i;
        if (w3bVar2 != null) {
            w3bVar2.a();
        }
        w3b w3bVar3 = this.j;
        if (w3bVar3 != null) {
            w3bVar3.a();
        }
        w3b w3bVar4 = this.k;
        if (w3bVar4 != null) {
            w3bVar4.a();
        }
        c();
    }

    public final void b() {
        if (this.o && !this.v) {
            this.v = true;
            bm.f3(new u3b(this, (byte) 1));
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
            ((y3b) obj).a();
        }
        arrayList.clear();
        this.f.clear();
        this.g.clear();
    }
}
