package defpackage;

import java.io.File;
public final class onc implements f38 {
    public final String a;
    public final j38 b;
    public final fi7 c;

    public onc(String str, j38 j38Var, fi7 fi7Var, xf2 xf2Var) {
        this.a = str;
        this.b = j38Var;
        this.c = fi7Var;
    }

    @Override
    public final void didReceivedNotification(int i, int i2, Object... objArr) {
        if (!this.a.equals(objArr[0])) {
            return;
        }
        j38 j38Var = this.b;
        int i3 = j38.a2;
        j38Var.n(this, i3);
        j38Var.n(this, j38.b2);
        fi7 fi7Var = this.c;
        if (i == i3 && objArr.length > 1) {
            Object obj = objArr[1];
            if (obj instanceof File) {
                rnc.D(fi7Var, ((File) obj).getAbsolutePath());
                return;
            }
        }
        rnc.r(fi7Var);
    }
}
