package defpackage;

import android.content.Context;
import android.text.TextUtils;
import org.telegram.tgnet.TLRPC;
import org.telegram.ui.ActionBar.e;
public final class kt1 extends m4a {
    public final kw1 J;

    public kt1(kw1 kw1Var, Context context, kw1 kw1Var2, int i, long j, iwb iwbVar) {
        super(context, kw1Var2, i, j, iwbVar);
        this.J = kw1Var;
    }

    @Override
    public final void b(boolean z) {
        kw1 kw1Var = this.J;
        kw1Var.F5();
        kw1Var.D5();
        qt1 qt1Var = kw1Var.Vb;
        if (qt1Var != null) {
            qt1Var.setTranslationY(kw1Var.V9 + getCurrentHeight());
        }
        if (z) {
            kw1Var.ca = true;
            kw1Var.Sc();
        }
    }

    @Override
    public final boolean f(bd9 bd9Var) {
        boolean z;
        int i;
        boolean z2;
        kw1 kw1Var = this.J;
        kw1Var.F3 = bd9Var;
        if (bd9Var != null) {
            z = true;
        } else {
            z = false;
        }
        kw1Var.G3 = z;
        if (bd9Var == null) {
            dy6 mediaDataController = kw1Var.getMediaDataController();
            mediaDataController.Z0.clear();
            mediaDataController.a1.clear();
            mediaDataController.b1.clear();
            kw1Var.Kb(false);
            kw1Var.pd(0, 0, -1);
        }
        kw1Var.sd();
        kw1Var.fd();
        kw1Var.I3 = kw1Var.k0.getSearchField().getText().toString();
        dy6 mediaDataController2 = kw1Var.getMediaDataController();
        String str = kw1Var.I3;
        long j = kw1Var.l6;
        long j2 = kw1Var.d7;
        i = ((e) kw1Var).classGuid;
        long j3 = kw1Var.s4;
        TLRPC.User user = kw1Var.D3;
        TLRPC.Chat chat = kw1Var.E3;
        if (TextUtils.isEmpty(kw1Var.I3) && kw1Var.F3 == null) {
            z2 = false;
        } else {
            z2 = true;
        }
        mediaDataController2.a2(str, j, j2, i, 0, j3, false, user, chat, z2, kw1Var.F3);
        bm.w1(kw1Var.k0.getSearchField());
        return true;
    }

    @Override
    public final void h(boolean z) {
        boolean z2;
        super.h(z);
        kw1 kw1Var = this.J;
        t7 t7Var = kw1Var.k0;
        if (t7Var != null && t7Var.w() && a() && kw1Var.J3 == null) {
            z2 = true;
        } else {
            z2 = false;
        }
        g(z2);
    }
}
