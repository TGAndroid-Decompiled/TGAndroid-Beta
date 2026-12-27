package defpackage;

import java.util.ArrayList;
import org.telegram.tgnet.tl.TL_stars;
public final class sdb {
    public final ceb a;
    public xdb b;
    public xdb c;
    public xdb d;
    public odb h;
    public odb i;
    public odb j;
    public odb k;
    public TL_stars.TL_starGiftUnique l;
    public long m;
    public mab r;
    public mab s;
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

    public sdb(ceb cebVar) {
        this.a = cebVar;
        cebVar.c.addOnAttachStateChangeListener(new ke(this, (byte) 20));
    }

    public final void a() {
        this.o = false;
        this.a.c.c();
        odb odbVar = this.h;
        if (odbVar != null) {
            odbVar.a();
        }
        odb odbVar2 = this.i;
        if (odbVar2 != null) {
            odbVar2.a();
        }
        odb odbVar3 = this.j;
        if (odbVar3 != null) {
            odbVar3.a();
        }
        odb odbVar4 = this.k;
        if (odbVar4 != null) {
            odbVar4.a();
        }
        c();
    }

    public final void b() {
        if (this.o && !this.v) {
            this.v = true;
            an.h3(new mdb(this, (byte) 1));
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
            ((qdb) obj).a();
        }
        arrayList.clear();
        this.f.clear();
        this.g.clear();
    }
}
