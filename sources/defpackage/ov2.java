package defpackage;

import org.telegram.tgnet.TLRPC;
public final class ov2 implements Runnable {
    public final byte a;
    public final yv2 b;
    public final TLRPC.User c;

    public ov2(yv2 yv2Var, TLRPC.User user, byte b) {
        this.a = b;
        this.b = yv2Var;
        this.c = user;
    }

    @Override
    public final void run() {
        String str;
        byte b = this.a;
        TLRPC.User user = this.c;
        yv2 yv2Var = this.b;
        switch (b) {
            case 0:
                if (user != null && yv2Var.N == null && yv2Var.O == null) {
                    if (user.phone == null && (str = yv2Var.M) != null) {
                        user.phone = ec8.i(str, false);
                    }
                    yv2Var.b.setText(user.first_name);
                    aw3 aw3Var = yv2Var.b.d;
                    aw3Var.setSelection(aw3Var.length());
                    yv2Var.c.setText(user.last_name);
                }
                TLRPC.UserFull Y1 = yv2Var.getMessagesController().Y1(yv2Var.I);
                if (Y1 != null) {
                    TLRPC.TL_textWithEntities tL_textWithEntities = Y1.note;
                    bw3 bw3Var = yv2Var.d;
                    if (tL_textWithEntities != null) {
                        bw3Var.setText(tL_textWithEntities);
                    } else {
                        bw3Var.setText("");
                    }
                }
                if (yv2Var.K) {
                    yv2Var.d.d.requestFocus();
                    ol.F3(yv2Var.d.d);
                    return;
                }
                return;
            default:
                yv2Var.d0(user);
                return;
        }
    }
}
