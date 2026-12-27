package defpackage;

import android.content.Context;
public final class hi7 implements Runnable {
    public final byte a;
    public final ri7 b;
    public final Context c;

    public hi7(ri7 ri7Var, Context context, byte b) {
        this.a = b;
        this.b = ri7Var;
        this.c = context;
    }

    @Override
    public final void run() {
        byte b = this.a;
        Context context = this.c;
        ri7 ri7Var = this.b;
        switch (b) {
            case 0:
                ri7Var.g0.a(false);
                an.h3(new hi7(ri7Var, context, (byte) 1));
                return;
            default:
                if (an.G1(context)) {
                    new w19(43, ri7Var.g0.J, context).show();
                    return;
                }
                return;
        }
    }
}
