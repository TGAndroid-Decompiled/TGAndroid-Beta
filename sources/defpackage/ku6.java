package defpackage;

import java.util.ArrayList;
public final class ku6 implements Runnable {
    public final byte a;
    public final lv6 b;
    public final ArrayList c;
    public final String d;

    public ku6(lv6 lv6Var, ArrayList arrayList, String str, byte b) {
        this.a = b;
        this.b = lv6Var;
        this.c = arrayList;
        this.d = str;
    }

    @Override
    public final void run() {
        byte b = this.a;
        String str = this.d;
        ArrayList arrayList = this.c;
        lv6 lv6Var = this.b;
        switch (b) {
            case 0:
                gl.d3(new ku6(lv6Var, arrayList, str, (byte) 2));
                return;
            case 1:
                lv6Var.f(str, arrayList);
                return;
            default:
                lv6Var.f(str, arrayList);
                return;
        }
    }
}
