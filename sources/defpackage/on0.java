package defpackage;

import android.app.Activity;
import android.content.Context;
import android.content.res.Configuration;
import java.util.HashSet;
import org.telegram.tgnet.tl.TL_stories;
import org.telegram.ui.ActionBar.AlertDialog$Builder;
import org.telegram.ui.ActionBar.e;
public final class on0 extends yx0 {
    public static on0 k1;
    public final ln0 h1;
    public final p7a i1;
    public boolean j1;

    public on0(Activity activity, lo0 lo0Var, p7a p7aVar, atb atbVar, boolean z) {
        super(1, atbVar, (Context) activity, true);
        boolean z2;
        boolean z3;
        this.i1 = p7aVar;
        this.u0 = false;
        this.t0 = false;
        this.R0 = false;
        o0(0);
        G();
        if (yn2.h(etb.v0(etb.h5, this.H0)) > 0.699999988079071d) {
            z2 = true;
        } else {
            z2 = false;
        }
        gl.m3(this, z2);
        if (getContext().getResources().getConfiguration().orientation == 2) {
            z3 = true;
        } else {
            z3 = false;
        }
        this.j1 = z3;
        ln0 ln0Var = new ln0(this, getContext(), p7aVar, atbVar, lo0Var);
        this.h1 = ln0Var;
        ln0Var.setOverScrollMode(2);
        ln0Var.setClipToPadding(false);
        ln0Var.setAdapter(new mn0(lo0Var, p7aVar));
        ln0Var.setPosition(0);
        this.N = ln0Var;
        lo0Var.k2 = new kn0(this, (byte) 0);
        lo0Var.i2 = new t07(this, p7aVar, (byte) 9);
        p7aVar.l2 = new nn0(this, lo0Var, atbVar);
        p7aVar.j2 = new kn0(this, (byte) 1);
        if (!z) {
            fg7.s1(this.a).O1().T();
        }
        h31.a(this.c, new az((byte) 1));
    }

    public static void y0(e eVar, atb atbVar, long j, TL_stories.PrepaidGiveaway prepaidGiveaway) {
        e eVar2;
        if (k1 != null) {
            return;
        }
        boolean z = atbVar instanceof d73;
        if (z) {
            eVar2 = new cv0(eVar);
        } else {
            eVar2 = eVar;
        }
        on0 on0Var = new on0(eVar.getParentActivity(), new lo0(eVar2, j, prepaidGiveaway), new p7a(eVar2, j), eVar2.getResourceProvider(), z);
        on0Var.show();
        k1 = on0Var;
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
        ln0 ln0Var = this.h1;
        if (ln0Var.getCurrentPosition() > 0) {
            p7a p7aVar = this.i1;
            HashSet hashSet = p7aVar.V1;
            int size = hashSet.size();
            HashSet hashSet2 = p7aVar.W1;
            if (size == hashSet2.size() && hashSet2.containsAll(hashSet) && hashSet.containsAll(hashSet2)) {
                if (this.d) {
                    gl.u1(p7aVar.b);
                }
                ln0Var.E(0);
                return;
            }
            byte b = p7aVar.i2;
            Context context = p7aVar.getContext();
            atb atbVar = p7aVar.H0;
            k7a k7aVar = new k7a(p7aVar, (byte) 0);
            k7a k7aVar2 = new k7a(p7aVar, (byte) 6);
            AlertDialog$Builder alertDialog$Builder = new AlertDialog$Builder(0, atbVar, context);
            String M02 = ue6.M0(2131743477, "UnsavedChanges");
            hd hdVar = alertDialog$Builder.a;
            hdVar.S = M02;
            if (b != 1) {
                if (b != 2) {
                    if (b != 3) {
                        M0 = "";
                    } else {
                        M0 = ue6.M0(2131753581, "BoostingApplyChangesCountries");
                    }
                } else {
                    M0 = ue6.M0(2131753582, "BoostingApplyChangesChannels");
                }
            } else {
                M0 = ue6.M0(2131753580, "BoostingApplyChangesUsers");
            }
            hdVar.U = M0;
            alertDialog$Builder.j(ue6.M0(2131754201, "ApplyTheme"), new ng0(k7aVar, (byte) 4));
            alertDialog$Builder.g(ue6.M0(2131751363, "Discard"), new ng0(k7aVar2, (byte) 5));
            alertDialog$Builder.o();
            return;
        }
        super.onBackPressed();
    }
}
