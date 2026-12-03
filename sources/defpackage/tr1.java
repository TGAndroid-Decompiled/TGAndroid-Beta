package defpackage;

import android.content.SharedPreferences;
import android.os.Bundle;
import org.telegram.ui.ActionBar.e;
public final class tr1 implements de2 {
    public final bw1 a;

    public tr1(bw1 bw1Var) {
        this.a = bw1Var;
    }

    @Override
    public final void dismiss() {
        this.a.j0.U(null, null);
    }

    @Override
    public final void j() {
        bw1 bw1Var = this.a;
        bw1Var.Hc(true);
        b41.A(bw1Var, bw1Var.getMessagesController().p2(bw1Var.l6, bw1Var.c(), null), bw1Var.Da).j();
    }

    @Override
    public final void p() {
        bw1 bw1Var = this.a;
        if (bw1Var.l6 != 0 && bw1Var.g4 != 3) {
            if (bw1Var.f != null) {
                bw1Var.getMessagesController().h4(bw1Var.f, true, false);
            }
            Bundle bundle = new Bundle();
            bundle.putLong("dialog_id", bw1Var.l6);
            if (bw1Var.c() != 0) {
                bundle.putLong("topic_id", bw1Var.c());
            }
            bw1Var.presentFragment(new i09(bundle, bw1Var.Da));
        }
    }

    @Override
    public final void q() {
        int i;
        bw1 bw1Var = this.a;
        i = ((e) bw1Var).currentAccount;
        SharedPreferences sharedPreferences = yg7.s1(i).X3;
        boolean z = sharedPreferences.getBoolean("sound_enabled_" + eu7.p(bw1Var.l6, bw1Var.c(), false), true);
        boolean z2 = !z ? 1 : 0;
        SharedPreferences.Editor edit = sharedPreferences.edit();
        edit.putBoolean("sound_enabled_" + eu7.p(bw1Var.l6, bw1Var.c(), false), z2).apply();
        if (b41.a(bw1Var)) {
            b41.S(z ? 1 : 0, bw1Var.getResourceProvider(), bw1Var).j();
        }
        bw1Var.yd(false);
    }

    @Override
    public final void s(int i) {
        bw1 bw1Var = this.a;
        if (i == 0) {
            if (bw1Var.getMessagesController().p2(bw1Var.l6, bw1Var.c(), null)) {
                bw1Var.Hc(true);
            }
            if (b41.a(bw1Var)) {
                b41.z(bw1Var, 4, i, bw1Var.getResourceProvider()).j();
                return;
            }
            return;
        }
        bw1Var.getNotificationsController().H(bw1Var.l6, i, bw1Var.c());
        if (b41.a(bw1Var)) {
            b41.z(bw1Var, 5, i, bw1Var.getResourceProvider()).j();
        }
    }

    @Override
    public final void i() {
    }
}
