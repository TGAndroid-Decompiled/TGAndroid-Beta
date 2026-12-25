package defpackage;

import org.telegram.ui.ActionBar.AlertDialog$Builder;
public final class gp1 implements Runnable {
    public final byte a = 1;
    public final wx1 b;
    public final cq7 c;
    public final CharSequence d;
    public final boolean e;

    public gp1(wx1 wx1Var, cq7 cq7Var, CharSequence charSequence, boolean z) {
        this.b = wx1Var;
        this.c = cq7Var;
        this.d = charSequence;
        this.e = z;
    }

    @Override
    public final void run() {
        switch (this.a) {
            case 0:
                this.b.J9(this.d, this.c, this.e);
                return;
            default:
                wx1 wx1Var = this.b;
                AlertDialog$Builder alertDialog$Builder = new AlertDialog$Builder(0, wx1Var.Ma, wx1Var.getParentActivity());
                String M0 = uo6.M0(2131689472, null);
                ef efVar = alertDialog$Builder.a;
                efVar.V = M0;
                String M02 = uo6.M0(2131747396, null);
                cq7 cq7Var = this.c;
                alertDialog$Builder.j(M02, new vh(wx1Var, cq7Var, this.d, this.e, (byte) 1));
                alertDialog$Builder.g(uo6.M0(2131752532, null), null);
                efVar.X = uo6.M0(2131745247, null);
                wx1Var.showDialog(efVar);
                cq7Var.E2 = 0;
                cq7.g1().edit().putInt("secretWebpage2", cq7Var.E2).commit();
                return;
        }
    }

    public gp1(wx1 wx1Var, CharSequence charSequence, cq7 cq7Var, boolean z) {
        this.b = wx1Var;
        this.d = charSequence;
        this.c = cq7Var;
        this.e = z;
    }
}
