package defpackage;

import java.util.ArrayList;
public final class nw6 implements Runnable {
    public final byte a;
    public final ox6 b;
    public final ArrayList c;
    public final String d;

    public nw6(ox6 ox6Var, ArrayList arrayList, String str, byte b) {
        this.a = b;
        this.b = ox6Var;
        this.c = arrayList;
        this.d = str;
    }

    @Override
    public final void run() {
        byte b = this.a;
        String str = this.d;
        ArrayList arrayList = this.c;
        ox6 ox6Var = this.b;
        switch (b) {
            case 0:
                am.f3(new nw6(ox6Var, arrayList, str, (byte) 2));
                return;
            case 1:
                ox6Var.h(str, arrayList);
                return;
            default:
                ox6Var.h(str, arrayList);
                return;
        }
    }
}
