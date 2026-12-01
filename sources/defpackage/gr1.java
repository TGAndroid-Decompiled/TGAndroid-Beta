package defpackage;

import android.content.SharedPreferences;
import android.os.Bundle;
import org.telegram.ui.ActionBar.e;
public final class gr1 implements qd2 {
    public final ov1 a;

    public gr1(ov1 ov1Var) {
        this.a = ov1Var;
    }

    @Override
    public final void dismiss() {
        this.a.j0.U(null, null);
    }

    @Override
    public final void i() {
        ov1 ov1Var = this.a;
        ov1Var.Gc(true);
        p31.A(ov1Var, ov1Var.getMessagesController().p2(ov1Var.l6, ov1Var.c(), null), ov1Var.Da).j();
    }

    @Override
    public final void o() {
        ov1 ov1Var = this.a;
        if (ov1Var.l6 != 0 && ov1Var.g4 != 3) {
            if (ov1Var.f != null) {
                ov1Var.getMessagesController().i4(ov1Var.f, true, false);
            }
            Bundle bundle = new Bundle();
            bundle.putLong("dialog_id", ov1Var.l6);
            if (ov1Var.c() != 0) {
                bundle.putLong("topic_id", ov1Var.c());
            }
            ov1Var.presentFragment(new sz8(bundle, ov1Var.Da));
        }
    }

    @Override
    public final void r() {
        int i;
        ov1 ov1Var = this.a;
        i = ((e) ov1Var).currentAccount;
        SharedPreferences sharedPreferences = fg7.s1(i).X3;
        boolean z = sharedPreferences.getBoolean("sound_enabled_" + pt7.p(ov1Var.l6, ov1Var.c(), false), true);
        boolean z2 = !z ? 1 : 0;
        SharedPreferences.Editor edit = sharedPreferences.edit();
        edit.putBoolean("sound_enabled_" + pt7.p(ov1Var.l6, ov1Var.c(), false), z2).apply();
        if (p31.a(ov1Var)) {
            p31.S(z ? 1 : 0, ov1Var.getResourceProvider(), ov1Var).j();
        }
        ov1Var.xd(false);
    }

    @Override
    public final void s(int i) {
        ov1 ov1Var = this.a;
        if (i == 0) {
            if (ov1Var.getMessagesController().p2(ov1Var.l6, ov1Var.c(), null)) {
                ov1Var.Gc(true);
            }
            if (p31.a(ov1Var)) {
                p31.z(ov1Var, 4, i, ov1Var.getResourceProvider()).j();
                return;
            }
            return;
        }
        ov1Var.getNotificationsController().H(ov1Var.l6, i, ov1Var.c());
        if (p31.a(ov1Var)) {
            p31.z(ov1Var, 5, i, ov1Var.getResourceProvider()).j();
        }
    }

    @Override
    public final void h() {
    }
}
