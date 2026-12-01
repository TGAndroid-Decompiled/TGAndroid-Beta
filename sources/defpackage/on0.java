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
    public final o7a i1;
    public boolean j1;

    public on0(Activity activity, lo0 lo0Var, o7a o7aVar, ysb ysbVar, boolean z) {
        super(1, ysbVar, (Context) activity, true);
        boolean z2;
        boolean z3;
        this.i1 = o7aVar;
        this.u0 = false;
        this.t0 = false;
        this.R0 = false;
        o0(0);
        G();
        if (yn2.h(ctb.v0(ctb.h5, this.H0)) > 0.699999988079071d) {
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
        ln0 ln0Var = new ln0(this, getContext(), o7aVar, ysbVar, lo0Var);
        this.h1 = ln0Var;
        ln0Var.setOverScrollMode(2);
        ln0Var.setClipToPadding(false);
        ln0Var.setAdapter(new mn0(lo0Var, o7aVar));
        ln0Var.setPosition(0);
        this.N = ln0Var;
        lo0Var.k2 = new kn0(this, (byte) 0);
        lo0Var.i2 = new u07(this, o7aVar, (byte) 9);
        o7aVar.l2 = new nn0(this, lo0Var, ysbVar);
        o7aVar.j2 = new kn0(this, (byte) 1);
        if (!z) {
            fg7.s1(this.a).O1().T();
        }
        h31.a(this.c, new az((byte) 1));
    }

    public static void y0(e eVar, ysb ysbVar, long j, TL_stories.PrepaidGiveaway prepaidGiveaway) {
        e eVar2;
        if (k1 != null) {
            return;
        }
        boolean z = ysbVar instanceof d73;
        if (z) {
            eVar2 = new cv0(eVar);
        } else {
            eVar2 = eVar;
        }
        on0 on0Var = new on0(eVar.getParentActivity(), new lo0(eVar2, j, prepaidGiveaway), new o7a(eVar2, j), eVar2.getResourceProvider(), z);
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
            o7a o7aVar = this.i1;
            HashSet hashSet = o7aVar.V1;
            int size = hashSet.size();
            HashSet hashSet2 = o7aVar.W1;
            if (size == hashSet2.size() && hashSet2.containsAll(hashSet) && hashSet.containsAll(hashSet2)) {
                if (this.d) {
                    gl.u1(o7aVar.b);
                }
                ln0Var.E(0);
                return;
            }
            byte b = o7aVar.i2;
            Context context = o7aVar.getContext();
            ysb ysbVar = o7aVar.H0;
            j7a j7aVar = new j7a(o7aVar, (byte) 0);
            j7a j7aVar2 = new j7a(o7aVar, (byte) 6);
            AlertDialog$Builder alertDialog$Builder = new AlertDialog$Builder(0, ysbVar, context);
            String M02 = ve6.M0(2131743482, "UnsavedChanges");
            hd hdVar = alertDialog$Builder.a;
            hdVar.S = M02;
            if (b != 1) {
                if (b != 2) {
                    if (b != 3) {
                        M0 = "";
                    } else {
                        M0 = ve6.M0(2131753581, "BoostingApplyChangesCountries");
                    }
                } else {
                    M0 = ve6.M0(2131753582, "BoostingApplyChangesChannels");
                }
            } else {
                M0 = ve6.M0(2131753580, "BoostingApplyChangesUsers");
            }
            hdVar.U = M0;
            alertDialog$Builder.j(ve6.M0(2131754201, "ApplyTheme"), new ng0(j7aVar, (byte) 4));
            alertDialog$Builder.g(ve6.M0(2131751363, "Discard"), new ng0(j7aVar2, (byte) 5));
            alertDialog$Builder.o();
            return;
        }
        super.onBackPressed();
    }
}
