package defpackage;

import org.telegram.tgnet.TLRPC;
public final class i92 implements Runnable {
    public final byte a;
    public final n92 b;

    public i92(n92 n92Var, byte b) {
        this.a = b;
        this.b = n92Var;
    }

    @Override
    public final void run() {
        byte b = this.a;
        n92 n92Var = this.b;
        switch (b) {
            case 0:
                n92Var.k0();
                return;
            case 1:
                n92Var.j0();
                return;
            case 2:
                n92Var.b.dismiss();
                n92Var.finishFragment();
                return;
            case 3:
                n92Var.N.setChecked(n92Var.x0.autotranslation);
                return;
            default:
                n92Var.e.setImageDrawable(n92Var.r);
                n92Var.c0.o(2131232055, xd6.M0(2131752169, "ChatSetPhotoOrVideo"), true);
                TLRPC.User user = n92Var.D0;
                if (user != null) {
                    user.photo = null;
                    n92Var.getMessagesController().i4(n92Var.D0, true, false);
                }
                n92Var.P0 = true;
                if (n92Var.S0 == null) {
                    n92Var.S0 = new p59(2131623965, hl.M(50.0f), hl.M(50.0f), false, null);
                }
                n92Var.c0.e.setTranslationX(-hl.M(8.0f));
                n92Var.c0.e.setAnimation(n92Var.S0);
                return;
        }
    }
}
