package defpackage;

import java.util.ArrayList;
public final class lxa {
    public final vxa a;
    public qxa b;
    public qxa c;
    public qxa d;
    public hxa h;
    public hxa i;
    public hxa j;
    public hxa k;
    public nxc l;
    public long m;
    public bwa r;
    public bwa s;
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

    public lxa(vxa vxaVar) {
        this.a = vxaVar;
        vxaVar.c.addOnAttachStateChangeListener(new ie(this, (byte) 20));
    }

    public final void a() {
        this.o = false;
        this.a.c.c();
        hxa hxaVar = this.h;
        if (hxaVar != null) {
            hxaVar.a();
        }
        hxa hxaVar2 = this.i;
        if (hxaVar2 != null) {
            hxaVar2.a();
        }
        hxa hxaVar3 = this.j;
        if (hxaVar3 != null) {
            hxaVar3.a();
        }
        hxa hxaVar4 = this.k;
        if (hxaVar4 != null) {
            hxaVar4.a();
        }
        c();
    }

    public final void b() {
        if (this.o && !this.v) {
            this.v = true;
            pm.h3(new fxa(this, (byte) 1));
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
            ((jxa) obj).a();
        }
        arrayList.clear();
        this.f.clear();
        this.g.clear();
    }
}
