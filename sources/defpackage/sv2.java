package defpackage;

import org.telegram.tgnet.TLRPC;
public final class sv2 implements Runnable {
    public final byte a;
    public final dw2 b;
    public final TLRPC.User c;

    public sv2(dw2 dw2Var, TLRPC.User user, byte b) {
        this.a = b;
        this.b = dw2Var;
        this.c = user;
    }

    @Override
    public final void run() {
        String str;
        byte b = this.a;
        TLRPC.User user = this.c;
        dw2 dw2Var = this.b;
        switch (b) {
            case 0:
                if (user != null && dw2Var.N == null && dw2Var.O == null) {
                    if (user.phone == null && (str = dw2Var.M) != null) {
                        user.phone = ud8.i(str, false);
                    }
                    dw2Var.b.setText(user.first_name);
                    gw3 gw3Var = dw2Var.b.d;
                    gw3Var.setSelection(gw3Var.length());
                    dw2Var.c.setText(user.last_name);
                }
                TLRPC.UserFull Y1 = dw2Var.getMessagesController().Y1(dw2Var.I);
                if (Y1 != null) {
                    TLRPC.TL_textWithEntities tL_textWithEntities = Y1.note;
                    hw3 hw3Var = dw2Var.d;
                    if (tL_textWithEntities != null) {
                        hw3Var.setText(tL_textWithEntities);
                    } else {
                        hw3Var.setText("");
                    }
                }
                if (dw2Var.K) {
                    dw2Var.d.d.requestFocus();
                    ul.G3(dw2Var.d.d);
                    return;
                }
                return;
            default:
                dw2Var.d0(user);
                return;
        }
    }
}
