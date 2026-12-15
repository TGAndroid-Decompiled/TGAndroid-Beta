package defpackage;

import android.content.Context;
import android.text.TextUtils;
import org.telegram.tgnet.TLRPC;
import org.telegram.ui.ActionBar.e;
public final class ht1 extends i5a {
    public final gw1 J;

    public ht1(gw1 gw1Var, Context context, gw1 gw1Var2, int i, long j, rxb rxbVar) {
        super(context, gw1Var2, i, j, rxbVar);
        this.J = gw1Var;
    }

    @Override
    public final void b(boolean z) {
        gw1 gw1Var = this.J;
        gw1Var.E5();
        gw1Var.C5();
        nt1 nt1Var = gw1Var.Yb;
        if (nt1Var != null) {
            nt1Var.setTranslationY(gw1Var.V9 + getCurrentHeight());
        }
        if (z) {
            gw1Var.fa = true;
            gw1Var.Qc();
        }
    }

    @Override
    public final boolean f(ud9 ud9Var) {
        boolean z;
        int i;
        boolean z2;
        gw1 gw1Var = this.J;
        gw1Var.F3 = ud9Var;
        if (ud9Var != null) {
            z = true;
        } else {
            z = false;
        }
        gw1Var.G3 = z;
        if (ud9Var == null) {
            my6 mediaDataController = gw1Var.getMediaDataController();
            mediaDataController.Z0.clear();
            mediaDataController.a1.clear();
            mediaDataController.b1.clear();
            gw1Var.Hb(false);
            gw1Var.od(0, 0, -1);
        }
        gw1Var.rd();
        gw1Var.ed();
        gw1Var.I3 = gw1Var.k0.getSearchField().getText().toString();
        my6 mediaDataController2 = gw1Var.getMediaDataController();
        String str = gw1Var.I3;
        long j = gw1Var.l6;
        long j2 = gw1Var.d7;
        i = ((e) gw1Var).classGuid;
        long j3 = gw1Var.s4;
        TLRPC.User user = gw1Var.D3;
        TLRPC.Chat chat = gw1Var.E3;
        if (TextUtils.isEmpty(gw1Var.I3) && gw1Var.F3 == null) {
            z2 = false;
        } else {
            z2 = true;
        }
        mediaDataController2.a2(str, j, j2, i, 0, j3, false, user, chat, z2, gw1Var.F3);
        bm.w1(gw1Var.k0.getSearchField());
        return true;
    }

    @Override
    public final void h(boolean z) {
        boolean z2;
        super.h(z);
        gw1 gw1Var = this.J;
        t7 t7Var = gw1Var.k0;
        if (t7Var != null && t7Var.w() && a() && gw1Var.J3 == null) {
            z2 = true;
        } else {
            z2 = false;
        }
        g(z2);
    }
}
