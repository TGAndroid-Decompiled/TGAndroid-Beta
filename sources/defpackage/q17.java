package defpackage;

import java.util.ArrayList;
public final class q17 implements Runnable {
    public final byte a;
    public final cv4 b;
    public final x07 c;
    public final ArrayList d;
    public final s17 e;

    public q17(s17 s17Var, cv4 cv4Var, x07 x07Var, ArrayList arrayList, byte b) {
        this.a = b;
        this.e = s17Var;
        this.b = cv4Var;
        this.c = x07Var;
        this.d = arrayList;
    }

    @Override
    public final void run() {
        byte b = this.a;
        ArrayList arrayList = this.d;
        x07 x07Var = this.c;
        s17 s17Var = this.e;
        cv4 cv4Var = this.b;
        switch (b) {
            case 0:
                cv4Var.c0(s17Var, x07Var, arrayList);
                return;
            default:
                cv4Var.c0(s17Var, x07Var, arrayList);
                return;
        }
    }
}
