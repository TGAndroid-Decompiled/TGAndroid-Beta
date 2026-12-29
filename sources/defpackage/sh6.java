package defpackage;
public class sh6 extends hif {
    public static final ach d = new Object();
    public final hya b = new hya();
    public boolean c = false;

    @Override
    public final void b() {
        hya hyaVar = this.b;
        int i = hyaVar.c;
        for (int i2 = 0; i2 < i; i2++) {
            rh6 rh6Var = (rh6) hyaVar.b[i2];
            bag bagVar = rh6Var.l;
            bagVar.b();
            bagVar.c = true;
            f51 f51Var = rh6Var.n;
            if (f51Var != null) {
                rh6Var.h(f51Var);
            }
            rh6 rh6Var2 = bagVar.a;
            if (rh6Var2 != null) {
                if (rh6Var2 == rh6Var) {
                    bagVar.a = null;
                    bagVar.d = true;
                    bagVar.b = false;
                    bagVar.c = false;
                    bagVar.e = false;
                } else {
                    ej6.j("Attempting to unregister the wrong listener");
                    return;
                }
            } else {
                rfe.b("No listener register");
                return;
            }
        }
        int i3 = hyaVar.c;
        Object[] objArr = hyaVar.b;
        for (int i4 = 0; i4 < i3; i4++) {
            objArr[i4] = null;
        }
        hyaVar.c = 0;
    }
}
