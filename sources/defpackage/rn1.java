package defpackage;

import android.text.style.URLSpan;
public final class rn1 implements yjf {
    public final byte a;
    public final wu1 b;
    public final z77 c;

    public rn1(wu1 wu1Var, z77 z77Var, byte b) {
        this.a = b;
        this.b = wu1Var;
        this.c = z77Var;
    }

    @Override
    public final void a(Object obj) {
        byte b = this.a;
        z77 z77Var = this.c;
        wu1 wu1Var = this.b;
        switch (b) {
            case 0:
                b1d c = ((ha7) obj).c();
                if (z77Var != null && z77Var.k != null) {
                    wu1Var.getMessagesController().e(z77Var, c);
                    return;
                }
                return;
            default:
                wu1Var.t6((URLSpan) obj, true, z77Var, null);
                return;
        }
    }
}
