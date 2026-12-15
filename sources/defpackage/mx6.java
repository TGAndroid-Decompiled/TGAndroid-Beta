package defpackage;

import java.util.ArrayList;
public final class mx6 implements Runnable {
    public final byte a;
    public final ny6 b;
    public final ArrayList c;
    public final String d;

    public mx6(ny6 ny6Var, ArrayList arrayList, String str, byte b) {
        this.a = b;
        this.b = ny6Var;
        this.c = arrayList;
        this.d = str;
    }

    @Override
    public final void run() {
        byte b = this.a;
        String str = this.d;
        ArrayList arrayList = this.c;
        ny6 ny6Var = this.b;
        switch (b) {
            case 0:
                bm.f3(new mx6(ny6Var, arrayList, str, (byte) 2));
                return;
            case 1:
                ny6Var.i(str, arrayList);
                return;
            default:
                ny6Var.i(str, arrayList);
                return;
        }
    }
}
