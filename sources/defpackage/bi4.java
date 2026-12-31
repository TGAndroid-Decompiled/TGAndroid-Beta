package defpackage;

import org.telegram.utils.twidget.z;
public final class bi4 implements Runnable {
    public final byte a;
    public final boolean b;
    public final boolean c;
    public final boolean d;
    public final Object e;

    public bi4(Object obj, boolean z, boolean z2, boolean z3, byte b) {
        this.a = b;
        this.e = obj;
        this.b = z;
        this.c = z2;
        this.d = z3;
    }

    @Override
    public final void run() {
        w9g w9gVar;
        bag bagVar;
        switch (this.a) {
            case 0:
                ci4 ci4Var = (ci4) this.e;
                boolean z = this.b;
                boolean z2 = this.c;
                boolean z3 = this.d;
                if (z) {
                    fi4 fi4Var = ci4Var.N;
                    fi4Var.a = true;
                    fi4Var.b = true;
                }
                if (z2) {
                    ci4Var.y = true;
                }
                long currentTimeMillis = System.currentTimeMillis();
                if (z3 || Math.abs(ci4Var.e0 - currentTimeMillis) > 30) {
                    ci4Var.e0 = currentTimeMillis;
                    ci4Var.h0.run();
                    return;
                }
                return;
            default:
                z zVar = (z) this.e;
                boolean z4 = this.b;
                boolean z5 = this.c;
                boolean z6 = this.d;
                if (!zVar.A && (w9gVar = zVar.R) != null && (bagVar = w9gVar.g) != null && bagVar.w && !bagVar.x) {
                    bagVar.l(z4, z5, z6);
                    return;
                }
                return;
        }
    }
}
