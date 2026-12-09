package defpackage;

import j$.time.LocalDate;
import j$.time.ZoneOffset;
public final class te implements xx7, se9, ud6, uv2 {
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
        po8 po8Var = (po8) obj;
        switch (b) {
            case 6:
                po8Var.e0(i);
                return;
            case 7:
                po8Var.K(i);
                return;
            case 8:
                po8Var.n0(i);
                return;
            default:
                po8Var.I0(i);
                return;
        }
    }

    @Override
    public final String d(int i) {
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
                    return kh6.M0(2131748266, null);
                }
                LocalDate plusDays = LocalDate.now().plusDays(i);
                int year = plusDays.getYear();
                long epochMilli = plusDays.atStartOfDay().toInstant(ZoneOffset.UTC).toEpochMilli();
                if (year == i2) {
                    return kh6.D0().z0().format(epochMilli) + ", " + kh6.D0().v0().format(epochMilli);
                }
                return kh6.D0().x0().format(epochMilli);
        }
    }

    @Override
    public final void invoke(Object obj) {
        byte b = this.a;
        int i = this.b;
        co8 co8Var = (co8) obj;
        switch (b) {
            case 3:
                co8Var.g(i);
                return;
            default:
                co8Var.d(i);
                return;
        }
    }

    @Override
    public final int run() {
        return this.b;
    }
}
