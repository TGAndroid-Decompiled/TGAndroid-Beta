package defpackage;
public final class a1d implements Runnable {
    public final byte a;
    public final k1d b;

    public a1d(k1d k1dVar, byte b) {
        this.a = b;
        this.b = k1dVar;
    }

    @Override
    public final void run() {
        y0d j;
        byte b = this.a;
        k1d k1dVar = this.b;
        switch (b) {
            case 0:
                k1dVar.t0 = false;
                k1dVar.h0 = null;
                k1dVar.h0();
                return;
            case 1:
                k1dVar.R();
                return;
            case 2:
                j1d j1dVar = k1dVar.h0;
                if (j1dVar != null && !k1dVar.n0) {
                    if (k1dVar.v0) {
                        k1dVar.o0 = true;
                        k1dVar.i0 = j1dVar;
                        k1dVar.C0 = Float.NaN;
                        k1dVar.F0 = Float.NaN;
                        k1dVar.D0 = 0.0f;
                        k1dVar.M0 = false;
                        k1dVar.E0 = j1dVar.i.b;
                        j1dVar.q.a(0.0f);
                        j1d j1dVar2 = k1dVar.h0;
                        i1d i1dVar = j1dVar2.l;
                        i1dVar.d = 260.0f;
                        i1dVar.e = 0.58f;
                        i1dVar.b = 1.0f;
                        long j2 = k1dVar.O0 + 1;
                        k1dVar.O0 = j2;
                        j1dVar2.I = j2;
                        gm gmVar = j1dVar2.c;
                        gmVar.v0 = true;
                        gmVar.w0(false);
                        k1dVar.performHapticFeedback(0);
                        k1dVar.h0();
                        return;
                    } else if (k1dVar.q0 && (j = k1dVar.j(j1dVar)) != null) {
                        k1dVar.T(j);
                        return;
                    } else {
                        return;
                    }
                }
                return;
            default:
                if (k1dVar.r0 && k1dVar.h0 != null) {
                    k1dVar.r0 = false;
                    k1dVar.q0 = true;
                    k1dVar.removeCallbacks(k1dVar.C1);
                    ((ni6) k1dVar.d.b).R();
                    k1dVar.getParent().requestDisallowInterceptTouchEvent(true);
                    k1dVar.performHapticFeedback(4);
                    y0d j3 = k1dVar.j(k1dVar.h0);
                    if (j3 != null) {
                        j3.o();
                        j3.animate().scaleX(0.94f).scaleY(0.94f).setDuration(100L).start();
                    }
                    k1dVar.h0();
                    return;
                }
                return;
        }
    }
}
