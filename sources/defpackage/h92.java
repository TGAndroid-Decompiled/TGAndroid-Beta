package defpackage;

import org.telegram.tgnet.TLRPC;
public final class h92 implements Runnable {
    public final byte a;
    public final m92 b;

    public h92(m92 m92Var, byte b) {
        this.a = b;
        this.b = m92Var;
    }

    @Override
    public final void run() {
        byte b = this.a;
        m92 m92Var = this.b;
        switch (b) {
            case 0:
                m92Var.j0();
                return;
            case 1:
                m92Var.i0();
                return;
            case 2:
                m92Var.b.dismiss();
                m92Var.finishFragment();
                return;
            case 3:
                m92Var.N.setChecked(m92Var.x0.autotranslation);
                return;
            default:
                m92Var.e.setImageDrawable(m92Var.r);
                m92Var.c0.o(2131232055, sc6.M0(2131752169, "ChatSetPhotoOrVideo"), true);
                TLRPC.User user = m92Var.D0;
                if (user != null) {
                    user.photo = null;
                    m92Var.getMessagesController().i4(m92Var.D0, true, false);
                }
                m92Var.P0 = true;
                if (m92Var.S0 == null) {
                    m92Var.S0 = new j49(2131623965, gl.M(50.0f), gl.M(50.0f), false, null);
                }
                m92Var.c0.e.setTranslationX(-gl.M(8.0f));
                m92Var.c0.e.setAnimation(m92Var.S0);
                return;
        }
    }
}
