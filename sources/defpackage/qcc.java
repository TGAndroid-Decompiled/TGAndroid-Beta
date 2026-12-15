package defpackage;

import java.io.File;
public final class qcc implements kv7 {
    public final String a;
    public final ov7 b;
    public final xa7 c;

    public qcc(String str, ov7 ov7Var, xa7 xa7Var, sd2 sd2Var) {
        this.a = str;
        this.b = ov7Var;
        this.c = xa7Var;
    }

    @Override
    public final void didReceivedNotification(int i, int i2, Object... objArr) {
        if (!this.a.equals(objArr[0])) {
            return;
        }
        ov7 ov7Var = this.b;
        int i3 = ov7.a2;
        ov7Var.n(this, i3);
        ov7Var.n(this, ov7.b2);
        xa7 xa7Var = this.c;
        if (i == i3 && objArr.length > 1) {
            Object obj = objArr[1];
            if (obj instanceof File) {
                tcc.D(xa7Var, ((File) obj).getAbsolutePath());
                return;
            }
        }
        tcc.r(xa7Var);
    }
}
