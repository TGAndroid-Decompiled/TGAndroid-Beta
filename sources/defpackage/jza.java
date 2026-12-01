package defpackage;

import java.util.ArrayList;
import org.telegram.tgnet.tl.TL_stars;
public final class jza {
    public final tza a;
    public oza b;
    public oza c;
    public oza d;
    public fza h;
    public fza i;
    public fza j;
    public fza k;
    public TL_stars.TL_starGiftUnique l;
    public long m;
    public iwa r;
    public iwa s;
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

    public jza(tza tzaVar) {
        this.a = tzaVar;
        tzaVar.c.addOnAttachStateChangeListener(new wc(this, (byte) 21));
    }

    public final void a() {
        this.o = false;
        this.a.c.c();
        fza fzaVar = this.h;
        if (fzaVar != null) {
            fzaVar.a();
        }
        fza fzaVar2 = this.i;
        if (fzaVar2 != null) {
            fzaVar2.a();
        }
        fza fzaVar3 = this.j;
        if (fzaVar3 != null) {
            fzaVar3.a();
        }
        fza fzaVar4 = this.k;
        if (fzaVar4 != null) {
            fzaVar4.a();
        }
        c();
    }

    public final void b() {
        if (this.o && !this.v) {
            this.v = true;
            gl.d3(new dza(this, (byte) 1));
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
            ((hza) obj).a();
        }
        arrayList.clear();
        this.f.clear();
        this.g.clear();
    }
}
