package defpackage;

import org.telegram.ui.ActionBar.AlertDialog$Builder;
public final class in1 implements Runnable {
    public final byte a = 1;
    public final cw1 b;
    public final ah7 c;
    public final CharSequence d;
    public final boolean e;

    public in1(cw1 cw1Var, ah7 ah7Var, CharSequence charSequence, boolean z) {
        this.b = cw1Var;
        this.c = ah7Var;
        this.d = charSequence;
        this.e = z;
    }

    @Override
    public final void run() {
        switch (this.a) {
            case 0:
                this.b.B9(this.d, this.c, this.e);
                return;
            default:
                cw1 cw1Var = this.b;
                AlertDialog$Builder alertDialog$Builder = new AlertDialog$Builder(0, cw1Var.Da, cw1Var.getParentActivity());
                String M0 = qf6.M0(2131689472, null);
                qd qdVar = alertDialog$Builder.a;
                qdVar.S = M0;
                String M02 = qf6.M0(2131747545, null);
                ah7 ah7Var = this.c;
                alertDialog$Builder.j(M02, new ig(cw1Var, ah7Var, this.d, this.e, (byte) 1));
                alertDialog$Builder.g(qf6.M0(2131752562, null), null);
                qdVar.U = qf6.M0(2131745398, null);
                cw1Var.showDialog(qdVar);
                ah7Var.B2 = 0;
                ah7.e1().edit().putInt("secretWebpage2", ah7Var.B2).commit();
                return;
        }
    }

    public in1(cw1 cw1Var, CharSequence charSequence, ah7 ah7Var, boolean z) {
        this.b = cw1Var;
        this.d = charSequence;
        this.c = ah7Var;
        this.e = z;
    }
}
