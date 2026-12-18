package defpackage;

import org.telegram.tgnet.TLRPC;
public final class ox2 implements Runnable {
    public final byte a;
    public final yx2 b;
    public final TLRPC.User c;

    public ox2(yx2 yx2Var, TLRPC.User user, byte b) {
        this.a = b;
        this.b = yx2Var;
        this.c = user;
    }

    @Override
    public final void run() {
        String str;
        byte b = this.a;
        TLRPC.User user = this.c;
        yx2 yx2Var = this.b;
        switch (b) {
            case 0:
                if (user != null && yx2Var.Q == null && yx2Var.R == null) {
                    if (user.phone == null && (str = yx2Var.P) != null) {
                        user.phone = om8.i(str, false);
                    }
                    yx2Var.b.setText(user.first_name);
                    mz3 mz3Var = yx2Var.b.d;
                    mz3Var.setSelection(mz3Var.length());
                    yx2Var.c.setText(user.last_name);
                }
                TLRPC.UserFull Y1 = yx2Var.getMessagesController().Y1(yx2Var.L);
                if (Y1 != null) {
                    TLRPC.TL_textWithEntities tL_textWithEntities = Y1.note;
                    nz3 nz3Var = yx2Var.d;
                    if (tL_textWithEntities != null) {
                        nz3Var.setText(tL_textWithEntities);
                    } else {
                        nz3Var.setText("");
                    }
                }
                if (yx2Var.N) {
                    yx2Var.d.d.requestFocus();
                    cm.H3(yx2Var.d.d);
                    return;
                }
                return;
            default:
                yx2Var.k0(user);
                return;
        }
    }
}
