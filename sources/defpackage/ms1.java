package defpackage;

import android.content.Context;
import android.text.TextUtils;
import org.telegram.tgnet.TLRPC;
import org.telegram.ui.ActionBar.e;
public final class ms1 extends j1a {
    public final ov1 J;

    public ms1(ov1 ov1Var, Context context, ov1 ov1Var2, int i, long j, ysb ysbVar) {
        super(context, ov1Var2, i, j, ysbVar);
        this.J = ov1Var;
    }

    @Override
    public final void b(boolean z) {
        ov1 ov1Var = this.J;
        ov1Var.E5();
        ov1Var.C5();
        us1 us1Var = ov1Var.Qb;
        if (us1Var != null) {
            us1Var.setTranslationY(ov1Var.V9 + getCurrentHeight());
        }
        if (z) {
            ov1Var.ca = true;
            ov1Var.Pc();
        }
    }

    @Override
    public final boolean f(m99 m99Var) {
        boolean z;
        int i;
        boolean z2;
        ov1 ov1Var = this.J;
        ov1Var.F3 = m99Var;
        if (m99Var != null) {
            z = true;
        } else {
            z = false;
        }
        ov1Var.G3 = z;
        if (m99Var == null) {
            ov6 mediaDataController = ov1Var.getMediaDataController();
            mediaDataController.Z0.clear();
            mediaDataController.a1.clear();
            mediaDataController.b1.clear();
            ov1Var.Ib(false);
            ov1Var.ld(0, 0, -1);
        }
        ov1Var.od();
        ov1Var.bd();
        ov1Var.I3 = ov1Var.k0.getSearchField().getText().toString();
        ov6 mediaDataController2 = ov1Var.getMediaDataController();
        String str = ov1Var.I3;
        long j = ov1Var.l6;
        long j2 = ov1Var.d7;
        i = ((e) ov1Var).classGuid;
        long j3 = ov1Var.s4;
        TLRPC.User user = ov1Var.D3;
        TLRPC.Chat chat = ov1Var.E3;
        if (TextUtils.isEmpty(ov1Var.I3) && ov1Var.F3 == null) {
            z2 = false;
        } else {
            z2 = true;
        }
        mediaDataController2.a2(str, j, j2, i, 0, j3, false, user, chat, z2, ov1Var.F3);
        gl.u1(ov1Var.k0.getSearchField());
        return true;
    }

    @Override
    public final void h(boolean z) {
        boolean z2;
        super.h(z);
        ov1 ov1Var = this.J;
        r7 r7Var = ov1Var.k0;
        if (r7Var != null && r7Var.w() && a() && ov1Var.J3 == null) {
            z2 = true;
        } else {
            z2 = false;
        }
        g(z2);
    }
}
