package defpackage;

import java.io.File;
public final class klc implements r18 {
    public final String a;
    public final v18 b;
    public final ug7 c;

    public klc(String str, v18 v18Var, ug7 ug7Var, ve2 ve2Var) {
        this.a = str;
        this.b = v18Var;
        this.c = ug7Var;
    }

    @Override
    public final void didReceivedNotification(int i, int i2, Object... objArr) {
        if (!this.a.equals(objArr[0])) {
            return;
        }
        v18 v18Var = this.b;
        int i3 = v18.a2;
        v18Var.n(this, i3);
        v18Var.n(this, v18.b2);
        ug7 ug7Var = this.c;
        if (i == i3 && objArr.length > 1) {
            Object obj = objArr[1];
            if (obj instanceof File) {
                nlc.D(ug7Var, ((File) obj).getAbsolutePath());
                return;
            }
        }
        nlc.r(ug7Var);
    }
}
