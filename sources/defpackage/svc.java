package defpackage;
public final class svc implements Runnable {
    public final byte a;
    public final cwc b;

    public svc(cwc cwcVar, byte b) {
        this.a = b;
        this.b = cwcVar;
    }

    @Override
    public final void run() {
        qvc j;
        byte b = this.a;
        cwc cwcVar = this.b;
        switch (b) {
            case 0:
                cwcVar.t0 = false;
                cwcVar.h0 = null;
                cwcVar.h0();
                return;
            case 1:
                cwcVar.R();
                return;
            case 2:
                bwc bwcVar = cwcVar.h0;
                if (bwcVar != null && !cwcVar.n0) {
                    if (cwcVar.v0) {
                        cwcVar.o0 = true;
                        cwcVar.i0 = bwcVar;
                        cwcVar.C0 = Float.NaN;
                        cwcVar.F0 = Float.NaN;
                        cwcVar.D0 = 0.0f;
                        cwcVar.M0 = false;
                        cwcVar.E0 = bwcVar.i.b;
                        bwcVar.q.a(0.0f);
                        bwc bwcVar2 = cwcVar.h0;
                        awc awcVar = bwcVar2.l;
                        awcVar.d = 260.0f;
                        awcVar.e = 0.58f;
                        awcVar.b = 1.0f;
                        long j2 = cwcVar.O0 + 1;
                        cwcVar.O0 = j2;
                        bwcVar2.I = j2;
                        nm nmVar = bwcVar2.c;
                        nmVar.v0 = true;
                        nmVar.w0(false);
                        cwcVar.performHapticFeedback(0);
                        cwcVar.h0();
                        return;
                    } else if (cwcVar.q0 && (j = cwcVar.j(bwcVar)) != null) {
                        cwcVar.T(j);
                        return;
                    } else {
                        return;
                    }
                }
                return;
            default:
                if (cwcVar.r0 && cwcVar.h0 != null) {
                    cwcVar.r0 = false;
                    cwcVar.q0 = true;
                    cwcVar.removeCallbacks(cwcVar.C1);
                    ((re6) cwcVar.d.b).X();
                    cwcVar.getParent().requestDisallowInterceptTouchEvent(true);
                    cwcVar.performHapticFeedback(4);
                    qvc j3 = cwcVar.j(cwcVar.h0);
                    if (j3 != null) {
                        j3.o();
                        j3.animate().scaleX(0.94f).scaleY(0.94f).setDuration(100L).start();
                    }
                    cwcVar.h0();
                    return;
                }
                return;
        }
    }
}
