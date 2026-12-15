package defpackage;

import java.util.ArrayList;
public final class lx6 implements Runnable {
    public final byte a;
    public final my6 b;
    public final ArrayList c;
    public final String d;

    public lx6(my6 my6Var, ArrayList arrayList, String str, byte b) {
        this.a = b;
        this.b = my6Var;
        this.c = arrayList;
        this.d = str;
    }

    @Override
    public final void run() {
        byte b = this.a;
        String str = this.d;
        ArrayList arrayList = this.c;
        my6 my6Var = this.b;
        switch (b) {
            case 0:
                bm.f3(new lx6(my6Var, arrayList, str, (byte) 2));
                return;
            case 1:
                my6Var.i(str, arrayList);
                return;
            default:
                my6Var.i(str, arrayList);
                return;
        }
    }
}
