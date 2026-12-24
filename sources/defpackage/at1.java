package defpackage;

import android.content.Context;
import android.text.TextUtils;
import org.telegram.tgnet.TLRPC;
import org.telegram.ui.ActionBar.e;
public final class at1 extends k7a {
    public final zv1 J;

    public at1(zv1 zv1Var, Context context, zv1 zv1Var2, int i, long j, k0c k0cVar) {
        super(context, zv1Var2, i, j, k0cVar);
        this.J = zv1Var;
    }

    @Override
    public final void b(boolean z) {
        zv1 zv1Var = this.J;
        zv1Var.E5();
        zv1Var.C5();
        gt1 gt1Var = zv1Var.bc;
        if (gt1Var != null) {
            gt1Var.setTranslationY(zv1Var.X9 + getCurrentHeight());
        }
        if (z) {
            zv1Var.ha = true;
            zv1Var.Uc();
        }
    }

    @Override
    public final boolean f(vf9 vf9Var) {
        boolean z;
        int i;
        boolean z2;
        zv1 zv1Var = this.J;
        zv1Var.G3 = vf9Var;
        if (vf9Var != null) {
            z = true;
        } else {
            z = false;
        }
        zv1Var.H3 = z;
        if (vf9Var == null) {
            uz6 mediaDataController = zv1Var.getMediaDataController();
            mediaDataController.Z0.clear();
            mediaDataController.a1.clear();
            mediaDataController.b1.clear();
            zv1Var.Kb(false);
            zv1Var.sd(0, 0, -1);
        }
        zv1Var.vd();
        zv1Var.id();
        zv1Var.J3 = zv1Var.l0.getSearchField().getText().toString();
        uz6 mediaDataController2 = zv1Var.getMediaDataController();
        String str = zv1Var.J3;
        long j = zv1Var.m6;
        long j2 = zv1Var.e7;
        i = ((e) zv1Var).classGuid;
        long j3 = zv1Var.t4;
        TLRPC.User user = zv1Var.E3;
        TLRPC.Chat chat = zv1Var.F3;
        if (TextUtils.isEmpty(zv1Var.J3) && zv1Var.G3 == null) {
            z2 = false;
        } else {
            z2 = true;
        }
        mediaDataController2.b2(str, j, j2, i, 0, j3, false, user, chat, z2, zv1Var.G3);
        bm.x1(zv1Var.l0.getSearchField());
        return true;
    }

    @Override
    public final void h(boolean z) {
        boolean z2;
        super.h(z);
        zv1 zv1Var = this.J;
        t7 t7Var = zv1Var.l0;
        if (t7Var != null && t7Var.w() && a() && zv1Var.K3 == null) {
            z2 = true;
        } else {
            z2 = false;
        }
        g(z2);
    }
}
