package defpackage;

import org.telegram.tgnet.TLRPC;
public final class sv2 implements Runnable {
    public final byte a;
    public final cw2 b;
    public final k2d c;

    public sv2(cw2 cw2Var, k2d k2dVar, byte b) {
        this.a = b;
        this.b = cw2Var;
        this.c = k2dVar;
    }

    @Override
    public final void run() {
        String str;
        byte b = this.a;
        k2d k2dVar = this.c;
        cw2 cw2Var = this.b;
        switch (b) {
            case 0:
                if (k2dVar != null && cw2Var.Q == null && cw2Var.R == null) {
                    if (k2dVar.phone == null && (str = cw2Var.P) != null) {
                        k2dVar.phone = kh8.i(str, false);
                    }
                    cw2Var.b.setText(k2dVar.first_name);
                    px3 px3Var = cw2Var.b.d;
                    px3Var.setSelection(px3Var.length());
                    cw2Var.c.setText(k2dVar.last_name);
                }
                l2d c2 = cw2Var.getMessagesController().c2(cw2Var.L);
                if (c2 != null) {
                    TLRPC.TL_textWithEntities tL_textWithEntities = c2.note;
                    qx3 qx3Var = cw2Var.d;
                    if (tL_textWithEntities != null) {
                        qx3Var.setText(tL_textWithEntities);
                    } else {
                        qx3Var.setText("");
                    }
                }
                if (cw2Var.N) {
                    cw2Var.d.d.requestFocus();
                    nm.J3(cw2Var.d.d);
                    return;
                }
                return;
            default:
                cw2Var.l0(k2dVar);
                return;
        }
    }
}
