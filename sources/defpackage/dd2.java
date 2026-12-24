package defpackage;

import org.telegram.tgnet.TLRPC;
public final class dd2 implements Runnable {
    public final byte a;
    public final jd2 b;

    public dd2(jd2 jd2Var, byte b) {
        this.a = b;
        this.b = jd2Var;
    }

    @Override
    public final void run() {
        byte b = this.a;
        jd2 jd2Var = this.b;
        switch (b) {
            case 0:
                jd2Var.s0();
                return;
            case 1:
                jd2Var.b.dismiss();
                jd2Var.finishFragment();
                return;
            case 2:
                jd2Var.r0();
                return;
            case 3:
                jd2Var.e.setImageDrawable(jd2Var.r);
                jd2Var.g0.o(2131232062, xo6.M0(2131752136, "ChatSetPhotoOrVideo"), true);
                TLRPC.User user = jd2Var.H0;
                if (user != null) {
                    user.photo = null;
                    jd2Var.getMessagesController().n4(jd2Var.H0, true, false);
                }
                jd2Var.T0 = true;
                if (jd2Var.W0 == null) {
                    jd2Var.W0 = new vj9(2131623965, cn.M(50.0f), cn.M(50.0f), false, null);
                }
                jd2Var.g0.e.setTranslationX(-cn.M(8.0f));
                jd2Var.g0.e.setAnimation(jd2Var.W0);
                return;
            default:
                jd2Var.R.setChecked(jd2Var.B0.autotranslation);
                return;
        }
    }
}
