package defpackage;

import android.content.Context;
import android.text.TextUtils;
import org.telegram.tgnet.TLRPC;
import org.telegram.ui.ActionBar.e;
public final class at1 extends a2a {
    public final cw1 J;

    public at1(cw1 cw1Var, Context context, cw1 cw1Var2, int i, long j, stb stbVar) {
        super(context, cw1Var2, i, j, stbVar);
        this.J = cw1Var;
    }

    @Override
    public final void b(boolean z) {
        cw1 cw1Var = this.J;
        cw1Var.F5();
        cw1Var.D5();
        it1 it1Var = cw1Var.Qb;
        if (it1Var != null) {
            it1Var.setTranslationY(cw1Var.V9 + getCurrentHeight());
        }
        if (z) {
            cw1Var.ca = true;
            cw1Var.Qc();
        }
    }

    @Override
    public final boolean f(ga9 ga9Var) {
        boolean z;
        int i;
        boolean z2;
        cw1 cw1Var = this.J;
        cw1Var.F3 = ga9Var;
        if (ga9Var != null) {
            z = true;
        } else {
            z = false;
        }
        cw1Var.G3 = z;
        if (ga9Var == null) {
            iw6 mediaDataController = cw1Var.getMediaDataController();
            mediaDataController.Z0.clear();
            mediaDataController.a1.clear();
            mediaDataController.b1.clear();
            cw1Var.Jb(false);
            cw1Var.nd(0, 0, -1);
        }
        cw1Var.qd();
        cw1Var.dd();
        cw1Var.I3 = cw1Var.k0.getSearchField().getText().toString();
        iw6 mediaDataController2 = cw1Var.getMediaDataController();
        String str = cw1Var.I3;
        long j = cw1Var.l6;
        long j2 = cw1Var.d7;
        i = ((e) cw1Var).classGuid;
        long j3 = cw1Var.s4;
        TLRPC.User user = cw1Var.D3;
        TLRPC.Chat chat = cw1Var.E3;
        if (TextUtils.isEmpty(cw1Var.I3) && cw1Var.F3 == null) {
            z2 = false;
        } else {
            z2 = true;
        }
        mediaDataController2.a2(str, j, j2, i, 0, j3, false, user, chat, z2, cw1Var.F3);
        pl.v1(cw1Var.k0.getSearchField());
        return true;
    }

    @Override
    public final void h(boolean z) {
        boolean z2;
        super.h(z);
        cw1 cw1Var = this.J;
        r7 r7Var = cw1Var.k0;
        if (r7Var != null && r7Var.w() && a() && cw1Var.J3 == null) {
            z2 = true;
        } else {
            z2 = false;
        }
        g(z2);
    }
}
