package defpackage;

import j$.time.LocalDate;
import j$.time.ZoneOffset;
public final class fe implements bv7, xb9, zb6, kv2 {
    public final byte a;
    public final int b;

    public fe(int i, byte b) {
        this.a = b;
        this.b = i;
    }

    @Override
    public final void accept(Object obj) {
        byte b = this.a;
        int i = this.b;
        ul8 ul8Var = (ul8) obj;
        switch (b) {
            case 6:
                ul8Var.e0(i);
                return;
            case 7:
                ul8Var.K(i);
                return;
            case 8:
                ul8Var.n0(i);
                return;
            default:
                ul8Var.I0(i);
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
                    return pf6.M0(2131748274, null);
                }
                LocalDate plusDays = LocalDate.now().plusDays(i);
                int year = plusDays.getYear();
                long epochMilli = plusDays.atStartOfDay().toInstant(ZoneOffset.UTC).toEpochMilli();
                if (year == i2) {
                    return pf6.D0().z0().format(epochMilli) + ", " + pf6.D0().v0().format(epochMilli);
                }
                return pf6.D0().x0().format(epochMilli);
        }
    }

    @Override
    public final void invoke(Object obj) {
        byte b = this.a;
        int i = this.b;
        hl8 hl8Var = (hl8) obj;
        switch (b) {
            case 3:
                hl8Var.g(i);
                return;
            default:
                hl8Var.f(i);
                return;
        }
    }

    @Override
    public final int run() {
        return this.b;
    }
}
