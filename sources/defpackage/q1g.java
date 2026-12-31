package defpackage;
public final class q1g implements Runnable {
    public final byte a;
    public final y1g b;

    public q1g(y1g y1gVar, byte b) {
        this.a = b;
        this.b = y1gVar;
    }

    @Override
    public final void run() {
        o1g j;
        byte b = this.a;
        y1g y1gVar = this.b;
        switch (b) {
            case 0:
                y1gVar.w0 = false;
                y1gVar.k0 = null;
                y1gVar.h0();
                return;
            case 1:
                y1gVar.R();
                return;
            case 2:
                x1g x1gVar = y1gVar.k0;
                if (x1gVar != null && !y1gVar.q0) {
                    if (y1gVar.y0) {
                        y1gVar.r0 = true;
                        y1gVar.l0 = x1gVar;
                        y1gVar.F0 = Float.NaN;
                        y1gVar.I0 = Float.NaN;
                        y1gVar.G0 = 0.0f;
                        y1gVar.P0 = false;
                        y1gVar.H0 = x1gVar.i.b;
                        x1gVar.q.a(0.0f);
                        x1g x1gVar2 = y1gVar.k0;
                        w1g w1gVar = x1gVar2.l;
                        w1gVar.d = 260.0f;
                        w1gVar.e = 0.58f;
                        w1gVar.b = 1.0f;
                        long j2 = y1gVar.R0 + 1;
                        y1gVar.R0 = j2;
                        x1gVar2.I = j2;
                        vm vmVar = x1gVar2.c;
                        vmVar.y0 = true;
                        vmVar.u0(false);
                        y1gVar.performHapticFeedback(0);
                        y1gVar.h0();
                        return;
                    } else if (y1gVar.t0 && (j = y1gVar.j(x1gVar)) != null) {
                        y1gVar.T(j);
                        return;
                    } else {
                        return;
                    }
                }
                return;
            default:
                if (y1gVar.u0 && y1gVar.k0 != null) {
                    y1gVar.u0 = false;
                    y1gVar.t0 = true;
                    y1gVar.removeCallbacks(y1gVar.F1);
                    ((szf) y1gVar.d.b).R();
                    y1gVar.getParent().requestDisallowInterceptTouchEvent(true);
                    y1gVar.performHapticFeedback(4);
                    o1g j3 = y1gVar.j(y1gVar.k0);
                    if (j3 != null) {
                        j3.o();
                        j3.animate().scaleX(0.94f).scaleY(0.94f).setDuration(100L).start();
                    }
                    y1gVar.h0();
                    return;
                }
                return;
        }
    }
}
