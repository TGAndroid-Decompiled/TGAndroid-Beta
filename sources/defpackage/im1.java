package defpackage;

import org.telegram.ui.ActionBar.AlertDialog$Builder;
public final class im1 implements Runnable {
    public final byte a = 1;
    public final cv1 b;
    public final ef7 c;
    public final CharSequence d;
    public final boolean e;

    public im1(cv1 cv1Var, ef7 ef7Var, CharSequence charSequence, boolean z) {
        this.b = cv1Var;
        this.c = ef7Var;
        this.d = charSequence;
        this.e = z;
    }

    @Override
    public final void run() {
        switch (this.a) {
            case 0:
                this.b.A9(this.d, this.c, this.e);
                return;
            default:
                cv1 cv1Var = this.b;
                AlertDialog$Builder alertDialog$Builder = new AlertDialog$Builder(0, cv1Var.Da, cv1Var.getParentActivity());
                String M0 = xd6.M0(2131689472, null);
                id idVar = alertDialog$Builder.a;
                idVar.S = M0;
                String M02 = xd6.M0(2131747550, null);
                ef7 ef7Var = this.c;
                alertDialog$Builder.j(M02, new ag(cv1Var, ef7Var, this.d, this.e, (byte) 1));
                alertDialog$Builder.g(xd6.M0(2131752562, null), null);
                idVar.U = xd6.M0(2131745405, null);
                cv1Var.showDialog(idVar);
                ef7Var.z2 = 0;
                ef7.e1().edit().putInt("secretWebpage2", ef7Var.z2).commit();
                return;
        }
    }

    public im1(cv1 cv1Var, CharSequence charSequence, ef7 ef7Var, boolean z) {
        this.b = cv1Var;
        this.d = charSequence;
        this.c = ef7Var;
        this.e = z;
    }
}
