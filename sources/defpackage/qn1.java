package defpackage;

import org.telegram.ui.ActionBar.AlertDialog$Builder;
public final class qn1 implements Runnable {
    public final byte a = 0;
    public final hw1 b;
    public final li7 c;
    public final CharSequence d;
    public final boolean e;

    public qn1(hw1 hw1Var, li7 li7Var, CharSequence charSequence, boolean z) {
        this.b = hw1Var;
        this.c = li7Var;
        this.d = charSequence;
        this.e = z;
    }

    @Override
    public final void run() {
        switch (this.a) {
            case 0:
                this.b.C9(this.d, this.c, this.e);
                return;
            default:
                hw1 hw1Var = this.b;
                AlertDialog$Builder alertDialog$Builder = new AlertDialog$Builder(0, hw1Var.Ha, hw1Var.getParentActivity());
                String M0 = jh6.M0(2131689472, null);
                ce ceVar = alertDialog$Builder.a;
                ceVar.S = M0;
                String M02 = jh6.M0(2131747489, null);
                li7 li7Var = this.c;
                alertDialog$Builder.j(M02, new tg(hw1Var, li7Var, this.d, this.e, (byte) 1));
                alertDialog$Builder.g(jh6.M0(2131752564, null), null);
                ceVar.U = jh6.M0(2131745341, null);
                hw1Var.showDialog(ceVar);
                li7Var.B2 = 0;
                li7.e1().edit().putInt("secretWebpage2", li7Var.B2).commit();
                return;
        }
    }

    public qn1(hw1 hw1Var, CharSequence charSequence, li7 li7Var, boolean z) {
        this.b = hw1Var;
        this.d = charSequence;
        this.c = li7Var;
        this.e = z;
    }
}
