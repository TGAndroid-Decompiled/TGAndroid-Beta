package defpackage;

import java.util.ArrayList;
public final class e17 implements Runnable {
    public final byte a;
    public final av4 b;
    public final l07 c;
    public final ArrayList d;
    public final g17 e;

    public e17(g17 g17Var, av4 av4Var, l07 l07Var, ArrayList arrayList, byte b) {
        this.a = b;
        this.e = g17Var;
        this.b = av4Var;
        this.c = l07Var;
        this.d = arrayList;
    }

    @Override
    public final void run() {
        byte b = this.a;
        ArrayList arrayList = this.d;
        l07 l07Var = this.c;
        g17 g17Var = this.e;
        av4 av4Var = this.b;
        switch (b) {
            case 0:
                av4Var.V(g17Var, l07Var, arrayList);
                return;
            default:
                av4Var.V(g17Var, l07Var, arrayList);
                return;
        }
    }
}
