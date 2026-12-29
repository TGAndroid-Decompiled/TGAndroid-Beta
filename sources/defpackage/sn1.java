package defpackage;

import org.telegram.ui.ActionBar.AlertDialog$Builder;
public final class sn1 implements Runnable {
    public final byte a = 0;
    public final yv1 b;
    public final mk7 c;
    public final CharSequence d;
    public final boolean e;

    public sn1(yv1 yv1Var, mk7 mk7Var, CharSequence charSequence, boolean z) {
        this.b = yv1Var;
        this.c = mk7Var;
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
                String M0 = fj6.M0(2131689472, null);
                ze zeVar = alertDialog$Builder.a;
                zeVar.V = M0;
                String M02 = fj6.M0(2131747363, null);
                mk7 mk7Var = this.c;
                alertDialog$Builder.j(M02, new rh(yv1Var, mk7Var, this.d, this.e, (byte) 1));
                alertDialog$Builder.g(fj6.M0(2131752532, null), null);
                zeVar.X = fj6.M0(2131745214, null);
                yv1Var.showDialog(zeVar);
                mk7Var.E2 = 0;
                mk7.g1().edit().putInt("secretWebpage2", mk7Var.E2).commit();
                return;
        }
    }

    public sn1(yv1 yv1Var, CharSequence charSequence, mk7 mk7Var, boolean z) {
        this.b = yv1Var;
        this.d = charSequence;
        this.c = mk7Var;
        this.e = z;
    }
}
