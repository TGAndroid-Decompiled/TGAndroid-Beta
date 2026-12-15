package defpackage;

import org.telegram.tgnet.tl.TL_stars;
import org.telegram.ui.ActionBar.e;
import org.telegram.ui.LaunchActivity;
public final class l2b implements Runnable {
    public final byte a;
    public final t4b b;

    public l2b(t4b t4bVar, byte b) {
        this.a = b;
        this.b = t4bVar;
    }

    @Override
    public final void run() {
        byte b = this.a;
        t4b t4bVar = this.b;
        switch (b) {
            case 0:
                t4bVar.dismiss();
                e S = LaunchActivity.S();
                TL_stars.TL_starGiftUnique x1 = t4bVar.x1();
                if (S != null && x1 != null) {
                    om3 om3Var = new om3(jo4.j(4, "onlySelect", "dialogsType", true));
                    om3Var.E2 = new fd8(t4bVar, x1, om3Var, (byte) 14);
                    S.presentFragment(om3Var);
                    return;
                }
                return;
            case 1:
                t4bVar.X1();
                return;
            case 2:
                t4bVar.onBackPressed();
                return;
            case 3:
                my0 my0Var = t4bVar.c;
                e41.a(my0Var, new z2b(t4bVar, my0Var));
                e41 Q = new m41(my0Var, t4bVar.H0).Q(2131624291, 24, ii6.M0(2131749708, null));
                r3b.a(Q);
                Q.j();
                return;
            default:
                new hk5(t4bVar.getContext()).show();
                return;
        }
    }
}
