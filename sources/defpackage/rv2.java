package defpackage;

import org.telegram.tgnet.TLRPC;
public final class rv2 implements Runnable {
    public final byte a;
    public final bw2 b;
    public final qzc c;

    public rv2(bw2 bw2Var, qzc qzcVar, byte b) {
        this.a = b;
        this.b = bw2Var;
        this.c = qzcVar;
    }

    @Override
    public final void run() {
        String str;
        byte b = this.a;
        qzc qzcVar = this.c;
        bw2 bw2Var = this.b;
        switch (b) {
            case 0:
                if (qzcVar != null && bw2Var.Q == null && bw2Var.R == null) {
                    if (qzcVar.phone == null && (str = bw2Var.P) != null) {
                        qzcVar.phone = sf8.i(str, false);
                    }
                    bw2Var.b.setText(qzcVar.first_name);
                    ox3 ox3Var = bw2Var.b.d;
                    ox3Var.setSelection(ox3Var.length());
                    bw2Var.c.setText(qzcVar.last_name);
                }
                rzc c2 = bw2Var.getMessagesController().c2(bw2Var.L);
                if (c2 != null) {
                    TLRPC.TL_textWithEntities tL_textWithEntities = c2.note;
                    px3 px3Var = bw2Var.d;
                    if (tL_textWithEntities != null) {
                        px3Var.setText(tL_textWithEntities);
                    } else {
                        px3Var.setText("");
                    }
                }
                if (bw2Var.N) {
                    bw2Var.d.d.requestFocus();
                    nm.J3(bw2Var.d.d);
                    return;
                }
                return;
            default:
                bw2Var.l0(qzcVar);
                return;
        }
    }
}
