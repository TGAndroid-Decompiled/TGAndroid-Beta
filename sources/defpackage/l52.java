package defpackage;

import java.util.ArrayList;
import org.telegram.messenger.Utilities;
public final class l52 implements Runnable {
    public final byte a;
    public final m52 b;
    public final String c;
    public final int d;

    public l52(m52 m52Var, String str, int i, byte b) {
        this.a = b;
        this.b = m52Var;
        this.c = str;
        this.d = i;
    }

    @Override
    public final void run() {
        switch (this.a) {
            case 0:
                m52 m52Var = this.b;
                String str = this.c;
                int i = this.d;
                m52Var.getClass();
                cm.f3(new l52(m52Var, str, i, (byte) 1));
                return;
            default:
                m52 m52Var2 = this.b;
                String str2 = this.c;
                int i2 = this.d;
                m52Var2.getClass();
                int i3 = ztc.w0;
                Utilities.g.b(new h11(m52Var2, str2, new ArrayList(gz2.r(i3).c0.values()), new ArrayList(gz2.r(i3).i0), i3, i2));
                return;
        }
    }
}
