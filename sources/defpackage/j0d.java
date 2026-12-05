package defpackage;
public final class j0d implements Runnable {
    public final byte a;
    public final t0d b;

    public j0d(t0d t0dVar, byte b) {
        this.a = b;
        this.b = t0dVar;
    }

    @Override
    public final void run() {
        h0d j;
        byte b = this.a;
        t0d t0dVar = this.b;
        switch (b) {
            case 0:
                t0dVar.t0 = false;
                t0dVar.h0 = null;
                t0dVar.h0();
                return;
            case 1:
                t0dVar.R();
                return;
            case 2:
                s0d s0dVar = t0dVar.h0;
                if (s0dVar != null && !t0dVar.n0) {
                    if (t0dVar.v0) {
                        t0dVar.o0 = true;
                        t0dVar.i0 = s0dVar;
                        t0dVar.C0 = Float.NaN;
                        t0dVar.F0 = Float.NaN;
                        t0dVar.D0 = 0.0f;
                        t0dVar.M0 = false;
                        t0dVar.E0 = s0dVar.i.b;
                        s0dVar.q.a(0.0f);
                        s0d s0dVar2 = t0dVar.h0;
                        r0d r0dVar = s0dVar2.l;
                        r0dVar.d = 260.0f;
                        r0dVar.e = 0.58f;
                        r0dVar.b = 1.0f;
                        long j2 = t0dVar.O0 + 1;
                        t0dVar.O0 = j2;
                        s0dVar2.I = j2;
                        vl vlVar = s0dVar2.c;
                        vlVar.v0 = true;
                        vlVar.w0(false);
                        t0dVar.performHapticFeedback(0);
                        t0dVar.h0();
                        return;
                    } else if (t0dVar.q0 && (j = t0dVar.j(s0dVar)) != null) {
                        t0dVar.T(j);
                        return;
                    } else {
                        return;
                    }
                }
                return;
            default:
                if (t0dVar.r0 && t0dVar.h0 != null) {
                    t0dVar.r0 = false;
                    t0dVar.q0 = true;
                    t0dVar.removeCallbacks(t0dVar.C1);
                    ((eh6) t0dVar.d.b).Z();
                    t0dVar.getParent().requestDisallowInterceptTouchEvent(true);
                    t0dVar.performHapticFeedback(4);
                    h0d j3 = t0dVar.j(t0dVar.h0);
                    if (j3 != null) {
                        j3.o();
                        j3.animate().scaleX(0.94f).scaleY(0.94f).setDuration(100L).start();
                    }
                    t0dVar.h0();
                    return;
                }
                return;
        }
    }
}
