package defpackage;
public final class uxc implements Runnable {
    public final byte a;
    public final eyc b;

    public uxc(eyc eycVar, byte b) {
        this.a = b;
        this.b = eycVar;
    }

    @Override
    public final void run() {
        sxc j;
        byte b = this.a;
        eyc eycVar = this.b;
        switch (b) {
            case 0:
                eycVar.t0 = false;
                eycVar.h0 = null;
                eycVar.h0();
                return;
            case 1:
                eycVar.R();
                return;
            case 2:
                dyc dycVar = eycVar.h0;
                if (dycVar != null && !eycVar.n0) {
                    if (eycVar.v0) {
                        eycVar.o0 = true;
                        eycVar.i0 = dycVar;
                        eycVar.C0 = Float.NaN;
                        eycVar.F0 = Float.NaN;
                        eycVar.D0 = 0.0f;
                        eycVar.M0 = false;
                        eycVar.E0 = dycVar.i.b;
                        dycVar.q.a(0.0f);
                        dyc dycVar2 = eycVar.h0;
                        cyc cycVar = dycVar2.l;
                        cycVar.d = 260.0f;
                        cycVar.e = 0.58f;
                        cycVar.b = 1.0f;
                        long j2 = eycVar.O0 + 1;
                        eycVar.O0 = j2;
                        dycVar2.I = j2;
                        ml mlVar = dycVar2.c;
                        mlVar.v0 = true;
                        mlVar.w0(false);
                        eycVar.performHapticFeedback(0);
                        eycVar.h0();
                        return;
                    } else if (eycVar.q0 && (j = eycVar.j(dycVar)) != null) {
                        eycVar.T(j);
                        return;
                    } else {
                        return;
                    }
                }
                return;
            default:
                if (eycVar.r0 && eycVar.h0 != null) {
                    eycVar.r0 = false;
                    eycVar.q0 = true;
                    eycVar.removeCallbacks(eycVar.C1);
                    ((yf6) eycVar.d.b).X();
                    eycVar.getParent().requestDisallowInterceptTouchEvent(true);
                    eycVar.performHapticFeedback(4);
                    sxc j3 = eycVar.j(eycVar.h0);
                    if (j3 != null) {
                        j3.o();
                        j3.animate().scaleX(0.94f).scaleY(0.94f).setDuration(100L).start();
                    }
                    eycVar.h0();
                    return;
                }
                return;
        }
    }
}
