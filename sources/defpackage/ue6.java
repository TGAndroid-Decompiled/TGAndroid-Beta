package defpackage;
public class ue6 extends pnc {
    public static final lj5 d = new lj5((byte) 21);
    public final dua b = new dua();
    public boolean c = false;

    @Override
    public final void b() {
        dua duaVar = this.b;
        int i = duaVar.c;
        for (int i2 = 0; i2 < i; i2++) {
            te6 te6Var = (te6) duaVar.b[i2];
            efd efdVar = te6Var.l;
            efdVar.b();
            efdVar.c = true;
            m41 m41Var = te6Var.n;
            if (m41Var != null) {
                te6Var.h(m41Var);
            }
            te6 te6Var2 = efdVar.a;
            if (te6Var2 != null) {
                if (te6Var2 == te6Var) {
                    efdVar.a = null;
                    efdVar.d = true;
                    efdVar.b = false;
                    efdVar.c = false;
                    efdVar.e = false;
                } else {
                    pf6.i("Attempting to unregister the wrong listener");
                    return;
                }
            } else {
                knb.g("No listener register");
                return;
            }
        }
        int i3 = duaVar.c;
        Object[] objArr = duaVar.b;
        for (int i4 = 0; i4 < i3; i4++) {
            objArr[i4] = null;
        }
        duaVar.c = 0;
    }
}
