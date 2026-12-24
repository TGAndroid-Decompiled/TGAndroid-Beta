package defpackage;

import java.util.ArrayList;
import org.telegram.messenger.Utilities;
public final class i62 implements Runnable {
    public final byte a;
    public final j62 b;
    public final String c;
    public final int d;

    public i62(j62 j62Var, String str, int i, byte b) {
        this.a = b;
        this.b = j62Var;
        this.c = str;
        this.d = i;
    }

    @Override
    public final void run() {
        switch (this.a) {
            case 0:
                j62 j62Var = this.b;
                String str = this.c;
                int i = this.d;
                j62Var.getClass();
                cn.g3(new i62(j62Var, str, i, (byte) 1));
                return;
            default:
                j62 j62Var2 = this.b;
                String str2 = this.c;
                int i2 = this.d;
                j62Var2.getClass();
                int i3 = hwc.w0;
                Utilities.g.b(new h21(j62Var2, str2, new ArrayList(j03.r(i3).c0.values()), new ArrayList(j03.r(i3).i0), i3, i2));
                return;
        }
    }
}
