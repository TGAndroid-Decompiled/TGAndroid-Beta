package defpackage;
public abstract class hsf implements Cloneable {
    public final isf a;
    public isf b;

    public hsf(isf isfVar) {
        this.a = isfVar;
        if (!isfVar.g()) {
            this.b = (isf) isfVar.h(4, null);
        } else {
            ih6.i("Default instance must be immutable.");
            throw null;
        }
    }

    public final defpackage.isf a() {
        throw new UnsupportedOperationException("Method not decompiled: defpackage.hsf.a():isf");
    }

    public final isf b() {
        boolean g = this.b.g();
        isf isfVar = this.b;
        if (!g) {
            return isfVar;
        }
        isfVar.getClass();
        duf.c.a(isfVar.getClass()).a(isfVar);
        isfVar.d();
        return this.b;
    }

    public final void c() {
        if (!this.b.g()) {
            isf isfVar = (isf) this.a.h(4, null);
            duf.c.a(isfVar.getClass()).c(isfVar, this.b);
            this.b = isfVar;
        }
    }

    public final Object clone() {
        hsf hsfVar = (hsf) this.a.h(5, null);
        hsfVar.b = b();
        return hsfVar;
    }
}
