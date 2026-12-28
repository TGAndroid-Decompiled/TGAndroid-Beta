package defpackage;
public class oh6 extends kef {
    public static final g8h d = new Object();
    public final mwa b = new mwa();
    public boolean c = false;

    @Override
    public final void b() {
        mwa mwaVar = this.b;
        int i = mwaVar.c;
        for (int i2 = 0; i2 < i; i2++) {
            nh6 nh6Var = (nh6) mwaVar.b[i2];
            h6g h6gVar = nh6Var.l;
            h6gVar.b();
            h6gVar.c = true;
            e51 e51Var = nh6Var.n;
            if (e51Var != null) {
                nh6Var.h(e51Var);
            }
            nh6 nh6Var2 = h6gVar.a;
            if (nh6Var2 != null) {
                if (nh6Var2 == nh6Var) {
                    h6gVar.a = null;
                    h6gVar.d = true;
                    h6gVar.b = false;
                    h6gVar.c = false;
                    h6gVar.e = false;
                } else {
                    ji6.l("Attempting to unregister the wrong listener");
                    return;
                }
            } else {
                vce.b("No listener register");
                return;
            }
        }
        int i3 = mwaVar.c;
        Object[] objArr = mwaVar.b;
        for (int i4 = 0; i4 < i3; i4++) {
            objArr[i4] = null;
        }
        mwaVar.c = 0;
    }
}
