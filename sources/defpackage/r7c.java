package defpackage;

import java.io.File;
public final class r7c implements gr7 {
    public final String a;
    public final kr7 b;
    public final z77 c;

    public r7c(String str, kr7 kr7Var, z77 z77Var, sc2 sc2Var) {
        this.a = str;
        this.b = kr7Var;
        this.c = z77Var;
    }

    @Override
    public final void didReceivedNotification(int i, int i2, Object... objArr) {
        if (!this.a.equals(objArr[0])) {
            return;
        }
        kr7 kr7Var = this.b;
        int i3 = kr7.Y1;
        kr7Var.n(this, i3);
        kr7Var.n(this, kr7.Z1);
        z77 z77Var = this.c;
        if (i == i3 && objArr.length > 1) {
            Object obj = objArr[1];
            if (obj instanceof File) {
                u7c.D(z77Var, ((File) obj).getAbsolutePath());
                return;
            }
        }
        u7c.r(z77Var);
    }
}
