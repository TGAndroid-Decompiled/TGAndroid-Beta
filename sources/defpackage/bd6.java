package defpackage;
public class bd6 extends mlc {
    public static final sh5 d = new sh5((byte) 21);
    public final fsa b = new fsa();
    public boolean c = false;

    @Override
    public final void b() {
        fsa fsaVar = this.b;
        int i = fsaVar.c;
        for (int i2 = 0; i2 < i; i2++) {
            ad6 ad6Var = (ad6) fsaVar.b[i2];
            cdd cddVar = ad6Var.l;
            cddVar.b();
            cddVar.c = true;
            o31 o31Var = ad6Var.n;
            if (o31Var != null) {
                ad6Var.h(o31Var);
            }
            ad6 ad6Var2 = cddVar.a;
            if (ad6Var2 != null) {
                if (ad6Var2 == ad6Var) {
                    cddVar.a = null;
                    cddVar.d = true;
                    cddVar.b = false;
                    cddVar.c = false;
                    cddVar.e = false;
                } else {
                    wd6.i("Attempting to unregister the wrong listener");
                    return;
                }
            } else {
                llb.g("No listener register");
                return;
            }
        }
        int i3 = fsaVar.c;
        Object[] objArr = fsaVar.b;
        for (int i4 = 0; i4 < i3; i4++) {
            objArr[i4] = null;
        }
        fsaVar.c = 0;
    }
}
