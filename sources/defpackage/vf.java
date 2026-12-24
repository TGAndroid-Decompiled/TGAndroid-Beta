package defpackage;

import j$.time.LocalDate;
import j$.time.ZoneOffset;
public final class vf implements d68, mo0, fo9, hl6, ny2 {
    public final byte a;
    public final int b;

    public vf(int i, byte b) {
        this.a = b;
        this.b = i;
    }

    @Override
    public final void accept(Object obj) {
        byte b = this.a;
        int i = this.b;
        px8 px8Var = (px8) obj;
        switch (b) {
            case 7:
                px8Var.e0(i);
                return;
            case 8:
                px8Var.K(i);
                return;
            case 9:
                px8Var.n0(i);
                return;
            default:
                px8Var.I0(i);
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
                    return xo6.M0(2131748167, null);
                }
                LocalDate plusDays = LocalDate.now().plusDays(i);
                int year = plusDays.getYear();
                long epochMilli = plusDays.atStartOfDay().toInstant(ZoneOffset.UTC).toEpochMilli();
                if (year == i2) {
                    return xo6.D0().z0().format(epochMilli) + ", " + xo6.D0().v0().format(epochMilli);
                }
                return xo6.D0().x0().format(epochMilli);
        }
    }

    @Override
    public final void invoke(Object obj) {
        byte b = this.a;
        int i = this.b;
        cx8 cx8Var = (cx8) obj;
        switch (b) {
            case 4:
                cx8Var.g(i);
                return;
            default:
                cx8Var.h(i);
                return;
        }
    }

    @Override
    public final int n(h8c h8cVar, boolean z) {
        float f;
        if (ol6.e(262144)) {
            f = 0.85f;
        } else {
            f = 0.8f;
        }
        return fie.n(f, l8c.u0(this.b, h8cVar), l8c.u0(l8c.X5, h8cVar));
    }

    @Override
    public final int run() {
        return this.b;
    }
}
