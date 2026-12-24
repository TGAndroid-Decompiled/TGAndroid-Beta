package defpackage;

import java.io.File;
public final class qfc implements tw7 {
    public final String a;
    public final xw7 b;
    public final fc7 c;

    public qfc(String str, xw7 xw7Var, fc7 fc7Var, rd2 rd2Var) {
        this.a = str;
        this.b = xw7Var;
        this.c = fc7Var;
    }

    @Override
    public final void didReceivedNotification(int i, int i2, Object... objArr) {
        if (!this.a.equals(objArr[0])) {
            return;
        }
        xw7 xw7Var = this.b;
        int i3 = xw7.a2;
        xw7Var.n(this, i3);
        xw7Var.n(this, xw7.b2);
        fc7 fc7Var = this.c;
        if (i == i3 && objArr.length > 1) {
            Object obj = objArr[1];
            if (obj instanceof File) {
                tfc.D(fc7Var, ((File) obj).getAbsolutePath());
                return;
            }
        }
        tfc.r(fc7Var);
    }
}
