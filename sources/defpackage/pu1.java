package defpackage;

import android.content.Context;
import android.text.TextUtils;
import org.telegram.tgnet.TLRPC;
import org.telegram.ui.ActionBar.e;
public final class pu1 extends mea {
    public final rx1 M;

    public pu1(rx1 rx1Var, Context context, rx1 rx1Var2, int i, long j, krd krdVar) {
        super(context, rx1Var2, i, j, krdVar);
        this.M = rx1Var;
    }

    @Override
    public final void b(boolean z) {
        rx1 rx1Var = this.M;
        rx1Var.M5();
        rx1Var.K5();
        wu1 wu1Var = rx1Var.fc;
        if (wu1Var != null) {
            wu1Var.setTranslationY(rx1Var.ca + getCurrentHeight());
        }
        if (z) {
            rx1Var.ma = true;
            rx1Var.hd();
        }
    }

    @Override
    public final boolean f(jm9 jm9Var) {
        boolean z;
        int i;
        boolean z2;
        rx1 rx1Var = this.M;
        rx1Var.J3 = jm9Var;
        if (jm9Var != null) {
            z = true;
        } else {
            z = false;
        }
        rx1Var.K3 = z;
        if (jm9Var == null) {
            q57 mediaDataController = rx1Var.getMediaDataController();
            mediaDataController.c1.clear();
            mediaDataController.d1.clear();
            mediaDataController.e1.clear();
            rx1Var.Wb(false);
            rx1Var.Gd(0, 0, -1);
        }
        rx1Var.Jd();
        rx1Var.wd();
        rx1Var.M3 = rx1Var.o0.getSearchField().getText().toString();
        q57 mediaDataController2 = rx1Var.getMediaDataController();
        String str = rx1Var.M3;
        long j = rx1Var.q6;
        long j2 = rx1Var.i7;
        i = ((e) rx1Var).classGuid;
        long j3 = rx1Var.w4;
        TLRPC.User user = rx1Var.H3;
        TLRPC.Chat chat = rx1Var.I3;
        if (TextUtils.isEmpty(rx1Var.M3) && rx1Var.J3 == null) {
            z2 = false;
        } else {
            z2 = true;
        }
        mediaDataController2.b2(str, j, j2, i, 0, j3, false, user, chat, z2, rx1Var.J3);
        an.x1(rx1Var.o0.getSearchField());
        return true;
    }

    @Override
    public final void h(boolean z) {
        boolean z2;
        super.h(z);
        rx1 rx1Var = this.M;
        t7 t7Var = rx1Var.o0;
        if (t7Var != null && t7Var.w() && a() && rx1Var.N3 == null) {
            z2 = true;
        } else {
            z2 = false;
        }
        g(z2);
    }
}
