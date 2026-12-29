package defpackage;
public final class qtf implements Runnable {
    public final byte a;
    public final auf b;

    public qtf(auf aufVar, byte b) {
        this.a = b;
        this.b = aufVar;
    }

    @Override
    public final void run() {
        otf j;
        byte b = this.a;
        auf aufVar = this.b;
        switch (b) {
            case 0:
                aufVar.w0 = false;
                aufVar.k0 = null;
                aufVar.h0();
                return;
            case 1:
                aufVar.R();
                return;
            case 2:
                ztf ztfVar = aufVar.k0;
                if (ztfVar != null && !aufVar.q0) {
                    if (aufVar.y0) {
                        aufVar.r0 = true;
                        aufVar.l0 = ztfVar;
                        aufVar.F0 = Float.NaN;
                        aufVar.I0 = Float.NaN;
                        aufVar.G0 = 0.0f;
                        aufVar.P0 = false;
                        aufVar.H0 = ztfVar.i.b;
                        ztfVar.q.a(0.0f);
                        ztf ztfVar2 = aufVar.k0;
                        ytf ytfVar = ztfVar2.l;
                        ytfVar.d = 260.0f;
                        ytfVar.e = 0.58f;
                        ytfVar.b = 1.0f;
                        long j2 = aufVar.R0 + 1;
                        aufVar.R0 = j2;
                        ztfVar2.I = j2;
                        tm tmVar = ztfVar2.c;
                        tmVar.y0 = true;
                        tmVar.u0(false);
                        aufVar.performHapticFeedback(0);
                        aufVar.h0();
                        return;
                    } else if (aufVar.t0 && (j = aufVar.j(ztfVar)) != null) {
                        aufVar.T(j);
                        return;
                    } else {
                        return;
                    }
                }
                return;
            default:
                if (aufVar.u0 && aufVar.k0 != null) {
                    aufVar.u0 = false;
                    aufVar.t0 = true;
                    aufVar.removeCallbacks(aufVar.F1);
                    ((srf) aufVar.d.b).Q();
                    aufVar.getParent().requestDisallowInterceptTouchEvent(true);
                    aufVar.performHapticFeedback(4);
                    otf j3 = aufVar.j(aufVar.k0);
                    if (j3 != null) {
                        j3.o();
                        j3.animate().scaleX(0.94f).scaleY(0.94f).setDuration(100L).start();
                    }
                    aufVar.h0();
                    return;
                }
                return;
        }
    }
}
