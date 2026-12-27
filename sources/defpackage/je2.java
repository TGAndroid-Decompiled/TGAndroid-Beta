package defpackage;

import java.util.ArrayList;
import org.telegram.messenger.Utilities;
public final class je2 implements Runnable {
    public final byte a;
    public final ke2 b;
    public final String c;

    public je2(ke2 ke2Var, String str, byte b) {
        this.a = b;
        this.b = ke2Var;
        this.c = str;
    }

    @Override
    public final void run() {
        switch (this.a) {
            case 0:
                ke2 ke2Var = this.b;
                String str = this.c;
                ke2Var.getClass();
                an.h3(new je2(ke2Var, str, (byte) 1));
                return;
            default:
                ke2 ke2Var2 = this.b;
                String str2 = this.c;
                ke2Var2.f = null;
                Utilities.g.b(new dr1(ke2Var2, str2, new ArrayList(ke2Var2.h.w), (byte) 15));
                return;
        }
    }
}
