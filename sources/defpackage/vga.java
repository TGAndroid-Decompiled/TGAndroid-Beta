package defpackage;
public final class vga implements d31 {
    public final e41 a;
    public final xga b;

    public vga(xga xgaVar, e41 e41Var) {
        this.b = xgaVar;
        this.a = e41Var;
    }

    @Override
    public final void a() {
        this.b.H.add(this.a);
    }

    @Override
    public final void b() {
        this.b.H.remove(this.a);
    }

    @Override
    public final void c() {
    }

    @Override
    public final void d(e41 e41Var) {
    }
}
