package defpackage;

import java.io.File;
public final class bdc implements qv7 {
    public final String a;
    public final uv7 b;
    public final db7 c;

    public bdc(String str, uv7 uv7Var, db7 db7Var, sd2 sd2Var) {
        this.a = str;
        this.b = uv7Var;
        this.c = db7Var;
    }

    @Override
    public final void didReceivedNotification(int i, int i2, Object... objArr) {
        if (!this.a.equals(objArr[0])) {
            return;
        }
        uv7 uv7Var = this.b;
        int i3 = uv7.a2;
        uv7Var.n(this, i3);
        uv7Var.n(this, uv7.b2);
        db7 db7Var = this.c;
        if (i == i3 && objArr.length > 1) {
            Object obj = objArr[1];
            if (obj instanceof File) {
                edc.D(db7Var, ((File) obj).getAbsolutePath());
                return;
            }
        }
        edc.r(db7Var);
    }
}
