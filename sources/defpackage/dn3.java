package defpackage;

import java.util.ArrayList;
public final class dn3 implements Runnable {
    public final byte a;
    public final en3 b;

    public dn3(en3 en3Var, byte b) {
        this.a = b;
        this.b = en3Var;
    }

    @Override
    public final void run() {
        byte b = this.a;
        en3 en3Var = this.b;
        switch (b) {
            case 0:
                en3Var.c = false;
                en3Var.b.run();
                ArrayList arrayList = en3Var.h;
                if (arrayList.isEmpty() || System.currentTimeMillis() - en3Var.f > 3600000) {
                    arrayList.clear();
                    en3Var.e = false;
                    en3Var.g = null;
                    en3Var.a();
                    return;
                }
                return;
            default:
                en3Var.i = false;
                return;
        }
    }
}
