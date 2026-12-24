package defpackage;

import org.telegram.tgnet.TLRPC;
public final class ry2 implements Runnable {
    public final byte a;
    public final bz2 b;
    public final TLRPC.User c;

    public ry2(bz2 bz2Var, TLRPC.User user, byte b) {
        this.a = b;
        this.b = bz2Var;
        this.c = user;
    }

    @Override
    public final void run() {
        String str;
        byte b = this.a;
        TLRPC.User user = this.c;
        bz2 bz2Var = this.b;
        switch (b) {
            case 0:
                if (user != null && bz2Var.Q == null && bz2Var.R == null) {
                    if (user.phone == null && (str = bz2Var.P) != null) {
                        user.phone = ao8.i(str, false);
                    }
                    bz2Var.b.setText(user.first_name);
                    u04 u04Var = bz2Var.b.d;
                    u04Var.setSelection(u04Var.length());
                    bz2Var.c.setText(user.last_name);
                }
                TLRPC.UserFull b2 = bz2Var.getMessagesController().b2(bz2Var.L);
                if (b2 != null) {
                    TLRPC.TL_textWithEntities tL_textWithEntities = b2.note;
                    v04 v04Var = bz2Var.d;
                    if (tL_textWithEntities != null) {
                        v04Var.setText(tL_textWithEntities);
                    } else {
                        v04Var.setText("");
                    }
                }
                if (bz2Var.N) {
                    bz2Var.d.d.requestFocus();
                    cn.I3(bz2Var.d.d);
                    return;
                }
                return;
            default:
                bz2Var.k0(user);
                return;
        }
    }
}
