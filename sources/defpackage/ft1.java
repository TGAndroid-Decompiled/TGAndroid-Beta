package defpackage;

import android.content.Context;
import android.text.TextUtils;
import org.telegram.tgnet.TLRPC;
import org.telegram.ui.ActionBar.e;
public final class ft1 extends r3a {
    public final gw1 J;

    public ft1(gw1 gw1Var, Context context, gw1 gw1Var2, int i, long j, nvb nvbVar) {
        super(context, gw1Var2, i, j, nvbVar);
        this.J = gw1Var;
    }

    @Override
    public final void b(boolean z) {
        gw1 gw1Var = this.J;
        gw1Var.F5();
        gw1Var.D5();
        mt1 mt1Var = gw1Var.Vb;
        if (mt1Var != null) {
            mt1Var.setTranslationY(gw1Var.V9 + getCurrentHeight());
        }
        if (z) {
            gw1Var.ca = true;
            gw1Var.Sc();
        }
    }

    @Override
    public final boolean f(wb9 wb9Var) {
        boolean z;
        int i;
        boolean z2;
        gw1 gw1Var = this.J;
        gw1Var.F3 = wb9Var;
        if (wb9Var != null) {
            z = true;
        } else {
            z = false;
        }
        gw1Var.G3 = z;
        if (wb9Var == null) {
            yw6 mediaDataController = gw1Var.getMediaDataController();
            mediaDataController.Z0.clear();
            mediaDataController.a1.clear();
            mediaDataController.b1.clear();
            gw1Var.Kb(false);
            gw1Var.pd(0, 0, -1);
        }
        gw1Var.sd();
        gw1Var.fd();
        gw1Var.I3 = gw1Var.k0.getSearchField().getText().toString();
        yw6 mediaDataController2 = gw1Var.getMediaDataController();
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
        ul.v1(gw1Var.k0.getSearchField());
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
