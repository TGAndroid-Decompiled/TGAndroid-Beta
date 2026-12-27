package defpackage;

import org.telegram.tgnet.TLRPC;
public final class vc2 implements Runnable {
    public final byte a;
    public final cd2 b;

    public vc2(cd2 cd2Var, byte b) {
        this.a = b;
        this.b = cd2Var;
    }

    @Override
    public final void run() {
        byte b = this.a;
        cd2 cd2Var = this.b;
        switch (b) {
            case 0:
                cd2Var.t0();
                return;
            case 1:
                cd2Var.b.dismiss();
                cd2Var.finishFragment();
                return;
            case 2:
                cd2Var.s0();
                return;
            case 3:
                cd2Var.e.setImageDrawable(cd2Var.r);
                cd2Var.g0.o(2131232062, qo6.M0(2131752136, "ChatSetPhotoOrVideo"), true);
                TLRPC.User user = cd2Var.H0;
                if (user != null) {
                    user.photo = null;
                    cd2Var.getMessagesController().p4(cd2Var.H0, true, false);
                }
                cd2Var.T0 = true;
                if (cd2Var.W0 == null) {
                    cd2Var.W0 = new qj9(2131623965, an.M(50.0f), an.M(50.0f), false, null);
                }
                cd2Var.g0.e.setTranslationX(-an.M(8.0f));
                cd2Var.g0.e.setAnimation(cd2Var.W0);
                return;
            default:
                cd2Var.R.setChecked(cd2Var.B0.autotranslation);
                return;
        }
    }
}
