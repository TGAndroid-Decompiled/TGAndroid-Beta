package defpackage;

import android.app.Activity;
import android.content.Context;
import android.content.res.Configuration;
import java.util.HashSet;
import org.telegram.ui.ActionBar.AlertDialog$Builder;
import org.telegram.ui.ActionBar.e;
public final class bp0 extends dz0 {
    public static bp0 n1;
    public final zo0 k1;
    public final qca l1;
    public boolean m1;

    public bp0(Activity activity, yp0 yp0Var, qca qcaVar, ule uleVar, boolean z) {
        super(1, uleVar, (Context) activity, true);
        boolean z2;
        boolean z3;
        this.l1 = qcaVar;
        this.x0 = false;
        this.w0 = false;
        this.U0 = false;
        p0(0);
        D();
        if (so2.h(yle.u0(yle.b5, this.K0)) > 0.699999988079071d) {
            z2 = true;
        } else {
            z2 = false;
        }
        nm.q3(this, z2);
        if (getContext().getResources().getConfiguration().orientation == 2) {
            z3 = true;
        } else {
            z3 = false;
        }
        this.m1 = z3;
        zo0 zo0Var = new zo0(this, getContext(), qcaVar, uleVar, yp0Var);
        this.k1 = zo0Var;
        zo0Var.setOverScrollMode(2);
        zo0Var.setClipToPadding(false);
        zo0Var.setAdapter(new ap0(yp0Var, qcaVar));
        zo0Var.setPosition(0);
        this.Q = zo0Var;
        yp0Var.n2 = new yo0(this, (byte) 0);
        yp0Var.l2 = new gj2(this, qcaVar, false, (byte) 10);
        qcaVar.o2 = new d57(this, yp0Var, uleVar, (byte) 10);
        qcaVar.m2 = new yo0(this, (byte) 1);
        if (!z) {
            mk7.w1(this.a).S1().T();
        }
        o41.a(this.c, new o00((byte) 1));
    }

    public static void z0(e eVar, ule uleVar, long j, ymc ymcVar) {
        e eVar2;
        if (n1 != null) {
            return;
        }
        boolean z = uleVar instanceof y73;
        if (z) {
            eVar2 = new hw0(eVar);
        } else {
            eVar2 = eVar;
        }
        bp0 bp0Var = new bp0(eVar.getParentActivity(), new yp0(eVar2, j, ymcVar), new qca(eVar2, j), eVar2.getResourceProvider(), z);
        bp0Var.show();
        n1 = bp0Var;
    }

    @Override
    public final void C() {
        super.C();
        n1 = null;
    }

    @Override
    public final void X(Configuration configuration) {
        boolean z;
        this.l1.X(configuration);
        if (getContext().getResources().getConfiguration().orientation == 2) {
            z = true;
        } else {
            z = false;
        }
        this.m1 = z;
    }

    @Override
    public final void onBackPressed() {
        String M0;
        zo0 zo0Var = this.k1;
        if (zo0Var.getCurrentPosition() > 0) {
            qca qcaVar = this.l1;
            HashSet hashSet = qcaVar.Y1;
            int size = hashSet.size();
            HashSet hashSet2 = qcaVar.Z1;
            if (size == hashSet2.size() && hashSet2.containsAll(hashSet) && hashSet.containsAll(hashSet2)) {
                if (this.d) {
                    nm.x1(qcaVar.b);
                }
                zo0Var.E(0);
                return;
            }
            byte b = qcaVar.l2;
            Context context = qcaVar.getContext();
            ule uleVar = qcaVar.K0;
            kca kcaVar = new kca(qcaVar, (byte) 0);
            kca kcaVar2 = new kca(qcaVar, (byte) 6);
            AlertDialog$Builder alertDialog$Builder = new AlertDialog$Builder(0, uleVar, context);
            String M02 = fj6.M0(2131743250, "UnsavedChanges");
            ze zeVar = alertDialog$Builder.a;
            zeVar.V = M02;
            if (b != 1) {
                if (b != 2) {
                    if (b != 3) {
                        M0 = "";
                    } else {
                        M0 = fj6.M0(2131753551, "BoostingApplyChangesCountries");
                    }
                } else {
                    M0 = fj6.M0(2131753552, "BoostingApplyChangesChannels");
                }
            } else {
                M0 = fj6.M0(2131753550, "BoostingApplyChangesUsers");
            }
            zeVar.X = M0;
            alertDialog$Builder.j(fj6.M0(2131754169, "ApplyTheme"), new ag0(kcaVar, (byte) 6));
            alertDialog$Builder.g(fj6.M0(2131751329, "Discard"), new ag0(kcaVar2, (byte) 7));
            alertDialog$Builder.o();
            return;
        }
        super.onBackPressed();
    }

    @Override
    public final boolean z() {
        return false;
    }
}
