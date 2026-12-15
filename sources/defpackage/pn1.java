package defpackage;

import org.telegram.ui.ActionBar.AlertDialog$Builder;
public final class pn1 implements Runnable {
    public final byte a = 0;
    public final gw1 b;
    public final lj7 c;
    public final CharSequence d;
    public final boolean e;

    public pn1(gw1 gw1Var, lj7 lj7Var, CharSequence charSequence, boolean z) {
        this.b = gw1Var;
        this.c = lj7Var;
        this.d = charSequence;
        this.e = z;
    }

    @Override
    public final void run() {
        switch (this.a) {
            case 0:
                this.b.y9(this.d, this.c, this.e);
                return;
            default:
                gw1 gw1Var = this.b;
                AlertDialog$Builder alertDialog$Builder = new AlertDialog$Builder(0, gw1Var.Ga, gw1Var.getParentActivity());
                String M0 = hi6.M0(2131689472, null);
                de deVar = alertDialog$Builder.a;
                deVar.S = M0;
                String M02 = hi6.M0(2131747473, null);
                lj7 lj7Var = this.c;
                alertDialog$Builder.j(M02, new ug(gw1Var, lj7Var, this.d, this.e, (byte) 1));
                alertDialog$Builder.g(hi6.M0(2131752564, null), null);
                deVar.U = hi6.M0(2131745325, null);
                gw1Var.showDialog(deVar);
                lj7Var.B2 = 0;
                lj7.e1().edit().putInt("secretWebpage2", lj7Var.B2).commit();
                return;
        }
    }

    public pn1(gw1 gw1Var, CharSequence charSequence, lj7 lj7Var, boolean z) {
        this.b = gw1Var;
        this.d = charSequence;
        this.c = lj7Var;
        this.e = z;
    }
}
