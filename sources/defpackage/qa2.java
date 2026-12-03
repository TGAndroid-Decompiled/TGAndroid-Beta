package defpackage;

import org.telegram.tgnet.TLRPC;
public final class qa2 implements Runnable {
    public final byte a;
    public final va2 b;

    public qa2(va2 va2Var, byte b) {
        this.a = b;
        this.b = va2Var;
    }

    @Override
    public final void run() {
        byte b = this.a;
        va2 va2Var = this.b;
        switch (b) {
            case 0:
                va2Var.l0();
                return;
            case 1:
                va2Var.k0();
                return;
            case 2:
                va2Var.b.dismiss();
                va2Var.finishFragment();
                return;
            case 3:
                va2Var.N.setChecked(va2Var.x0.autotranslation);
                return;
            default:
                va2Var.e.setImageDrawable(va2Var.r);
                va2Var.c0.o(2131232055, qf6.M0(2131752169, "ChatSetPhotoOrVideo"), true);
                TLRPC.User user = va2Var.D0;
                if (user != null) {
                    user.photo = null;
                    va2Var.getMessagesController().j4(va2Var.D0, true, false);
                }
                va2Var.P0 = true;
                if (va2Var.S0 == null) {
                    va2Var.S0 = new l79(2131623965, pl.M(50.0f), pl.M(50.0f), false, null);
                }
                va2Var.c0.e.setTranslationX(-pl.M(8.0f));
                va2Var.c0.e.setAnimation(va2Var.S0);
                return;
        }
    }
}
