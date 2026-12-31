package defpackage;

import org.telegram.tgnet.TLRPC;
public final class cu2 implements Runnable {
    public final byte a;
    public final nu2 b;
    public final s8d c;

    public cu2(nu2 nu2Var, s8d s8dVar, byte b) {
        this.a = b;
        this.b = nu2Var;
        this.c = s8dVar;
    }

    @Override
    public final void run() {
        String str;
        byte b = this.a;
        s8d s8dVar = this.c;
        nu2 nu2Var = this.b;
        switch (b) {
            case 0:
                if (s8dVar != null && nu2Var.Q == null && nu2Var.R == null) {
                    if (s8dVar.phone == null && (str = nu2Var.P) != null) {
                        s8dVar.phone = oc8.i(str, false);
                    }
                    nu2Var.b.setText(s8dVar.first_name);
                    yv3 yv3Var = nu2Var.b.d;
                    yv3Var.setSelection(yv3Var.length());
                    nu2Var.c.setText(s8dVar.last_name);
                }
                t8d c2 = nu2Var.getMessagesController().c2(nu2Var.L);
                if (c2 != null) {
                    TLRPC.TL_textWithEntities tL_textWithEntities = c2.note;
                    zv3 zv3Var = nu2Var.d;
                    if (tL_textWithEntities != null) {
                        zv3Var.setText(tL_textWithEntities);
                    } else {
                        zv3Var.setText("");
                    }
                }
                if (nu2Var.N) {
                    nu2Var.d.d.requestFocus();
                    pm.J3(nu2Var.d.d);
                    return;
                }
                return;
            default:
                nu2Var.k0(s8dVar);
                return;
        }
    }
}
