package defpackage;

import org.telegram.tgnet.TLRPC;
public final class ca2 implements Runnable {
    public final byte a;
    public final ha2 b;

    public ca2(ha2 ha2Var, byte b) {
        this.a = b;
        this.b = ha2Var;
    }

    @Override
    public final void run() {
        byte b = this.a;
        ha2 ha2Var = this.b;
        switch (b) {
            case 0:
                ha2Var.k0();
                return;
            case 1:
                ha2Var.j0();
                return;
            case 2:
                ha2Var.b.dismiss();
                ha2Var.finishFragment();
                return;
            case 3:
                ha2Var.N.setChecked(ha2Var.x0.autotranslation);
                return;
            default:
                ha2Var.e.setImageDrawable(ha2Var.r);
                ha2Var.c0.o(2131232055, ve6.M0(2131752169, "ChatSetPhotoOrVideo"), true);
                TLRPC.User user = ha2Var.D0;
                if (user != null) {
                    user.photo = null;
                    ha2Var.getMessagesController().i4(ha2Var.D0, true, false);
                }
                ha2Var.P0 = true;
                if (ha2Var.S0 == null) {
                    ha2Var.S0 = new r69(2131623965, gl.M(50.0f), gl.M(50.0f), false, null);
                }
                ha2Var.c0.e.setTranslationX(-gl.M(8.0f));
                ha2Var.c0.e.setAnimation(ha2Var.S0);
                return;
        }
    }
}
