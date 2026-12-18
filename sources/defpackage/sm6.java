package defpackage;
public class sm6 extends h2d {
    public static final en2 d = new en2((byte) 22);
    public final z5b b = new z5b();
    public boolean c = false;

    @Override
    public final void b() {
        z5b z5bVar = this.b;
        int i = z5bVar.c;
        for (int i2 = 0; i2 < i; i2++) {
            rm6 rm6Var = (rm6) z5bVar.b[i2];
            fud fudVar = rm6Var.l;
            fudVar.b();
            fudVar.c = true;
            n51 n51Var = rm6Var.n;
            if (n51Var != null) {
                rm6Var.h(n51Var);
            }
            rm6 rm6Var2 = fudVar.a;
            if (rm6Var2 != null) {
                if (rm6Var2 == rm6Var) {
                    fudVar.a = null;
                    fudVar.d = true;
                    fudVar.b = false;
                    fudVar.c = false;
                    fudVar.e = false;
                } else {
                    nn6.k("Attempting to unregister the wrong listener");
                    return;
                }
            } else {
                wzb.b("No listener register");
                return;
            }
        }
        int i3 = z5bVar.c;
        Object[] objArr = z5bVar.b;
        for (int i4 = 0; i4 < i3; i4++) {
            objArr[i4] = null;
        }
        z5bVar.c = 0;
    }
}
