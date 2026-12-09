package defpackage;

import org.telegram.ui.ActionBar.AlertDialog$Builder;
public final class tn1 implements Runnable {
    public final byte a = 0;
    public final kw1 b;
    public final xi7 c;
    public final CharSequence d;
    public final boolean e;

    public tn1(kw1 kw1Var, xi7 xi7Var, CharSequence charSequence, boolean z) {
        this.b = kw1Var;
        this.c = xi7Var;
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
                kw1 kw1Var = this.b;
                AlertDialog$Builder alertDialog$Builder = new AlertDialog$Builder(0, kw1Var.Da, kw1Var.getParentActivity());
                String M0 = kh6.M0(2131689472, null);
                de deVar = alertDialog$Builder.a;
                deVar.S = M0;
                String M02 = kh6.M0(2131747497, null);
                xi7 xi7Var = this.c;
                alertDialog$Builder.j(M02, new ug(kw1Var, xi7Var, this.d, this.e, (byte) 1));
                alertDialog$Builder.g(kh6.M0(2131752563, null), null);
                deVar.U = kh6.M0(2131745349, null);
                kw1Var.showDialog(deVar);
                xi7Var.B2 = 0;
                xi7.e1().edit().putInt("secretWebpage2", xi7Var.B2).commit();
                return;
        }
    }

    public tn1(kw1 kw1Var, CharSequence charSequence, xi7 xi7Var, boolean z) {
        this.b = kw1Var;
        this.d = charSequence;
        this.c = xi7Var;
        this.e = z;
    }
}
