package defpackage;

import java.util.ArrayList;
public final class ox6 implements Runnable {
    public final byte a;
    public final py6 b;
    public final ArrayList c;
    public final String d;

    public ox6(py6 py6Var, ArrayList arrayList, String str, byte b) {
        this.a = b;
        this.b = py6Var;
        this.c = arrayList;
        this.d = str;
    }

    @Override
    public final void run() {
        byte b = this.a;
        String str = this.d;
        ArrayList arrayList = this.c;
        py6 py6Var = this.b;
        switch (b) {
            case 0:
                bm.f3(new ox6(py6Var, arrayList, str, (byte) 2));
                return;
            case 1:
                py6Var.i(str, arrayList);
                return;
            default:
                py6Var.i(str, arrayList);
                return;
        }
    }
}
