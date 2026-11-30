package defpackage;

import java.util.ArrayList;
public final class ks6 implements Runnable {
    public final byte a;
    public final lt6 b;
    public final ArrayList c;
    public final String d;

    public ks6(lt6 lt6Var, ArrayList arrayList, String str, byte b) {
        this.a = b;
        this.b = lt6Var;
        this.c = arrayList;
        this.d = str;
    }

    @Override
    public final void run() {
        byte b = this.a;
        String str = this.d;
        ArrayList arrayList = this.c;
        lt6 lt6Var = this.b;
        switch (b) {
            case 0:
                gl.d3(new ks6(lt6Var, arrayList, str, (byte) 2));
                return;
            case 1:
                lt6Var.c(str, arrayList);
                return;
            default:
                lt6Var.c(str, arrayList);
                return;
        }
    }
}
