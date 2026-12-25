package defpackage;
public final class sed implements Runnable {
    public final byte a;
    public final dfd b;

    public sed(dfd dfdVar, byte b) {
        this.a = b;
        this.b = dfdVar;
    }

    @Override
    public final void run() {
        qed j;
        byte b = this.a;
        dfd dfdVar = this.b;
        switch (b) {
            case 0:
                dfdVar.w0 = false;
                dfdVar.k0 = null;
                dfdVar.h0();
                return;
            case 1:
                dfdVar.R();
                return;
            case 2:
                cfd cfdVar = dfdVar.k0;
                if (cfdVar != null && !dfdVar.q0) {
                    if (dfdVar.y0) {
                        dfdVar.r0 = true;
                        dfdVar.l0 = cfdVar;
                        dfdVar.F0 = Float.NaN;
                        dfdVar.I0 = Float.NaN;
                        dfdVar.G0 = 0.0f;
                        dfdVar.P0 = false;
                        dfdVar.H0 = cfdVar.i.b;
                        cfdVar.q.a(0.0f);
                        cfd cfdVar2 = dfdVar.k0;
                        afd afdVar = cfdVar2.l;
                        afdVar.d = 260.0f;
                        afdVar.e = 0.58f;
                        afdVar.b = 1.0f;
                        long j2 = dfdVar.R0 + 1;
                        dfdVar.R0 = j2;
                        cfdVar2.I = j2;
                        in inVar = cfdVar2.c;
                        inVar.y0 = true;
                        inVar.v0(false);
                        dfdVar.performHapticFeedback(0);
                        dfdVar.h0();
                        return;
                    } else if (dfdVar.t0 && (j = dfdVar.j(cfdVar)) != null) {
                        dfdVar.T(j);
                        return;
                    } else {
                        return;
                    }
                }
                return;
            default:
                if (dfdVar.u0 && dfdVar.k0 != null) {
                    dfdVar.u0 = false;
                    dfdVar.t0 = true;
                    dfdVar.removeCallbacks(dfdVar.F1);
                    ((ucd) dfdVar.d.b).R();
                    dfdVar.getParent().requestDisallowInterceptTouchEvent(true);
                    dfdVar.performHapticFeedback(4);
                    qed j3 = dfdVar.j(dfdVar.k0);
                    if (j3 != null) {
                        j3.o();
                        j3.animate().scaleX(0.94f).scaleY(0.94f).setDuration(100L).start();
                    }
                    dfdVar.h0();
                    return;
                }
                return;
        }
    }
}
