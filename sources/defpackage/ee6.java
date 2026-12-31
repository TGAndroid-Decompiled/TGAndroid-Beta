package defpackage;
public class ee6 extends kqf {
    public static final qci d = new qci((byte) 22);
    public final pra b = new pra();
    public boolean c = false;

    @Override
    public final void b() {
        pra praVar = this.b;
        int i = praVar.c;
        for (int i2 = 0; i2 < i; i2++) {
            de6 de6Var = (de6) praVar.b[i2];
            qhg qhgVar = de6Var.l;
            qhgVar.b();
            qhgVar.c = true;
            t41 t41Var = de6Var.n;
            if (t41Var != null) {
                de6Var.h(t41Var);
            }
            de6 de6Var2 = qhgVar.a;
            if (de6Var2 != null) {
                if (de6Var2 == de6Var) {
                    qhgVar.a = null;
                    qhgVar.d = true;
                    qhgVar.b = false;
                    qhgVar.c = false;
                    qhgVar.e = false;
                } else {
                    qf6.j("Attempting to unregister the wrong listener");
                    return;
                }
            } else {
                une.b("No listener register");
                return;
            }
        }
        int i3 = praVar.c;
        Object[] objArr = praVar.b;
        for (int i4 = 0; i4 < i3; i4++) {
            objArr[i4] = null;
        }
        praVar.c = 0;
    }
}
