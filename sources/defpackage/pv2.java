package defpackage;

import org.telegram.tgnet.TLRPC;
public final class pv2 implements Runnable {
    public final byte a;
    public final zv2 b;
    public final TLRPC.User c;

    public pv2(zv2 zv2Var, TLRPC.User user, byte b) {
        this.a = b;
        this.b = zv2Var;
        this.c = user;
    }

    @Override
    public final void run() {
        String str;
        byte b = this.a;
        TLRPC.User user = this.c;
        zv2 zv2Var = this.b;
        switch (b) {
            case 0:
                if (user != null && zv2Var.N == null && zv2Var.O == null) {
                    if (user.phone == null && (str = zv2Var.M) != null) {
                        user.phone = fc8.i(str, false);
                    }
                    zv2Var.b.setText(user.first_name);
                    bw3 bw3Var = zv2Var.b.d;
                    bw3Var.setSelection(bw3Var.length());
                    zv2Var.c.setText(user.last_name);
                }
                TLRPC.UserFull Y1 = zv2Var.getMessagesController().Y1(zv2Var.I);
                if (Y1 != null) {
                    TLRPC.TL_textWithEntities tL_textWithEntities = Y1.note;
                    cw3 cw3Var = zv2Var.d;
                    if (tL_textWithEntities != null) {
                        cw3Var.setText(tL_textWithEntities);
                    } else {
                        cw3Var.setText("");
                    }
                }
                if (zv2Var.K) {
                    zv2Var.d.d.requestFocus();
                    pl.G3(zv2Var.d.d);
                    return;
                }
                return;
            default:
                zv2Var.d0(user);
                return;
        }
    }
}
