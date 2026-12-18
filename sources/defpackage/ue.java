package defpackage;

import j$.time.LocalDate;
import j$.time.ZoneOffset;
public final class ue implements o48, mm9, yj6, kx2 {
    public final byte a;
    public final int b;

    public ue(int i, byte b) {
        this.a = b;
        this.b = i;
    }

    @Override
    public final void accept(Object obj) {
        byte b = this.a;
        int i = this.b;
        cw8 cw8Var = (cw8) obj;
        switch (b) {
            case 6:
                cw8Var.e0(i);
                return;
            case 7:
                cw8Var.K(i);
                return;
            case 8:
                cw8Var.n0(i);
                return;
            default:
                cw8Var.I0(i);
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
                    return on6.M0(2131748213, null);
                }
                LocalDate plusDays = LocalDate.now().plusDays(i);
                int year = plusDays.getYear();
                long epochMilli = plusDays.atStartOfDay().toInstant(ZoneOffset.UTC).toEpochMilli();
                if (year == i2) {
                    return on6.D0().z0().format(epochMilli) + ", " + on6.D0().v0().format(epochMilli);
                }
                return on6.D0().x0().format(epochMilli);
        }
    }

    @Override
    public final void invoke(Object obj) {
        byte b = this.a;
        int i = this.b;
        pv8 pv8Var = (pv8) obj;
        switch (b) {
            case 3:
                pv8Var.g(i);
                return;
            default:
                pv8Var.h(i);
                return;
        }
    }

    @Override
    public final int run() {
        return this.b;
    }
}
