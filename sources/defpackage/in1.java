package defpackage;

import org.telegram.ui.ActionBar.AlertDialog$Builder;
public final class in1 implements Runnable {
    public final byte a = 0;
    public final bw1 b;
    public final kh7 c;
    public final CharSequence d;
    public final boolean e;

    public in1(bw1 bw1Var, kh7 kh7Var, CharSequence charSequence, boolean z) {
        this.b = bw1Var;
        this.c = kh7Var;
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
                String M0 = ag6.M0(2131689472, null);
                qd qdVar = alertDialog$Builder.a;
                qdVar.S = M0;
                String M02 = ag6.M0(2131747505, null);
                kh7 kh7Var = this.c;
                alertDialog$Builder.j(M02, new ig(bw1Var, kh7Var, this.d, this.e, (byte) 1));
                alertDialog$Builder.g(ag6.M0(2131752562, null), null);
                qdVar.U = ag6.M0(2131745357, null);
                bw1Var.showDialog(qdVar);
                kh7Var.B2 = 0;
                kh7.e1().edit().putInt("secretWebpage2", kh7Var.B2).commit();
                return;
        }
    }

    public in1(bw1 bw1Var, CharSequence charSequence, kh7 kh7Var, boolean z) {
        this.b = bw1Var;
        this.d = charSequence;
        this.c = kh7Var;
        this.e = z;
    }
}
