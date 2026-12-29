package defpackage;

import android.text.style.URLSpan;
public final class mo1 implements ubf {
    public final byte a;
    public final yv1 b;
    public final dc7 c;

    public mo1(yv1 yv1Var, dc7 dc7Var, byte b) {
        this.a = b;
        this.b = yv1Var;
        this.c = dc7Var;
    }

    @Override
    public final void a(Object obj) {
        byte b = this.a;
        dc7 dc7Var = this.c;
        yv1 yv1Var = this.b;
        switch (b) {
            case 0:
                zuc c = ((ne7) obj).c();
                if (dc7Var != null && dc7Var.k != null) {
                    yv1Var.getMessagesController().e(dc7Var, c);
                    return;
                }
                return;
            default:
                yv1Var.t6((URLSpan) obj, true, dc7Var, null);
                return;
        }
    }
}
