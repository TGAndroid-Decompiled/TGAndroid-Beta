package defpackage;

import org.telegram.tgnet.TLRPC;
public final class ua2 implements Runnable {
    public final byte a;
    public final za2 b;

    public ua2(za2 za2Var, byte b) {
        this.a = b;
        this.b = za2Var;
    }

    @Override
    public final void run() {
        byte b = this.a;
        za2 za2Var = this.b;
        switch (b) {
            case 0:
                za2Var.l0();
                return;
            case 1:
                za2Var.k0();
                return;
            case 2:
                za2Var.b.dismiss();
                za2Var.finishFragment();
                return;
            case 3:
                za2Var.N.setChecked(za2Var.x0.autotranslation);
                return;
            default:
                za2Var.e.setImageDrawable(za2Var.r);
                za2Var.c0.o(2131232055, fg6.M0(2131752170, "ChatSetPhotoOrVideo"), true);
                TLRPC.User user = za2Var.D0;
                if (user != null) {
                    user.photo = null;
                    za2Var.getMessagesController().j4(za2Var.D0, true, false);
                }
                za2Var.P0 = true;
                if (za2Var.S0 == null) {
                    za2Var.S0 = new d99(2131623965, ul.M(50.0f), ul.M(50.0f), false, null);
                }
                za2Var.c0.e.setTranslationX(-ul.M(8.0f));
                za2Var.c0.e.setAnimation(za2Var.S0);
                return;
        }
    }
}
