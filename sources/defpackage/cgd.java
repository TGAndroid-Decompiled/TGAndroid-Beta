package defpackage;
public final class cgd implements Runnable {
    public final byte a;
    public final mgd b;

    public cgd(mgd mgdVar, byte b) {
        this.a = b;
        this.b = mgdVar;
    }

    @Override
    public final void run() {
        agd j;
        byte b = this.a;
        mgd mgdVar = this.b;
        switch (b) {
            case 0:
                mgdVar.w0 = false;
                mgdVar.k0 = null;
                mgdVar.h0();
                return;
            case 1:
                mgdVar.R();
                return;
            case 2:
                lgd lgdVar = mgdVar.k0;
                if (lgdVar != null && !mgdVar.q0) {
                    if (mgdVar.y0) {
                        mgdVar.r0 = true;
                        mgdVar.l0 = lgdVar;
                        mgdVar.F0 = Float.NaN;
                        mgdVar.I0 = Float.NaN;
                        mgdVar.G0 = 0.0f;
                        mgdVar.P0 = false;
                        mgdVar.H0 = lgdVar.i.b;
                        lgdVar.q.a(0.0f);
                        lgd lgdVar2 = mgdVar.k0;
                        kgd kgdVar = lgdVar2.l;
                        kgdVar.d = 260.0f;
                        kgdVar.e = 0.58f;
                        kgdVar.b = 1.0f;
                        long j2 = mgdVar.R0 + 1;
                        mgdVar.R0 = j2;
                        lgdVar2.I = j2;
                        in inVar = lgdVar2.c;
                        inVar.y0 = true;
                        inVar.v0(false);
                        mgdVar.performHapticFeedback(0);
                        mgdVar.h0();
                        return;
                    } else if (mgdVar.t0 && (j = mgdVar.j(lgdVar)) != null) {
                        mgdVar.T(j);
                        return;
                    } else {
                        return;
                    }
                }
                return;
            default:
                if (mgdVar.u0 && mgdVar.k0 != null) {
                    mgdVar.u0 = false;
                    mgdVar.t0 = true;
                    mgdVar.removeCallbacks(mgdVar.F1);
                    ((cq6) mgdVar.d.b).R();
                    mgdVar.getParent().requestDisallowInterceptTouchEvent(true);
                    mgdVar.performHapticFeedback(4);
                    agd j3 = mgdVar.j(mgdVar.k0);
                    if (j3 != null) {
                        j3.o();
                        j3.animate().scaleX(0.94f).scaleY(0.94f).setDuration(100L).start();
                    }
                    mgdVar.h0();
                    return;
                }
                return;
        }
    }
}
