package defpackage;

import java.util.ArrayList;
import org.telegram.messenger.Utilities;
public final class ic2 implements Runnable {
    public final byte a;
    public final jc2 b;
    public final String c;

    public ic2(jc2 jc2Var, String str, byte b) {
        this.a = b;
        this.b = jc2Var;
        this.c = str;
    }

    @Override
    public final void run() {
        switch (this.a) {
            case 0:
                jc2 jc2Var = this.b;
                String str = this.c;
                jc2Var.getClass();
                am.f3(new ic2(jc2Var, str, (byte) 1));
                return;
            default:
                jc2 jc2Var2 = this.b;
                String str2 = this.c;
                jc2Var2.f = null;
                Utilities.g.b(new wo1((Object) jc2Var2, str2, (Object) new ArrayList(jc2Var2.h.w), (byte) 16));
                return;
        }
    }
}
