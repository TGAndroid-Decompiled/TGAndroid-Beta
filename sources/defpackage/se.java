package defpackage;

import j$.time.LocalDate;
import j$.time.ZoneOffset;
public final class se implements kx7, je9, td6, sv2 {
    public final byte a;
    public final int b;

    public se(int i, byte b) {
        this.a = b;
        this.b = i;
    }

    @Override
    public final void accept(Object obj) {
        byte b = this.a;
        int i = this.b;
        fo8 fo8Var = (fo8) obj;
        switch (b) {
            case 6:
                fo8Var.e0(i);
                return;
            case 7:
                fo8Var.K(i);
                return;
            case 8:
                fo8Var.n0(i);
                return;
            default:
                fo8Var.I0(i);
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
                    return jh6.M0(2131748258, null);
                }
                LocalDate plusDays = LocalDate.now().plusDays(i);
                int year = plusDays.getYear();
                long epochMilli = plusDays.atStartOfDay().toInstant(ZoneOffset.UTC).toEpochMilli();
                if (year == i2) {
                    return jh6.D0().z0().format(epochMilli) + ", " + jh6.D0().v0().format(epochMilli);
                }
                return jh6.D0().x0().format(epochMilli);
        }
    }

    @Override
    public final void invoke(Object obj) {
        byte b = this.a;
        int i = this.b;
        sn8 sn8Var = (sn8) obj;
        switch (b) {
            case 3:
                sn8Var.g(i);
                return;
            default:
                sn8Var.d(i);
                return;
        }
    }

    @Override
    public final int run() {
        return this.b;
    }
}
