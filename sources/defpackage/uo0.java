package defpackage;

import android.app.Activity;
import android.content.Context;
import android.content.res.Configuration;
import java.util.HashSet;
import org.telegram.ui.ActionBar.AlertDialog$Builder;
import org.telegram.ui.ActionBar.e;
public final class uo0 extends sy0 {
    public static uo0 n1;
    public final so0 k1;
    public final q6a l1;
    public boolean m1;

    public uo0(Activity activity, rp0 rp0Var, q6a q6aVar, wue wueVar, boolean z) {
        super(1, wueVar, (Context) activity, true);
        boolean z2;
        boolean z3;
        this.l1 = q6aVar;
        this.x0 = false;
        this.w0 = false;
        this.U0 = false;
        o0(0);
        D();
        if (en2.h(ave.u0(ave.b5, this.K0)) > 0.699999988079071d) {
            z2 = true;
        } else {
            z2 = false;
        }
        pm.q3(this, z2);
        if (getContext().getResources().getConfiguration().orientation == 2) {
            z3 = true;
        } else {
            z3 = false;
        }
        this.m1 = z3;
        so0 so0Var = new so0(this, getContext(), q6aVar, wueVar, rp0Var);
        this.k1 = so0Var;
        so0Var.setOverScrollMode(2);
        so0Var.setClipToPadding(false);
        so0Var.setAdapter(new to0(rp0Var, q6aVar));
        so0Var.setPosition(0);
        this.Q = so0Var;
        rp0Var.n2 = new ro0(this, (byte) 0);
        rp0Var.l2 = new uh2(this, q6aVar, (byte) 9);
        q6aVar.o2 = new f17(this, rp0Var, wueVar, (byte) 11);
        q6aVar.m2 = new ro0(this, (byte) 1);
        if (!z) {
            gg7.w1(this.a).S1().T();
        }
        c41.a(this.c, new k00((byte) 1));
    }

    public static void y0(e eVar, wue wueVar, long j, upc upcVar) {
        e eVar2;
        if (n1 != null) {
            return;
        }
        boolean z = wueVar instanceof j63;
        if (z) {
            eVar2 = new wv0(eVar);
        } else {
            eVar2 = eVar;
        }
        uo0 uo0Var = new uo0(eVar.getParentActivity(), new rp0(eVar2, j, upcVar), new q6a(eVar2, j), eVar2.getResourceProvider(), z);
        uo0Var.show();
        n1 = uo0Var;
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
        so0 so0Var = this.k1;
        if (so0Var.getCurrentPosition() > 0) {
            q6a q6aVar = this.l1;
            HashSet hashSet = q6aVar.Y1;
            int size = hashSet.size();
            HashSet hashSet2 = q6aVar.Z1;
            if (size == hashSet2.size() && hashSet2.containsAll(hashSet) && hashSet.containsAll(hashSet2)) {
                if (this.d) {
                    pm.x1(q6aVar.b);
                }
                so0Var.C(0);
                return;
            }
            byte b = q6aVar.l2;
            Context context = q6aVar.getContext();
            wue wueVar = q6aVar.K0;
            k6a k6aVar = new k6a(q6aVar, (byte) 0);
            k6a k6aVar2 = new k6a(q6aVar, (byte) 6);
            AlertDialog$Builder alertDialog$Builder = new AlertDialog$Builder(0, wueVar, context);
            String M02 = rf6.M0(2131743248, "UnsavedChanges");
            bf bfVar = alertDialog$Builder.a;
            bfVar.V = M02;
            if (b != 1) {
                if (b != 2) {
                    if (b != 3) {
                        M0 = "";
                    } else {
                        M0 = rf6.M0(2131753551, "BoostingApplyChangesCountries");
                    }
                } else {
                    M0 = rf6.M0(2131753552, "BoostingApplyChangesChannels");
                }
            } else {
                M0 = rf6.M0(2131753550, "BoostingApplyChangesUsers");
            }
            bfVar.X = M0;
            alertDialog$Builder.j(rf6.M0(2131754169, "ApplyTheme"), new uf0(k6aVar, (byte) 6));
            alertDialog$Builder.g(rf6.M0(2131751329, "Discard"), new uf0(k6aVar2, (byte) 7));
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
