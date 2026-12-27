package defpackage;

import android.content.SharedPreferences;
import android.os.Bundle;
import org.telegram.ui.ActionBar.e;
public final class mt1 implements og2 {
    public final rx1 a;

    public mt1(rx1 rx1Var) {
        this.a = rx1Var;
    }

    @Override
    public final void dismiss() {
        this.a.n0.U(null, null);
    }

    @Override
    public final void p() {
        rx1 rx1Var = this.a;
        rx1Var.Xc(true);
        x51.A(rx1Var, rx1Var.getMessagesController().t2(rx1Var.q6, rx1Var.c(), null), rx1Var.Na).j();
    }

    @Override
    public final void r() {
        rx1 rx1Var = this.a;
        if (rx1Var.q6 != 0 && rx1Var.k4 != 3) {
            if (rx1Var.f != null) {
                rx1Var.getMessagesController().p4(rx1Var.f, true, false);
            }
            Bundle bundle = new Bundle();
            bundle.putLong("dialog_id", rx1Var.q6);
            if (rx1Var.c() != 0) {
                bundle.putLong("topic_id", rx1Var.c());
            }
            rx1Var.presentFragment(new nc9(bundle, rx1Var.Na));
        }
    }

    @Override
    public final void v() {
        int i;
        rx1 rx1Var = this.a;
        i = ((e) rx1Var).currentAccount;
        SharedPreferences sharedPreferences = kq7.w1(i).c4;
        boolean z = sharedPreferences.getBoolean("sound_enabled_" + c58.p(rx1Var.q6, rx1Var.c(), false), true);
        boolean z2 = !z ? 1 : 0;
        SharedPreferences.Editor edit = sharedPreferences.edit();
        edit.putBoolean("sound_enabled_" + c58.p(rx1Var.q6, rx1Var.c(), false), z2).apply();
        if (x51.a(rx1Var)) {
            x51.S(z ? 1 : 0, rx1Var.getResourceProvider(), rx1Var).j();
        }
        rx1Var.Rd(false);
    }

    @Override
    public final void w(int i) {
        rx1 rx1Var = this.a;
        if (i == 0) {
            if (rx1Var.getMessagesController().t2(rx1Var.q6, rx1Var.c(), null)) {
                rx1Var.Xc(true);
            }
            if (x51.a(rx1Var)) {
                x51.z(rx1Var, 4, i, rx1Var.getResourceProvider()).j();
                return;
            }
            return;
        }
        rx1Var.getNotificationsController().H(rx1Var.q6, i, rx1Var.c());
        if (x51.a(rx1Var)) {
            x51.z(rx1Var, 5, i, rx1Var.getResourceProvider()).j();
        }
    }

    @Override
    public final void n() {
    }
}
