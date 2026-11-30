package defpackage;

import java.util.ArrayList;
import org.telegram.messenger.Utilities;
public final class b32 implements Runnable {
    public final byte a;
    public final c32 b;
    public final String c;
    public final int d;

    public b32(c32 c32Var, String str, int i, byte b) {
        this.a = b;
        this.b = c32Var;
        this.c = str;
        this.d = i;
    }

    @Override
    public final void run() {
        switch (this.a) {
            case 0:
                c32 c32Var = this.b;
                String str = this.c;
                int i = this.d;
                c32Var.getClass();
                gl.d3(new b32(c32Var, str, i, (byte) 1));
                return;
            default:
                c32 c32Var2 = this.b;
                String str2 = this.c;
                int i2 = this.d;
                c32Var2.getClass();
                int i3 = pdc.t0;
                Utilities.g.c(new jz0(c32Var2, str2, new ArrayList(uv2.r(i3).Z.values()), new ArrayList(uv2.r(i3).f0), i3, i2));
                return;
        }
    }
}
