package defpackage;
public abstract class hmf implements Cloneable {
    public final imf a;
    public imf b;

    public hmf(imf imfVar) {
        this.a = imfVar;
        if (!imfVar.g()) {
            this.b = (imf) imfVar.h(4, null);
        } else {
            kr5.i("Default instance must be immutable.");
            throw null;
        }
    }

    public final defpackage.imf a() {
        throw new UnsupportedOperationException("Method not decompiled: defpackage.hmf.a():imf");
    }

    public final imf b() {
        boolean g = this.b.g();
        imf imfVar = this.b;
        if (!g) {
            return imfVar;
        }
        imfVar.getClass();
        dof.c.a(imfVar.getClass()).a(imfVar);
        imfVar.d();
        return this.b;
    }

    public final void c() {
        if (!this.b.g()) {
            imf imfVar = (imf) this.a.h(4, null);
            dof.c.a(imfVar.getClass()).c(imfVar, this.b);
            this.b = imfVar;
        }
    }

    public final Object clone() {
        hmf hmfVar = (hmf) this.a.h(5, null);
        hmfVar.b = b();
        return hmfVar;
    }
}
