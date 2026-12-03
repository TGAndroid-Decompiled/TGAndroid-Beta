package defpackage;
public final class tyc implements Runnable {
    public final byte a;
    public final dzc b;

    public tyc(dzc dzcVar, byte b) {
        this.a = b;
        this.b = dzcVar;
    }

    @Override
    public final void run() {
        ryc j;
        byte b = this.a;
        dzc dzcVar = this.b;
        switch (b) {
            case 0:
                dzcVar.t0 = false;
                dzcVar.h0 = null;
                dzcVar.h0();
                return;
            case 1:
                dzcVar.R();
                return;
            case 2:
                czc czcVar = dzcVar.h0;
                if (czcVar != null && !dzcVar.n0) {
                    if (dzcVar.v0) {
                        dzcVar.o0 = true;
                        dzcVar.i0 = czcVar;
                        dzcVar.C0 = Float.NaN;
                        dzcVar.F0 = Float.NaN;
                        dzcVar.D0 = 0.0f;
                        dzcVar.M0 = false;
                        dzcVar.E0 = czcVar.i.b;
                        czcVar.q.a(0.0f);
                        czc czcVar2 = dzcVar.h0;
                        bzc bzcVar = czcVar2.l;
                        bzcVar.d = 260.0f;
                        bzcVar.e = 0.58f;
                        bzcVar.b = 1.0f;
                        long j2 = dzcVar.O0 + 1;
                        dzcVar.O0 = j2;
                        czcVar2.I = j2;
                        ul ulVar = czcVar2.c;
                        ulVar.v0 = true;
                        ulVar.w0(false);
                        dzcVar.performHapticFeedback(0);
                        dzcVar.h0();
                        return;
                    } else if (dzcVar.q0 && (j = dzcVar.j(czcVar)) != null) {
                        dzcVar.T(j);
                        return;
                    } else {
                        return;
                    }
                }
                return;
            default:
                if (dzcVar.r0 && dzcVar.h0 != null) {
                    dzcVar.r0 = false;
                    dzcVar.q0 = true;
                    dzcVar.removeCallbacks(dzcVar.C1);
                    ((sg6) dzcVar.d.b).Z();
                    dzcVar.getParent().requestDisallowInterceptTouchEvent(true);
                    dzcVar.performHapticFeedback(4);
                    ryc j3 = dzcVar.j(dzcVar.h0);
                    if (j3 != null) {
                        j3.o();
                        j3.animate().scaleX(0.94f).scaleY(0.94f).setDuration(100L).start();
                    }
                    dzcVar.h0();
                    return;
                }
                return;
        }
    }
}
