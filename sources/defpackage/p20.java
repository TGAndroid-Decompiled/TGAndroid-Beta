package defpackage;

import java.util.ArrayList;
import org.telegram.messenger.Utilities;
public final class p20 implements Runnable {
    public final byte a;
    public final r20 b;
    public final String c;

    public p20(r20 r20Var, String str, byte b) {
        this.a = b;
        this.b = r20Var;
        this.c = str;
    }

    @Override
    public final void run() {
        switch (this.a) {
            case 0:
                r20 r20Var = this.b;
                String str = this.c;
                r20Var.f = null;
                gl.d3(new p20(r20Var, str, (byte) 1));
                return;
            default:
                r20 r20Var2 = this.b;
                String str2 = this.c;
                r20Var2.getClass();
                Utilities.g.c(new q20(r20Var2, str2, new ArrayList(r20Var2.n.m2)));
                return;
        }
    }
}
