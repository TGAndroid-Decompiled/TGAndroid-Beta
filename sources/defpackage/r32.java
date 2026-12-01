package defpackage;

import java.util.ArrayList;
import org.telegram.messenger.Utilities;
public final class r32 implements Runnable {
    public final byte a;
    public final s32 b;
    public final String c;
    public final int d;

    public r32(s32 s32Var, String str, int i, byte b) {
        this.a = b;
        this.b = s32Var;
        this.c = str;
        this.d = i;
    }

    @Override
    public final void run() {
        switch (this.a) {
            case 0:
                s32 s32Var = this.b;
                String str = this.c;
                int i = this.d;
                s32Var.getClass();
                gl.d3(new r32(s32Var, str, i, (byte) 1));
                return;
            default:
                s32 s32Var2 = this.b;
                String str2 = this.c;
                int i2 = this.d;
                s32Var2.getClass();
                int i3 = dgc.t0;
                Utilities.g.c(new uz0(s32Var2, str2, new ArrayList(pw2.r(i3).Z.values()), new ArrayList(pw2.r(i3).f0), i3, i2));
                return;
        }
    }
}
