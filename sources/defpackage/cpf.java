package defpackage;
public abstract class cpf implements Cloneable {
    public final dpf a;
    public dpf b;

    public cpf(dpf dpfVar) {
        this.a = dpfVar;
        if (!dpfVar.g()) {
            this.b = (dpf) dpfVar.h(4, null);
        } else {
            te6.i("Default instance must be immutable.");
            throw null;
        }
    }

    public final defpackage.dpf a() {
        throw new UnsupportedOperationException("Method not decompiled: defpackage.cpf.a():dpf");
    }

    public final dpf b() {
        boolean g = this.b.g();
        dpf dpfVar = this.b;
        if (!g) {
            return dpfVar;
        }
        dpfVar.getClass();
        yqf.c.a(dpfVar.getClass()).a(dpfVar);
        dpfVar.d();
        return this.b;
    }

    public final void c() {
        if (!this.b.g()) {
            dpf dpfVar = (dpf) this.a.h(4, null);
            yqf.c.a(dpfVar.getClass()).c(dpfVar, this.b);
            this.b = dpfVar;
        }
    }

    public final Object clone() {
        cpf cpfVar = (cpf) this.a.h(5, null);
        cpfVar.b = b();
        return cpfVar;
    }
}
