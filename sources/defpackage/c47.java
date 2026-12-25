package defpackage;

import java.util.ArrayList;
public final class c47 implements Runnable {
    public final byte a;
    public final f57 b;
    public final ArrayList c;
    public final String d;

    public c47(f57 f57Var, ArrayList arrayList, String str, byte b) {
        this.a = b;
        this.b = f57Var;
        this.c = arrayList;
        this.d = str;
    }

    @Override
    public final void run() {
        byte b = this.a;
        String str = this.d;
        ArrayList arrayList = this.c;
        f57 f57Var = this.b;
        switch (b) {
            case 0:
                cn.g3(new c47(f57Var, arrayList, str, (byte) 2));
                return;
            case 1:
                f57Var.c(str, arrayList);
                return;
            default:
                f57Var.c(str, arrayList);
                return;
        }
    }
}
