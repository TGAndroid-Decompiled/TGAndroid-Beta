package defpackage;

import android.content.SharedPreferences;
import android.os.Bundle;
import org.telegram.ui.ActionBar.e;
import org.telegram.ui.Components.UndoView;
public final class dq1 implements w80, xc2, ru5 {
    public final byte a;
    public final wu1 b;

    public dq1(wu1 wu1Var, byte b) {
        this.a = b;
        this.b = wu1Var;
    }

    @Override
    public final void A() {
        wu1 wu1Var = this.b;
        wu1Var.Zc(true);
        j41.A(wu1Var, wu1Var.getMessagesController().t2(wu1Var.q6, wu1Var.b(), null), wu1Var.Na).j();
    }

    @Override
    public final void I() {
        wu1 wu1Var = this.b;
        if (wu1Var.q6 != 0 && wu1Var.k4 != 3) {
            if (wu1Var.f != null) {
                wu1Var.getMessagesController().n4(wu1Var.f, true, false);
            }
            Bundle bundle = new Bundle();
            bundle.putLong("dialog_id", wu1Var.q6);
            if (wu1Var.b() != 0) {
                bundle.putLong("topic_id", wu1Var.b());
            }
            wu1Var.presentFragment(new d09(bundle, wu1Var.Na));
        }
    }

    @Override
    public final void J0(int i, int i2) {
        int i3;
        wu1 wu1Var = this.b;
        wu1Var.getMessagesController().a5(i, wu1Var.q6);
        if (wu1Var.z8 != null || wu1Var.y8 != null) {
            wu1Var.o6();
            UndoView undoView = wu1Var.R3;
            if (undoView == null) {
                return;
            }
            long j = wu1Var.q6;
            s8d s8dVar = wu1Var.f;
            t8d t8dVar = wu1Var.z8;
            if (t8dVar != null) {
                i3 = t8dVar.ttl_period;
            } else {
                i3 = wu1Var.y8.ttl_period;
            }
            undoView.k(j, i2, s8dVar, Integer.valueOf(i3), null, null);
        }
    }

    @Override
    public final void O() {
        int i;
        wu1 wu1Var = this.b;
        i = ((e) wu1Var).currentAccount;
        SharedPreferences sharedPreferences = gg7.w1(i).c4;
        boolean z = sharedPreferences.getBoolean("sound_enabled_" + vu7.r(wu1Var.q6, wu1Var.b(), false), true);
        boolean z2 = !z ? 1 : 0;
        SharedPreferences.Editor edit = sharedPreferences.edit();
        edit.putBoolean("sound_enabled_" + vu7.r(wu1Var.q6, wu1Var.b(), false), z2).apply();
        if (j41.a(wu1Var)) {
            j41.S(z ? 1 : 0, wu1Var.getResourceProvider(), wu1Var).j();
        }
        wu1Var.Td(false);
    }

    @Override
    public final void Q(int i) {
        wu1 wu1Var = this.b;
        if (i == 0) {
            if (wu1Var.getMessagesController().t2(wu1Var.q6, wu1Var.b(), null)) {
                wu1Var.Zc(true);
            }
            if (j41.a(wu1Var)) {
                j41.z(wu1Var, 4, i, wu1Var.getResourceProvider()).j();
                return;
            }
            return;
        }
        wu1Var.getNotificationsController().K(wu1Var.q6, i, wu1Var.b());
        if (j41.a(wu1Var)) {
            j41.z(wu1Var, 5, i, wu1Var.getResourceProvider()).j();
        }
    }

    @Override
    public final void dismiss() {
        byte b = this.a;
        wu1 wu1Var = this.b;
        switch (b) {
            case 0:
                o8 o8Var = wu1Var.p9;
                if (o8Var != null) {
                    o8Var.dismiss();
                    return;
                }
                return;
            default:
                wu1Var.n0.V(null, null);
                return;
        }
    }

    @Override
    public final void p() {
    }

    @Override
    public final void p1() {
    }
}
