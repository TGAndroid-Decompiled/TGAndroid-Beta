package defpackage;

import android.view.View;
public final class u9d implements ey3 {
    public final byte a;
    public final aad b;

    public u9d(aad aadVar, byte b) {
        this.a = b;
        this.b = aadVar;
    }

    @Override
    public final void a(j7b j7bVar, float f, float f2) {
        byte b = this.a;
        aad aadVar = this.b;
        switch (b) {
            case 0:
                aadVar.C = f;
                aadVar.a.invalidate();
                return;
            case 1:
                aadVar.c0 = f;
                oj2 oj2Var = aadVar.a;
                oj2Var.invalidate();
                if (oj2Var.getParent() instanceof View) {
                    ((View) oj2Var.getParent()).invalidate();
                    return;
                }
                return;
            default:
                aadVar.a0 = f;
                oj2 oj2Var2 = aadVar.a;
                oj2Var2.invalidate();
                if (oj2Var2.getParent() instanceof View) {
                    ((View) oj2Var2.getParent()).invalidate();
                    return;
                }
                return;
        }
    }
}
