package defpackage;

import java.io.File;
public final class u7c implements jr7 {
    public final String a;
    public final nr7 b;
    public final a87 c;

    public u7c(String str, nr7 nr7Var, a87 a87Var, sc2 sc2Var) {
        this.a = str;
        this.b = nr7Var;
        this.c = a87Var;
    }

    @Override
    public final void didReceivedNotification(int i, int i2, Object... objArr) {
        if (!this.a.equals(objArr[0])) {
            return;
        }
        nr7 nr7Var = this.b;
        int i3 = nr7.Y1;
        nr7Var.n(this, i3);
        nr7Var.n(this, nr7.Z1);
        a87 a87Var = this.c;
        if (i == i3 && objArr.length > 1) {
            Object obj = objArr[1];
            if (obj instanceof File) {
                x7c.D(a87Var, ((File) obj).getAbsolutePath());
                return;
            }
        }
        x7c.r(a87Var);
    }
}
