package defpackage;

import android.os.Build;
import android.view.KeyEvent;
import android.view.View;
import android.view.WindowInsets;
public final class hla implements u35, gz7, m8, v35 {
    public final byte a;
    public final nma b;

    public hla(nma nmaVar, byte b) {
        this.a = b;
        this.b = nmaVar;
    }

    @Override
    public final sbd f0(View view, sbd sbdVar) {
        WindowInsets g = sbdVar.g();
        nma nmaVar = this.b;
        nmaVar.m0(g);
        yv5 f = sbdVar.a.f(519);
        if (!nmaVar.x2.equals(f)) {
            nmaVar.x2 = f;
            nmaVar.c.requestLayout();
        }
        return sbd.b;
    }

    @Override
    public final int g() {
        return nwb.w0(nwb.d6, this.b.H0);
    }

    @Override
    public final void h(KeyEvent keyEvent) {
        o8 o8Var;
        o8 o8Var2;
        byte b = this.a;
        nma nmaVar = this.b;
        switch (b) {
            case 2:
                if (keyEvent.getKeyCode() == 4 && keyEvent.getRepeatCount() == 0 && (o8Var = nmaVar.A2) != null && o8Var.isShowing()) {
                    nmaVar.A2.d(true);
                    return;
                }
                return;
            default:
                if (keyEvent.getKeyCode() == 4 && keyEvent.getRepeatCount() == 0 && (o8Var2 = nmaVar.A2) != null && o8Var2.isShowing()) {
                    nmaVar.A2.d(true);
                    return;
                }
                return;
        }
    }

    @Override
    public final void p(int i) {
        nma nmaVar = this.b;
        et3 et3Var = nmaVar.F2;
        if (Build.VERSION.SDK_INT >= 31 && et3Var != null) {
            if (o2e.a(i, 4)) {
                et3Var.h(nmaVar.V0.e());
            }
            et3Var.e(nmaVar.K2, nmaVar.b.getWidth(), nmaVar.b.getHeight());
        }
    }
}
