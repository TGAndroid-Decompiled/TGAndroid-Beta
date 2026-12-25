package defpackage;
public final class no0 implements lo0 {
    public final byte a;
    public final z6c b;

    public no0(z6c z6cVar, byte b) {
        this.a = b;
        this.b = z6cVar;
    }

    @Override
    public final int n(z6c z6cVar, boolean z) {
        float f;
        float f2;
        int i;
        float f3;
        int i2;
        byte b = this.a;
        z6c z6cVar2 = this.b;
        switch (b) {
            case 0:
                if (!che.d(yuc.w0, z6cVar2)) {
                    return mr2.p(d7c.u0(d7c.De, z6cVar), 255);
                }
                if (ml6.e(262144)) {
                    f = 0.85f;
                } else {
                    f = 0.76f;
                }
                return d7c.q1(f, d7c.u0(d7c.De, z6cVar));
            case 1:
                if (!che.d(yuc.w0, z6cVar2)) {
                    if (z) {
                        i = d7c.m8;
                    } else {
                        i = d7c.Ne;
                    }
                    return mr2.p(d7c.u0(i, z6cVar), 255);
                }
                if (ml6.e(262144)) {
                    f2 = 0.85f;
                } else {
                    f2 = 0.76f;
                }
                return d7c.q1(f2, d7c.u0(d7c.Ne, z6cVar));
            default:
                if (!che.d(yuc.w0, z6cVar2)) {
                    if (z) {
                        i2 = d7c.m8;
                    } else {
                        i2 = d7c.Ne;
                    }
                    return d7c.E(mr2.p(d7c.u0(i2, z6cVar), 255), z6cVar);
                }
                if (ml6.e(262144)) {
                    f3 = 0.85f;
                } else {
                    f3 = 0.76f;
                }
                return d7c.E(d7c.q1(f3, d7c.u0(d7c.Ne, z6cVar)), z6cVar);
        }
    }
}
