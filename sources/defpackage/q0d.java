package defpackage;
public final class q0d implements Runnable {
    public final byte a;
    public final a1d b;

    public q0d(a1d a1dVar, byte b) {
        this.a = b;
        this.b = a1dVar;
    }

    @Override
    public final void run() {
        o0d j;
        byte b = this.a;
        a1d a1dVar = this.b;
        switch (b) {
            case 0:
                a1dVar.t0 = false;
                a1dVar.h0 = null;
                a1dVar.h0();
                return;
            case 1:
                a1dVar.R();
                return;
            case 2:
                z0d z0dVar = a1dVar.h0;
                if (z0dVar != null && !a1dVar.n0) {
                    if (a1dVar.v0) {
                        a1dVar.o0 = true;
                        a1dVar.i0 = z0dVar;
                        a1dVar.C0 = Float.NaN;
                        a1dVar.F0 = Float.NaN;
                        a1dVar.D0 = 0.0f;
                        a1dVar.M0 = false;
                        a1dVar.E0 = z0dVar.i.b;
                        z0dVar.q.a(0.0f);
                        z0d z0dVar2 = a1dVar.h0;
                        y0d y0dVar = z0dVar2.l;
                        y0dVar.d = 260.0f;
                        y0dVar.e = 0.58f;
                        y0dVar.b = 1.0f;
                        long j2 = a1dVar.O0 + 1;
                        a1dVar.O0 = j2;
                        z0dVar2.I = j2;
                        am amVar = z0dVar2.c;
                        amVar.v0 = true;
                        amVar.w0(false);
                        a1dVar.performHapticFeedback(0);
                        a1dVar.h0();
                        return;
                    } else if (a1dVar.q0 && (j = a1dVar.j(z0dVar)) != null) {
                        a1dVar.T(j);
                        return;
                    } else {
                        return;
                    }
                }
                return;
            default:
                if (a1dVar.r0 && a1dVar.h0 != null) {
                    a1dVar.r0 = false;
                    a1dVar.q0 = true;
                    a1dVar.removeCallbacks(a1dVar.C1);
                    ((jh6) a1dVar.d.b).R();
                    a1dVar.getParent().requestDisallowInterceptTouchEvent(true);
                    a1dVar.performHapticFeedback(4);
                    o0d j3 = a1dVar.j(a1dVar.h0);
                    if (j3 != null) {
                        j3.o();
                        j3.animate().scaleX(0.94f).scaleY(0.94f).setDuration(100L).start();
                    }
                    a1dVar.h0();
                    return;
                }
                return;
        }
    }
}
