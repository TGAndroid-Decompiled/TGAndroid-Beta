package defpackage;

import org.telegram.ui.ActionBar.AlertDialog$Builder;
public final class on1 implements Runnable {
    public final byte a = 0;
    public final gw1 b;
    public final qh7 c;
    public final CharSequence d;
    public final boolean e;

    public on1(gw1 gw1Var, qh7 qh7Var, CharSequence charSequence, boolean z) {
        this.b = gw1Var;
        this.c = qh7Var;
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
                gw1 gw1Var = this.b;
                AlertDialog$Builder alertDialog$Builder = new AlertDialog$Builder(0, gw1Var.Da, gw1Var.getParentActivity());
                String M0 = fg6.M0(2131689472, null);
                wd wdVar = alertDialog$Builder.a;
                wdVar.S = M0;
                String M02 = fg6.M0(2131747506, null);
                qh7 qh7Var = this.c;
                alertDialog$Builder.j(M02, new og(gw1Var, qh7Var, this.d, this.e, (byte) 1));
                alertDialog$Builder.g(fg6.M0(2131752563, null), null);
                wdVar.U = fg6.M0(2131745358, null);
                gw1Var.showDialog(wdVar);
                qh7Var.B2 = 0;
                qh7.e1().edit().putInt("secretWebpage2", qh7Var.B2).commit();
                return;
        }
    }

    public on1(gw1 gw1Var, CharSequence charSequence, qh7 qh7Var, boolean z) {
        this.b = gw1Var;
        this.d = charSequence;
        this.c = qh7Var;
        this.e = z;
    }
}
