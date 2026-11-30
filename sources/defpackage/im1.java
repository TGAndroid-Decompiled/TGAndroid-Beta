package defpackage;

import org.telegram.ui.ActionBar.AlertDialog$Builder;
public final class im1 implements Runnable {
    public final byte a = 1;
    public final cv1 b;
    public final ce7 c;
    public final CharSequence d;
    public final boolean e;

    public im1(cv1 cv1Var, ce7 ce7Var, CharSequence charSequence, boolean z) {
        this.b = cv1Var;
        this.c = ce7Var;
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
                cv1 cv1Var = this.b;
                AlertDialog$Builder alertDialog$Builder = new AlertDialog$Builder(0, cv1Var.Ca, cv1Var.getParentActivity());
                String M0 = sc6.M0(2131689472, null);
                hd hdVar = alertDialog$Builder.a;
                hdVar.S = M0;
                String M02 = sc6.M0(2131747550, null);
                ce7 ce7Var = this.c;
                alertDialog$Builder.j(M02, new zf(cv1Var, ce7Var, this.d, this.e, (byte) 1));
                alertDialog$Builder.g(sc6.M0(2131752562, null), null);
                hdVar.U = sc6.M0(2131745405, null);
                cv1Var.showDialog(hdVar);
                ce7Var.z2 = 0;
                ce7.e1().edit().putInt("secretWebpage2", ce7Var.z2).commit();
                return;
        }
    }

    public im1(cv1 cv1Var, CharSequence charSequence, ce7 ce7Var, boolean z) {
        this.b = cv1Var;
        this.d = charSequence;
        this.c = ce7Var;
        this.e = z;
    }
}
