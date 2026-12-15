package defpackage;

import android.app.Activity;
import android.content.Context;
import android.content.res.Configuration;
import java.util.HashSet;
import org.telegram.tgnet.tl.TL_stories;
import org.telegram.ui.ActionBar.AlertDialog$Builder;
import org.telegram.ui.ActionBar.e;
public final class mo0 extends vy0 {
    public static mo0 k1;
    public final jo0 h1;
    public final uba i1;
    public boolean j1;

    public mo0(Activity activity, jp0 jp0Var, uba ubaVar, cyb cybVar, boolean z) {
        super(1, cybVar, (Context) activity, true);
        boolean z2;
        boolean z3;
        this.i1 = ubaVar;
        this.u0 = false;
        this.t0 = false;
        this.R0 = false;
        o0(0);
        G();
        if (hp2.h(gyb.u0(gyb.b5, this.H0)) > 0.699999988079071d) {
            z2 = true;
        } else {
            z2 = false;
        }
        bm.o3(this, z2);
        if (getContext().getResources().getConfiguration().orientation == 2) {
            z3 = true;
        } else {
            z3 = false;
        }
        this.j1 = z3;
        jo0 jo0Var = new jo0(this, getContext(), ubaVar, cybVar, jp0Var);
        this.h1 = jo0Var;
        jo0Var.setOverScrollMode(2);
        jo0Var.setClipToPadding(false);
        jo0Var.setAdapter(new ko0(jp0Var, ubaVar));
        jo0Var.setPosition(0);
        this.N = jo0Var;
        jp0Var.k2 = new io0(this, (byte) 0);
        jp0Var.i2 = new x37(this, ubaVar, (byte) 8);
        ubaVar.l2 = new lo0(this, jp0Var, cybVar);
        ubaVar.j2 = new io0(this, (byte) 1);
        if (!z) {
            oj7.s1(this.a).O1().T();
        }
        e41.a(this.c, new zz((byte) 1));
    }

    public static void y0(e eVar, cyb cybVar, long j, TL_stories.PrepaidGiveaway prepaidGiveaway) {
        e eVar2;
        if (k1 != null) {
            return;
        }
        boolean z = cybVar instanceof s83;
        if (z) {
            eVar2 = new zv0(eVar);
        } else {
            eVar2 = eVar;
        }
        mo0 mo0Var = new mo0(eVar.getParentActivity(), new jp0(eVar2, j, prepaidGiveaway), new uba(eVar2, j), eVar2.getResourceProvider(), z);
        mo0Var.show();
        k1 = mo0Var;
    }

    @Override
    public final boolean A() {
        return false;
    }

    @Override
    public final void F() {
        super.F();
        k1 = null;
    }

    @Override
    public final void W(Configuration configuration) {
        boolean z;
        this.i1.W(configuration);
        if (getContext().getResources().getConfiguration().orientation == 2) {
            z = true;
        } else {
            z = false;
        }
        this.j1 = z;
    }

    @Override
    public final void onBackPressed() {
        String M0;
        jo0 jo0Var = this.h1;
        if (jo0Var.getCurrentPosition() > 0) {
            uba ubaVar = this.i1;
            HashSet hashSet = ubaVar.V1;
            int size = hashSet.size();
            HashSet hashSet2 = ubaVar.W1;
            if (size == hashSet2.size() && hashSet2.containsAll(hashSet) && hashSet.containsAll(hashSet2)) {
                if (this.d) {
                    bm.w1(ubaVar.b);
                }
                jo0Var.E(0);
                return;
            }
            byte b = ubaVar.i2;
            Context context = ubaVar.getContext();
            cyb cybVar = ubaVar.H0;
            pba pbaVar = new pba(ubaVar, (byte) 0);
            pba pbaVar2 = new pba(ubaVar, (byte) 6);
            AlertDialog$Builder alertDialog$Builder = new AlertDialog$Builder(0, cybVar, context);
            String M02 = ki6.M0(2131743393, "UnsavedChanges");
            de deVar = alertDialog$Builder.a;
            deVar.S = M02;
            if (b != 1) {
                if (b != 2) {
                    if (b != 3) {
                        M0 = "";
                    } else {
                        M0 = ki6.M0(2131753583, "BoostingApplyChangesCountries");
                    }
                } else {
                    M0 = ki6.M0(2131753584, "BoostingApplyChangesChannels");
                }
            } else {
                M0 = ki6.M0(2131753582, "BoostingApplyChangesUsers");
            }
            deVar.U = M0;
            alertDialog$Builder.j(ki6.M0(2131754201, "ApplyTheme"), new mh0(pbaVar, (byte) 4));
            alertDialog$Builder.g(ki6.M0(2131751365, "Discard"), new mh0(pbaVar2, (byte) 5));
            alertDialog$Builder.o();
            return;
        }
        super.onBackPressed();
    }
}
