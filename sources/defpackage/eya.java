package defpackage;

import java.util.ArrayList;
import org.telegram.tgnet.tl.TL_stars;
public final class eya {
    public final oya a;
    public jya b;
    public jya c;
    public jya d;
    public aya h;
    public aya i;
    public aya j;
    public aya k;
    public TL_stars.TL_starGiftUnique l;
    public long m;
    public dva r;
    public dva s;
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

    public eya(oya oyaVar) {
        this.a = oyaVar;
        oyaVar.c.addOnAttachStateChangeListener(new xc(this, (byte) 20));
    }

    public final void a() {
        this.o = false;
        this.a.c.c();
        aya ayaVar = this.h;
        if (ayaVar != null) {
            ayaVar.a();
        }
        aya ayaVar2 = this.i;
        if (ayaVar2 != null) {
            ayaVar2.a();
        }
        aya ayaVar3 = this.j;
        if (ayaVar3 != null) {
            ayaVar3.a();
        }
        aya ayaVar4 = this.k;
        if (ayaVar4 != null) {
            ayaVar4.a();
        }
        c();
    }

    public final void b() {
        if (this.o && !this.v) {
            this.v = true;
            hl.d3(new yxa(this, (byte) 1));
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
            ((cya) obj).a();
        }
        arrayList.clear();
        this.f.clear();
        this.g.clear();
    }
}
