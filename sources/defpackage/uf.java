package defpackage;

import j$.time.LocalDate;
import j$.time.ZoneOffset;
public final class uf implements y58, io0, zn9, bl6, fy2 {
    public final byte a;
    public final int b;

    public uf(int i, byte b) {
        this.a = b;
        this.b = i;
    }

    @Override
    public final void accept(Object obj) {
        byte b = this.a;
        int i = this.b;
        kx8 kx8Var = (kx8) obj;
        switch (b) {
            case 7:
                kx8Var.e0(i);
                return;
            case 8:
                kx8Var.K(i);
                return;
            case 9:
                kx8Var.n0(i);
                return;
            default:
                kx8Var.I0(i);
                return;
        }
    }

    @Override
    public final String c(int i) {
        byte b = this.a;
        int i2 = this.b;
        switch (b) {
            case 0:
                if (i == i2) {
                    return "—";
                }
                return String.format("%02d", Integer.valueOf(i));
            default:
                if (i == 0) {
                    return qo6.M0(2131748170, null);
                }
                LocalDate plusDays = LocalDate.now().plusDays(i);
                int year = plusDays.getYear();
                long epochMilli = plusDays.atStartOfDay().toInstant(ZoneOffset.UTC).toEpochMilli();
                if (year == i2) {
                    return qo6.D0().z0().format(epochMilli) + ", " + qo6.D0().v0().format(epochMilli);
                }
                return qo6.D0().x0().format(epochMilli);
        }
    }

    @Override
    public final int f(krd krdVar, boolean z) {
        float f;
        if (il6.e(262144)) {
            f = 0.85f;
        } else {
            f = 0.8f;
        }
        return r1g.n(f, ord.u0(this.b, krdVar), ord.u0(ord.X5, krdVar));
    }

    @Override
    public final void invoke(Object obj) {
        byte b = this.a;
        int i = this.b;
        xw8 xw8Var = (xw8) obj;
        switch (b) {
            case 4:
                xw8Var.g(i);
                return;
            default:
                xw8Var.h(i);
                return;
        }
    }

    @Override
    public final int run() {
        return this.b;
    }
}
