package defpackage;

import j$.time.LocalDate;
import j$.time.ZoneOffset;
public final class te implements hy7, lf9, pe6, ew2 {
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
        fp8 fp8Var = (fp8) obj;
        switch (b) {
            case 6:
                fp8Var.e0(i);
                return;
            case 7:
                fp8Var.K(i);
                return;
            case 8:
                fp8Var.n0(i);
                return;
            default:
                fp8Var.I0(i);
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
                    return fi6.M0(2131748249, null);
                }
                LocalDate plusDays = LocalDate.now().plusDays(i);
                int year = plusDays.getYear();
                long epochMilli = plusDays.atStartOfDay().toInstant(ZoneOffset.UTC).toEpochMilli();
                if (year == i2) {
                    return fi6.D0().z0().format(epochMilli) + ", " + fi6.D0().v0().format(epochMilli);
                }
                return fi6.D0().x0().format(epochMilli);
        }
    }

    @Override
    public final void invoke(Object obj) {
        byte b = this.a;
        int i = this.b;
        so8 so8Var = (so8) obj;
        switch (b) {
            case 3:
                so8Var.g(i);
                return;
            default:
                so8Var.e(i);
                return;
        }
    }

    @Override
    public final int run() {
        return this.b;
    }
}
