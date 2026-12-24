package defpackage;

import org.telegram.tgnet.TLRPC;
public final class gw2 implements Runnable {
    public final byte a;
    public final qw2 b;
    public final TLRPC.User c;

    public gw2(qw2 qw2Var, TLRPC.User user, byte b) {
        this.a = b;
        this.b = qw2Var;
        this.c = user;
    }

    @Override
    public final void run() {
        String str;
        byte b = this.a;
        TLRPC.User user = this.c;
        qw2 qw2Var = this.b;
        switch (b) {
            case 0:
                if (user != null && qw2Var.N == null && qw2Var.O == null) {
                    if (user.phone == null && (str = qw2Var.M) != null) {
                        user.phone = mh8.i(str, false);
                    }
                    qw2Var.b.setText(user.first_name);
                    ax3 ax3Var = qw2Var.b.d;
                    ax3Var.setSelection(ax3Var.length());
                    qw2Var.c.setText(user.last_name);
                }
                TLRPC.UserFull a2 = qw2Var.getMessagesController().a2(qw2Var.I);
                if (a2 != null) {
                    TLRPC.TL_textWithEntities tL_textWithEntities = a2.note;
                    bx3 bx3Var = qw2Var.d;
                    if (tL_textWithEntities != null) {
                        bx3Var.setText(tL_textWithEntities);
                    } else {
                        bx3Var.setText("");
                    }
                }
                if (qw2Var.K) {
                    qw2Var.d.d.requestFocus();
                    bm.I3(qw2Var.d.d);
                    return;
                }
                return;
            default:
                qw2Var.d0(user);
                return;
        }
    }
}
