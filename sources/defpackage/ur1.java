package defpackage;

import android.content.SharedPreferences;
import android.os.Bundle;
import org.telegram.ui.ActionBar.e;
public final class ur1 implements ee2 {
    public final cw1 a;

    public ur1(cw1 cw1Var) {
        this.a = cw1Var;
    }

    @Override
    public final void dismiss() {
        this.a.j0.U(null, null);
    }

    @Override
    public final void j() {
        cw1 cw1Var = this.a;
        cw1Var.Gc(true);
        c41.A(cw1Var, cw1Var.getMessagesController().p2(cw1Var.l6, cw1Var.c(), null), cw1Var.Da).j();
    }

    @Override
    public final void p() {
        cw1 cw1Var = this.a;
        if (cw1Var.l6 != 0 && cw1Var.g4 != 3) {
            if (cw1Var.f != null) {
                cw1Var.getMessagesController().j4(cw1Var.f, true, false);
            }
            Bundle bundle = new Bundle();
            bundle.putLong("dialog_id", cw1Var.l6);
            if (cw1Var.c() != 0) {
                bundle.putLong("topic_id", cw1Var.c());
            }
            cw1Var.presentFragment(new k09(bundle, cw1Var.Da));
        }
    }

    @Override
    public final void q() {
        int i;
        cw1 cw1Var = this.a;
        i = ((e) cw1Var).currentAccount;
        SharedPreferences sharedPreferences = ah7.s1(i).Z3;
        boolean z = sharedPreferences.getBoolean("sound_enabled_" + fu7.p(cw1Var.l6, cw1Var.c(), false), true);
        boolean z2 = !z ? 1 : 0;
        SharedPreferences.Editor edit = sharedPreferences.edit();
        edit.putBoolean("sound_enabled_" + fu7.p(cw1Var.l6, cw1Var.c(), false), z2).apply();
        if (c41.a(cw1Var)) {
            c41.S(z ? 1 : 0, cw1Var.getResourceProvider(), cw1Var).j();
        }
        cw1Var.yd(false);
    }

    @Override
    public final void s(int i) {
        cw1 cw1Var = this.a;
        if (i == 0) {
            if (cw1Var.getMessagesController().p2(cw1Var.l6, cw1Var.c(), null)) {
                cw1Var.Gc(true);
            }
            if (c41.a(cw1Var)) {
                c41.z(cw1Var, 4, i, cw1Var.getResourceProvider()).j();
                return;
            }
            return;
        }
        cw1Var.getNotificationsController().H(cw1Var.l6, i, cw1Var.c());
        if (c41.a(cw1Var)) {
            c41.z(cw1Var, 5, i, cw1Var.getResourceProvider()).j();
        }
    }

    @Override
    public final void i() {
    }
}
