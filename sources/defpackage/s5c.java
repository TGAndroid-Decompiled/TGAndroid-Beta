package defpackage;

import java.io.File;
public final class s5c implements kp7 {
    public final String a;
    public final op7 b;
    public final s67 c;

    public s5c(String str, op7 op7Var, s67 s67Var, vc2 vc2Var) {
        this.a = str;
        this.b = op7Var;
        this.c = s67Var;
    }

    @Override
    public final void didReceivedNotification(int i, int i2, Object... objArr) {
        if (!this.a.equals(objArr[0])) {
            return;
        }
        op7 op7Var = this.b;
        int i3 = op7.Y1;
        op7Var.n(this, i3);
        op7Var.n(this, op7.Z1);
        s67 s67Var = this.c;
        if (i == i3 && objArr.length > 1) {
            Object obj = objArr[1];
            if (obj instanceof File) {
                v5c.z(s67Var, ((File) obj).getAbsolutePath());
                return;
            }
        }
        v5c.o(s67Var);
    }
}
