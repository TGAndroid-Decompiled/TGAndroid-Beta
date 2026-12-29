package defpackage;

import java.util.ArrayList;
import org.telegram.messenger.Utilities;
public final class e42 implements Runnable {
    public final byte a;
    public final f42 b;
    public final String c;
    public final int d;

    public e42(f42 f42Var, String str, int i, byte b) {
        this.a = b;
        this.b = f42Var;
        this.c = str;
        this.d = i;
    }

    @Override
    public final void run() {
        switch (this.a) {
            case 0:
                f42 f42Var = this.b;
                String str = this.c;
                int i = this.d;
                f42Var.getClass();
                nm.h3(new e42(f42Var, str, i, (byte) 1));
                return;
            default:
                f42 f42Var2 = this.b;
                String str2 = this.c;
                int i2 = this.d;
                f42Var2.getClass();
                int i3 = t9f.w0;
                Utilities.g.b(new a11(f42Var2, str2, new ArrayList(jx2.r(i3).c0.values()), new ArrayList(jx2.r(i3).i0), i3, i2));
                return;
        }
    }
}
