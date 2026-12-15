package defpackage;

import j$.time.LocalDate;
import j$.time.ZoneOffset;
public final class te implements ly7, pf9, se6, ew2 {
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
        jp8 jp8Var = (jp8) obj;
        switch (b) {
            case 6:
                jp8Var.e0(i);
                return;
            case 7:
                jp8Var.K(i);
                return;
            case 8:
                jp8Var.n0(i);
                return;
            default:
                jp8Var.I0(i);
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
                    return ii6.M0(2131748249, null);
                }
                LocalDate plusDays = LocalDate.now().plusDays(i);
                int year = plusDays.getYear();
                long epochMilli = plusDays.atStartOfDay().toInstant(ZoneOffset.UTC).toEpochMilli();
                if (year == i2) {
                    return ii6.D0().z0().format(epochMilli) + ", " + ii6.D0().v0().format(epochMilli);
                }
                return ii6.D0().x0().format(epochMilli);
        }
    }

    @Override
    public final void invoke(Object obj) {
        byte b = this.a;
        int i = this.b;
        wo8 wo8Var = (wo8) obj;
        switch (b) {
            case 3:
                wo8Var.g(i);
                return;
            default:
                wo8Var.e(i);
                return;
        }
    }

    @Override
    public final int run() {
        return this.b;
    }
}
