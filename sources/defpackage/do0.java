package defpackage;

import android.app.Activity;
import android.content.Context;
import android.content.res.Configuration;
import java.util.HashSet;
import org.telegram.tgnet.tl.TL_stories;
import org.telegram.ui.ActionBar.AlertDialog$Builder;
import org.telegram.ui.ActionBar.e;
public final class do0 extends my0 {
    public static do0 o1;
    public final ao0 l1;
    public final l5a m1;
    public boolean n1;

    public do0(Activity activity, ap0 ap0Var, l5a l5aVar, wqb wqbVar, boolean z) {
        super(1, wqbVar, (Context) activity, true);
        boolean z2;
        boolean z3;
        this.m1 = l5aVar;
        this.w0 = false;
        this.v0 = false;
        this.T0 = false;
        t0(0);
        J();
        if (co2.h(brb.v0(brb.h5, this.J0)) > 0.699999988079071d) {
            z2 = true;
        } else {
            z2 = false;
        }
        hm.l3(this, z2);
        if (getContext().getResources().getConfiguration().orientation == 2) {
            z3 = true;
        } else {
            z3 = false;
        }
        this.n1 = z3;
        ao0 ao0Var = new ao0(this, getContext(), l5aVar, wqbVar, ap0Var);
        this.l1 = ao0Var;
        ao0Var.setOverScrollMode(2);
        ao0Var.setClipToPadding(false);
        ao0Var.setAdapter(new bo0(ap0Var, l5aVar));
        ao0Var.setPosition(0);
        this.O = ao0Var;
        ap0Var.o2 = new zn0(this, (byte) 0);
        ap0Var.m2 = new si2(this, l5aVar, false, (byte) 11);
        l5aVar.p2 = new co0(this, ap0Var, wqbVar);
        l5aVar.n2 = new zn0(this, (byte) 1);
        if (!z) {
            ye7.t1(this.a).P1().T();
        }
        v31.a(this.c, new oz((byte) 1));
    }

    public static void E0(e eVar, wqb wqbVar, long j, TL_stories.PrepaidGiveaway prepaidGiveaway) {
        e eVar2;
        if (o1 != null) {
            return;
        }
        boolean z = wqbVar instanceof f73;
        if (z) {
            eVar2 = new qv0(eVar);
        } else {
            eVar2 = eVar;
        }
        do0 do0Var = new do0(eVar.getParentActivity(), new ap0(eVar2, j, prepaidGiveaway), new l5a(eVar2, j), eVar2.getResourceProvider(), z);
        do0Var.show();
        o1 = do0Var;
    }

    @Override
    public final boolean D() {
        return false;
    }

    @Override
    public final void H() {
        super.H();
        o1 = null;
    }

    @Override
    public final void a0(Configuration configuration) {
        boolean z;
        this.m1.a0(configuration);
        if (getContext().getResources().getConfiguration().orientation == 2) {
            z = true;
        } else {
            z = false;
        }
        this.n1 = z;
    }

    @Override
    public final void onBackPressed() {
        String M0;
        ao0 ao0Var = this.l1;
        if (ao0Var.getCurrentPosition() > 0) {
            l5a l5aVar = this.m1;
            HashSet hashSet = l5aVar.Z1;
            int size = hashSet.size();
            HashSet hashSet2 = l5aVar.a2;
            if (size == hashSet2.size() && hashSet2.containsAll(hashSet) && hashSet.containsAll(hashSet2)) {
                if (this.d) {
                    hm.t1(l5aVar.b);
                }
                ao0Var.F(0);
                return;
            }
            byte b = l5aVar.m2;
            Context context = l5aVar.getContext();
            wqb wqbVar = l5aVar.J0;
            g5a g5aVar = new g5a(l5aVar, (byte) 0);
            g5a g5aVar2 = new g5a(l5aVar, (byte) 6);
            AlertDialog$Builder alertDialog$Builder = new AlertDialog$Builder(0, wqbVar, context);
            String M02 = nd6.M0(2131743458, "UnsavedChanges");
            ie ieVar = alertDialog$Builder.a;
            ieVar.S = M02;
            if (b != 1) {
                if (b != 2) {
                    if (b != 3) {
                        M0 = "";
                    } else {
                        M0 = nd6.M0(2131753557, "BoostingApplyChangesCountries");
                    }
                } else {
                    M0 = nd6.M0(2131753558, "BoostingApplyChangesChannels");
                }
            } else {
                M0 = nd6.M0(2131753556, "BoostingApplyChangesUsers");
            }
            ieVar.U = M0;
            alertDialog$Builder.j(nd6.M0(2131754177, "ApplyTheme"), new zg0(g5aVar, (byte) 5));
            alertDialog$Builder.g(nd6.M0(2131751339, "Discard"), new zg0(g5aVar2, (byte) 6));
            alertDialog$Builder.o();
            return;
        }
        super.onBackPressed();
    }
}
