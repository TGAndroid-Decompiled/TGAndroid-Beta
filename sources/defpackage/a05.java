package defpackage;

import android.app.Activity;
public final class a05 implements Runnable {
    public final byte a;
    public final Activity b;
    public final int c;
    public final c05 d;
    public final String e;
    public final h8c f;

    public a05(Activity activity, int i, c05 c05Var, String str, h8c h8cVar, byte b) {
        this.a = b;
        this.b = activity;
        this.c = i;
        this.d = c05Var;
        this.e = str;
        this.f = h8cVar;
    }

    @Override
    public final void run() {
        switch (this.a) {
            case 0:
                h8c h8cVar = this.f;
                c05 c05Var = this.d;
                nxc.g(this.b, this.c, c05Var, this.e, c05Var.k1, h8cVar);
                return;
            default:
                h8c h8cVar2 = this.f;
                c05 c05Var2 = this.d;
                nxc.g(this.b, this.c, c05Var2, this.e, c05Var2.k1, h8cVar2);
                return;
        }
    }
}
