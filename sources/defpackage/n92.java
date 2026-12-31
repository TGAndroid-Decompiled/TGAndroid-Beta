package defpackage;
public final class n92 implements Runnable {
    public final byte a;
    public final u92 b;

    public n92(u92 u92Var, byte b) {
        this.a = b;
        this.b = u92Var;
    }

    @Override
    public final void run() {
        byte b = this.a;
        u92 u92Var = this.b;
        switch (b) {
            case 0:
                u92Var.s0();
                return;
            case 1:
                u92Var.r0();
                return;
            case 2:
                u92Var.b.dismiss();
                u92Var.finishFragment();
                return;
            case 3:
                u92Var.e.setImageDrawable(u92Var.r);
                u92Var.g0.o(2131232062, rf6.M0(2131752136, "ChatSetPhotoOrVideo"), true);
                s8d s8dVar = u92Var.H0;
                if (s8dVar != null) {
                    s8dVar.photo = null;
                    u92Var.getMessagesController().n4(u92Var.H0, true, false);
                }
                u92Var.T0 = true;
                if (u92Var.W0 == null) {
                    u92Var.W0 = new a79(2131623965, pm.M(50.0f), pm.M(50.0f), false, null);
                }
                u92Var.g0.e.setTranslationX(-pm.M(8.0f));
                u92Var.g0.e.setAnimation(u92Var.W0);
                return;
            default:
                u92Var.R.setChecked(u92Var.B0.autotranslation);
                return;
        }
    }
}
