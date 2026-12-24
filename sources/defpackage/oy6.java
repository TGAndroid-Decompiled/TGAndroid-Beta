package defpackage;

import java.util.ArrayList;
public final class oy6 implements Runnable {
    public final byte a;
    public final rz6 b;
    public final ArrayList c;
    public final String d;

    public oy6(rz6 rz6Var, ArrayList arrayList, String str, byte b) {
        this.a = b;
        this.b = rz6Var;
        this.c = arrayList;
        this.d = str;
    }

    @Override
    public final void run() {
        byte b = this.a;
        String str = this.d;
        ArrayList arrayList = this.c;
        rz6 rz6Var = this.b;
        switch (b) {
            case 0:
                bm.g3(new oy6(rz6Var, arrayList, str, (byte) 2));
                return;
            case 1:
                rz6Var.c(str, arrayList);
                return;
            default:
                rz6Var.c(str, arrayList);
                return;
        }
    }
}
