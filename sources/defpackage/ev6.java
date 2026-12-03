package defpackage;

import java.util.ArrayList;
public final class ev6 implements Runnable {
    public final byte a;
    public final fw6 b;
    public final ArrayList c;
    public final String d;

    public ev6(fw6 fw6Var, ArrayList arrayList, String str, byte b) {
        this.a = b;
        this.b = fw6Var;
        this.c = arrayList;
        this.d = str;
    }

    @Override
    public final void run() {
        byte b = this.a;
        String str = this.d;
        ArrayList arrayList = this.c;
        fw6 fw6Var = this.b;
        switch (b) {
            case 0:
                pl.e3(new ev6(fw6Var, arrayList, str, (byte) 2));
                return;
            case 1:
                fw6Var.b(str, arrayList);
                return;
            default:
                fw6Var.b(str, arrayList);
                return;
        }
    }
}
