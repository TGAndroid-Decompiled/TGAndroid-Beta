package defpackage;

import java.io.File;
public final class s6e implements a38 {
    public final String a;
    public final e38 b;
    public final vh7 c;

    public s6e(String str, e38 e38Var, vh7 vh7Var, pf2 pf2Var) {
        this.a = str;
        this.b = e38Var;
        this.c = vh7Var;
    }

    @Override
    public final void didReceivedNotification(int i, int i2, Object... objArr) {
        if (!this.a.equals(objArr[0])) {
            return;
        }
        e38 e38Var = this.b;
        int i3 = e38.a2;
        e38Var.n(this, i3);
        e38Var.n(this, e38.b2);
        vh7 vh7Var = this.c;
        if (i == i3 && objArr.length > 1) {
            Object obj = objArr[1];
            if (obj instanceof File) {
                v6e.D(vh7Var, ((File) obj).getAbsolutePath());
                return;
            }
        }
        v6e.r(vh7Var);
    }
}
