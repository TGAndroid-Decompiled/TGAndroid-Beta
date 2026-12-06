package defpackage;

import java.io.File;
public final class jac implements ut7 {
    public final String a;
    public final yt7 b;
    public final k97 c;

    public jac(String str, yt7 yt7Var, k97 k97Var, kd2 kd2Var) {
        this.a = str;
        this.b = yt7Var;
        this.c = k97Var;
    }

    @Override
    public final void didReceivedNotification(int i, int i2, Object... objArr) {
        if (!this.a.equals(objArr[0])) {
            return;
        }
        yt7 yt7Var = this.b;
        int i3 = yt7.a2;
        yt7Var.n(this, i3);
        yt7Var.n(this, yt7.b2);
        k97 k97Var = this.c;
        if (i == i3 && objArr.length > 1) {
            Object obj = objArr[1];
            if (obj instanceof File) {
                mac.D(k97Var, ((File) obj).getAbsolutePath());
                return;
            }
        }
        mac.r(k97Var);
    }
}
