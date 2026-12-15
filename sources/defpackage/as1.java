package defpackage;

import android.content.SharedPreferences;
import android.os.Bundle;
import org.telegram.ui.ActionBar.e;
public final class as1 implements re2 {
    public final gw1 a;

    public as1(gw1 gw1Var) {
        this.a = gw1Var;
    }

    @Override
    public final void dismiss() {
        this.a.j0.U(null, null);
    }

    @Override
    public final void k() {
        gw1 gw1Var = this.a;
        gw1Var.Gc(true);
        m41.A(gw1Var, gw1Var.getMessagesController().p2(gw1Var.l6, gw1Var.c(), null), gw1Var.Ga).j();
    }

    @Override
    public final void l() {
        gw1 gw1Var = this.a;
        if (gw1Var.l6 != 0 && gw1Var.g4 != 3) {
            if (gw1Var.f != null) {
                gw1Var.getMessagesController().j4(gw1Var.f, true, false);
            }
            Bundle bundle = new Bundle();
            bundle.putLong("dialog_id", gw1Var.l6);
            if (gw1Var.c() != 0) {
                bundle.putLong("topic_id", gw1Var.c());
            }
            gw1Var.presentFragment(new e49(bundle, gw1Var.Ga));
        }
    }

    @Override
    public final void p() {
        int i;
        gw1 gw1Var = this.a;
        i = ((e) gw1Var).currentAccount;
        SharedPreferences sharedPreferences = lj7.s1(i).Z3;
        boolean z = sharedPreferences.getBoolean("sound_enabled_" + px7.p(gw1Var.l6, gw1Var.c(), false), true);
        boolean z2 = !z ? 1 : 0;
        SharedPreferences.Editor edit = sharedPreferences.edit();
        edit.putBoolean("sound_enabled_" + px7.p(gw1Var.l6, gw1Var.c(), false), z2).apply();
        if (m41.a(gw1Var)) {
            m41.S(z ? 1 : 0, gw1Var.getResourceProvider(), gw1Var).j();
        }
        gw1Var.zd(false);
    }

    @Override
    public final void t(int i) {
        gw1 gw1Var = this.a;
        if (i == 0) {
            if (gw1Var.getMessagesController().p2(gw1Var.l6, gw1Var.c(), null)) {
                gw1Var.Gc(true);
            }
            if (m41.a(gw1Var)) {
                m41.z(gw1Var, 4, i, gw1Var.getResourceProvider()).j();
                return;
            }
            return;
        }
        gw1Var.getNotificationsController().H(gw1Var.l6, i, gw1Var.c());
        if (m41.a(gw1Var)) {
            m41.z(gw1Var, 5, i, gw1Var.getResourceProvider()).j();
        }
    }

    @Override
    public final void j() {
    }
}
