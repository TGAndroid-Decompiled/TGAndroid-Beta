package defpackage;

import j$.time.LocalDate;
import j$.time.ZoneOffset;
public final class me implements sw7, nd9, pc6, ov2 {
    public final byte a;
    public final int b;

    public me(int i, byte b) {
        this.a = b;
        this.b = i;
    }

    @Override
    public final void accept(Object obj) {
        byte b = this.a;
        int i = this.b;
        in8 in8Var = (in8) obj;
        switch (b) {
            case 6:
                in8Var.e0(i);
                return;
            case 7:
                in8Var.K(i);
                return;
            case 8:
                in8Var.n0(i);
                return;
            default:
                in8Var.I0(i);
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
                    return fg6.M0(2131748275, null);
                }
                LocalDate plusDays = LocalDate.now().plusDays(i);
                int year = plusDays.getYear();
                long epochMilli = plusDays.atStartOfDay().toInstant(ZoneOffset.UTC).toEpochMilli();
                if (year == i2) {
                    return fg6.D0().z0().format(epochMilli) + ", " + fg6.D0().v0().format(epochMilli);
                }
                return fg6.D0().x0().format(epochMilli);
        }
    }

    @Override
    public final void invoke(Object obj) {
        byte b = this.a;
        int i = this.b;
        vm8 vm8Var = (vm8) obj;
        switch (b) {
            case 3:
                vm8Var.g(i);
                return;
            default:
                vm8Var.d(i);
                return;
        }
    }

    @Override
    public final int run() {
        return this.b;
    }
}
