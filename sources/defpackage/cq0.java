package defpackage;

import android.app.Activity;
import android.content.Context;
import android.content.res.Configuration;
import java.util.HashSet;
import org.telegram.tgnet.tl.TL_stories;
import org.telegram.ui.ActionBar.AlertDialog$Builder;
import org.telegram.ui.ActionBar.e;
public final class cq0 extends i01 {
    public static cq0 n1;
    public final zp0 k1;
    public final gla l1;
    public boolean m1;

    public cq0(Activity activity, zq0 zq0Var, gla glaVar, h8c h8cVar, boolean z) {
        super(1, h8cVar, (Context) activity, true);
        boolean z2;
        boolean z3;
        this.l1 = glaVar;
        this.x0 = false;
        this.w0 = false;
        this.U0 = false;
        o0(0);
        E();
        if (or2.h(l8c.u0(l8c.b5, this.K0)) > 0.699999988079071d) {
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
        zp0 zp0Var = new zp0(this, getContext(), glaVar, h8cVar, zq0Var);
        this.k1 = zp0Var;
        zp0Var.setOverScrollMode(2);
        zp0Var.setClipToPadding(false);
        zp0Var.setAdapter(new aq0(zq0Var, glaVar));
        zp0Var.setPosition(0);
        this.Q = zp0Var;
        zq0Var.n2 = new yp0(this, (byte) 0);
        zq0Var.l2 = new bm2(this, glaVar, (byte) 9);
        glaVar.o2 = new bq0(this, zq0Var, h8cVar);
        glaVar.m2 = new yp0(this, (byte) 1);
        if (!z) {
            pq7.v1(this.a).R1().T();
        }
        w51.a(this.c, new f10((byte) 1));
    }

    public static void z0(e eVar, h8c h8cVar, long j, TL_stories.PrepaidGiveaway prepaidGiveaway) {
        e eVar2;
        if (n1 != null) {
            return;
        }
        boolean z = h8cVar instanceof cb3;
        if (z) {
            eVar2 = new mx0(eVar);
        } else {
            eVar2 = eVar;
        }
        cq0 cq0Var = new cq0(eVar.getParentActivity(), new zq0(eVar2, j, prepaidGiveaway), new gla(eVar2, j), eVar2.getResourceProvider(), z);
        cq0Var.show();
        n1 = cq0Var;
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
        zp0 zp0Var = this.k1;
        if (zp0Var.getCurrentPosition() > 0) {
            gla glaVar = this.l1;
            HashSet hashSet = glaVar.Y1;
            int size = hashSet.size();
            HashSet hashSet2 = glaVar.Z1;
            if (size == hashSet2.size() && hashSet2.containsAll(hashSet) && hashSet.containsAll(hashSet2)) {
                if (this.d) {
                    cn.x1(glaVar.b);
                }
                zp0Var.E(0);
                return;
            }
            byte b = glaVar.l2;
            Context context = glaVar.getContext();
            h8c h8cVar = glaVar.K0;
            bla blaVar = new bla(glaVar, (byte) 0);
            bla blaVar2 = new bla(glaVar, (byte) 6);
            AlertDialog$Builder alertDialog$Builder = new AlertDialog$Builder(0, h8cVar, context);
            String M02 = xo6.M0(2131743281, "UnsavedChanges");
            ef efVar = alertDialog$Builder.a;
            efVar.V = M02;
            if (b != 1) {
                if (b != 2) {
                    if (b != 3) {
                        M0 = "";
                    } else {
                        M0 = xo6.M0(2131753551, "BoostingApplyChangesCountries");
                    }
                } else {
                    M0 = xo6.M0(2131753552, "BoostingApplyChangesChannels");
                }
            } else {
                M0 = xo6.M0(2131753550, "BoostingApplyChangesUsers");
            }
            efVar.X = M0;
            alertDialog$Builder.j(xo6.M0(2131754169, "ApplyTheme"), new wg0(blaVar, (byte) 6));
            alertDialog$Builder.g(xo6.M0(2131751329, "Discard"), new wg0(blaVar2, (byte) 7));
            alertDialog$Builder.o();
            return;
        }
        super.onBackPressed();
    }
}
