package defpackage;

import org.telegram.tgnet.TLRPC;
public final class bd2 implements Runnable {
    public final byte a;
    public final id2 b;

    public bd2(id2 id2Var, byte b) {
        this.a = b;
        this.b = id2Var;
    }

    @Override
    public final void run() {
        byte b = this.a;
        id2 id2Var = this.b;
        switch (b) {
            case 0:
                id2Var.s0();
                return;
            case 1:
                id2Var.b.dismiss();
                id2Var.finishFragment();
                return;
            case 2:
                id2Var.r0();
                return;
            case 3:
                id2Var.e.setImageDrawable(id2Var.r);
                id2Var.g0.o(2131232062, uo6.M0(2131752136, "ChatSetPhotoOrVideo"), true);
                TLRPC.User user = id2Var.H0;
                if (user != null) {
                    user.photo = null;
                    id2Var.getMessagesController().o4(id2Var.H0, true, false);
                }
                id2Var.T0 = true;
                if (id2Var.W0 == null) {
                    id2Var.W0 = new vi9(2131623965, cn.M(50.0f), cn.M(50.0f), false, null);
                }
                id2Var.g0.e.setTranslationX(-cn.M(8.0f));
                id2Var.g0.e.setAnimation(id2Var.W0);
                return;
            default:
                id2Var.R.setChecked(id2Var.B0.autotranslation);
                return;
        }
    }
}
