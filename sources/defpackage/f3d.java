package defpackage;
public final class f3d implements Runnable {
    public final byte a;
    public final p3d b;

    public f3d(p3d p3dVar, byte b) {
        this.a = b;
        this.b = p3dVar;
    }

    @Override
    public final void run() {
        d3d j;
        byte b = this.a;
        p3d p3dVar = this.b;
        switch (b) {
            case 0:
                p3dVar.t0 = false;
                p3dVar.h0 = null;
                p3dVar.h0();
                return;
            case 1:
                p3dVar.R();
                return;
            case 2:
                o3d o3dVar = p3dVar.h0;
                if (o3dVar != null && !p3dVar.n0) {
                    if (p3dVar.v0) {
                        p3dVar.o0 = true;
                        p3dVar.i0 = o3dVar;
                        p3dVar.C0 = Float.NaN;
                        p3dVar.F0 = Float.NaN;
                        p3dVar.D0 = 0.0f;
                        p3dVar.M0 = false;
                        p3dVar.E0 = o3dVar.i.b;
                        o3dVar.q.a(0.0f);
                        o3d o3dVar2 = p3dVar.h0;
                        n3d n3dVar = o3dVar2.l;
                        n3dVar.d = 260.0f;
                        n3dVar.e = 0.58f;
                        n3dVar.b = 1.0f;
                        long j2 = p3dVar.O0 + 1;
                        p3dVar.O0 = j2;
                        o3dVar2.I = j2;
                        hm hmVar = o3dVar2.c;
                        hmVar.v0 = true;
                        hmVar.w0(false);
                        p3dVar.performHapticFeedback(0);
                        p3dVar.h0();
                        return;
                    } else if (p3dVar.q0 && (j = p3dVar.j(o3dVar)) != null) {
                        p3dVar.T(j);
                        return;
                    } else {
                        return;
                    }
                }
                return;
            default:
                if (p3dVar.r0 && p3dVar.h0 != null) {
                    p3dVar.r0 = false;
                    p3dVar.q0 = true;
                    p3dVar.removeCallbacks(p3dVar.C1);
                    ((mj6) p3dVar.d.b).R();
                    p3dVar.getParent().requestDisallowInterceptTouchEvent(true);
                    p3dVar.performHapticFeedback(4);
                    d3d j3 = p3dVar.j(p3dVar.h0);
                    if (j3 != null) {
                        j3.o();
                        j3.animate().scaleX(0.94f).scaleY(0.94f).setDuration(100L).start();
                    }
                    p3dVar.h0();
                    return;
                }
                return;
        }
    }
}
