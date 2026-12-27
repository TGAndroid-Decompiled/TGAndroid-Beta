package defpackage;

import android.content.Intent;
import android.net.Uri;
import android.view.View;
import org.telegram.messenger.a;
import org.telegram.tgnet.TLRPC;
public final class rr1 implements zs4, wu8, s78, ve, ud2 {
    public final byte a;
    public final rx1 b;

    public rr1(rx1 rx1Var, byte b) {
        this.a = b;
        this.b = rx1Var;
    }

    @Override
    public final w9f D1(View view, w9f w9fVar) {
        rx1 rx1Var = this.b;
        w9f a7 = rx1Var.a7(w9fVar);
        t26 J0 = an.J0(a7, false);
        int i = J0.a;
        int i2 = J0.c;
        if (rx1Var.Vb != i || rx1Var.Wb != i2) {
            rx1Var.Vb = i;
            rx1Var.Wb = i2;
            rx1Var.q1.requestLayout();
        }
        rx1Var.w.j(a7);
        me meVar = rx1Var.d4;
        if (meVar != null) {
            meVar.setPadding(i, 0, i2, 0);
        }
        rx1Var.G5();
        rx1Var.K5();
        rx1Var.X7();
        boolean p = a7.a.p(8);
        if (rx1Var.Ub != p) {
            rx1Var.Ub = p;
            rx1Var.q1.K();
        }
        zt1 zt1Var = rx1Var.J1;
        if (zt1Var != null) {
            sne.b(zt1Var, a7);
        }
        return w9f.b;
    }

    @Override
    public final void a(TLRPC.Document document) {
        byte b = this.a;
        rx1 rx1Var = this.b;
        switch (b) {
            case 4:
                rx1Var.C8(document);
                return;
            default:
                rx1Var.D8(document);
                return;
        }
    }

    @Override
    public final void b(float[] fArr) {
        rx1 rx1Var = this.b;
        fArr[1] = rx1Var.E0.getBottom() - rx1Var.kb;
        fArr[0] = (rx1Var.E0.getTop() + rx1Var.Y9) - an.M(4.0f);
    }

    @Override
    public final void o(df dfVar, int i) {
        byte b = this.a;
        rx1 rx1Var = this.b;
        switch (b) {
            case 3:
                try {
                    Intent intent = new Intent("android.settings.APPLICATION_DETAILS_SETTINGS");
                    intent.setData(Uri.parse("package:" + a.b.getPackageName()));
                    rx1Var.getParentActivity().startActivity(intent);
                    return;
                } catch (Exception e) {
                    mk4.g(e, true);
                    return;
                }
            default:
                rx1Var.presentFragment(new ybe(6, null));
                return;
        }
    }

    @Override
    public final boolean run() {
        rx1 rx1Var = this.b;
        if (rx1Var.h == null && !rx1Var.i8()) {
            long a = rx1Var.a();
            if (a != 777000 && a != 489000) {
                return false;
            }
            return true;
        }
        return true;
    }
}
