package defpackage;
public abstract class bpf implements Cloneable {
    public final cpf a;
    public cpf b;

    public bpf(cpf cpfVar) {
        this.a = cpfVar;
        if (!cpfVar.g()) {
            this.b = (cpf) cpfVar.h(4, null);
        } else {
            ue6.j("Default instance must be immutable.");
            throw null;
        }
    }

    public final defpackage.cpf a() {
        throw new UnsupportedOperationException("Method not decompiled: defpackage.bpf.a():cpf");
    }

    public final cpf b() {
        boolean g = this.b.g();
        cpf cpfVar = this.b;
        if (!g) {
            return cpfVar;
        }
        cpfVar.getClass();
        xqf.c.a(cpfVar.getClass()).a(cpfVar);
        cpfVar.d();
        return this.b;
    }

    public final void c() {
        if (!this.b.g()) {
            cpf cpfVar = (cpf) this.a.h(4, null);
            xqf.c.a(cpfVar.getClass()).c(cpfVar, this.b);
            this.b = cpfVar;
        }
    }

    public final Object clone() {
        bpf bpfVar = (bpf) this.a.h(5, null);
        bpfVar.b = b();
        return bpfVar;
    }
}
