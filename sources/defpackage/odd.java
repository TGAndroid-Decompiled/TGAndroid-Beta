package defpackage;
public final class odd implements Runnable {
    public final byte a;
    public final zdd b;

    public odd(zdd zddVar, byte b) {
        this.a = b;
        this.b = zddVar;
    }

    @Override
    public final void run() {
        mdd j;
        byte b = this.a;
        zdd zddVar = this.b;
        switch (b) {
            case 0:
                zddVar.w0 = false;
                zddVar.k0 = null;
                zddVar.h0();
                return;
            case 1:
                zddVar.R();
                return;
            case 2:
                ydd yddVar = zddVar.k0;
                if (yddVar != null && !zddVar.q0) {
                    if (zddVar.y0) {
                        zddVar.r0 = true;
                        zddVar.l0 = yddVar;
                        zddVar.F0 = Float.NaN;
                        zddVar.I0 = Float.NaN;
                        zddVar.G0 = 0.0f;
                        zddVar.P0 = false;
                        zddVar.H0 = yddVar.i.b;
                        yddVar.q.a(0.0f);
                        ydd yddVar2 = zddVar.k0;
                        xdd xddVar = yddVar2.l;
                        xddVar.d = 260.0f;
                        xddVar.e = 0.58f;
                        xddVar.b = 1.0f;
                        long j2 = zddVar.R0 + 1;
                        zddVar.R0 = j2;
                        yddVar2.I = j2;
                        im imVar = yddVar2.c;
                        imVar.y0 = true;
                        imVar.v0(false);
                        zddVar.performHapticFeedback(0);
                        zddVar.h0();
                        return;
                    } else if (zddVar.t0 && (j = zddVar.j(yddVar)) != null) {
                        zddVar.T(j);
                        return;
                    } else {
                        return;
                    }
                }
                return;
            default:
                if (zddVar.u0 && zddVar.k0 != null) {
                    zddVar.u0 = false;
                    zddVar.t0 = true;
                    zddVar.removeCallbacks(zddVar.F1);
                    ((to6) zddVar.d.b).R();
                    zddVar.getParent().requestDisallowInterceptTouchEvent(true);
                    zddVar.performHapticFeedback(4);
                    mdd j3 = zddVar.j(zddVar.k0);
                    if (j3 != null) {
                        j3.o();
                        j3.animate().scaleX(0.94f).scaleY(0.94f).setDuration(100L).start();
                    }
                    zddVar.h0();
                    return;
                }
                return;
        }
    }
}
