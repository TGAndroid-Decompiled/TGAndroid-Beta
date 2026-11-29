package defpackage;

import android.content.SharedPreferences;
import android.os.Bundle;
import org.telegram.ui.ActionBar.e;
public final class tr1 implements td2 {
    public final zv1 a;

    public tr1(zv1 zv1Var) {
        this.a = zv1Var;
    }

    @Override
    public final void dismiss() {
        this.a.j0.U(null, null);
    }

    @Override
    public final void m() {
        zv1 zv1Var = this.a;
        zv1Var.Ic(true);
        d41.A(zv1Var, zv1Var.getMessagesController().q2(zv1Var.l6, zv1Var.c(), null), zv1Var.Ca).j();
    }

    @Override
    public final void n() {
        zv1 zv1Var = this.a;
        if (zv1Var.l6 != 0 && zv1Var.g4 != 3) {
            if (zv1Var.f != null) {
                zv1Var.getMessagesController().j4(zv1Var.f, true, false);
            }
            Bundle bundle = new Bundle();
            bundle.putLong("dialog_id", zv1Var.l6);
            if (zv1Var.c() != 0) {
                bundle.putLong("topic_id", zv1Var.c());
            }
            zv1Var.presentFragment(new px8(bundle, zv1Var.Ca));
        }
    }

    @Override
    public final void r() {
        int i;
        zv1 zv1Var = this.a;
        i = ((e) zv1Var).currentAccount;
        SharedPreferences sharedPreferences = ye7.t1(i).X3;
        boolean z = sharedPreferences.getBoolean("sound_enabled_" + nr7.p(zv1Var.l6, zv1Var.c(), false), true);
        boolean z2 = !z ? 1 : 0;
        SharedPreferences.Editor edit = sharedPreferences.edit();
        edit.putBoolean("sound_enabled_" + nr7.p(zv1Var.l6, zv1Var.c(), false), z2).apply();
        if (d41.a(zv1Var)) {
            d41.S(z ? 1 : 0, zv1Var.getResourceProvider(), zv1Var).j();
        }
        zv1Var.zd(false);
    }

    @Override
    public final void t(int i) {
        zv1 zv1Var = this.a;
        if (i == 0) {
            if (zv1Var.getMessagesController().q2(zv1Var.l6, zv1Var.c(), null)) {
                zv1Var.Ic(true);
            }
            if (d41.a(zv1Var)) {
                d41.z(zv1Var, 4, i, zv1Var.getResourceProvider()).j();
                return;
            }
            return;
        }
        zv1Var.getNotificationsController().H(zv1Var.l6, i, zv1Var.c());
        if (d41.a(zv1Var)) {
            d41.z(zv1Var, 5, i, zv1Var.getResourceProvider()).j();
        }
    }

    @Override
    public final void l() {
    }
}
