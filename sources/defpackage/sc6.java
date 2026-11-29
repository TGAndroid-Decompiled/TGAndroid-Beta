package defpackage;
public class sc6 extends qkc {
    public static final jh5 d = new jh5((byte) 21);
    public final gra b = new gra();
    public boolean c = false;

    @Override
    public final void b() {
        gra graVar = this.b;
        int i = graVar.c;
        for (int i2 = 0; i2 < i; i2++) {
            rc6 rc6Var = (rc6) graVar.b[i2];
            wbd wbdVar = rc6Var.l;
            wbdVar.b();
            wbdVar.c = true;
            n41 n41Var = rc6Var.n;
            if (n41Var != null) {
                rc6Var.h(n41Var);
            }
            rc6 rc6Var2 = wbdVar.a;
            if (rc6Var2 != null) {
                if (rc6Var2 == rc6Var) {
                    wbdVar.a = null;
                    wbdVar.d = true;
                    wbdVar.b = false;
                    wbdVar.c = false;
                    wbdVar.e = false;
                } else {
                    no5.i("Attempting to unregister the wrong listener");
                    return;
                }
            } else {
                okb.g("No listener register");
                return;
            }
        }
        int i3 = graVar.c;
        Object[] objArr = graVar.b;
        for (int i4 = 0; i4 < i3; i4++) {
            objArr[i4] = null;
        }
        graVar.c = 0;
    }
}
