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
    public final e8a i1;
    public boolean j1;

    public bo0(Activity activity, yo0 yo0Var, e8a e8aVar, stb stbVar, boolean z) {
        super(1, stbVar, (Context) activity, true);
        boolean z2;
        boolean z3;
        this.i1 = e8aVar;
        this.u0 = false;
        this.t0 = false;
        this.R0 = false;
        o0(0);
        F();
        if (mo2.h(wtb.v0(wtb.h5, this.H0)) > 0.699999988079071d) {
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
        yn0 yn0Var = new yn0(this, getContext(), e8aVar, stbVar, yo0Var);
        this.h1 = yn0Var;
        yn0Var.setOverScrollMode(2);
        yn0Var.setClipToPadding(false);
        yn0Var.setAdapter(new zn0(yo0Var, e8aVar));
        yn0Var.setPosition(0);
        this.N = yn0Var;
        yo0Var.k2 = new xn0(this, (byte) 0);
        yo0Var.i2 = new o17(this, e8aVar, (byte) 9);
        e8aVar.l2 = new ao0(this, yo0Var, stbVar);
        e8aVar.j2 = new xn0(this, (byte) 1);
        if (!z) {
            ah7.s1(this.a).O1().T();
        }
        u31.a(this.c, new oz((byte) 1));
    }

    public static void y0(e eVar, stb stbVar, long j, TL_stories.PrepaidGiveaway prepaidGiveaway) {
        e eVar2;
        if (k1 != null) {
            return;
        }
        boolean z = stbVar instanceof x73;
        if (z) {
            eVar2 = new pv0(eVar);
        } else {
            eVar2 = eVar;
        }
        bo0 bo0Var = new bo0(eVar.getParentActivity(), new yo0(eVar2, j, prepaidGiveaway), new e8a(eVar2, j), eVar2.getResourceProvider(), z);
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
            e8a e8aVar = this.i1;
            HashSet hashSet = e8aVar.V1;
            int size = hashSet.size();
            HashSet hashSet2 = e8aVar.W1;
            if (size == hashSet2.size() && hashSet2.containsAll(hashSet) && hashSet.containsAll(hashSet2)) {
                if (this.d) {
                    pl.v1(e8aVar.b);
                }
                yn0Var.D(0);
                return;
            }
            byte b = e8aVar.i2;
            Context context = e8aVar.getContext();
            stb stbVar = e8aVar.H0;
            z7a z7aVar = new z7a(e8aVar, (byte) 0);
            z7a z7aVar2 = new z7a(e8aVar, (byte) 6);
            AlertDialog$Builder alertDialog$Builder = new AlertDialog$Builder(0, stbVar, context);
            String M02 = qf6.M0(2131743473, "UnsavedChanges");
            qd qdVar = alertDialog$Builder.a;
            qdVar.S = M02;
            if (b != 1) {
                if (b != 2) {
                    if (b != 3) {
                        M0 = "";
                    } else {
                        M0 = qf6.M0(2131753581, "BoostingApplyChangesCountries");
                    }
                } else {
                    M0 = qf6.M0(2131753582, "BoostingApplyChangesChannels");
                }
            } else {
                M0 = qf6.M0(2131753580, "BoostingApplyChangesUsers");
            }
            qdVar.U = M0;
            alertDialog$Builder.j(qf6.M0(2131754201, "ApplyTheme"), new bh0(z7aVar, (byte) 4));
            alertDialog$Builder.g(qf6.M0(2131751363, "Discard"), new bh0(z7aVar2, (byte) 5));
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
