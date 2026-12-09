package defpackage;

import android.content.SharedPreferences;
import android.os.Bundle;
import org.telegram.ui.ActionBar.e;
public final class es1 implements me2 {
    public final kw1 a;

    public es1(kw1 kw1Var) {
        this.a = kw1Var;
    }

    @Override
    public final void dismiss() {
        this.a.j0.U(null, null);
    }

    @Override
    public final void l() {
        kw1 kw1Var = this.a;
        kw1Var.Ic(true);
        m41.A(kw1Var, kw1Var.getMessagesController().p2(kw1Var.l6, kw1Var.c(), null), kw1Var.Da).j();
    }

    @Override
    public final void n() {
        kw1 kw1Var = this.a;
        if (kw1Var.l6 != 0 && kw1Var.g4 != 3) {
            if (kw1Var.f != null) {
                kw1Var.getMessagesController().j4(kw1Var.f, true, false);
            }
            Bundle bundle = new Bundle();
            bundle.putLong("dialog_id", kw1Var.l6);
            if (kw1Var.c() != 0) {
                bundle.putLong("topic_id", kw1Var.c());
            }
            kw1Var.presentFragment(new k39(bundle, kw1Var.Da));
        }
    }

    @Override
    public final void p() {
        int i;
        kw1 kw1Var = this.a;
        i = ((e) kw1Var).currentAccount;
        SharedPreferences sharedPreferences = xi7.s1(i).Z3;
        boolean z = sharedPreferences.getBoolean("sound_enabled_" + cx7.p(kw1Var.l6, kw1Var.c(), false), true);
        boolean z2 = !z ? 1 : 0;
        SharedPreferences.Editor edit = sharedPreferences.edit();
        edit.putBoolean("sound_enabled_" + cx7.p(kw1Var.l6, kw1Var.c(), false), z2).apply();
        if (m41.a(kw1Var)) {
            m41.S(z ? 1 : 0, kw1Var.getResourceProvider(), kw1Var).j();
        }
        kw1Var.Ad(false);
    }

    @Override
    public final void t(int i) {
        kw1 kw1Var = this.a;
        if (i == 0) {
            if (kw1Var.getMessagesController().p2(kw1Var.l6, kw1Var.c(), null)) {
                kw1Var.Ic(true);
            }
            if (m41.a(kw1Var)) {
                m41.z(kw1Var, 4, i, kw1Var.getResourceProvider()).j();
                return;
            }
            return;
        }
        kw1Var.getNotificationsController().H(kw1Var.l6, i, kw1Var.c());
        if (m41.a(kw1Var)) {
            m41.z(kw1Var, 5, i, kw1Var.getResourceProvider()).j();
        }
    }

    @Override
    public final void h() {
    }
}
