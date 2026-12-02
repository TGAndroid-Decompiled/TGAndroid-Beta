package defpackage;

import org.telegram.ui.ActionBar.AlertDialog$Builder;
public final class hn1 implements Runnable {
    public final byte a = 0;
    public final bw1 b;
    public final zg7 c;
    public final CharSequence d;
    public final boolean e;

    public hn1(bw1 bw1Var, zg7 zg7Var, CharSequence charSequence, boolean z) {
        this.b = bw1Var;
        this.c = zg7Var;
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
                bw1 bw1Var = this.b;
                AlertDialog$Builder alertDialog$Builder = new AlertDialog$Builder(0, bw1Var.Da, bw1Var.getParentActivity());
                String M0 = pf6.M0(2131689472, null);
                pd pdVar = alertDialog$Builder.a;
                pdVar.S = M0;
                String M02 = pf6.M0(2131747545, null);
                zg7 zg7Var = this.c;
                alertDialog$Builder.j(M02, new hg(bw1Var, zg7Var, this.d, this.e, (byte) 1));
                alertDialog$Builder.g(pf6.M0(2131752562, null), null);
                pdVar.U = pf6.M0(2131745400, null);
                bw1Var.showDialog(pdVar);
                zg7Var.z2 = 0;
                zg7.e1().edit().putInt("secretWebpage2", zg7Var.z2).commit();
                return;
        }
    }

    public hn1(bw1 bw1Var, CharSequence charSequence, zg7 zg7Var, boolean z) {
        this.b = bw1Var;
        this.d = charSequence;
        this.c = zg7Var;
        this.e = z;
    }
}
