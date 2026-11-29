package defpackage;

import java.util.ArrayList;
public final class et6 implements Runnable {
    public final byte a;
    public final fu6 b;
    public final ArrayList c;
    public final String d;

    public et6(fu6 fu6Var, ArrayList arrayList, String str, byte b) {
        this.a = b;
        this.b = fu6Var;
        this.c = arrayList;
        this.d = str;
    }

    @Override
    public final void run() {
        byte b = this.a;
        String str = this.d;
        ArrayList arrayList = this.c;
        fu6 fu6Var = this.b;
        switch (b) {
            case 0:
                hm.c3(new et6(fu6Var, arrayList, str, (byte) 2));
                return;
            case 1:
                fu6Var.c(str, arrayList);
                return;
            default:
                fu6Var.c(str, arrayList);
                return;
        }
    }
}
