package defpackage;
public class un6 extends xne {
    public static final zn2 d = new zn2((byte) 22);
    public final o7b b = new o7b();
    public boolean c = false;

    @Override
    public final void b() {
        o7b o7bVar = this.b;
        int i = o7bVar.c;
        for (int i2 = 0; i2 < i; i2++) {
            tn6 tn6Var = (tn6) o7bVar.b[i2];
            zff zffVar = tn6Var.l;
            zffVar.b();
            zffVar.c = true;
            h61 h61Var = tn6Var.n;
            if (h61Var != null) {
                tn6Var.h(h61Var);
            }
            tn6 tn6Var2 = zffVar.a;
            if (tn6Var2 != null) {
                if (tn6Var2 == tn6Var) {
                    zffVar.a = null;
                    zffVar.d = true;
                    zffVar.b = false;
                    zffVar.c = false;
                    zffVar.e = false;
                } else {
                    po6.j("Attempting to unregister the wrong listener");
                    return;
                }
            } else {
                dld.b("No listener register");
                return;
            }
        }
        int i3 = o7bVar.c;
        Object[] objArr = o7bVar.b;
        for (int i4 = 0; i4 < i3; i4++) {
            objArr[i4] = null;
        }
        o7bVar.c = 0;
    }
}
