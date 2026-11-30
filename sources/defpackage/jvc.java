package defpackage;
public final class jvc implements Runnable {
    public final byte a;
    public final tvc b;

    public jvc(tvc tvcVar, byte b) {
        this.a = b;
        this.b = tvcVar;
    }

    @Override
    public final void run() {
        hvc j;
        byte b = this.a;
        tvc tvcVar = this.b;
        switch (b) {
            case 0:
                tvcVar.t0 = false;
                tvcVar.h0 = null;
                tvcVar.h0();
                return;
            case 1:
                tvcVar.R();
                return;
            case 2:
                svc svcVar = tvcVar.h0;
                if (svcVar != null && !tvcVar.n0) {
                    if (tvcVar.v0) {
                        tvcVar.o0 = true;
                        tvcVar.i0 = svcVar;
                        tvcVar.C0 = Float.NaN;
                        tvcVar.F0 = Float.NaN;
                        tvcVar.D0 = 0.0f;
                        tvcVar.M0 = false;
                        tvcVar.E0 = svcVar.i.b;
                        svcVar.q.a(0.0f);
                        svc svcVar2 = tvcVar.h0;
                        rvc rvcVar = svcVar2.l;
                        rvcVar.d = 260.0f;
                        rvcVar.e = 0.58f;
                        rvcVar.b = 1.0f;
                        long j2 = tvcVar.O0 + 1;
                        tvcVar.O0 = j2;
                        svcVar2.I = j2;
                        ml mlVar = svcVar2.c;
                        mlVar.v0 = true;
                        mlVar.w0(false);
                        tvcVar.performHapticFeedback(0);
                        tvcVar.h0();
                        return;
                    } else if (tvcVar.q0 && (j = tvcVar.j(svcVar)) != null) {
                        tvcVar.T(j);
                        return;
                    } else {
                        return;
                    }
                }
                return;
            default:
                if (tvcVar.r0 && tvcVar.h0 != null) {
                    tvcVar.r0 = false;
                    tvcVar.q0 = true;
                    tvcVar.removeCallbacks(tvcVar.C1);
                    ((wd6) tvcVar.d.b).X();
                    tvcVar.getParent().requestDisallowInterceptTouchEvent(true);
                    tvcVar.performHapticFeedback(4);
                    hvc j3 = tvcVar.j(tvcVar.h0);
                    if (j3 != null) {
                        j3.o();
                        j3.animate().scaleX(0.94f).scaleY(0.94f).setDuration(100L).start();
                    }
                    tvcVar.h0();
                    return;
                }
                return;
        }
    }
}
