package defpackage;

import org.telegram.ui.LocalTranslate.LocalTranslate;
public final class ai6 implements Runnable {
    public final byte a;
    public final fi6 b;
    public final String c;

    public ai6(fi6 fi6Var, String str, byte b) {
        this.a = b;
        this.b = fi6Var;
        this.c = str;
    }

    @Override
    public final void run() {
        switch (this.a) {
            case 0:
                fi6 fi6Var = this.b;
                String str = this.c;
                int i = LocalTranslate.a;
                if (!fi6Var.f) {
                    fi6Var.e.b(str);
                    return;
                }
                return;
            default:
                fi6 fi6Var2 = this.b;
                String str2 = this.c;
                int i2 = LocalTranslate.a;
                if (!fi6Var2.f) {
                    fi6Var2.e.a(str2);
                    return;
                }
                return;
        }
    }
}
