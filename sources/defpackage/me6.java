package defpackage;

import org.telegram.ui.LocalTranslate.LocalTranslate;
public final class me6 implements Runnable {
    public final byte a;
    public final re6 b;
    public final String c;

    public me6(re6 re6Var, String str, byte b) {
        this.a = b;
        this.b = re6Var;
        this.c = str;
    }

    @Override
    public final void run() {
        switch (this.a) {
            case 0:
                re6 re6Var = this.b;
                String str = this.c;
                int i = LocalTranslate.a;
                if (!re6Var.f) {
                    re6Var.e.b(str);
                    return;
                }
                return;
            default:
                re6 re6Var2 = this.b;
                String str2 = this.c;
                int i2 = LocalTranslate.a;
                if (!re6Var2.f) {
                    re6Var2.e.a(str2);
                    return;
                }
                return;
        }
    }
}
