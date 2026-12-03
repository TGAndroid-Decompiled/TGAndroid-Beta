package defpackage;

import java.io.File;
public final class o8c implements zr7 {
    public final String a;
    public final ds7 b;
    public final s87 c;

    public o8c(String str, ds7 ds7Var, s87 s87Var, fd2 fd2Var) {
        this.a = str;
        this.b = ds7Var;
        this.c = s87Var;
    }

    @Override
    public final void didReceivedNotification(int i, int i2, Object... objArr) {
        if (!this.a.equals(objArr[0])) {
            return;
        }
        ds7 ds7Var = this.b;
        int i3 = ds7.Y1;
        ds7Var.n(this, i3);
        ds7Var.n(this, ds7.Z1);
        s87 s87Var = this.c;
        if (i == i3 && objArr.length > 1) {
            Object obj = objArr[1];
            if (obj instanceof File) {
                r8c.D(s87Var, ((File) obj).getAbsolutePath());
                return;
            }
        }
        r8c.r(s87Var);
    }
}
