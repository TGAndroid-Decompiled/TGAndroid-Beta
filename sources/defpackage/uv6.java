package defpackage;

import java.util.ArrayList;
public final class uv6 implements Runnable {
    public final byte a;
    public final vw6 b;
    public final ArrayList c;
    public final String d;

    public uv6(vw6 vw6Var, ArrayList arrayList, String str, byte b) {
        this.a = b;
        this.b = vw6Var;
        this.c = arrayList;
        this.d = str;
    }

    @Override
    public final void run() {
        byte b = this.a;
        String str = this.d;
        ArrayList arrayList = this.c;
        vw6 vw6Var = this.b;
        switch (b) {
            case 0:
                ul.e3(new uv6(vw6Var, arrayList, str, (byte) 2));
                return;
            case 1:
                vw6Var.b(str, arrayList);
                return;
            default:
                vw6Var.b(str, arrayList);
                return;
        }
    }
}
