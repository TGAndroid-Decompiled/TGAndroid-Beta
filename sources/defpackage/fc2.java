package defpackage;

import java.util.ArrayList;
import org.telegram.messenger.Utilities;
public final class fc2 implements Runnable {
    public final byte a;
    public final gc2 b;
    public final String c;

    public fc2(gc2 gc2Var, String str, byte b) {
        this.a = b;
        this.b = gc2Var;
        this.c = str;
    }

    @Override
    public final void run() {
        switch (this.a) {
            case 0:
                gc2 gc2Var = this.b;
                String str = this.c;
                gc2Var.getClass();
                ul.e3(new fc2(gc2Var, str, (byte) 1));
                return;
            default:
                gc2 gc2Var2 = this.b;
                String str2 = this.c;
                gc2Var2.f = null;
                Utilities.g.b(new to1(gc2Var2, str2, new ArrayList(gc2Var2.h.w), (byte) 17));
                return;
        }
    }
}
