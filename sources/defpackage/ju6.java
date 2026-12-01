package defpackage;

import java.util.ArrayList;
public final class ju6 implements Runnable {
    public final byte a;
    public final kv6 b;
    public final ArrayList c;
    public final String d;

    public ju6(kv6 kv6Var, ArrayList arrayList, String str, byte b) {
        this.a = b;
        this.b = kv6Var;
        this.c = arrayList;
        this.d = str;
    }

    @Override
    public final void run() {
        byte b = this.a;
        String str = this.d;
        ArrayList arrayList = this.c;
        kv6 kv6Var = this.b;
        switch (b) {
            case 0:
                gl.d3(new ju6(kv6Var, arrayList, str, (byte) 2));
                return;
            case 1:
                kv6Var.b(str, arrayList);
                return;
            default:
                kv6Var.b(str, arrayList);
                return;
        }
    }
}
