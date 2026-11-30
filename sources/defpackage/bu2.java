package defpackage;

import org.telegram.tgnet.TLRPC;
public final class bu2 implements Runnable {
    public final byte a;
    public final mu2 b;
    public final TLRPC.User c;

    public bu2(mu2 mu2Var, TLRPC.User user, byte b) {
        this.a = b;
        this.b = mu2Var;
        this.c = user;
    }

    @Override
    public final void run() {
        String str;
        byte b = this.a;
        TLRPC.User user = this.c;
        mu2 mu2Var = this.b;
        switch (b) {
            case 0:
                if (user != null && mu2Var.N == null && mu2Var.O == null) {
                    if (user.phone == null && (str = mu2Var.M) != null) {
                        user.phone = ka8.h(str, false);
                    }
                    mu2Var.b.setText(user.first_name);
                    mu3 mu3Var = mu2Var.b.d;
                    mu3Var.setSelection(mu3Var.length());
                    mu2Var.c.setText(user.last_name);
                }
                TLRPC.UserFull Y1 = mu2Var.getMessagesController().Y1(mu2Var.I);
                if (Y1 != null) {
                    TLRPC.TL_textWithEntities tL_textWithEntities = Y1.note;
                    nu3 nu3Var = mu2Var.d;
                    if (tL_textWithEntities != null) {
                        nu3Var.setText(tL_textWithEntities);
                    } else {
                        nu3Var.setText("");
                    }
                }
                if (mu2Var.K) {
                    mu2Var.d.d.requestFocus();
                    hl.F3(mu2Var.d.d);
                    return;
                }
                return;
            default:
                mu2Var.c0(user);
                return;
        }
    }
}
