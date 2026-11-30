package defpackage;

import java.util.ArrayList;
public final class mt6 implements Runnable {
    public final byte a;
    public final nu6 b;
    public final ArrayList c;
    public final String d;

    public mt6(nu6 nu6Var, ArrayList arrayList, String str, byte b) {
        this.a = b;
        this.b = nu6Var;
        this.c = arrayList;
        this.d = str;
    }

    @Override
    public final void run() {
        byte b = this.a;
        String str = this.d;
        ArrayList arrayList = this.c;
        nu6 nu6Var = this.b;
        switch (b) {
            case 0:
                hl.d3(new mt6(nu6Var, arrayList, str, (byte) 2));
                return;
            case 1:
                nu6Var.b(str, arrayList);
                return;
            default:
                nu6Var.b(str, arrayList);
                return;
        }
    }
}
