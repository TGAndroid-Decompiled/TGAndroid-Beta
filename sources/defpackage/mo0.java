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
    public final jaa i1;
    public boolean j1;

    public mo0(Activity activity, jp0 jp0Var, jaa jaaVar, ewb ewbVar, boolean z) {
        super(1, ewbVar, (Context) activity, true);
        boolean z2;
        boolean z3;
        this.i1 = jaaVar;
        this.u0 = false;
        this.t0 = false;
        this.R0 = false;
        o0(0);
        F();
        if (vo2.h(jwb.w0(jwb.h5, this.H0)) > 0.699999988079071d) {
            z2 = true;
        } else {
            z2 = false;
        }
        am.o3(this, z2);
        if (getContext().getResources().getConfiguration().orientation == 2) {
            z3 = true;
        } else {
            z3 = false;
        }
        this.j1 = z3;
        jo0 jo0Var = new jo0(this, getContext(), jaaVar, ewbVar, jp0Var);
        this.h1 = jo0Var;
        jo0Var.setOverScrollMode(2);
        jo0Var.setClipToPadding(false);
        jo0Var.setAdapter(new ko0(jp0Var, jaaVar));
        jo0Var.setPosition(0);
        this.N = jo0Var;
        jp0Var.k2 = new io0(this, (byte) 0);
        jp0Var.i2 = new w27(this, jaaVar, (byte) 8);
        jaaVar.l2 = new lo0(this, jp0Var, ewbVar);
        jaaVar.j2 = new io0(this, (byte) 1);
        if (!z) {
            li7.s1(this.a).O1().T();
        }
        e41.a(this.c, new yz((byte) 1));
    }

    public static void y0(e eVar, ewb ewbVar, long j, TL_stories.PrepaidGiveaway prepaidGiveaway) {
        e eVar2;
        if (k1 != null) {
            return;
        }
        boolean z = ewbVar instanceof e83;
        if (z) {
            eVar2 = new zv0(eVar);
        } else {
            eVar2 = eVar;
        }
        mo0 mo0Var = new mo0(eVar.getParentActivity(), new jp0(eVar2, j, prepaidGiveaway), new jaa(eVar2, j), eVar2.getResourceProvider(), z);
        mo0Var.show();
        k1 = mo0Var;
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
        jo0 jo0Var = this.h1;
        if (jo0Var.getCurrentPosition() > 0) {
            jaa jaaVar = this.i1;
            HashSet hashSet = jaaVar.V1;
            int size = hashSet.size();
            HashSet hashSet2 = jaaVar.W1;
            if (size == hashSet2.size() && hashSet2.containsAll(hashSet) && hashSet.containsAll(hashSet2)) {
                if (this.d) {
                    am.w1(jaaVar.b);
                }
                jo0Var.C(0);
                return;
            }
            byte b = jaaVar.i2;
            Context context = jaaVar.getContext();
            ewb ewbVar = jaaVar.H0;
            eaa eaaVar = new eaa(jaaVar, (byte) 0);
            eaa eaaVar2 = new eaa(jaaVar, (byte) 6);
            AlertDialog$Builder alertDialog$Builder = new AlertDialog$Builder(0, ewbVar, context);
            String M02 = jh6.M0(2131743409, "UnsavedChanges");
            ce ceVar = alertDialog$Builder.a;
            ceVar.S = M02;
            if (b != 1) {
                if (b != 2) {
                    if (b != 3) {
                        M0 = "";
                    } else {
                        M0 = jh6.M0(2131753583, "BoostingApplyChangesCountries");
                    }
                } else {
                    M0 = jh6.M0(2131753584, "BoostingApplyChangesChannels");
                }
            } else {
                M0 = jh6.M0(2131753582, "BoostingApplyChangesUsers");
            }
            ceVar.U = M0;
            alertDialog$Builder.j(jh6.M0(2131754201, "ApplyTheme"), new mh0(eaaVar, (byte) 4));
            alertDialog$Builder.g(jh6.M0(2131751365, "Discard"), new mh0(eaaVar2, (byte) 5));
            alertDialog$Builder.o();
            return;
        }
        super.onBackPressed();
    }
}
