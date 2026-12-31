package defpackage;

import java.util.ArrayList;
import org.telegram.messenger.Utilities;
public final class va2 implements Runnable {
    public final byte a;
    public final q32 b;
    public final String c;

    public va2(q32 q32Var, String str, byte b) {
        this.a = b;
        this.b = q32Var;
        this.c = str;
    }

    @Override
    public final void run() {
        switch (this.a) {
            case 0:
                q32 q32Var = this.b;
                String str = this.c;
                q32Var.getClass();
                pm.h3(new va2(q32Var, str, (byte) 1));
                return;
            default:
                q32 q32Var2 = this.b;
                String str2 = this.c;
                q32Var2.h = null;
                Utilities.g.b(new qo1((Object) q32Var2, str2, (Object) new ArrayList(((wa2) q32Var2.n).w), (byte) 16));
                return;
        }
    }
}
