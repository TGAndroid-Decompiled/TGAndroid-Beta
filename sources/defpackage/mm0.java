package defpackage;
public final class mm0 implements km0 {
    public final byte a;
    public final rtb b;

    public mm0(rtb rtbVar, byte b) {
        this.a = b;
        this.b = rtbVar;
    }

    @Override
    public final int l(rtb rtbVar, boolean z) {
        float f;
        float f2;
        int i;
        float f3;
        int i2;
        byte b = this.a;
        rtb rtbVar2 = this.b;
        switch (b) {
            case 0:
                if (!h0e.d(xgc.t0, rtbVar2)) {
                    return lo2.o(wtb.v0(wtb.Je, rtbVar), 255);
                }
                if (fc6.e(262144)) {
                    f = 0.85f;
                } else {
                    f = 0.76f;
                }
                return wtb.p1(f, wtb.v0(wtb.Je, rtbVar));
            case 1:
                if (!h0e.d(xgc.t0, rtbVar2)) {
                    if (z) {
                        i = wtb.s8;
                    } else {
                        i = wtb.Te;
                    }
                    return lo2.o(wtb.v0(i, rtbVar), 255);
                }
                if (fc6.e(262144)) {
                    f2 = 0.85f;
                } else {
                    f2 = 0.76f;
                }
                return wtb.p1(f2, wtb.v0(wtb.Te, rtbVar));
            default:
                if (!h0e.d(xgc.t0, rtbVar2)) {
                    if (z) {
                        i2 = wtb.s8;
                    } else {
                        i2 = wtb.Te;
                    }
                    return lo2.o(wtb.v0(i2, rtbVar), 255);
                }
                if (fc6.e(262144)) {
                    f3 = 0.85f;
                } else {
                    f3 = 0.76f;
                }
                return wtb.p1(f3, wtb.v0(wtb.Te, rtbVar));
        }
    }
}
