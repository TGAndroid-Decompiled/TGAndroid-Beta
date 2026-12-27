package defpackage;

import android.os.Handler;
public final class p4a implements Runnable {
    public final byte a;
    public final w4a b;
    public final y4a c;

    public p4a(w4a w4aVar, y4a y4aVar, byte b) {
        this.a = b;
        this.b = w4aVar;
        this.c = y4aVar;
    }

    @Override
    public final void run() {
        m5a m5aVar;
        switch (this.a) {
            case 0:
                w4a w4aVar = this.b;
                y4a y4aVar = this.c;
                w4aVar.getClass();
                p4a p4aVar = new p4a(w4aVar, y4aVar, (byte) 3);
                Handler handler = w4aVar.n;
                if (handler != null) {
                    handler.post(p4aVar);
                    return;
                }
                return;
            case 1:
                w4a w4aVar2 = this.b;
                y4a y4aVar2 = this.c;
                w4aVar2.getClass();
                p4a p4aVar2 = new p4a(w4aVar2, y4aVar2, (byte) 2);
                Handler handler2 = w4aVar2.n;
                if (handler2 != null) {
                    handler2.post(p4aVar2);
                    return;
                }
                return;
            case 2:
                w4a w4aVar3 = this.b;
                y4a y4aVar3 = this.c;
                if (w4aVar3.V && !w4aVar3.Z && w4aVar3.w == y4aVar3) {
                    w4aVar3.f();
                    if (w4aVar3.i0 == 0) {
                        w4aVar3.i0 = y4aVar3.f;
                    }
                    z4a z4aVar = w4aVar3.j;
                    z4aVar.b("common A/V start completed: segmentElapsedMs=" + w4a.y(w4aVar3.G0));
                    y6a y6aVar = (y6a) w4aVar3.k.b;
                    y6aVar.i.post(new i6a(y6aVar, (byte) 2));
                    return;
                }
                return;
            default:
                w4a w4aVar4 = this.b;
                y4a y4aVar4 = this.c;
                if (w4aVar4.V && !w4aVar4.Z && w4aVar4.w == y4aVar4 && w4aVar4.z != null && (m5aVar = w4aVar4.v) != null) {
                    try {
                        long j = y4aVar4.G;
                        if (j > 0) {
                            m5aVar.z = j;
                            m5aVar.t0 = -1L;
                            m5aVar.u0 = 0L;
                            m5aVar.v0 = -1L;
                            m5aVar.A = Long.MAX_VALUE;
                            m5aVar.Y0 = true;
                            z4a z4aVar2 = w4aVar4.j;
                            z4aVar2.b("common A/V start armed; waiting for next camera frame: segmentElapsedMs=" + w4a.y(w4aVar4.G0));
                            return;
                        }
                        throw new IllegalArgumentException("Invalid recording time origin");
                    } catch (RuntimeException e) {
                        w4aVar4.f();
                        w4aVar4.R(e);
                        return;
                    }
                }
                return;
        }
    }
}
