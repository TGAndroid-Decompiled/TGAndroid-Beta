package defpackage;

import java.util.ArrayList;
public final class ov6 implements Runnable {
    public final byte a;
    public final pw6 b;
    public final ArrayList c;
    public final String d;

    public ov6(pw6 pw6Var, ArrayList arrayList, String str, byte b) {
        this.a = b;
        this.b = pw6Var;
        this.c = arrayList;
        this.d = str;
    }

    @Override
    public final void run() {
        byte b = this.a;
        String str = this.d;
        ArrayList arrayList = this.c;
        pw6 pw6Var = this.b;
        switch (b) {
            case 0:
                pl.e3(new ov6(pw6Var, arrayList, str, (byte) 2));
                return;
            case 1:
                pw6Var.e(str, arrayList);
                return;
            default:
                pw6Var.e(str, arrayList);
                return;
        }
    }
}
