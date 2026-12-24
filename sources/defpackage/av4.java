package defpackage;

import android.app.Activity;
public final class av4 implements Runnable {
    public final byte a;
    public final Activity b;
    public final int c;
    public final cv4 d;
    public final String e;
    public final k0c f;

    public av4(Activity activity, int i, cv4 cv4Var, String str, k0c k0cVar, byte b) {
        this.a = b;
        this.b = activity;
        this.c = i;
        this.d = cv4Var;
        this.e = str;
        this.f = k0cVar;
    }

    @Override
    public final void run() {
        switch (this.a) {
            case 0:
                k0c k0cVar = this.f;
                cv4 cv4Var = this.d;
                epc.g(this.b, this.c, cv4Var, this.e, cv4Var.h1, k0cVar);
                return;
            default:
                k0c k0cVar2 = this.f;
                cv4 cv4Var2 = this.d;
                epc.g(this.b, this.c, cv4Var2, this.e, cv4Var2.h1, k0cVar2);
                return;
        }
    }
}
