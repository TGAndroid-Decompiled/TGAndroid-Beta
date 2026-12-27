package defpackage;

import android.app.Activity;
public final class uz4 implements Runnable {
    public final byte a;
    public final Activity b;
    public final int c;
    public final wz4 d;
    public final String e;
    public final krd f;

    public uz4(Activity activity, int i, wz4 wz4Var, String str, krd krdVar, byte b) {
        this.a = b;
        this.b = activity;
        this.c = i;
        this.d = wz4Var;
        this.e = str;
        this.f = krdVar;
    }

    @Override
    public final void run() {
        switch (this.a) {
            case 0:
                krd krdVar = this.f;
                wz4 wz4Var = this.d;
                tge.g(this.b, this.c, wz4Var, this.e, wz4Var.k1, krdVar);
                return;
            default:
                krd krdVar2 = this.f;
                wz4 wz4Var2 = this.d;
                tge.g(this.b, this.c, wz4Var2, this.e, wz4Var2.k1, krdVar2);
                return;
        }
    }
}
