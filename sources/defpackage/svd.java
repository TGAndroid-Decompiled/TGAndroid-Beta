package defpackage;
public abstract class svd implements Cloneable {
    public final uvd a;
    public uvd b;
    public boolean c = false;

    public svd(uvd uvdVar) {
        this.a = uvdVar;
        this.b = (uvd) uvdVar.a(4);
    }

    public final void a(uvd uvdVar) {
        b();
        uvd uvdVar2 = this.b;
        r6e r6eVar = r6e.c;
        r6eVar.getClass();
        r6eVar.a(uvdVar2.getClass()).d(uvdVar2, uvdVar);
    }

    public final void b() {
        if (this.c) {
            uvd uvdVar = (uvd) this.b.a(4);
            uvd uvdVar2 = this.b;
            r6e r6eVar = r6e.c;
            r6eVar.getClass();
            r6eVar.a(uvdVar.getClass()).d(uvdVar, uvdVar2);
            this.b = uvdVar;
            this.c = false;
        }
    }

    public final uvd c() {
        boolean z = this.c;
        uvd uvdVar = this.b;
        if (z) {
            return uvdVar;
        }
        r6e r6eVar = r6e.c;
        r6eVar.getClass();
        r6eVar.a(uvdVar.getClass()).b(uvdVar);
        this.c = true;
        return this.b;
    }

    public final Object clone() {
        svd svdVar = (svd) this.a.a(5);
        svdVar.a(c());
        return svdVar;
    }
}
