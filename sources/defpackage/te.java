package defpackage;

import j$.time.LocalDate;
import j$.time.ZoneOffset;
public final class te implements ky7, of9, re6, ew2 {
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
        ip8 ip8Var = (ip8) obj;
        switch (b) {
            case 6:
                ip8Var.e0(i);
                return;
            case 7:
                ip8Var.K(i);
                return;
            case 8:
                ip8Var.n0(i);
                return;
            default:
                ip8Var.I0(i);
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
                    return hi6.M0(2131748249, null);
                }
                LocalDate plusDays = LocalDate.now().plusDays(i);
                int year = plusDays.getYear();
                long epochMilli = plusDays.atStartOfDay().toInstant(ZoneOffset.UTC).toEpochMilli();
                if (year == i2) {
                    return hi6.D0().z0().format(epochMilli) + ", " + hi6.D0().v0().format(epochMilli);
                }
                return hi6.D0().x0().format(epochMilli);
        }
    }

    @Override
    public final void invoke(Object obj) {
        byte b = this.a;
        int i = this.b;
        vo8 vo8Var = (vo8) obj;
        switch (b) {
            case 3:
                vo8Var.g(i);
                return;
            default:
                vo8Var.e(i);
                return;
        }
    }

    @Override
    public final int run() {
        return this.b;
    }
}
