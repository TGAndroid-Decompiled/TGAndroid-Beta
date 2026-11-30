package defpackage;

import android.content.Context;
import android.text.TextUtils;
import org.telegram.tgnet.TLRPC;
import org.telegram.ui.ActionBar.e;
public final class bs1 extends zy9 {
    public final cv1 J;

    public bs1(cv1 cv1Var, Context context, cv1 cv1Var2, int i, long j, kqb kqbVar) {
        super(context, cv1Var2, i, j, kqbVar);
        this.J = cv1Var;
    }

    @Override
    public final void b(boolean z) {
        cv1 cv1Var = this.J;
        cv1Var.E5();
        cv1Var.C5();
        is1 is1Var = cv1Var.Nb;
        if (is1Var != null) {
            is1Var.setTranslationY(cv1Var.U9 + getCurrentHeight());
        }
        if (z) {
            cv1Var.ba = true;
            cv1Var.Qc();
        }
    }

    @Override
    public final boolean f(e79 e79Var) {
        boolean z;
        int i;
        boolean z2;
        cv1 cv1Var = this.J;
        cv1Var.F3 = e79Var;
        if (e79Var != null) {
            z = true;
        } else {
            z = false;
        }
        cv1Var.G3 = z;
        if (e79Var == null) {
            ot6 mediaDataController = cv1Var.getMediaDataController();
            mediaDataController.Z0.clear();
            mediaDataController.a1.clear();
            mediaDataController.b1.clear();
            cv1Var.Ib(false);
            cv1Var.md(0, 0, -1);
        }
        cv1Var.pd();
        cv1Var.cd();
        cv1Var.I3 = cv1Var.k0.getSearchField().getText().toString();
        ot6 mediaDataController2 = cv1Var.getMediaDataController();
        String str = cv1Var.I3;
        long j = cv1Var.l6;
        long j2 = cv1Var.d7;
        i = ((e) cv1Var).classGuid;
        long j3 = cv1Var.s4;
        TLRPC.User user = cv1Var.D3;
        TLRPC.Chat chat = cv1Var.E3;
        if (TextUtils.isEmpty(cv1Var.I3) && cv1Var.F3 == null) {
            z2 = false;
        } else {
            z2 = true;
        }
        mediaDataController2.a2(str, j, j2, i, 0, j3, false, user, chat, z2, cv1Var.F3);
        gl.u1(cv1Var.k0.getSearchField());
        return true;
    }

    @Override
    public final void h(boolean z) {
        boolean z2;
        super.h(z);
        cv1 cv1Var = this.J;
        r7 r7Var = cv1Var.k0;
        if (r7Var != null && r7Var.w() && a() && cv1Var.J3 == null) {
            z2 = true;
        } else {
            z2 = false;
        }
        g(z2);
    }
}
