package defpackage;

import org.telegram.tgnet.TLRPC;
public final class ea2 implements Runnable {
    public final byte a;
    public final ja2 b;

    public ea2(ja2 ja2Var, byte b) {
        this.a = b;
        this.b = ja2Var;
    }

    @Override
    public final void run() {
        byte b = this.a;
        ja2 ja2Var = this.b;
        switch (b) {
            case 0:
                ja2Var.l0();
                return;
            case 1:
                ja2Var.k0();
                return;
            case 2:
                ja2Var.b.dismiss();
                ja2Var.finishFragment();
                return;
            case 3:
                ja2Var.N.setChecked(ja2Var.x0.autotranslation);
                return;
            default:
                ja2Var.e.setImageDrawable(ja2Var.r);
                ja2Var.c0.o(2131232053, nd6.M0(2131752145, "ChatSetPhotoOrVideo"), true);
                TLRPC.User user = ja2Var.D0;
                if (user != null) {
                    user.photo = null;
                    ja2Var.getMessagesController().j4(ja2Var.D0, true, false);
                }
                ja2Var.P0 = true;
                if (ja2Var.S0 == null) {
                    ja2Var.S0 = new q49(2131623965, hm.L(50.0f), hm.L(50.0f), false, null);
                }
                ja2Var.c0.e.setTranslationX(-hm.L(8.0f));
                ja2Var.c0.e.setAnimation(ja2Var.S0);
                return;
        }
    }
}
