package defpackage;
public class og6 extends fqc {
    public static final dl5 d = new dl5((byte) 21);
    public final uwa b = new uwa();
    public boolean c = false;

    @Override
    public final void b() {
        uwa uwaVar = this.b;
        int i = uwaVar.c;
        for (int i2 = 0; i2 < i; i2++) {
            ng6 ng6Var = (ng6) uwaVar.b[i2];
            shd shdVar = ng6Var.l;
            shdVar.b();
            shdVar.c = true;
            w41 w41Var = ng6Var.n;
            if (w41Var != null) {
                ng6Var.h(w41Var);
            }
            ng6 ng6Var2 = shdVar.a;
            if (ng6Var2 != null) {
                if (ng6Var2 == ng6Var) {
                    shdVar.a = null;
                    shdVar.d = true;
                    shdVar.b = false;
                    shdVar.c = false;
                    shdVar.e = false;
                } else {
                    jh6.j("Attempting to unregister the wrong listener");
                    return;
                }
            } else {
                bqb.d("No listener register");
                return;
            }
        }
        int i3 = uwaVar.c;
        Object[] objArr = uwaVar.b;
        for (int i4 = 0; i4 < i3; i4++) {
            objArr[i4] = null;
        }
        uwaVar.c = 0;
    }
}
