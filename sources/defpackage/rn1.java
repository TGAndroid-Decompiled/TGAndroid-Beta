package defpackage;

import org.telegram.ui.ActionBar.AlertDialog$Builder;
public final class rn1 implements Runnable {
    public final byte a = 1;
    public final yv1 b;
    public final gj7 c;
    public final CharSequence d;
    public final boolean e;

    public rn1(yv1 yv1Var, gj7 gj7Var, CharSequence charSequence, boolean z) {
        this.b = yv1Var;
        this.c = gj7Var;
        this.d = charSequence;
        this.e = z;
    }

    @Override
    public final void run() {
        switch (this.a) {
            case 0:
                this.b.M9(this.d, this.c, this.e);
                return;
            default:
                yv1 yv1Var = this.b;
                AlertDialog$Builder alertDialog$Builder = new AlertDialog$Builder(0, yv1Var.Na, yv1Var.getParentActivity());
                String M0 = ki6.M0(2131689472, null);
                ze zeVar = alertDialog$Builder.a;
                zeVar.V = M0;
                String M02 = ki6.M0(2131747396, null);
                gj7 gj7Var = this.c;
                alertDialog$Builder.j(M02, new rh(yv1Var, gj7Var, this.d, this.e, (byte) 1));
                alertDialog$Builder.g(ki6.M0(2131752532, null), null);
                zeVar.X = ki6.M0(2131745247, null);
                yv1Var.showDialog(zeVar);
                gj7Var.E2 = 0;
                gj7.g1().edit().putInt("secretWebpage2", gj7Var.E2).commit();
                return;
        }
    }

    public rn1(yv1 yv1Var, CharSequence charSequence, gj7 gj7Var, boolean z) {
        this.b = yv1Var;
        this.d = charSequence;
        this.c = gj7Var;
        this.e = z;
    }
}
