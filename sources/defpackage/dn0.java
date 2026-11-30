package defpackage;

import android.app.Activity;
import android.content.Context;
import android.content.res.Configuration;
import java.util.HashSet;
import org.telegram.tgnet.tl.TL_stories;
import org.telegram.ui.ActionBar.AlertDialog$Builder;
import org.telegram.ui.ActionBar.e;
public final class dn0 extends nx0 {
    public static dn0 o1;
    public final an0 l1;
    public final l6a m1;
    public boolean n1;

    public dn0(Activity activity, ao0 ao0Var, l6a l6aVar, trb trbVar, boolean z) {
        super(1, trbVar, (Context) activity, true);
        boolean z2;
        boolean z3;
        this.m1 = l6aVar;
        this.w0 = false;
        this.v0 = false;
        this.T0 = false;
        t0(0);
        J();
        if (fn2.h(xrb.v0(xrb.h5, this.J0)) > 0.699999988079071d) {
            z2 = true;
        } else {
            z2 = false;
        }
        hl.m3(this, z2);
        if (getContext().getResources().getConfiguration().orientation == 2) {
            z3 = true;
        } else {
            z3 = false;
        }
        this.n1 = z3;
        an0 an0Var = new an0(this, getContext(), l6aVar, trbVar, ao0Var);
        this.l1 = an0Var;
        an0Var.setOverScrollMode(2);
        an0Var.setClipToPadding(false);
        an0Var.setAdapter(new bn0(ao0Var, l6aVar));
        an0Var.setPosition(0);
        this.O = an0Var;
        ao0Var.o2 = new zm0(this, (byte) 0);
        ao0Var.m2 = new vz6(this, l6aVar, (byte) 9);
        l6aVar.p2 = new cn0(this, ao0Var, trbVar);
        l6aVar.n2 = new zm0(this, (byte) 1);
        if (!z) {
            ef7.s1(this.a).O1().T();
        }
        w21.a(this.c, new oy((byte) 1));
    }

    public static void E0(e eVar, trb trbVar, long j, TL_stories.PrepaidGiveaway prepaidGiveaway) {
        e eVar2;
        if (o1 != null) {
            return;
        }
        boolean z = trbVar instanceof j63;
        if (z) {
            eVar2 = new qu0(eVar);
        } else {
            eVar2 = eVar;
        }
        dn0 dn0Var = new dn0(eVar.getParentActivity(), new ao0(eVar2, j, prepaidGiveaway), new l6a(eVar2, j), eVar2.getResourceProvider(), z);
        dn0Var.show();
        o1 = dn0Var;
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
        an0 an0Var = this.l1;
        if (an0Var.getCurrentPosition() > 0) {
            l6a l6aVar = this.m1;
            HashSet hashSet = l6aVar.Z1;
            int size = hashSet.size();
            HashSet hashSet2 = l6aVar.a2;
            if (size == hashSet2.size() && hashSet2.containsAll(hashSet) && hashSet.containsAll(hashSet2)) {
                if (this.d) {
                    hl.u1(l6aVar.b);
                }
                an0Var.F(0);
                return;
            }
            byte b = l6aVar.m2;
            Context context = l6aVar.getContext();
            trb trbVar = l6aVar.J0;
            g6a g6aVar = new g6a(l6aVar, (byte) 0);
            g6a g6aVar2 = new g6a(l6aVar, (byte) 6);
            AlertDialog$Builder alertDialog$Builder = new AlertDialog$Builder(0, trbVar, context);
            String M02 = xd6.M0(2131743482, "UnsavedChanges");
            id idVar = alertDialog$Builder.a;
            idVar.S = M02;
            if (b != 1) {
                if (b != 2) {
                    if (b != 3) {
                        M0 = "";
                    } else {
                        M0 = xd6.M0(2131753581, "BoostingApplyChangesCountries");
                    }
                } else {
                    M0 = xd6.M0(2131753582, "BoostingApplyChangesChannels");
                }
            } else {
                M0 = xd6.M0(2131753580, "BoostingApplyChangesUsers");
            }
            idVar.U = M0;
            alertDialog$Builder.j(xd6.M0(2131754201, "ApplyTheme"), new tg0(g6aVar, (byte) 3));
            alertDialog$Builder.g(xd6.M0(2131751363, "Discard"), new tg0(g6aVar2, (byte) 4));
            alertDialog$Builder.o();
            return;
        }
        super.onBackPressed();
    }
}
