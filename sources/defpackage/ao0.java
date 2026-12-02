package defpackage;

import android.app.Activity;
import android.content.Context;
import android.content.res.Configuration;
import java.util.HashSet;
import org.telegram.tgnet.tl.TL_stories;
import org.telegram.ui.ActionBar.AlertDialog$Builder;
import org.telegram.ui.ActionBar.e;
public final class ao0 extends ky0 {
    public static ao0 k1;
    public final xn0 h1;
    public final e8a i1;
    public boolean j1;

    public ao0(Activity activity, xo0 xo0Var, e8a e8aVar, stb stbVar, boolean z) {
        super(1, stbVar, (Context) activity, true);
        boolean z2;
        boolean z3;
        this.i1 = e8aVar;
        this.u0 = false;
        this.t0 = false;
        this.R0 = false;
        o0(0);
        F();
        if (lo2.h(xtb.v0(xtb.h5, this.H0)) > 0.699999988079071d) {
            z2 = true;
        } else {
            z2 = false;
        }
        ol.m3(this, z2);
        if (getContext().getResources().getConfiguration().orientation == 2) {
            z3 = true;
        } else {
            z3 = false;
        }
        this.j1 = z3;
        xn0 xn0Var = new xn0(this, getContext(), e8aVar, stbVar, xo0Var);
        this.h1 = xn0Var;
        xn0Var.setOverScrollMode(2);
        xn0Var.setClipToPadding(false);
        xn0Var.setAdapter(new yn0(xo0Var, e8aVar));
        xn0Var.setPosition(0);
        this.N = xn0Var;
        xo0Var.k2 = new wn0(this, (byte) 0);
        xo0Var.i2 = new n17(this, e8aVar, (byte) 9);
        e8aVar.l2 = new zn0(this, xo0Var, stbVar);
        e8aVar.j2 = new wn0(this, (byte) 1);
        if (!z) {
            zg7.s1(this.a).O1().T();
        }
        t31.a(this.c, new nz((byte) 1));
    }

    public static void y0(e eVar, stb stbVar, long j, TL_stories.PrepaidGiveaway prepaidGiveaway) {
        e eVar2;
        if (k1 != null) {
            return;
        }
        boolean z = stbVar instanceof w73;
        if (z) {
            eVar2 = new ov0(eVar);
        } else {
            eVar2 = eVar;
        }
        ao0 ao0Var = new ao0(eVar.getParentActivity(), new xo0(eVar2, j, prepaidGiveaway), new e8a(eVar2, j), eVar2.getResourceProvider(), z);
        ao0Var.show();
        k1 = ao0Var;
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
        xn0 xn0Var = this.h1;
        if (xn0Var.getCurrentPosition() > 0) {
            e8a e8aVar = this.i1;
            HashSet hashSet = e8aVar.V1;
            int size = hashSet.size();
            HashSet hashSet2 = e8aVar.W1;
            if (size == hashSet2.size() && hashSet2.containsAll(hashSet) && hashSet.containsAll(hashSet2)) {
                if (this.d) {
                    ol.u1(e8aVar.b);
                }
                xn0Var.D(0);
                return;
            }
            byte b = e8aVar.i2;
            Context context = e8aVar.getContext();
            stb stbVar = e8aVar.H0;
            z7a z7aVar = new z7a(e8aVar, (byte) 0);
            z7a z7aVar2 = new z7a(e8aVar, (byte) 6);
            AlertDialog$Builder alertDialog$Builder = new AlertDialog$Builder(0, stbVar, context);
            String M02 = pf6.M0(2131743476, "UnsavedChanges");
            pd pdVar = alertDialog$Builder.a;
            pdVar.S = M02;
            if (b != 1) {
                if (b != 2) {
                    if (b != 3) {
                        M0 = "";
                    } else {
                        M0 = pf6.M0(2131753581, "BoostingApplyChangesCountries");
                    }
                } else {
                    M0 = pf6.M0(2131753582, "BoostingApplyChangesChannels");
                }
            } else {
                M0 = pf6.M0(2131753580, "BoostingApplyChangesUsers");
            }
            pdVar.U = M0;
            alertDialog$Builder.j(pf6.M0(2131754201, "ApplyTheme"), new ah0(z7aVar, (byte) 4));
            alertDialog$Builder.g(pf6.M0(2131751363, "Discard"), new ah0(z7aVar2, (byte) 5));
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
