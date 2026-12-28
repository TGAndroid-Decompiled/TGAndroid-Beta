package defpackage;

import android.app.Activity;
public final class uv4 implements Runnable {
    public final byte a;
    public final Activity b;
    public final int c;
    public final wv4 d;
    public final String e;
    public final wie f;

    public uv4(Activity activity, int i, wv4 wv4Var, String str, wie wieVar, byte b) {
        this.a = b;
        this.b = activity;
        this.c = i;
        this.d = wv4Var;
        this.e = str;
        this.f = wieVar;
    }

    @Override
    public final void run() {
        switch (this.a) {
            case 0:
                wie wieVar = this.f;
                wv4 wv4Var = this.d;
                f7f.g(this.b, this.c, wv4Var, this.e, wv4Var.k1, wieVar);
                return;
            default:
                wie wieVar2 = this.f;
                wv4 wv4Var2 = this.d;
                f7f.g(this.b, this.c, wv4Var2, this.e, wv4Var2.k1, wieVar2);
                return;
        }
    }
}
