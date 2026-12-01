package defpackage;

import java.util.ArrayList;
import org.telegram.tgnet.tl.TL_stars;
public final class iza {
    public final sza a;
    public nza b;
    public nza c;
    public nza d;
    public eza h;
    public eza i;
    public eza j;
    public eza k;
    public TL_stars.TL_starGiftUnique l;
    public long m;
    public hwa r;
    public hwa s;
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

    public iza(sza szaVar) {
        this.a = szaVar;
        szaVar.c.addOnAttachStateChangeListener(new wc(this, (byte) 21));
    }

    public final void a() {
        this.o = false;
        this.a.c.c();
        eza ezaVar = this.h;
        if (ezaVar != null) {
            ezaVar.a();
        }
        eza ezaVar2 = this.i;
        if (ezaVar2 != null) {
            ezaVar2.a();
        }
        eza ezaVar3 = this.j;
        if (ezaVar3 != null) {
            ezaVar3.a();
        }
        eza ezaVar4 = this.k;
        if (ezaVar4 != null) {
            ezaVar4.a();
        }
        c();
    }

    public final void b() {
        if (this.o && !this.v) {
            this.v = true;
            gl.d3(new cza(this, (byte) 1));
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
            ((gza) obj).a();
        }
        arrayList.clear();
        this.f.clear();
        this.g.clear();
    }
}
