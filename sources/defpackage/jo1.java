package defpackage;

import org.telegram.ui.ActionBar.AlertDialog$Builder;
public final class jo1 implements Runnable {
    public final byte a = 1;
    public final zw1 b;
    public final ep7 c;
    public final CharSequence d;
    public final boolean e;

    public jo1(zw1 zw1Var, ep7 ep7Var, CharSequence charSequence, boolean z) {
        this.b = zw1Var;
        this.c = ep7Var;
        this.d = charSequence;
        this.e = z;
    }

    @Override
    public final void run() {
        switch (this.a) {
            case 0:
                this.b.F9(this.d, this.c, this.e);
                return;
            default:
                zw1 zw1Var = this.b;
                AlertDialog$Builder alertDialog$Builder = new AlertDialog$Builder(0, zw1Var.Ka, zw1Var.getParentActivity());
                String M0 = on6.M0(2131689472, null);
                ee eeVar = alertDialog$Builder.a;
                eeVar.V = M0;
                String M02 = on6.M0(2131747437, null);
                ep7 ep7Var = this.c;
                alertDialog$Builder.j(M02, new vg(zw1Var, ep7Var, this.d, this.e, (byte) 1));
                alertDialog$Builder.g(on6.M0(2131752564, null), null);
                eeVar.X = on6.M0(2131745289, null);
                zw1Var.showDialog(eeVar);
                ep7Var.E2 = 0;
                ep7.e1().edit().putInt("secretWebpage2", ep7Var.E2).commit();
                return;
        }
    }

    public jo1(zw1 zw1Var, CharSequence charSequence, ep7 ep7Var, boolean z) {
        this.b = zw1Var;
        this.d = charSequence;
        this.c = ep7Var;
        this.e = z;
    }
}
