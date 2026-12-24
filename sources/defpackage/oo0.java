package defpackage;
public final class oo0 implements mo0 {
    public final byte a;
    public final h8c b;

    public oo0(h8c h8cVar, byte b) {
        this.a = b;
        this.b = h8cVar;
    }

    @Override
    public final int n(h8c h8cVar, boolean z) {
        float f;
        float f2;
        int i;
        float f3;
        int i2;
        byte b = this.a;
        h8c h8cVar2 = this.b;
        switch (b) {
            case 0:
                if (!fie.d(hwc.w0, h8cVar2)) {
                    return or2.p(l8c.u0(l8c.De, h8cVar), 255);
                }
                if (ol6.e(262144)) {
                    f = 0.85f;
                } else {
                    f = 0.76f;
                }
                return l8c.q1(f, l8c.u0(l8c.De, h8cVar));
            case 1:
                if (!fie.d(hwc.w0, h8cVar2)) {
                    if (z) {
                        i = l8c.m8;
                    } else {
                        i = l8c.Ne;
                    }
                    return or2.p(l8c.u0(i, h8cVar), 255);
                }
                if (ol6.e(262144)) {
                    f2 = 0.85f;
                } else {
                    f2 = 0.76f;
                }
                return l8c.q1(f2, l8c.u0(l8c.Ne, h8cVar));
            default:
                if (!fie.d(hwc.w0, h8cVar2)) {
                    if (z) {
                        i2 = l8c.m8;
                    } else {
                        i2 = l8c.Ne;
                    }
                    return l8c.E(or2.p(l8c.u0(i2, h8cVar), 255), h8cVar);
                }
                if (ol6.e(262144)) {
                    f3 = 0.85f;
                } else {
                    f3 = 0.76f;
                }
                return l8c.E(l8c.q1(f3, l8c.u0(l8c.Ne, h8cVar)), h8cVar);
        }
    }
}
