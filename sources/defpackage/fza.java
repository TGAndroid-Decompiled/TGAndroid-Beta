package defpackage;

import java.util.ArrayList;
import org.telegram.tgnet.tl.TL_stars;
public final class fza {
    public final pza a;
    public kza b;
    public kza c;
    public kza d;
    public bza h;
    public bza i;
    public bza j;
    public bza k;
    public TL_stars.TL_starGiftUnique l;
    public long m;
    public ewa r;
    public ewa s;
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

    public fza(pza pzaVar) {
        this.a = pzaVar;
        pzaVar.c.addOnAttachStateChangeListener(new wc(this, (byte) 21));
    }

    public final void a() {
        this.o = false;
        this.a.c.c();
        bza bzaVar = this.h;
        if (bzaVar != null) {
            bzaVar.a();
        }
        bza bzaVar2 = this.i;
        if (bzaVar2 != null) {
            bzaVar2.a();
        }
        bza bzaVar3 = this.j;
        if (bzaVar3 != null) {
            bzaVar3.a();
        }
        bza bzaVar4 = this.k;
        if (bzaVar4 != null) {
            bzaVar4.a();
        }
        c();
    }

    public final void b() {
        if (this.o && !this.v) {
            this.v = true;
            gl.d3(new zya(this, (byte) 1));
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
            ((dza) obj).a();
        }
        arrayList.clear();
        this.f.clear();
        this.g.clear();
    }
}
