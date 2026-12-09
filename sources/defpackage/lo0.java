package defpackage;

import android.app.Activity;
import android.content.Context;
import android.content.res.Configuration;
import java.util.HashSet;
import org.telegram.tgnet.tl.TL_stories;
import org.telegram.ui.ActionBar.AlertDialog$Builder;
import org.telegram.ui.ActionBar.e;
public final class lo0 extends vy0 {
    public static lo0 k1;
    public final io0 h1;
    public final raa i1;
    public boolean j1;

    public lo0(Activity activity, ip0 ip0Var, raa raaVar, iwb iwbVar, boolean z) {
        super(1, iwbVar, (Context) activity, true);
        boolean z2;
        boolean z3;
        this.i1 = raaVar;
        this.u0 = false;
        this.t0 = false;
        this.R0 = false;
        o0(0);
        G();
        if (vo2.h(nwb.w0(nwb.h5, this.H0)) > 0.699999988079071d) {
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
        io0 io0Var = new io0(this, getContext(), raaVar, iwbVar, ip0Var);
        this.h1 = io0Var;
        io0Var.setOverScrollMode(2);
        io0Var.setClipToPadding(false);
        io0Var.setAdapter(new jo0(ip0Var, raaVar));
        io0Var.setPosition(0);
        this.N = io0Var;
        ip0Var.k2 = new ho0(this, (byte) 0);
        ip0Var.i2 = new i37(this, raaVar, (byte) 8);
        raaVar.l2 = new ko0(this, ip0Var, iwbVar);
        raaVar.j2 = new ho0(this, (byte) 1);
        if (!z) {
            xi7.s1(this.a).O1().T();
        }
        e41.a(this.c, new zz((byte) 1));
    }

    public static void y0(e eVar, iwb iwbVar, long j, TL_stories.PrepaidGiveaway prepaidGiveaway) {
        e eVar2;
        if (k1 != null) {
            return;
        }
        boolean z = iwbVar instanceof g83;
        if (z) {
            eVar2 = new zv0(eVar);
        } else {
            eVar2 = eVar;
        }
        lo0 lo0Var = new lo0(eVar.getParentActivity(), new ip0(eVar2, j, prepaidGiveaway), new raa(eVar2, j), eVar2.getResourceProvider(), z);
        lo0Var.show();
        k1 = lo0Var;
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
        io0 io0Var = this.h1;
        if (io0Var.getCurrentPosition() > 0) {
            raa raaVar = this.i1;
            HashSet hashSet = raaVar.V1;
            int size = hashSet.size();
            HashSet hashSet2 = raaVar.W1;
            if (size == hashSet2.size() && hashSet2.containsAll(hashSet) && hashSet.containsAll(hashSet2)) {
                if (this.d) {
                    bm.w1(raaVar.b);
                }
                io0Var.E(0);
                return;
            }
            byte b = raaVar.i2;
            Context context = raaVar.getContext();
            iwb iwbVar = raaVar.H0;
            maa maaVar = new maa(raaVar, (byte) 0);
            maa maaVar2 = new maa(raaVar, (byte) 6);
            AlertDialog$Builder alertDialog$Builder = new AlertDialog$Builder(0, iwbVar, context);
            String M02 = kh6.M0(2131743423, "UnsavedChanges");
            de deVar = alertDialog$Builder.a;
            deVar.S = M02;
            if (b != 1) {
                if (b != 2) {
                    if (b != 3) {
                        M0 = "";
                    } else {
                        M0 = kh6.M0(2131753582, "BoostingApplyChangesCountries");
                    }
                } else {
                    M0 = kh6.M0(2131753583, "BoostingApplyChangesChannels");
                }
            } else {
                M0 = kh6.M0(2131753581, "BoostingApplyChangesUsers");
            }
            deVar.U = M0;
            alertDialog$Builder.j(kh6.M0(2131754201, "ApplyTheme"), new lh0(maaVar, (byte) 4));
            alertDialog$Builder.g(kh6.M0(2131751364, "Discard"), new lh0(maaVar2, (byte) 5));
            alertDialog$Builder.o();
            return;
        }
        super.onBackPressed();
    }
}
