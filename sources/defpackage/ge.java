package defpackage;

import j$.time.LocalDate;
import j$.time.ZoneOffset;
public final class ge implements lw7, ed9, kc6, kv2 {
    public final byte a;
    public final int b;

    public ge(int i, byte b) {
        this.a = b;
        this.b = i;
    }

    @Override
    public final void accept(Object obj) {
        byte b = this.a;
        int i = this.b;
        bn8 bn8Var = (bn8) obj;
        switch (b) {
            case 6:
                bn8Var.e0(i);
                return;
            case 7:
                bn8Var.K(i);
                return;
            case 8:
                bn8Var.n0(i);
                return;
            default:
                bn8Var.I0(i);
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
                    return ag6.M0(2131748274, null);
                }
                LocalDate plusDays = LocalDate.now().plusDays(i);
                int year = plusDays.getYear();
                long epochMilli = plusDays.atStartOfDay().toInstant(ZoneOffset.UTC).toEpochMilli();
                if (year == i2) {
                    return ag6.D0().z0().format(epochMilli) + ", " + ag6.D0().v0().format(epochMilli);
                }
                return ag6.D0().x0().format(epochMilli);
        }
    }

    @Override
    public final void invoke(Object obj) {
        byte b = this.a;
        int i = this.b;
        om8 om8Var = (om8) obj;
        switch (b) {
            case 3:
                om8Var.g(i);
                return;
            default:
                om8Var.e(i);
                return;
        }
    }

    @Override
    public final int run() {
        return this.b;
    }
}
