package defpackage;

import java.util.ArrayList;
public final class uy6 implements Runnable {
    public final byte a;
    public final wz6 b;
    public final ArrayList c;
    public final String d;

    public uy6(wz6 wz6Var, ArrayList arrayList, String str, byte b) {
        this.a = b;
        this.b = wz6Var;
        this.c = arrayList;
        this.d = str;
    }

    @Override
    public final void run() {
        byte b = this.a;
        String str = this.d;
        ArrayList arrayList = this.c;
        wz6 wz6Var = this.b;
        switch (b) {
            case 0:
                nm.h3(new uy6(wz6Var, arrayList, str, (byte) 2));
                return;
            case 1:
                wz6Var.c(str, arrayList);
                return;
            default:
                wz6Var.c(str, arrayList);
                return;
        }
    }
}
