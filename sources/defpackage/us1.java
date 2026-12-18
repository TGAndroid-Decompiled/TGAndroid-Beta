package defpackage;

import android.content.SharedPreferences;
import android.os.Bundle;
import org.telegram.ui.ActionBar.e;
public final class us1 implements tf2 {
    public final zw1 a;

    public us1(zw1 zw1Var) {
        this.a = zw1Var;
    }

    @Override
    public final void B(int i) {
        zw1 zw1Var = this.a;
        if (i == 0) {
            if (zw1Var.getMessagesController().p2(zw1Var.o6, zw1Var.c(), null)) {
                zw1Var.Nc(true);
            }
            if (d51.a(zw1Var)) {
                d51.z(zw1Var, 4, i, zw1Var.getResourceProvider()).j();
                return;
            }
            return;
        }
        zw1Var.getNotificationsController().H(zw1Var.o6, i, zw1Var.c());
        if (d51.a(zw1Var)) {
            d51.z(zw1Var, 5, i, zw1Var.getResourceProvider()).j();
        }
    }

    @Override
    public final void dismiss() {
        this.a.m0.U(null, null);
    }

    @Override
    public final void q() {
        zw1 zw1Var = this.a;
        zw1Var.Nc(true);
        d51.A(zw1Var, zw1Var.getMessagesController().p2(zw1Var.o6, zw1Var.c(), null), zw1Var.Ka).j();
    }

    @Override
    public final void s() {
        zw1 zw1Var = this.a;
        if (zw1Var.o6 != 0 && zw1Var.j4 != 3) {
            if (zw1Var.f != null) {
                zw1Var.getMessagesController().j4(zw1Var.f, true, false);
            }
            Bundle bundle = new Bundle();
            bundle.putLong("dialog_id", zw1Var.o6);
            if (zw1Var.c() != 0) {
                bundle.putLong("topic_id", zw1Var.c());
            }
            zw1Var.presentFragment(new za9(bundle, zw1Var.Ka));
        }
    }

    @Override
    public final void w() {
        int i;
        zw1 zw1Var = this.a;
        i = ((e) zw1Var).currentAccount;
        SharedPreferences sharedPreferences = ep7.s1(i).c4;
        boolean z = sharedPreferences.getBoolean("sound_enabled_" + t38.p(zw1Var.o6, zw1Var.c(), false), true);
        boolean z2 = !z ? 1 : 0;
        SharedPreferences.Editor edit = sharedPreferences.edit();
        edit.putBoolean("sound_enabled_" + t38.p(zw1Var.o6, zw1Var.c(), false), z2).apply();
        if (d51.a(zw1Var)) {
            d51.S(z ? 1 : 0, zw1Var.getResourceProvider(), zw1Var).j();
        }
        zw1Var.Gd(false);
    }

    @Override
    public final void a() {
    }
}
