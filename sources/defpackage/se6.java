package defpackage;
public class se6 extends onc {
    public static final jj5 d = new jj5((byte) 21);
    public final cua b = new cua();
    public boolean c = false;

    @Override
    public final void b() {
        cua cuaVar = this.b;
        int i = cuaVar.c;
        for (int i2 = 0; i2 < i; i2++) {
            re6 re6Var = (re6) cuaVar.b[i2];
            efd efdVar = re6Var.l;
            efdVar.b();
            efdVar.c = true;
            l41 l41Var = re6Var.n;
            if (l41Var != null) {
                re6Var.h(l41Var);
            }
            re6 re6Var2 = efdVar.a;
            if (re6Var2 != null) {
                if (re6Var2 == re6Var) {
                    efdVar.a = null;
                    efdVar.d = true;
                    efdVar.b = false;
                    efdVar.c = false;
                    efdVar.e = false;
                } else {
                    nf6.i("Attempting to unregister the wrong listener");
                    return;
                }
            } else {
                jnb.g("No listener register");
                return;
            }
        }
        int i3 = cuaVar.c;
        Object[] objArr = cuaVar.b;
        for (int i4 = 0; i4 < i3; i4++) {
            objArr[i4] = null;
        }
        cuaVar.c = 0;
    }
}
