package defpackage;

import java.util.ArrayList;
import org.telegram.tgnet.tl.TL_stars;
public final class o2b {
    public final y2b a;
    public t2b b;
    public t2b c;
    public t2b d;
    public k2b h;
    public k2b i;
    public k2b j;
    public k2b k;
    public TL_stars.TL_starGiftUnique l;
    public long m;
    public lza r;
    public lza s;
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

    public o2b(y2b y2bVar) {
        this.a = y2bVar;
        y2bVar.c.addOnAttachStateChangeListener(new ge(this, (byte) 20));
    }

    public final void a() {
        this.o = false;
        this.a.c.c();
        k2b k2bVar = this.h;
        if (k2bVar != null) {
            k2bVar.a();
        }
        k2b k2bVar2 = this.i;
        if (k2bVar2 != null) {
            k2bVar2.a();
        }
        k2b k2bVar3 = this.j;
        if (k2bVar3 != null) {
            k2bVar3.a();
        }
        k2b k2bVar4 = this.k;
        if (k2bVar4 != null) {
            k2bVar4.a();
        }
        c();
    }

    public final void b() {
        if (this.o && !this.v) {
            this.v = true;
            nm.h3(new i2b(this, (byte) 1));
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
            ((m2b) obj).a();
        }
        arrayList.clear();
        this.f.clear();
        this.g.clear();
    }
}
