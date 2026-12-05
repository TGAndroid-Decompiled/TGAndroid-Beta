package defpackage;
public class ef6 extends epc {
    public static final tj5 d = new tj5((byte) 21);
    public final qva b = new qva();
    public boolean c = false;

    @Override
    public final void b() {
        qva qvaVar = this.b;
        int i = qvaVar.c;
        for (int i2 = 0; i2 < i; i2++) {
            df6 df6Var = (df6) qvaVar.b[i2];
            tgd tgdVar = df6Var.l;
            tgdVar.b();
            tgdVar.c = true;
            m41 m41Var = df6Var.n;
            if (m41Var != null) {
                df6Var.h(m41Var);
            }
            df6 df6Var2 = tgdVar.a;
            if (df6Var2 != null) {
                if (df6Var2 == df6Var) {
                    tgdVar.a = null;
                    tgdVar.d = true;
                    tgdVar.b = false;
                    tgdVar.c = false;
                    tgdVar.e = false;
                } else {
                    zf6.i("Attempting to unregister the wrong listener");
                    return;
                }
            } else {
                xob.c("No listener register");
                return;
            }
        }
        int i3 = qvaVar.c;
        Object[] objArr = qvaVar.b;
        for (int i4 = 0; i4 < i3; i4++) {
            objArr[i4] = null;
        }
        qvaVar.c = 0;
    }
}
