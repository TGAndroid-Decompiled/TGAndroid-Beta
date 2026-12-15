package defpackage;
public class mh6 extends yrc {
    public static final am5 d = new am5((byte) 21);
    public final bya b = new bya();
    public boolean c = false;

    @Override
    public final void b() {
        bya byaVar = this.b;
        int i = byaVar.c;
        for (int i2 = 0; i2 < i; i2++) {
            lh6 lh6Var = (lh6) byaVar.b[i2];
            pjd pjdVar = lh6Var.l;
            pjdVar.b();
            pjdVar.c = true;
            w41 w41Var = lh6Var.n;
            if (w41Var != null) {
                lh6Var.h(w41Var);
            }
            lh6 lh6Var2 = pjdVar.a;
            if (lh6Var2 != null) {
                if (lh6Var2 == lh6Var) {
                    pjdVar.a = null;
                    pjdVar.d = true;
                    pjdVar.b = false;
                    pjdVar.c = false;
                    pjdVar.e = false;
                } else {
                    hi6.j("Attempting to unregister the wrong listener");
                    return;
                }
            } else {
                trb.b("No listener register");
                return;
            }
        }
        int i3 = byaVar.c;
        Object[] objArr = byaVar.b;
        for (int i4 = 0; i4 < i3; i4++) {
            objArr[i4] = null;
        }
        byaVar.c = 0;
    }
}
