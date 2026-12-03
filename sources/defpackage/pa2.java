package defpackage;

import org.telegram.tgnet.TLRPC;
public final class pa2 implements Runnable {
    public final byte a;
    public final ua2 b;

    public pa2(ua2 ua2Var, byte b) {
        this.a = b;
        this.b = ua2Var;
    }

    @Override
    public final void run() {
        byte b = this.a;
        ua2 ua2Var = this.b;
        switch (b) {
            case 0:
                ua2Var.l0();
                return;
            case 1:
                ua2Var.k0();
                return;
            case 2:
                ua2Var.b.dismiss();
                ua2Var.finishFragment();
                return;
            case 3:
                ua2Var.N.setChecked(ua2Var.x0.autotranslation);
                return;
            default:
                ua2Var.e.setImageDrawable(ua2Var.r);
                ua2Var.c0.o(2131232055, of6.M0(2131752169, "ChatSetPhotoOrVideo"), true);
                TLRPC.User user = ua2Var.D0;
                if (user != null) {
                    user.photo = null;
                    ua2Var.getMessagesController().h4(ua2Var.D0, true, false);
                }
                ua2Var.P0 = true;
                if (ua2Var.S0 == null) {
                    ua2Var.S0 = new k79(2131623965, ol.M(50.0f), ol.M(50.0f), false, null);
                }
                ua2Var.c0.e.setTranslationX(-ol.M(8.0f));
                ua2Var.c0.e.setAnimation(ua2Var.S0);
                return;
        }
    }
}
