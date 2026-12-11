package defpackage;

import android.app.Activity;
import android.content.Context;
import android.graphics.Point;
import android.view.KeyEvent;
import android.view.ViewGroup;
import java.util.ArrayList;
public final class cn2 extends df9 {
    public final byte c;
    public final Context d;
    public final Object e;
    public final KeyEvent.Callback f;

    public cn2(KeyEvent.Callback callback, Context context, Object obj, byte b) {
        this.c = b;
        this.f = callback;
        this.d = context;
        this.e = obj;
    }

    @Override
    public final int b() {
        switch (this.c) {
            case 0:
                return an2.a().size();
            default:
                return ((dc7) this.f).N.size();
        }
    }

    @Override
    public final void t(zf9 zf9Var, int i) {
        byte b = this.c;
        boolean z = true;
        KeyEvent.Callback callback = this.f;
        int i2 = 0;
        switch (b) {
            case 0:
                dn2 dn2Var = (dn2) zf9Var.a;
                an2 an2Var = (an2) an2.a().get(i);
                if (i != dn2Var.s) {
                    z = false;
                }
                dn2Var.setDrawable(new bn2(an2Var, false));
                dn2Var.b(an2Var.equals(((en2) callback).b), z);
                dn2Var.s = i;
                return;
            default:
                dc7 dc7Var = (dc7) callback;
                ArrayList arrayList = dc7Var.N;
                ca7 ca7Var = (ca7) arrayList.get((b() - 1) - i);
                td2 td2Var = (td2) zf9Var.a;
                x97 j = dc7Var.j(ca7Var);
                if (j == null) {
                    z = false;
                }
                td2Var.setInvalidatesParent(z);
                td2Var.A3(ca7Var, j, false, false, false, false);
                if (!dc7Var.P.i() && arrayList.size() >= 10) {
                    i2 = arrayList.size() % 10;
                }
                if (i == i2 && !ca7Var.p5()) {
                    dc7Var.Q = td2Var;
                    Point point = am.q;
                    td2Var.C3(point.x, point.y);
                    dc7Var.R = ca7Var.f1();
                    return;
                }
                return;
        }
    }

    @Override
    public final zf9 x(ViewGroup viewGroup, int i) {
        byte b = this.c;
        Context context = this.d;
        switch (b) {
            case 0:
                w1c w1cVar = new w1c((Activity) context);
                w1cVar.setLayoutParams(new lf9(am.M(46.0f), am.M(56.0f)));
                w1cVar.setBackground(jwb.f0(553648127, 1, -1));
                return new zf9(w1cVar);
            default:
                dc7 dc7Var = (dc7) this.f;
                cc7 cc7Var = new cc7(dc7Var, context, dc7Var.c, (ewb) this.e);
                cc7Var.setDelegate(new cl5((byte) 22));
                return new zf9(cc7Var);
        }
    }

    @Override
    public final void y(zf9 zf9Var) {
        switch (this.c) {
            case 0:
                dn2 dn2Var = (dn2) zf9Var.a;
                ((yn4) this.e).a(dn2Var);
                int i = dn2Var.s;
                if (i >= 0 && i < an2.a().size()) {
                    an2 an2Var = (an2) an2.a().get(dn2Var.s);
                    dn2Var.setDrawable(new bn2(an2Var, false));
                    dn2Var.b(an2Var.equals(((en2) this.f).b), false);
                    return;
                }
                return;
            default:
                return;
        }
    }

    @Override
    public final void z(zf9 zf9Var) {
        switch (this.c) {
            case 0:
                ((yn4) this.e).d.remove((dn2) zf9Var.a);
                return;
            default:
                return;
        }
    }
}
