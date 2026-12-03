package defpackage;

import java.io.File;
public final class p8c implements as7 {
    public final String a;
    public final es7 b;
    public final u87 c;

    public p8c(String str, es7 es7Var, u87 u87Var, gd2 gd2Var) {
        this.a = str;
        this.b = es7Var;
        this.c = u87Var;
    }

    @Override
    public final void didReceivedNotification(int i, int i2, Object... objArr) {
        if (!this.a.equals(objArr[0])) {
            return;
        }
        es7 es7Var = this.b;
        int i3 = es7.Y1;
        es7Var.n(this, i3);
        es7Var.n(this, es7.Z1);
        u87 u87Var = this.c;
        if (i == i3 && objArr.length > 1) {
            Object obj = objArr[1];
            if (obj instanceof File) {
                s8c.D(u87Var, ((File) obj).getAbsolutePath());
                return;
            }
        }
        s8c.r(u87Var);
    }
}
