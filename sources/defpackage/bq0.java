package defpackage;

import android.app.Activity;
import android.content.Context;
import android.content.res.Configuration;
import java.util.HashSet;
import org.telegram.tgnet.tl.TL_stories;
import org.telegram.ui.ActionBar.AlertDialog$Builder;
import org.telegram.ui.ActionBar.e;
public final class bq0 extends h01 {
    public static bq0 n1;
    public final yp0 k1;
    public final fka l1;
    public boolean m1;

    public bq0(Activity activity, yq0 yq0Var, fka fkaVar, z6c z6cVar, boolean z) {
        super(1, z6cVar, (Context) activity, true);
        boolean z2;
        boolean z3;
        this.l1 = fkaVar;
        this.x0 = false;
        this.w0 = false;
        this.U0 = false;
        o0(0);
        E();
        if (mr2.h(d7c.u0(d7c.b5, this.K0)) > 0.699999988079071d) {
            z2 = true;
        } else {
            z2 = false;
        }
        cn.p3(this, z2);
        if (getContext().getResources().getConfiguration().orientation == 2) {
            z3 = true;
        } else {
            z3 = false;
        }
        this.m1 = z3;
        yp0 yp0Var = new yp0(this, getContext(), fkaVar, z6cVar, yq0Var);
        this.k1 = yp0Var;
        yp0Var.setOverScrollMode(2);
        yp0Var.setClipToPadding(false);
        yp0Var.setAdapter(new zp0(yq0Var, fkaVar));
        yp0Var.setPosition(0);
        this.Q = yp0Var;
        yq0Var.n2 = new xp0(this, (byte) 0);
        yq0Var.l2 = new zl2(this, fkaVar, (byte) 9);
        fkaVar.o2 = new aq0(this, yq0Var, z6cVar);
        fkaVar.m2 = new xp0(this, (byte) 1);
        if (!z) {
            cq7.w1(this.a).S1().T();
        }
        u51.a(this.c, new f10((byte) 1));
    }

    public static void z0(e eVar, z6c z6cVar, long j, TL_stories.PrepaidGiveaway prepaidGiveaway) {
        e eVar2;
        if (n1 != null) {
            return;
        }
        boolean z = z6cVar instanceof ab3;
        if (z) {
            eVar2 = new lx0(eVar);
        } else {
            eVar2 = eVar;
        }
        bq0 bq0Var = new bq0(eVar.getParentActivity(), new yq0(eVar2, j, prepaidGiveaway), new fka(eVar2, j), eVar2.getResourceProvider(), z);
        bq0Var.show();
        n1 = bq0Var;
    }

    @Override
    public final boolean A() {
        return false;
    }

    @Override
    public final void D() {
        super.D();
        n1 = null;
    }

    @Override
    public final void W(Configuration configuration) {
        boolean z;
        this.l1.W(configuration);
        if (getContext().getResources().getConfiguration().orientation == 2) {
            z = true;
        } else {
            z = false;
        }
        this.m1 = z;
    }

    @Override
    public final void onBackPressed() {
        String M0;
        yp0 yp0Var = this.k1;
        if (yp0Var.getCurrentPosition() > 0) {
            fka fkaVar = this.l1;
            HashSet hashSet = fkaVar.Y1;
            int size = hashSet.size();
            HashSet hashSet2 = fkaVar.Z1;
            if (size == hashSet2.size() && hashSet2.containsAll(hashSet) && hashSet.containsAll(hashSet2)) {
                if (this.d) {
                    cn.x1(fkaVar.b);
                }
                yp0Var.E(0);
                return;
            }
            byte b = fkaVar.l2;
            Context context = fkaVar.getContext();
            z6c z6cVar = fkaVar.K0;
            zja zjaVar = new zja(fkaVar, (byte) 0);
            zja zjaVar2 = new zja(fkaVar, (byte) 6);
            AlertDialog$Builder alertDialog$Builder = new AlertDialog$Builder(0, z6cVar, context);
            String M02 = uo6.M0(2131743284, "UnsavedChanges");
            ef efVar = alertDialog$Builder.a;
            efVar.V = M02;
            if (b != 1) {
                if (b != 2) {
                    if (b != 3) {
                        M0 = "";
                    } else {
                        M0 = uo6.M0(2131753551, "BoostingApplyChangesCountries");
                    }
                } else {
                    M0 = uo6.M0(2131753552, "BoostingApplyChangesChannels");
                }
            } else {
                M0 = uo6.M0(2131753550, "BoostingApplyChangesUsers");
            }
            efVar.X = M0;
            alertDialog$Builder.j(uo6.M0(2131754169, "ApplyTheme"), new wg0(zjaVar, (byte) 6));
            alertDialog$Builder.g(uo6.M0(2131751329, "Discard"), new wg0(zjaVar2, (byte) 7));
            alertDialog$Builder.o();
            return;
        }
        super.onBackPressed();
    }
}
