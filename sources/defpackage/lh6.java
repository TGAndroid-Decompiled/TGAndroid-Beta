package defpackage;
public class lh6 extends wrc {
    public static final zl5 d = new zl5((byte) 21);
    public final aya b = new aya();
    public boolean c = false;

    @Override
    public final void b() {
        aya ayaVar = this.b;
        int i = ayaVar.c;
        for (int i2 = 0; i2 < i; i2++) {
            kh6 kh6Var = (kh6) ayaVar.b[i2];
            njd njdVar = kh6Var.l;
            njdVar.b();
            njdVar.c = true;
            w41 w41Var = kh6Var.n;
            if (w41Var != null) {
                kh6Var.h(w41Var);
            }
            kh6 kh6Var2 = njdVar.a;
            if (kh6Var2 != null) {
                if (kh6Var2 == kh6Var) {
                    njdVar.a = null;
                    njdVar.d = true;
                    njdVar.b = false;
                    njdVar.c = false;
                    njdVar.e = false;
                } else {
                    gi6.j("Attempting to unregister the wrong listener");
                    return;
                }
            } else {
                prb.b("No listener register");
                return;
            }
        }
        int i3 = ayaVar.c;
        Object[] objArr = ayaVar.b;
        for (int i4 = 0; i4 < i3; i4++) {
            objArr[i4] = null;
        }
        ayaVar.c = 0;
    }
}
