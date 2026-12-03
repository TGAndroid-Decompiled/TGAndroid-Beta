package defpackage;

import org.telegram.ui.ActionBar.AlertDialog$Builder;
public final class hn1 implements Runnable {
    public final byte a = 0;
    public final bw1 b;
    public final yg7 c;
    public final CharSequence d;
    public final boolean e;

    public hn1(bw1 bw1Var, yg7 yg7Var, CharSequence charSequence, boolean z) {
        this.b = bw1Var;
        this.c = yg7Var;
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
                String M0 = of6.M0(2131689472, null);
                pd pdVar = alertDialog$Builder.a;
                pdVar.S = M0;
                String M02 = of6.M0(2131747545, null);
                yg7 yg7Var = this.c;
                alertDialog$Builder.j(M02, new hg(bw1Var, yg7Var, this.d, this.e, (byte) 1));
                alertDialog$Builder.g(of6.M0(2131752562, null), null);
                pdVar.U = of6.M0(2131745400, null);
                bw1Var.showDialog(pdVar);
                yg7Var.z2 = 0;
                yg7.e1().edit().putInt("secretWebpage2", yg7Var.z2).commit();
                return;
        }
    }

    public hn1(bw1 bw1Var, CharSequence charSequence, yg7 yg7Var, boolean z) {
        this.b = bw1Var;
        this.d = charSequence;
        this.c = yg7Var;
        this.e = z;
    }
}
