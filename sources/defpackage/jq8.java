package defpackage;

import android.content.Context;
public final class jq8 implements Runnable {
    public final byte a;
    public final qq8 b;

    public jq8(qq8 qq8Var, byte b) {
        this.a = b;
        this.b = qq8Var;
    }

    @Override
    public final void run() {
        byte b = this.a;
        qq8 qq8Var = this.b;
        switch (b) {
            case 0:
                Context context = qq8Var.getContext();
                l11.u(context, "https://" + ah7.s1(qq8Var.P1).P2 + "/nft/" + qq8Var.u2.slug);
                return;
            case 1:
                try {
                    qq8Var.c.performHapticFeedback(3, 2);
                } catch (Exception unused) {
                }
                qq8Var.f2.c(qq8Var.B2);
                return;
            default:
                qq8Var.F2[0].setVisibility(8);
                return;
        }
    }
}
