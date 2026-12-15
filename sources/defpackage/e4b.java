package defpackage;

import java.util.ArrayList;
import org.telegram.tgnet.tl.TL_stars;
public final class e4b {
    public final p4b a;
    public j4b b;
    public j4b c;
    public j4b d;
    public a4b h;
    public a4b i;
    public a4b j;
    public a4b k;
    public TL_stars.TL_starGiftUnique l;
    public long m;
    public b1b r;
    public b1b s;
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

    public e4b(p4b p4bVar) {
        this.a = p4bVar;
        p4bVar.c.addOnAttachStateChangeListener(new id(this, (byte) 20));
    }

    public final void a() {
        this.o = false;
        this.a.c.c();
        a4b a4bVar = this.h;
        if (a4bVar != null) {
            a4bVar.a();
        }
        a4b a4bVar2 = this.i;
        if (a4bVar2 != null) {
            a4bVar2.a();
        }
        a4b a4bVar3 = this.j;
        if (a4bVar3 != null) {
            a4bVar3.a();
        }
        a4b a4bVar4 = this.k;
        if (a4bVar4 != null) {
            a4bVar4.a();
        }
        c();
    }

    public final void b() {
        if (this.o && !this.v) {
            this.v = true;
            bm.f3(new y3b(this, (byte) 1));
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
            ((c4b) obj).a();
        }
        arrayList.clear();
        this.f.clear();
        this.g.clear();
    }
}
