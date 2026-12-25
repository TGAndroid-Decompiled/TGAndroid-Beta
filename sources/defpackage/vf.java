package defpackage;

import j$.time.LocalDate;
import j$.time.ZoneOffset;
public final class vf implements p58, lo0, fn9, fl6, ly2 {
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
        pw8 pw8Var = (pw8) obj;
        switch (b) {
            case 7:
                pw8Var.e0(i);
                return;
            case 8:
                pw8Var.K(i);
                return;
            case 9:
                pw8Var.n0(i);
                return;
            default:
                pw8Var.I0(i);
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
                    return uo6.M0(2131748170, null);
                }
                LocalDate plusDays = LocalDate.now().plusDays(i);
                int year = plusDays.getYear();
                long epochMilli = plusDays.atStartOfDay().toInstant(ZoneOffset.UTC).toEpochMilli();
                if (year == i2) {
                    return uo6.D0().z0().format(epochMilli) + ", " + uo6.D0().v0().format(epochMilli);
                }
                return uo6.D0().x0().format(epochMilli);
        }
    }

    @Override
    public final void invoke(Object obj) {
        byte b = this.a;
        int i = this.b;
        cw8 cw8Var = (cw8) obj;
        switch (b) {
            case 4:
                cw8Var.g(i);
                return;
            default:
                cw8Var.h(i);
                return;
        }
    }

    @Override
    public final int n(z6c z6cVar, boolean z) {
        float f;
        if (ml6.e(262144)) {
            f = 0.85f;
        } else {
            f = 0.8f;
        }
        return che.n(f, d7c.u0(this.b, z6cVar), d7c.u0(d7c.X5, z6cVar));
    }

    @Override
    public final int run() {
        return this.b;
    }
}
