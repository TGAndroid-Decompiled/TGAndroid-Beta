package defpackage;

import java.util.ArrayList;
public final class cv6 implements Runnable {
    public final byte a;
    public final dw6 b;
    public final ArrayList c;
    public final String d;

    public cv6(dw6 dw6Var, ArrayList arrayList, String str, byte b) {
        this.a = b;
        this.b = dw6Var;
        this.c = arrayList;
        this.d = str;
    }

    @Override
    public final void run() {
        byte b = this.a;
        String str = this.d;
        ArrayList arrayList = this.c;
        dw6 dw6Var = this.b;
        switch (b) {
            case 0:
                ol.d3(new cv6(dw6Var, arrayList, str, (byte) 2));
                return;
            case 1:
                dw6Var.b(str, arrayList);
                return;
            default:
                dw6Var.b(str, arrayList);
                return;
        }
    }
}
