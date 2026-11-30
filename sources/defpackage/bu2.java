package defpackage;

import org.telegram.tgnet.TLRPC;
public final class bu2 implements Runnable {
    public final byte a;
    public final lu2 b;
    public final TLRPC.User c;

    public bu2(lu2 lu2Var, TLRPC.User user, byte b) {
        this.a = b;
        this.b = lu2Var;
        this.c = user;
    }

    @Override
    public final void run() {
        String str;
        byte b = this.a;
        TLRPC.User user = this.c;
        lu2 lu2Var = this.b;
        switch (b) {
            case 0:
                if (user != null && lu2Var.N == null && lu2Var.O == null) {
                    if (user.phone == null && (str = lu2Var.M) != null) {
                        user.phone = d98.h(str, false);
                    }
                    lu2Var.b.setText(user.first_name);
                    iu3 iu3Var = lu2Var.b.d;
                    iu3Var.setSelection(iu3Var.length());
                    lu2Var.c.setText(user.last_name);
                }
                TLRPC.UserFull Y1 = lu2Var.getMessagesController().Y1(lu2Var.I);
                if (Y1 != null) {
                    TLRPC.TL_textWithEntities tL_textWithEntities = Y1.note;
                    ju3 ju3Var = lu2Var.d;
                    if (tL_textWithEntities != null) {
                        ju3Var.setText(tL_textWithEntities);
                    } else {
                        ju3Var.setText("");
                    }
                }
                if (lu2Var.K) {
                    lu2Var.d.d.requestFocus();
                    gl.F3(lu2Var.d.d);
                    return;
                }
                return;
            default:
                lu2Var.b0(user);
                return;
        }
    }
}
