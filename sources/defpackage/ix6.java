package defpackage;

import java.util.ArrayList;
public final class ix6 implements Runnable {
    public final byte a;
    public final jy6 b;
    public final ArrayList c;
    public final String d;

    public ix6(jy6 jy6Var, ArrayList arrayList, String str, byte b) {
        this.a = b;
        this.b = jy6Var;
        this.c = arrayList;
        this.d = str;
    }

    @Override
    public final void run() {
        byte b = this.a;
        String str = this.d;
        ArrayList arrayList = this.c;
        jy6 jy6Var = this.b;
        switch (b) {
            case 0:
                bm.f3(new ix6(jy6Var, arrayList, str, (byte) 2));
                return;
            case 1:
                jy6Var.i(str, arrayList);
                return;
            default:
                jy6Var.i(str, arrayList);
                return;
        }
    }
}
