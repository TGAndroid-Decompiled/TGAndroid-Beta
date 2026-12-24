package defpackage;
public class ai6 extends hvc {
    public static final nm5 d = new nm5((byte) 21);
    public final b0b b = new b0b();
    public boolean c = false;

    @Override
    public final void b() {
        b0b b0bVar = this.b;
        int i = b0bVar.c;
        for (int i2 = 0; i2 < i; i2++) {
            zh6 zh6Var = (zh6) b0bVar.b[i2];
            zmd zmdVar = zh6Var.l;
            zmdVar.b();
            zmdVar.c = true;
            t41 t41Var = zh6Var.n;
            if (t41Var != null) {
                zh6Var.h(t41Var);
            }
            zh6 zh6Var2 = zmdVar.a;
            if (zh6Var2 != null) {
                if (zh6Var2 == zh6Var) {
                    zmdVar.a = null;
                    zmdVar.d = true;
                    zmdVar.b = false;
                    zmdVar.c = false;
                    zmdVar.e = false;
                } else {
                    vi6.i("Attempting to unregister the wrong listener");
                    return;
                }
            } else {
                cub.b("No listener register");
                return;
            }
        }
        int i3 = b0bVar.c;
        Object[] objArr = b0bVar.b;
        for (int i4 = 0; i4 < i3; i4++) {
            objArr[i4] = null;
        }
        b0bVar.c = 0;
    }
}
