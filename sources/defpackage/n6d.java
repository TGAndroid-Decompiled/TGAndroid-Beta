package defpackage;
public final class n6d implements Runnable {
    public final byte a;
    public final x6d b;

    public n6d(x6d x6dVar, byte b) {
        this.a = b;
        this.b = x6dVar;
    }

    @Override
    public final void run() {
        l6d j;
        byte b = this.a;
        x6d x6dVar = this.b;
        switch (b) {
            case 0:
                x6dVar.t0 = false;
                x6dVar.h0 = null;
                x6dVar.h0();
                return;
            case 1:
                x6dVar.R();
                return;
            case 2:
                w6d w6dVar = x6dVar.h0;
                if (w6dVar != null && !x6dVar.n0) {
                    if (x6dVar.v0) {
                        x6dVar.o0 = true;
                        x6dVar.i0 = w6dVar;
                        x6dVar.C0 = Float.NaN;
                        x6dVar.F0 = Float.NaN;
                        x6dVar.D0 = 0.0f;
                        x6dVar.M0 = false;
                        x6dVar.E0 = w6dVar.i.b;
                        w6dVar.q.a(0.0f);
                        w6d w6dVar2 = x6dVar.h0;
                        v6d v6dVar = w6dVar2.l;
                        v6dVar.d = 260.0f;
                        v6dVar.e = 0.58f;
                        v6dVar.b = 1.0f;
                        long j2 = x6dVar.O0 + 1;
                        x6dVar.O0 = j2;
                        w6dVar2.I = j2;
                        hm hmVar = w6dVar2.c;
                        hmVar.v0 = true;
                        hmVar.u0(false);
                        x6dVar.performHapticFeedback(0);
                        x6dVar.h0();
                        return;
                    } else if (x6dVar.q0 && (j = x6dVar.j(w6dVar)) != null) {
                        x6dVar.T(j);
                        return;
                    } else {
                        return;
                    }
                }
                return;
            default:
                if (x6dVar.r0 && x6dVar.h0 != null) {
                    x6dVar.r0 = false;
                    x6dVar.q0 = true;
                    x6dVar.removeCallbacks(x6dVar.C1);
                    ((ak6) x6dVar.d.b).R();
                    x6dVar.getParent().requestDisallowInterceptTouchEvent(true);
                    x6dVar.performHapticFeedback(4);
                    l6d j3 = x6dVar.j(x6dVar.h0);
                    if (j3 != null) {
                        j3.o();
                        j3.animate().scaleX(0.94f).scaleY(0.94f).setDuration(100L).start();
                    }
                    x6dVar.h0();
                    return;
                }
                return;
        }
    }
}
