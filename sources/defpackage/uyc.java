package defpackage;
public final class uyc implements Runnable {
    public final byte a;
    public final ezc b;

    public uyc(ezc ezcVar, byte b) {
        this.a = b;
        this.b = ezcVar;
    }

    @Override
    public final void run() {
        syc j;
        byte b = this.a;
        ezc ezcVar = this.b;
        switch (b) {
            case 0:
                ezcVar.t0 = false;
                ezcVar.h0 = null;
                ezcVar.h0();
                return;
            case 1:
                ezcVar.R();
                return;
            case 2:
                dzc dzcVar = ezcVar.h0;
                if (dzcVar != null && !ezcVar.n0) {
                    if (ezcVar.v0) {
                        ezcVar.o0 = true;
                        ezcVar.i0 = dzcVar;
                        ezcVar.C0 = Float.NaN;
                        ezcVar.F0 = Float.NaN;
                        ezcVar.D0 = 0.0f;
                        ezcVar.M0 = false;
                        ezcVar.E0 = dzcVar.i.b;
                        dzcVar.q.a(0.0f);
                        dzc dzcVar2 = ezcVar.h0;
                        czc czcVar = dzcVar2.l;
                        czcVar.d = 260.0f;
                        czcVar.e = 0.58f;
                        czcVar.b = 1.0f;
                        long j2 = ezcVar.O0 + 1;
                        ezcVar.O0 = j2;
                        dzcVar2.I = j2;
                        vl vlVar = dzcVar2.c;
                        vlVar.v0 = true;
                        vlVar.w0(false);
                        ezcVar.performHapticFeedback(0);
                        ezcVar.h0();
                        return;
                    } else if (ezcVar.q0 && (j = ezcVar.j(dzcVar)) != null) {
                        ezcVar.T(j);
                        return;
                    } else {
                        return;
                    }
                }
                return;
            default:
                if (ezcVar.r0 && ezcVar.h0 != null) {
                    ezcVar.r0 = false;
                    ezcVar.q0 = true;
                    ezcVar.removeCallbacks(ezcVar.C1);
                    ((ug6) ezcVar.d.b).Z();
                    ezcVar.getParent().requestDisallowInterceptTouchEvent(true);
                    ezcVar.performHapticFeedback(4);
                    syc j3 = ezcVar.j(ezcVar.h0);
                    if (j3 != null) {
                        j3.o();
                        j3.animate().scaleX(0.94f).scaleY(0.94f).setDuration(100L).start();
                    }
                    ezcVar.h0();
                    return;
                }
                return;
        }
    }
}
