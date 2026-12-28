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
    public final waa l1;
    public boolean m1;

    public bp0(Activity activity, yp0 yp0Var, waa waaVar, wie wieVar, boolean z) {
        super(1, wieVar, (Context) activity, true);
        boolean z2;
        boolean z3;
        this.l1 = waaVar;
        this.x0 = false;
        this.w0 = false;
        this.U0 = false;
        p0(0);
        D();
        if (ro2.h(aje.u0(aje.b5, this.K0)) > 0.699999988079071d) {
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
        zo0 zo0Var = new zo0(this, getContext(), waaVar, wieVar, yp0Var);
        this.k1 = zo0Var;
        zo0Var.setOverScrollMode(2);
        zo0Var.setClipToPadding(false);
        zo0Var.setAdapter(new ap0(yp0Var, waaVar));
        zo0Var.setPosition(0);
        this.Q = zo0Var;
        yp0Var.n2 = new yo0(this, (byte) 0);
        yp0Var.l2 = new fj2(this, waaVar, false, (byte) 10);
        waaVar.o2 = new w37(this, yp0Var, wieVar, (byte) 10);
        waaVar.m2 = new yo0(this, (byte) 1);
        if (!z) {
            gj7.w1(this.a).S1().T();
        }
        n41.a(this.c, new o00((byte) 1));
    }

    public static void z0(e eVar, wie wieVar, long j, gkc gkcVar) {
        e eVar2;
        if (n1 != null) {
            return;
        }
        boolean z = wieVar instanceof x73;
        if (z) {
            eVar2 = new hw0(eVar);
        } else {
            eVar2 = eVar;
        }
        bp0 bp0Var = new bp0(eVar.getParentActivity(), new yp0(eVar2, j, gkcVar), new waa(eVar2, j), eVar2.getResourceProvider(), z);
        bp0Var.show();
        n1 = bp0Var;
    }

    @Override
    public final void C() {
        super.C();
        n1 = null;
    }

    @Override
    public final void W(Configuration configuration) {
        boolean z;
        this.l1.W(configuration);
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
            waa waaVar = this.l1;
            HashSet hashSet = waaVar.Y1;
            int size = hashSet.size();
            HashSet hashSet2 = waaVar.Z1;
            if (size == hashSet2.size() && hashSet2.containsAll(hashSet) && hashSet.containsAll(hashSet2)) {
                if (this.d) {
                    nm.x1(waaVar.b);
                }
                zo0Var.E(0);
                return;
            }
            byte b = waaVar.l2;
            Context context = waaVar.getContext();
            wie wieVar = waaVar.K0;
            paa paaVar = new paa(waaVar, (byte) 0);
            paa paaVar2 = new paa(waaVar, (byte) 6);
            AlertDialog$Builder alertDialog$Builder = new AlertDialog$Builder(0, wieVar, context);
            String M02 = ki6.M0(2131743284, "UnsavedChanges");
            ze zeVar = alertDialog$Builder.a;
            zeVar.V = M02;
            if (b != 1) {
                if (b != 2) {
                    if (b != 3) {
                        M0 = "";
                    } else {
                        M0 = ki6.M0(2131753551, "BoostingApplyChangesCountries");
                    }
                } else {
                    M0 = ki6.M0(2131753552, "BoostingApplyChangesChannels");
                }
            } else {
                M0 = ki6.M0(2131753550, "BoostingApplyChangesUsers");
            }
            zeVar.X = M0;
            alertDialog$Builder.j(ki6.M0(2131754169, "ApplyTheme"), new ag0(paaVar, (byte) 6));
            alertDialog$Builder.g(ki6.M0(2131751329, "Discard"), new ag0(paaVar2, (byte) 7));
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
