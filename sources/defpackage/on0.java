package defpackage;
public final class on0 implements mn0 {
    public final byte a;
    public final f6c b;

    public on0(f6c f6cVar, byte b) {
        this.a = b;
        this.b = f6cVar;
    }

    @Override
    public final int o(f6c f6cVar, boolean z) {
        float f;
        float f2;
        int i;
        float f3;
        int i2;
        byte b = this.a;
        f6c f6cVar2 = this.b;
        switch (b) {
            case 0:
                if (!pfe.d(ztc.w0, f6cVar2)) {
                    return lq2.o(j6c.u0(j6c.De, f6cVar), 255);
                }
                if (fk6.e(262144)) {
                    f = 0.85f;
                } else {
                    f = 0.76f;
                }
                return j6c.p1(f, j6c.u0(j6c.De, f6cVar));
            case 1:
                if (!pfe.d(ztc.w0, f6cVar2)) {
                    if (z) {
                        i = j6c.m8;
                    } else {
                        i = j6c.Ne;
                    }
                    return lq2.o(j6c.u0(i, f6cVar), 255);
                }
                if (fk6.e(262144)) {
                    f2 = 0.85f;
                } else {
                    f2 = 0.76f;
                }
                return j6c.p1(f2, j6c.u0(j6c.Ne, f6cVar));
            default:
                if (!pfe.d(ztc.w0, f6cVar2)) {
                    if (z) {
                        i2 = j6c.m8;
                    } else {
                        i2 = j6c.Ne;
                    }
                    return lq2.o(j6c.u0(i2, f6cVar), 255);
                }
                if (fk6.e(262144)) {
                    f3 = 0.85f;
                } else {
                    f3 = 0.76f;
                }
                return j6c.p1(f3, j6c.u0(j6c.Ne, f6cVar));
        }
    }
}
