package defpackage;

import java.util.ArrayList;
import org.telegram.messenger.Utilities;
public final class a32 implements Runnable {
    public final byte a;
    public final b32 b;
    public final String c;
    public final int d;

    public a32(b32 b32Var, String str, int i, byte b) {
        this.a = b;
        this.b = b32Var;
        this.c = str;
        this.d = i;
    }

    @Override
    public final void run() {
        switch (this.a) {
            case 0:
                b32 b32Var = this.b;
                String str = this.c;
                int i = this.d;
                b32Var.getClass();
                pm.h3(new a32(b32Var, str, i, (byte) 1));
                return;
            default:
                b32 b32Var2 = this.b;
                String str2 = this.c;
                int i2 = this.d;
                b32Var2.getClass();
                int i3 = zhf.w0;
                Utilities.g.b(new p01(b32Var2, str2, new ArrayList(uv2.r(i3).c0.values()), new ArrayList(uv2.r(i3).i0), i3, i2));
                return;
        }
    }
}
