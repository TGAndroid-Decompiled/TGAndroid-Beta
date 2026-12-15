package defpackage;
public class oh6 extends asc {
    public static final cm5 d = new cm5((byte) 21);
    public final dya b = new dya();
    public boolean c = false;

    @Override
    public final void b() {
        dya dyaVar = this.b;
        int i = dyaVar.c;
        for (int i2 = 0; i2 < i; i2++) {
            nh6 nh6Var = (nh6) dyaVar.b[i2];
            rjd rjdVar = nh6Var.l;
            rjdVar.b();
            rjdVar.c = true;
            w41 w41Var = nh6Var.n;
            if (w41Var != null) {
                nh6Var.h(w41Var);
            }
            nh6 nh6Var2 = rjdVar.a;
            if (nh6Var2 != null) {
                if (nh6Var2 == nh6Var) {
                    rjdVar.a = null;
                    rjdVar.d = true;
                    rjdVar.b = false;
                    rjdVar.c = false;
                    rjdVar.e = false;
                } else {
                    ji6.j("Attempting to unregister the wrong listener");
                    return;
                }
            } else {
                vrb.b("No listener register");
                return;
            }
        }
        int i3 = dyaVar.c;
        Object[] objArr = dyaVar.b;
        for (int i4 = 0; i4 < i3; i4++) {
            objArr[i4] = null;
        }
        dyaVar.c = 0;
    }
}
