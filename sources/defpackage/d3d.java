package defpackage;
public final class d3d implements Runnable {
    public final byte a;
    public final n3d b;

    public d3d(n3d n3dVar, byte b) {
        this.a = b;
        this.b = n3dVar;
    }

    @Override
    public final void run() {
        b3d j;
        byte b = this.a;
        n3d n3dVar = this.b;
        switch (b) {
            case 0:
                n3dVar.t0 = false;
                n3dVar.h0 = null;
                n3dVar.h0();
                return;
            case 1:
                n3dVar.R();
                return;
            case 2:
                m3d m3dVar = n3dVar.h0;
                if (m3dVar != null && !n3dVar.n0) {
                    if (n3dVar.v0) {
                        n3dVar.o0 = true;
                        n3dVar.i0 = m3dVar;
                        n3dVar.C0 = Float.NaN;
                        n3dVar.F0 = Float.NaN;
                        n3dVar.D0 = 0.0f;
                        n3dVar.M0 = false;
                        n3dVar.E0 = m3dVar.i.b;
                        m3dVar.q.a(0.0f);
                        m3d m3dVar2 = n3dVar.h0;
                        l3d l3dVar = m3dVar2.l;
                        l3dVar.d = 260.0f;
                        l3dVar.e = 0.58f;
                        l3dVar.b = 1.0f;
                        long j2 = n3dVar.O0 + 1;
                        n3dVar.O0 = j2;
                        m3dVar2.I = j2;
                        hm hmVar = m3dVar2.c;
                        hmVar.v0 = true;
                        hmVar.w0(false);
                        n3dVar.performHapticFeedback(0);
                        n3dVar.h0();
                        return;
                    } else if (n3dVar.q0 && (j = n3dVar.j(m3dVar)) != null) {
                        n3dVar.T(j);
                        return;
                    } else {
                        return;
                    }
                }
                return;
            default:
                if (n3dVar.r0 && n3dVar.h0 != null) {
                    n3dVar.r0 = false;
                    n3dVar.q0 = true;
                    n3dVar.removeCallbacks(n3dVar.C1);
                    ((lj6) n3dVar.d.b).R();
                    n3dVar.getParent().requestDisallowInterceptTouchEvent(true);
                    n3dVar.performHapticFeedback(4);
                    b3d j3 = n3dVar.j(n3dVar.h0);
                    if (j3 != null) {
                        j3.o();
                        j3.animate().scaleX(0.94f).scaleY(0.94f).setDuration(100L).start();
                    }
                    n3dVar.h0();
                    return;
                }
                return;
        }
    }
}
