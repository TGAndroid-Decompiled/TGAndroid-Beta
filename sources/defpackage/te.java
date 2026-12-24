package defpackage;

import j$.time.LocalDate;
import j$.time.ZoneOffset;
public final class te implements qz7, um0, mh9, gf6, cw2 {
    public final byte a;
    public final int b;

    public te(int i, byte b) {
        this.a = b;
        this.b = i;
    }

    @Override
    public final void accept(Object obj) {
        byte b = this.a;
        int i = this.b;
        br8 br8Var = (br8) obj;
        switch (b) {
            case 7:
                br8Var.e0(i);
                return;
            case 8:
                br8Var.K(i);
                return;
            case 9:
                br8Var.n0(i);
                return;
            default:
                br8Var.I0(i);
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
                    return wi6.M0(2131748200, null);
                }
                LocalDate plusDays = LocalDate.now().plusDays(i);
                int year = plusDays.getYear();
                long epochMilli = plusDays.atStartOfDay().toInstant(ZoneOffset.UTC).toEpochMilli();
                if (year == i2) {
                    return wi6.D0().z0().format(epochMilli) + ", " + wi6.D0().v0().format(epochMilli);
                }
                return wi6.D0().x0().format(epochMilli);
        }
    }

    @Override
    public final void invoke(Object obj) {
        byte b = this.a;
        int i = this.b;
        oq8 oq8Var = (oq8) obj;
        switch (b) {
            case 4:
                oq8Var.g(i);
                return;
            default:
                oq8Var.f(i);
                return;
        }
    }

    @Override
    public final int m(k0c k0cVar, boolean z) {
        float f;
        if (nf6.e(262144)) {
            f = 0.85f;
        } else {
            f = 0.8f;
        }
        return v7e.n(f, p0c.u0(this.b, k0cVar), p0c.u0(p0c.X5, k0cVar));
    }

    @Override
    public final int run() {
        return this.b;
    }
}
