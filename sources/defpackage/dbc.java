package defpackage;

import java.io.File;
public final class dbc implements zu7 {
    public final String a;
    public final dv7 b;
    public final pa7 c;

    public dbc(String str, dv7 dv7Var, pa7 pa7Var, pd2 pd2Var) {
        this.a = str;
        this.b = dv7Var;
        this.c = pa7Var;
    }

    @Override
    public final void didReceivedNotification(int i, int i2, Object... objArr) {
        if (!this.a.equals(objArr[0])) {
            return;
        }
        dv7 dv7Var = this.b;
        int i3 = dv7.a2;
        dv7Var.n(this, i3);
        dv7Var.n(this, dv7.b2);
        pa7 pa7Var = this.c;
        if (i == i3 && objArr.length > 1) {
            Object obj = objArr[1];
            if (obj instanceof File) {
                gbc.D(pa7Var, ((File) obj).getAbsolutePath());
                return;
            }
        }
        gbc.r(pa7Var);
    }
}
