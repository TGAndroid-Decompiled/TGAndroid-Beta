package defpackage;

import android.content.Context;
public final class et8 implements Runnable {
    public final byte a;
    public final lt8 b;

    public et8(lt8 lt8Var, byte b) {
        this.a = b;
        this.b = lt8Var;
    }

    @Override
    public final void run() {
        byte b = this.a;
        lt8 lt8Var = this.b;
        switch (b) {
            case 0:
                Context context = lt8Var.getContext();
                v11.u(context, "https://" + xi7.s1(lt8Var.P1).P2 + "/nft/" + lt8Var.u2.slug);
                return;
            case 1:
                try {
                    lt8Var.c.performHapticFeedback(3, 2);
                } catch (Exception unused) {
                }
                lt8Var.f2.c(lt8Var.B2);
                return;
            default:
                lt8Var.F2[0].setVisibility(8);
                return;
        }
    }
}
