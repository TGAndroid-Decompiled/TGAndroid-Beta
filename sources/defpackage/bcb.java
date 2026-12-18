package defpackage;

import java.util.ArrayList;
import org.telegram.tgnet.tl.TL_stars;
public final class bcb {
    public final lcb a;
    public gcb b;
    public gcb c;
    public gcb d;
    public xbb h;
    public xbb i;
    public xbb j;
    public xbb k;
    public TL_stars.TL_starGiftUnique l;
    public long m;
    public u8b r;
    public u8b s;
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

    public bcb(lcb lcbVar) {
        this.a = lcbVar;
        lcbVar.c.addOnAttachStateChangeListener(new jd(this, (byte) 20));
    }

    public final void a() {
        this.o = false;
        this.a.c.c();
        xbb xbbVar = this.h;
        if (xbbVar != null) {
            xbbVar.a();
        }
        xbb xbbVar2 = this.i;
        if (xbbVar2 != null) {
            xbbVar2.a();
        }
        xbb xbbVar3 = this.j;
        if (xbbVar3 != null) {
            xbbVar3.a();
        }
        xbb xbbVar4 = this.k;
        if (xbbVar4 != null) {
            xbbVar4.a();
        }
        c();
    }

    public final void b() {
        if (this.o && !this.v) {
            this.v = true;
            cm.f3(new vbb(this, (byte) 1));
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
            ((zbb) obj).a();
        }
        arrayList.clear();
        this.f.clear();
        this.g.clear();
    }
}
