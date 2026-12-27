package defpackage;

import java.util.ArrayList;
import org.telegram.messenger.Utilities;
public final class b62 implements Runnable {
    public final byte a;
    public final c62 b;
    public final String c;
    public final int d;

    public b62(c62 c62Var, String str, int i, byte b) {
        this.a = b;
        this.b = c62Var;
        this.c = str;
        this.d = i;
    }

    @Override
    public final void run() {
        switch (this.a) {
            case 0:
                c62 c62Var = this.b;
                String str = this.c;
                int i = this.d;
                c62Var.getClass();
                an.h3(new b62(c62Var, str, i, (byte) 1));
                return;
            default:
                c62 c62Var2 = this.b;
                String str2 = this.c;
                int i2 = this.d;
                c62Var2.getClass();
                int i3 = mfe.w0;
                Utilities.g.b(new b21(c62Var2, str2, new ArrayList(b03.r(i3).c0.values()), new ArrayList(b03.r(i3).i0), i3, i2));
                return;
        }
    }
}
