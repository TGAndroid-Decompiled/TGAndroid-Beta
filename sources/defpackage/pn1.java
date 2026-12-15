package defpackage;

import org.telegram.ui.ActionBar.AlertDialog$Builder;
public final class pn1 implements Runnable {
    public final byte a = 0;
    public final gw1 b;
    public final mj7 c;
    public final CharSequence d;
    public final boolean e;

    public pn1(gw1 gw1Var, mj7 mj7Var, CharSequence charSequence, boolean z) {
        this.b = gw1Var;
        this.c = mj7Var;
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
                String M0 = ii6.M0(2131689472, null);
                de deVar = alertDialog$Builder.a;
                deVar.S = M0;
                String M02 = ii6.M0(2131747473, null);
                mj7 mj7Var = this.c;
                alertDialog$Builder.j(M02, new ug(gw1Var, mj7Var, this.d, this.e, (byte) 1));
                alertDialog$Builder.g(ii6.M0(2131752564, null), null);
                deVar.U = ii6.M0(2131745325, null);
                gw1Var.showDialog(deVar);
                mj7Var.B2 = 0;
                mj7.e1().edit().putInt("secretWebpage2", mj7Var.B2).commit();
                return;
        }
    }

    public pn1(gw1 gw1Var, CharSequence charSequence, mj7 mj7Var, boolean z) {
        this.b = gw1Var;
        this.d = charSequence;
        this.c = mj7Var;
        this.e = z;
    }
}
