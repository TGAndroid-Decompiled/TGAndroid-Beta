package defpackage;

import org.telegram.ui.ActionBar.AlertDialog$Builder;
public final class gn1 implements Runnable {
    public final byte a = 0;
    public final zv1 b;
    public final ye7 c;
    public final CharSequence d;
    public final boolean e;

    public gn1(zv1 zv1Var, ye7 ye7Var, CharSequence charSequence, boolean z) {
        this.b = zv1Var;
        this.c = ye7Var;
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
                zv1 zv1Var = this.b;
                AlertDialog$Builder alertDialog$Builder = new AlertDialog$Builder(0, zv1Var.Ca, zv1Var.getParentActivity());
                String M0 = nd6.M0(2131689472, null);
                ie ieVar = alertDialog$Builder.a;
                ieVar.S = M0;
                String M02 = nd6.M0(2131747526, null);
                ye7 ye7Var = this.c;
                alertDialog$Builder.j(M02, new ah(zv1Var, ye7Var, this.d, this.e, (byte) 1));
                alertDialog$Builder.g(nd6.M0(2131752538, null), null);
                ieVar.U = nd6.M0(2131745381, null);
                zv1Var.showDialog(ieVar);
                ye7Var.z2 = 0;
                ye7.f1().edit().putInt("secretWebpage2", ye7Var.z2).commit();
                return;
        }
    }

    public gn1(zv1 zv1Var, CharSequence charSequence, ye7 ye7Var, boolean z) {
        this.b = zv1Var;
        this.d = charSequence;
        this.c = ye7Var;
        this.e = z;
    }
}
