package defpackage;

import java.util.ArrayList;
import org.telegram.tgnet.tl.TL_stars;
public final class c0b {
    public final m0b a;
    public h0b b;
    public h0b c;
    public h0b d;
    public yza h;
    public yza i;
    public yza j;
    public yza k;
    public TL_stars.TL_starGiftUnique l;
    public long m;
    public bxa r;
    public bxa s;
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

    public c0b(m0b m0bVar) {
        this.a = m0bVar;
        m0bVar.c.addOnAttachStateChangeListener(new fd(this, (byte) 21));
    }

    public final void a() {
        this.o = false;
        this.a.c.c();
        yza yzaVar = this.h;
        if (yzaVar != null) {
            yzaVar.a();
        }
        yza yzaVar2 = this.i;
        if (yzaVar2 != null) {
            yzaVar2.a();
        }
        yza yzaVar3 = this.j;
        if (yzaVar3 != null) {
            yzaVar3.a();
        }
        yza yzaVar4 = this.k;
        if (yzaVar4 != null) {
            yzaVar4.a();
        }
        c();
    }

    public final void b() {
        if (this.o && !this.v) {
            this.v = true;
            pl.e3(new wza(this, (byte) 1));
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
            ((a0b) obj).a();
        }
        arrayList.clear();
        this.f.clear();
        this.g.clear();
    }
}
