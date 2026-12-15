package defpackage;
public abstract class auf implements Cloneable {
    public final buf a;
    public buf b;

    public auf(buf bufVar) {
        this.a = bufVar;
        if (!bufVar.g()) {
            this.b = (buf) bufVar.h(4, null);
        } else {
            ei6.j("Default instance must be immutable.");
            throw null;
        }
    }

    public final defpackage.buf a() {
        throw new UnsupportedOperationException("Method not decompiled: defpackage.auf.a():buf");
    }

    public final buf b() {
        boolean g = this.b.g();
        buf bufVar = this.b;
        if (!g) {
            return bufVar;
        }
        bufVar.getClass();
        wvf.c.a(bufVar.getClass()).a(bufVar);
        bufVar.d();
        return this.b;
    }

    public final void c() {
        if (!this.b.g()) {
            buf bufVar = (buf) this.a.h(4, null);
            wvf.c.a(bufVar.getClass()).c(bufVar, this.b);
            this.b = bufVar;
        }
    }

    public final Object clone() {
        auf aufVar = (auf) this.a.h(5, null);
        aufVar.b = b();
        return aufVar;
    }
}
