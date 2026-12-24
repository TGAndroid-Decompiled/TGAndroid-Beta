package defpackage;
public class bo6 extends r4d {
    public static final ho2 d = new ho2((byte) 22);
    public final v7b b = new v7b();
    public boolean c = false;

    @Override
    public final void b() {
        v7b v7bVar = this.b;
        int i = v7bVar.c;
        for (int i2 = 0; i2 < i; i2++) {
            ao6 ao6Var = (ao6) v7bVar.b[i2];
            swd swdVar = ao6Var.l;
            swdVar.b();
            swdVar.c = true;
            n61 n61Var = ao6Var.n;
            if (n61Var != null) {
                ao6Var.h(n61Var);
            }
            ao6 ao6Var2 = swdVar.a;
            if (ao6Var2 != null) {
                if (ao6Var2 == ao6Var) {
                    swdVar.a = null;
                    swdVar.d = true;
                    swdVar.b = false;
                    swdVar.c = false;
                    swdVar.e = false;
                } else {
                    wo6.j("Attempting to unregister the wrong listener");
                    return;
                }
            } else {
                w5c.h("No listener register");
                return;
            }
        }
        int i3 = v7bVar.c;
        Object[] objArr = v7bVar.b;
        for (int i4 = 0; i4 < i3; i4++) {
            objArr[i4] = null;
        }
        v7bVar.c = 0;
    }
}
