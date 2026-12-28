package defpackage;

import java.io.File;
public final class uxe implements uv7 {
    public final String a;
    public final yv7 b;
    public final xa7 c;

    public uxe(String str, yv7 yv7Var, xa7 xa7Var, hd2 hd2Var) {
        this.a = str;
        this.b = yv7Var;
        this.c = xa7Var;
    }

    @Override
    public final void didReceivedNotification(int i, int i2, Object... objArr) {
        if (!this.a.equals(objArr[0])) {
            return;
        }
        yv7 yv7Var = this.b;
        int i3 = yv7.a2;
        yv7Var.n(this, i3);
        yv7Var.n(this, yv7.b2);
        xa7 xa7Var = this.c;
        if (i == i3 && objArr.length > 1) {
            Object obj = objArr[1];
            if (obj instanceof File) {
                xxe.D(xa7Var, ((File) obj).getAbsolutePath());
                return;
            }
        }
        xxe.r(xa7Var);
    }
}
