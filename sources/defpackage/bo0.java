package defpackage;

import android.app.Activity;
import android.content.Context;
import android.content.res.Configuration;
import java.util.HashSet;
import org.telegram.tgnet.tl.TL_stories;
import org.telegram.ui.ActionBar.AlertDialog$Builder;
import org.telegram.ui.ActionBar.e;
public final class bo0 extends ly0 {
    public static bo0 k1;
    public final yn0 h1;
    public final l9a i1;
    public boolean j1;

    public bo0(Activity activity, yo0 yo0Var, l9a l9aVar, hvb hvbVar, boolean z) {
        super(1, hvbVar, (Context) activity, true);
        boolean z2;
        boolean z3;
        this.i1 = l9aVar;
        this.u0 = false;
        this.t0 = false;
        this.R0 = false;
        o0(0);
        F();
        if (mo2.h(lvb.v0(lvb.h5, this.H0)) > 0.699999988079071d) {
            z2 = true;
        } else {
            z2 = false;
        }
        pl.n3(this, z2);
        if (getContext().getResources().getConfiguration().orientation == 2) {
            z3 = true;
        } else {
            z3 = false;
        }
        this.j1 = z3;
        yn0 yn0Var = new yn0(this, getContext(), l9aVar, hvbVar, yo0Var);
        this.h1 = yn0Var;
        yn0Var.setOverScrollMode(2);
        yn0Var.setClipToPadding(false);
        yn0Var.setAdapter(new zn0(yo0Var, l9aVar));
        yn0Var.setPosition(0);
        this.N = yn0Var;
        yo0Var.k2 = new xn0(this, (byte) 0);
        yo0Var.i2 = new y17(this, l9aVar, (byte) 9);
        l9aVar.l2 = new ao0(this, yo0Var, hvbVar);
        l9aVar.j2 = new xn0(this, (byte) 1);
        if (!z) {
            kh7.s1(this.a).O1().T();
        }
        u31.a(this.c, new oz((byte) 1));
    }

    public static void y0(e eVar, hvb hvbVar, long j, TL_stories.PrepaidGiveaway prepaidGiveaway) {
        e eVar2;
        if (k1 != null) {
            return;
        }
        boolean z = hvbVar instanceof w73;
        if (z) {
            eVar2 = new pv0(eVar);
        } else {
            eVar2 = eVar;
        }
        bo0 bo0Var = new bo0(eVar.getParentActivity(), new yo0(eVar2, j, prepaidGiveaway), new l9a(eVar2, j), eVar2.getResourceProvider(), z);
        bo0Var.show();
        k1 = bo0Var;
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
        yn0 yn0Var = this.h1;
        if (yn0Var.getCurrentPosition() > 0) {
            l9a l9aVar = this.i1;
            HashSet hashSet = l9aVar.V1;
            int size = hashSet.size();
            HashSet hashSet2 = l9aVar.W1;
            if (size == hashSet2.size() && hashSet2.containsAll(hashSet) && hashSet.containsAll(hashSet2)) {
                if (this.d) {
                    pl.v1(l9aVar.b);
                }
                yn0Var.D(0);
                return;
            }
            byte b = l9aVar.i2;
            Context context = l9aVar.getContext();
            hvb hvbVar = l9aVar.H0;
            g9a g9aVar = new g9a(l9aVar, (byte) 0);
            g9a g9aVar2 = new g9a(l9aVar, (byte) 6);
            AlertDialog$Builder alertDialog$Builder = new AlertDialog$Builder(0, hvbVar, context);
            String M02 = ag6.M0(2131743431, "UnsavedChanges");
            qd qdVar = alertDialog$Builder.a;
            qdVar.S = M02;
            if (b != 1) {
                if (b != 2) {
                    if (b != 3) {
                        M0 = "";
                    } else {
                        M0 = ag6.M0(2131753581, "BoostingApplyChangesCountries");
                    }
                } else {
                    M0 = ag6.M0(2131753582, "BoostingApplyChangesChannels");
                }
            } else {
                M0 = ag6.M0(2131753580, "BoostingApplyChangesUsers");
            }
            qdVar.U = M0;
            alertDialog$Builder.j(ag6.M0(2131754201, "ApplyTheme"), new bh0(g9aVar, (byte) 4));
            alertDialog$Builder.g(ag6.M0(2131751363, "Discard"), new bh0(g9aVar2, (byte) 5));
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
