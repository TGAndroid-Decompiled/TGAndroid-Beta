package defpackage;

import j$.time.LocalDate;
import j$.time.ZoneOffset;
public final class te implements ny7, rf9, ue6, ew2 {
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
        lp8 lp8Var = (lp8) obj;
        switch (b) {
            case 6:
                lp8Var.e0(i);
                return;
            case 7:
                lp8Var.K(i);
                return;
            case 8:
                lp8Var.n0(i);
                return;
            default:
                lp8Var.I0(i);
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
                    return ki6.M0(2131748249, null);
                }
                LocalDate plusDays = LocalDate.now().plusDays(i);
                int year = plusDays.getYear();
                long epochMilli = plusDays.atStartOfDay().toInstant(ZoneOffset.UTC).toEpochMilli();
                if (year == i2) {
                    return ki6.D0().z0().format(epochMilli) + ", " + ki6.D0().v0().format(epochMilli);
                }
                return ki6.D0().x0().format(epochMilli);
        }
    }

    @Override
    public final void invoke(Object obj) {
        byte b = this.a;
        int i = this.b;
        yo8 yo8Var = (yo8) obj;
        switch (b) {
            case 3:
                yo8Var.g(i);
                return;
            default:
                yo8Var.e(i);
                return;
        }
    }

    @Override
    public final int run() {
        return this.b;
    }
}
