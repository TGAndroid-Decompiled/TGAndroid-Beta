package defpackage;

import java.util.ArrayList;
import org.telegram.tgnet.tl.TL_stars;
public final class h4b {
    public final r4b a;
    public m4b b;
    public m4b c;
    public m4b d;
    public d4b h;
    public d4b i;
    public d4b j;
    public d4b k;
    public TL_stars.TL_starGiftUnique l;
    public long m;
    public f1b r;
    public f1b s;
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

    public h4b(r4b r4bVar) {
        this.a = r4bVar;
        r4bVar.c.addOnAttachStateChangeListener(new ge(this, (byte) 20));
    }

    public final void a() {
        this.o = false;
        this.a.c.c();
        d4b d4bVar = this.h;
        if (d4bVar != null) {
            d4bVar.a();
        }
        d4b d4bVar2 = this.i;
        if (d4bVar2 != null) {
            d4bVar2.a();
        }
        d4b d4bVar3 = this.j;
        if (d4bVar3 != null) {
            d4bVar3.a();
        }
        d4b d4bVar4 = this.k;
        if (d4bVar4 != null) {
            d4bVar4.a();
        }
        c();
    }

    public final void b() {
        if (this.o && !this.v) {
            this.v = true;
            nm.h3(new b4b(this, (byte) 1));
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
            ((f4b) obj).a();
        }
        arrayList.clear();
        this.f.clear();
        this.g.clear();
    }
}
