package defpackage;

import android.app.Activity;
import android.content.Context;
import android.content.res.Configuration;
import java.util.HashSet;
import org.telegram.tgnet.tl.TL_stories;
import org.telegram.ui.ActionBar.AlertDialog$Builder;
import org.telegram.ui.ActionBar.e;
public final class cp0 extends jz0 {
    public static cp0 n1;
    public final zo0 k1;
    public final nja l1;
    public boolean m1;

    public cp0(Activity activity, zp0 zp0Var, nja njaVar, f6c f6cVar, boolean z) {
        super(1, f6cVar, (Context) activity, true);
        boolean z2;
        boolean z3;
        this.l1 = njaVar;
        this.x0 = false;
        this.w0 = false;
        this.U0 = false;
        n0(0);
        D();
        if (lq2.h(j6c.u0(j6c.b5, this.K0)) > 0.699999988079071d) {
            z2 = true;
        } else {
            z2 = false;
        }
        cm.o3(this, z2);
        if (getContext().getResources().getConfiguration().orientation == 2) {
            z3 = true;
        } else {
            z3 = false;
        }
        this.m1 = z3;
        zo0 zo0Var = new zo0(this, getContext(), njaVar, f6cVar, zp0Var);
        this.k1 = zo0Var;
        zo0Var.setOverScrollMode(2);
        zo0Var.setClipToPadding(false);
        zo0Var.setAdapter(new ap0(zp0Var, njaVar));
        zo0Var.setPosition(0);
        this.Q = zo0Var;
        zp0Var.n2 = new yo0(this, (byte) 0);
        zp0Var.l2 = new o97(this, njaVar);
        njaVar.o2 = new bp0(this, zp0Var, f6cVar);
        njaVar.m2 = new yo0(this, (byte) 1);
        if (!z) {
            ep7.s1(this.a).O1().T();
        }
        w41.a(this.c, new f00((byte) 1));
    }

    public static void x0(e eVar, f6c f6cVar, long j, TL_stories.PrepaidGiveaway prepaidGiveaway) {
        e eVar2;
        if (n1 != null) {
            return;
        }
        boolean z = f6cVar instanceof y93;
        if (z) {
            eVar2 = new nw0(eVar);
        } else {
            eVar2 = eVar;
        }
        cp0 cp0Var = new cp0(eVar.getParentActivity(), new zp0(eVar2, j, prepaidGiveaway), new nja(eVar2, j), eVar2.getResourceProvider(), z);
        cp0Var.show();
        n1 = cp0Var;
    }

    @Override
    public final void C() {
        super.C();
        n1 = null;
    }

    @Override
    public final void V(Configuration configuration) {
        boolean z;
        this.l1.V(configuration);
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
        zo0 zo0Var = this.k1;
        if (zo0Var.getCurrentPosition() > 0) {
            nja njaVar = this.l1;
            HashSet hashSet = njaVar.Y1;
            int size = hashSet.size();
            HashSet hashSet2 = njaVar.Z1;
            if (size == hashSet2.size() && hashSet2.containsAll(hashSet) && hashSet.containsAll(hashSet2)) {
                if (this.d) {
                    cm.w1(njaVar.b);
                }
                zo0Var.E(0);
                return;
            }
            byte b = njaVar.l2;
            Context context = njaVar.getContext();
            f6c f6cVar = njaVar.K0;
            ija ijaVar = new ija(njaVar, (byte) 0);
            ija ijaVar2 = new ija(njaVar, (byte) 6);
            AlertDialog$Builder alertDialog$Builder = new AlertDialog$Builder(0, f6cVar, context);
            String M02 = on6.M0(2131743357, "UnsavedChanges");
            ee eeVar = alertDialog$Builder.a;
            eeVar.V = M02;
            if (b != 1) {
                if (b != 2) {
                    if (b != 3) {
                        M0 = "";
                    } else {
                        M0 = on6.M0(2131753583, "BoostingApplyChangesCountries");
                    }
                } else {
                    M0 = on6.M0(2131753584, "BoostingApplyChangesChannels");
                }
            } else {
                M0 = on6.M0(2131753582, "BoostingApplyChangesUsers");
            }
            eeVar.X = M0;
            alertDialog$Builder.j(on6.M0(2131754201, "ApplyTheme"), new xh0(ijaVar, (byte) 4));
            alertDialog$Builder.g(on6.M0(2131751365, "Discard"), new xh0(ijaVar2, (byte) 5));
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
