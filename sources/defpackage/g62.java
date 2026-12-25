package defpackage;

import java.util.ArrayList;
import org.telegram.messenger.Utilities;
public final class g62 implements Runnable {
    public final byte a;
    public final h62 b;
    public final String c;
    public final int d;

    public g62(h62 h62Var, String str, int i, byte b) {
        this.a = b;
        this.b = h62Var;
        this.c = str;
        this.d = i;
    }

    @Override
    public final void run() {
        switch (this.a) {
            case 0:
                h62 h62Var = this.b;
                String str = this.c;
                int i = this.d;
                h62Var.getClass();
                cn.g3(new g62(h62Var, str, i, (byte) 1));
                return;
            default:
                h62 h62Var2 = this.b;
                String str2 = this.c;
                int i2 = this.d;
                h62Var2.getClass();
                int i3 = yuc.w0;
                Utilities.g.b(new f21(h62Var2, str2, new ArrayList(h03.r(i3).c0.values()), new ArrayList(h03.r(i3).i0), i3, i2));
                return;
        }
    }
}
