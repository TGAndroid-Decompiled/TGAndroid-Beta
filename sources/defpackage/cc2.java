package defpackage;

import org.telegram.tgnet.TLRPC;
public final class cc2 implements Runnable {
    public final byte a;
    public final ic2 b;

    public cc2(ic2 ic2Var, byte b) {
        this.a = b;
        this.b = ic2Var;
    }

    @Override
    public final void run() {
        byte b = this.a;
        ic2 ic2Var = this.b;
        switch (b) {
            case 0:
                ic2Var.s0();
                return;
            case 1:
                ic2Var.r0();
                return;
            case 2:
                ic2Var.b.dismiss();
                ic2Var.finishFragment();
                return;
            case 3:
                ic2Var.Q.setChecked(ic2Var.A0.autotranslation);
                return;
            default:
                ic2Var.e.setImageDrawable(ic2Var.r);
                ic2Var.f0.o(2131232061, on6.M0(2131752171, "ChatSetPhotoOrVideo"), true);
                TLRPC.User user = ic2Var.G0;
                if (user != null) {
                    user.photo = null;
                    ic2Var.getMessagesController().j4(ic2Var.G0, true, false);
                }
                ic2Var.S0 = true;
                if (ic2Var.V0 == null) {
                    ic2Var.V0 = new bi9(2131623965, cm.M(50.0f), cm.M(50.0f), false, null);
                }
                ic2Var.f0.e.setTranslationX(-cm.M(8.0f));
                ic2Var.f0.e.setAnimation(ic2Var.V0);
                return;
        }
    }
}
