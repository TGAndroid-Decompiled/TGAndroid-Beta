package defpackage;
public final class ta2 implements Runnable {
    public final byte a;
    public final ab2 b;

    public ta2(ab2 ab2Var, byte b) {
        this.a = b;
        this.b = ab2Var;
    }

    @Override
    public final void run() {
        byte b = this.a;
        ab2 ab2Var = this.b;
        switch (b) {
            case 0:
                ab2Var.t0();
                return;
            case 1:
                ab2Var.b.dismiss();
                ab2Var.finishFragment();
                return;
            case 2:
                ab2Var.s0();
                return;
            case 3:
                ab2Var.e.setImageDrawable(ab2Var.r);
                ab2Var.g0.o(2131232062, ki6.M0(2131752136, "ChatSetPhotoOrVideo"), true);
                qzc qzcVar = ab2Var.H0;
                if (qzcVar != null) {
                    qzcVar.photo = null;
                    ab2Var.getMessagesController().p4(ab2Var.H0, true, false);
                }
                ab2Var.T0 = true;
                if (ab2Var.W0 == null) {
                    ab2Var.W0 = new pa9(2131623965, nm.M(50.0f), nm.M(50.0f), false, null);
                }
                ab2Var.g0.e.setTranslationX(-nm.M(8.0f));
                ab2Var.g0.e.setAnimation(ab2Var.W0);
                return;
            default:
                ab2Var.R.setChecked(ab2Var.B0.autotranslation);
                return;
        }
    }
}
