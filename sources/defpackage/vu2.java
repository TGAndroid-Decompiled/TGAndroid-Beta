package defpackage;

import org.telegram.tgnet.TLRPC;
public final class vu2 implements Runnable {
    public final byte a;
    public final fv2 b;
    public final TLRPC.User c;

    public vu2(fv2 fv2Var, TLRPC.User user, byte b) {
        this.a = b;
        this.b = fv2Var;
        this.c = user;
    }

    @Override
    public final void run() {
        String str;
        byte b = this.a;
        TLRPC.User user = this.c;
        fv2 fv2Var = this.b;
        switch (b) {
            case 0:
                if (user != null && fv2Var.N == null && fv2Var.O == null) {
                    if (user.phone == null && (str = fv2Var.M) != null) {
                        user.phone = lb8.h(str, false);
                    }
                    fv2Var.b.setText(user.first_name);
                    gv3 gv3Var = fv2Var.b.d;
                    gv3Var.setSelection(gv3Var.length());
                    fv2Var.c.setText(user.last_name);
                }
                TLRPC.UserFull Y1 = fv2Var.getMessagesController().Y1(fv2Var.I);
                if (Y1 != null) {
                    TLRPC.TL_textWithEntities tL_textWithEntities = Y1.note;
                    hv3 hv3Var = fv2Var.d;
                    if (tL_textWithEntities != null) {
                        hv3Var.setText(tL_textWithEntities);
                    } else {
                        hv3Var.setText("");
                    }
                }
                if (fv2Var.K) {
                    fv2Var.d.d.requestFocus();
                    gl.F3(fv2Var.d.d);
                    return;
                }
                return;
            default:
                fv2Var.c0(user);
                return;
        }
    }
}
