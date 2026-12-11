package defpackage;

import android.content.Context;
import android.text.TextUtils;
import org.telegram.tgnet.TLRPC;
import org.telegram.ui.ActionBar.e;
public final class ht1 extends d4a {
    public final hw1 J;

    public ht1(hw1 hw1Var, Context context, hw1 hw1Var2, int i, long j, ewb ewbVar) {
        super(context, hw1Var2, i, j, ewbVar);
        this.J = hw1Var;
    }

    @Override
    public final void b(boolean z) {
        hw1 hw1Var = this.J;
        hw1Var.G5();
        hw1Var.E5();
        nt1 nt1Var = hw1Var.Zb;
        if (nt1Var != null) {
            nt1Var.setTranslationY(hw1Var.V9 + getCurrentHeight());
        }
        if (z) {
            hw1Var.ga = true;
            hw1Var.Tc();
        }
    }

    @Override
    public final boolean f(sc9 sc9Var) {
        boolean z;
        int i;
        boolean z2;
        hw1 hw1Var = this.J;
        hw1Var.F3 = sc9Var;
        if (sc9Var != null) {
            z = true;
        } else {
            z = false;
        }
        hw1Var.G3 = z;
        if (sc9Var == null) {
            rx6 mediaDataController = hw1Var.getMediaDataController();
            mediaDataController.Z0.clear();
            mediaDataController.a1.clear();
            mediaDataController.b1.clear();
            hw1Var.Lb(false);
            hw1Var.qd(0, 0, -1);
        }
        hw1Var.td();
        hw1Var.gd();
        hw1Var.I3 = hw1Var.k0.getSearchField().getText().toString();
        rx6 mediaDataController2 = hw1Var.getMediaDataController();
        String str = hw1Var.I3;
        long j = hw1Var.l6;
        long j2 = hw1Var.d7;
        i = ((e) hw1Var).classGuid;
        long j3 = hw1Var.s4;
        TLRPC.User user = hw1Var.D3;
        TLRPC.Chat chat = hw1Var.E3;
        if (TextUtils.isEmpty(hw1Var.I3) && hw1Var.F3 == null) {
            z2 = false;
        } else {
            z2 = true;
        }
        mediaDataController2.a2(str, j, j2, i, 0, j3, false, user, chat, z2, hw1Var.F3);
        am.w1(hw1Var.k0.getSearchField());
        return true;
    }

    @Override
    public final void h(boolean z) {
        boolean z2;
        super.h(z);
        hw1 hw1Var = this.J;
        t7 t7Var = hw1Var.k0;
        if (t7Var != null && t7Var.w() && a() && hw1Var.J3 == null) {
            z2 = true;
        } else {
            z2 = false;
        }
        g(z2);
    }
}
