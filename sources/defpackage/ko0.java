package defpackage;

import android.app.Activity;
import android.content.Context;
import android.content.res.Configuration;
import java.util.HashSet;
import org.telegram.tgnet.tl.TL_stories;
import org.telegram.ui.ActionBar.AlertDialog$Builder;
import org.telegram.ui.ActionBar.e;
public final class ko0 extends ry0 {
    public static ko0 k1;
    public final ho0 h1;
    public final pda i1;
    public boolean j1;

    public ko0(Activity activity, hp0 hp0Var, pda pdaVar, k0c k0cVar, boolean z) {
        super(1, k0cVar, (Context) activity, true);
        boolean z2;
        boolean z3;
        this.i1 = pdaVar;
        this.u0 = false;
        this.t0 = false;
        this.R0 = false;
        p0(0);
        F();
        if (fp2.h(p0c.u0(p0c.b5, this.H0)) > 0.699999988079071d) {
            z2 = true;
        } else {
            z2 = false;
        }
        bm.p3(this, z2);
        if (getContext().getResources().getConfiguration().orientation == 2) {
            z3 = true;
        } else {
            z3 = false;
        }
        this.j1 = z3;
        ho0 ho0Var = new ho0(this, getContext(), pdaVar, k0cVar, hp0Var);
        this.h1 = ho0Var;
        ho0Var.setOverScrollMode(2);
        ho0Var.setClipToPadding(false);
        ho0Var.setAdapter(new io0(hp0Var, pdaVar));
        ho0Var.setPosition(0);
        this.N = ho0Var;
        hp0Var.k2 = new go0(this, (byte) 0);
        hp0Var.i2 = new a57(this, pdaVar, (byte) 8);
        pdaVar.l2 = new jo0(this, hp0Var, k0cVar);
        pdaVar.j2 = new go0(this, (byte) 1);
        if (!z) {
            pk7.u1(this.a).Q1().T();
        }
        b41.a(this.c, new a00((byte) 1));
    }

    public static void z0(e eVar, k0c k0cVar, long j, TL_stories.PrepaidGiveaway prepaidGiveaway) {
        e eVar2;
        if (k1 != null) {
            return;
        }
        boolean z = k0cVar instanceof n83;
        if (z) {
            eVar2 = new vv0(eVar);
        } else {
            eVar2 = eVar;
        }
        ko0 ko0Var = new ko0(eVar.getParentActivity(), new hp0(eVar2, j, prepaidGiveaway), new pda(eVar2, j), eVar2.getResourceProvider(), z);
        ko0Var.show();
        k1 = ko0Var;
    }

    @Override
    public final boolean A() {
        return false;
    }

    @Override
    public final void E() {
        super.E();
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
        ho0 ho0Var = this.h1;
        if (ho0Var.getCurrentPosition() > 0) {
            pda pdaVar = this.i1;
            HashSet hashSet = pdaVar.V1;
            int size = hashSet.size();
            HashSet hashSet2 = pdaVar.W1;
            if (size == hashSet2.size() && hashSet2.containsAll(hashSet) && hashSet.containsAll(hashSet2)) {
                if (this.d) {
                    bm.x1(pdaVar.b);
                }
                ho0Var.E(0);
                return;
            }
            byte b = pdaVar.i2;
            Context context = pdaVar.getContext();
            k0c k0cVar = pdaVar.H0;
            kda kdaVar = new kda(pdaVar, (byte) 0);
            kda kdaVar2 = new kda(pdaVar, (byte) 6);
            AlertDialog$Builder alertDialog$Builder = new AlertDialog$Builder(0, k0cVar, context);
            String M02 = wi6.M0(2131743312, "UnsavedChanges");
            de deVar = alertDialog$Builder.a;
            deVar.S = M02;
            if (b != 1) {
                if (b != 2) {
                    if (b != 3) {
                        M0 = "";
                    } else {
                        M0 = wi6.M0(2131753583, "BoostingApplyChangesCountries");
                    }
                } else {
                    M0 = wi6.M0(2131753584, "BoostingApplyChangesChannels");
                }
            } else {
                M0 = wi6.M0(2131753582, "BoostingApplyChangesUsers");
            }
            deVar.U = M0;
            alertDialog$Builder.j(wi6.M0(2131754201, "ApplyTheme"), new mh0(kdaVar, (byte) 4));
            alertDialog$Builder.g(wi6.M0(2131751362, "Discard"), new mh0(kdaVar2, (byte) 5));
            alertDialog$Builder.o();
            return;
        }
        super.onBackPressed();
    }
}
