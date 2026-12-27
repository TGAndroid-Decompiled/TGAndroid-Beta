package defpackage;

import org.telegram.ui.ActionBar.AlertDialog$Builder;
public final class cp1 implements Runnable {
    public final byte a = 0;
    public final rx1 b;
    public final kq7 c;
    public final CharSequence d;
    public final boolean e;

    public cp1(rx1 rx1Var, kq7 kq7Var, CharSequence charSequence, boolean z) {
        this.b = rx1Var;
        this.c = kq7Var;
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
                rx1 rx1Var = this.b;
                AlertDialog$Builder alertDialog$Builder = new AlertDialog$Builder(0, rx1Var.Na, rx1Var.getParentActivity());
                String M0 = qo6.M0(2131689472, null);
                df dfVar = alertDialog$Builder.a;
                dfVar.V = M0;
                String M02 = qo6.M0(2131747396, null);
                kq7 kq7Var = this.c;
                alertDialog$Builder.j(M02, new uh(rx1Var, kq7Var, this.d, this.e, (byte) 1));
                alertDialog$Builder.g(qo6.M0(2131752532, null), null);
                dfVar.X = qo6.M0(2131745247, null);
                rx1Var.showDialog(dfVar);
                kq7Var.E2 = 0;
                kq7.g1().edit().putInt("secretWebpage2", kq7Var.E2).commit();
                return;
        }
    }

    public cp1(rx1 rx1Var, CharSequence charSequence, kq7 kq7Var, boolean z) {
        this.b = rx1Var;
        this.d = charSequence;
        this.c = kq7Var;
        this.e = z;
    }
}
