package defpackage;

import org.telegram.ui.ActionBar.AlertDialog$Builder;
public final class ip1 implements Runnable {
    public final byte a = 0;
    public final yx1 b;
    public final pq7 c;
    public final CharSequence d;
    public final boolean e;

    public ip1(yx1 yx1Var, pq7 pq7Var, CharSequence charSequence, boolean z) {
        this.b = yx1Var;
        this.c = pq7Var;
        this.d = charSequence;
        this.e = z;
    }

    @Override
    public final void run() {
        switch (this.a) {
            case 0:
                this.b.I9(this.d, this.c, this.e);
                return;
            default:
                yx1 yx1Var = this.b;
                AlertDialog$Builder alertDialog$Builder = new AlertDialog$Builder(0, yx1Var.Ma, yx1Var.getParentActivity());
                String M0 = xo6.M0(2131689472, null);
                ef efVar = alertDialog$Builder.a;
                efVar.V = M0;
                String M02 = xo6.M0(2131747393, null);
                pq7 pq7Var = this.c;
                alertDialog$Builder.j(M02, new vh(yx1Var, pq7Var, this.d, this.e, (byte) 1));
                alertDialog$Builder.g(xo6.M0(2131752532, null), null);
                efVar.X = xo6.M0(2131745244, null);
                yx1Var.showDialog(efVar);
                pq7Var.E2 = 0;
                pq7.f1().edit().putInt("secretWebpage2", pq7Var.E2).commit();
                return;
        }
    }

    public ip1(yx1 yx1Var, CharSequence charSequence, pq7 pq7Var, boolean z) {
        this.b = yx1Var;
        this.d = charSequence;
        this.c = pq7Var;
        this.e = z;
    }
}
