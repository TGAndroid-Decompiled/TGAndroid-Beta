package defpackage;
public class jh6 extends orc {
    public static final xl5 d = new xl5((byte) 21);
    public final xxa b = new xxa();
    public boolean c = false;

    @Override
    public final void b() {
        xxa xxaVar = this.b;
        int i = xxaVar.c;
        for (int i2 = 0; i2 < i; i2++) {
            ih6 ih6Var = (ih6) xxaVar.b[i2];
            ejd ejdVar = ih6Var.l;
            ejdVar.b();
            ejdVar.c = true;
            w41 w41Var = ih6Var.n;
            if (w41Var != null) {
                ih6Var.h(w41Var);
            }
            ih6 ih6Var2 = ejdVar.a;
            if (ih6Var2 != null) {
                if (ih6Var2 == ih6Var) {
                    ejdVar.a = null;
                    ejdVar.d = true;
                    ejdVar.b = false;
                    ejdVar.c = false;
                    ejdVar.e = false;
                } else {
                    ei6.j("Attempting to unregister the wrong listener");
                    return;
                }
            } else {
                irb.b("No listener register");
                return;
            }
        }
        int i3 = xxaVar.c;
        Object[] objArr = xxaVar.b;
        for (int i4 = 0; i4 < i3; i4++) {
            objArr[i4] = null;
        }
        xxaVar.c = 0;
    }
}
