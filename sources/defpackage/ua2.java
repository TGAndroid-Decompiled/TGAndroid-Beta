package defpackage;
public final class ua2 implements Runnable {
    public final byte a;
    public final bb2 b;

    public ua2(bb2 bb2Var, byte b) {
        this.a = b;
        this.b = bb2Var;
    }

    @Override
    public final void run() {
        byte b = this.a;
        bb2 bb2Var = this.b;
        switch (b) {
            case 0:
                bb2Var.t0();
                return;
            case 1:
                bb2Var.b.dismiss();
                bb2Var.finishFragment();
                return;
            case 2:
                bb2Var.s0();
                return;
            case 3:
                bb2Var.e.setImageDrawable(bb2Var.r);
                bb2Var.g0.o(2131232062, fj6.M0(2131752136, "ChatSetPhotoOrVideo"), true);
                k2d k2dVar = bb2Var.H0;
                if (k2dVar != null) {
                    k2dVar.photo = null;
                    bb2Var.getMessagesController().n4(bb2Var.H0, true, false);
                }
                bb2Var.T0 = true;
                if (bb2Var.W0 == null) {
                    bb2Var.W0 = new ic9(2131623965, nm.M(50.0f), nm.M(50.0f), false, null);
                }
                bb2Var.g0.e.setTranslationX(-nm.M(8.0f));
                bb2Var.g0.e.setAnimation(bb2Var.W0);
                return;
            default:
                bb2Var.R.setChecked(bb2Var.B0.autotranslation);
                return;
        }
    }
}
