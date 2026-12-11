package defpackage;
public class ng6 extends vpc {
    public static final cl5 d = new cl5((byte) 21);
    public final owa b = new owa();
    public boolean c = false;

    @Override
    public final void b() {
        owa owaVar = this.b;
        int i = owaVar.c;
        for (int i2 = 0; i2 < i; i2++) {
            mg6 mg6Var = (mg6) owaVar.b[i2];
            khd khdVar = mg6Var.l;
            khdVar.b();
            khdVar.c = true;
            w41 w41Var = mg6Var.n;
            if (w41Var != null) {
                mg6Var.h(w41Var);
            }
            mg6 mg6Var2 = khdVar.a;
            if (mg6Var2 != null) {
                if (mg6Var2 == mg6Var) {
                    khdVar.a = null;
                    khdVar.d = true;
                    khdVar.b = false;
                    khdVar.c = false;
                    khdVar.e = false;
                } else {
                    ih6.i("Attempting to unregister the wrong listener");
                    return;
                }
            } else {
                xpb.d("No listener register");
                return;
            }
        }
        int i3 = owaVar.c;
        Object[] objArr = owaVar.b;
        for (int i4 = 0; i4 < i3; i4++) {
            objArr[i4] = null;
        }
        owaVar.c = 0;
    }
}
