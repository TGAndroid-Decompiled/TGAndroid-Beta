package defpackage;

import java.io.File;
public final class gmc implements r28 {
    public final String a;
    public final v28 b;
    public final qh7 c;

    public gmc(String str, v28 v28Var, qh7 qh7Var, wf2 wf2Var) {
        this.a = str;
        this.b = v28Var;
        this.c = qh7Var;
    }

    @Override
    public final void didReceivedNotification(int i, int i2, Object... objArr) {
        if (!this.a.equals(objArr[0])) {
            return;
        }
        v28 v28Var = this.b;
        int i3 = v28.a2;
        v28Var.n(this, i3);
        v28Var.n(this, v28.b2);
        qh7 qh7Var = this.c;
        if (i == i3 && objArr.length > 1) {
            Object obj = objArr[1];
            if (obj instanceof File) {
                jmc.D(qh7Var, ((File) obj).getAbsolutePath());
                return;
            }
        }
        jmc.r(qh7Var);
    }
}
