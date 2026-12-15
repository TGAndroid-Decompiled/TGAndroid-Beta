package defpackage;

import java.util.Calendar;
import java.util.Locale;
public final class e implements t56, ny7, vd {
    public final byte a;

    public e(byte b) {
        this.a = b;
    }

    @Override
    public final String c(int i) {
        switch (this.a) {
            case 16:
                return String.valueOf(i);
            case 17:
                switch (i) {
                    case 0:
                        return ki6.M0(2131748807, null);
                    case 1:
                        return ki6.M0(2131750788, null);
                    case 2:
                        return ki6.M0(2131748401, null);
                    case 3:
                        return ki6.M0(2131754158, null);
                    case 4:
                        return ki6.M0(2131748380, null);
                    case 5:
                        return ki6.M0(2131748785, null);
                    case 6:
                        return ki6.M0(2131748787, null);
                    case 7:
                        return ki6.M0(2131753881, null);
                    case 8:
                        return ki6.M0(2131745199, null);
                    case 9:
                        return ki6.M0(2131747472, null);
                    case 10:
                        return ki6.M0(2131747477, null);
                    default:
                        return ki6.M0(2131751564, null);
                }
            case 18:
                if (i == 0) {
                    return ki6.M0(2131748249, null);
                }
                Calendar calendar = Calendar.getInstance();
                int i2 = calendar.get(1);
                calendar.add(6, i);
                long timeInMillis = calendar.getTimeInMillis();
                if (calendar.get(1) == i2) {
                    return ki6.D0().z0().format(timeInMillis) + ", " + ki6.D0().v0().format(timeInMillis);
                }
                return ki6.D0().x0().format(timeInMillis);
            case 19:
            default:
                return ki6.G(i + 1, "Minutes", new Object[0]);
            case 20:
                return String.format("%02d", Integer.valueOf(i));
            case 21:
                return String.format("%02d", Integer.valueOf(i));
            case 22:
                Calendar calendar2 = Calendar.getInstance();
                calendar2.set(5, 1);
                calendar2.set(2, i);
                return calendar2.getDisplayName(2, 1, Locale.getDefault());
            case 23:
                return String.format("%02d", Integer.valueOf(i));
            case 24:
                return String.format("%02d", Integer.valueOf(i));
            case 25:
                if (i == 0) {
                    return ki6.M0(2131748249, null);
                }
                Calendar calendar3 = Calendar.getInstance();
                int i3 = calendar3.get(1);
                calendar3.add(6, i);
                long timeInMillis2 = calendar3.getTimeInMillis();
                if (calendar3.get(1) == i3) {
                    return ki6.D0().v0().format(timeInMillis2);
                }
                return ki6.D0().x0().format(timeInMillis2);
            case 26:
                return String.format("%02d", Integer.valueOf(i));
            case 27:
                return String.format("%02d", Integer.valueOf(i));
            case 28:
                return ki6.G(i + 1, "Times", new Object[0]);
        }
    }

    @Override
    public final void k(Exception exc) {
        switch (this.a) {
            case 0:
                cg4.g(exc, true);
                return;
            default:
                cg4.g(exc, true);
                return;
        }
    }

    @Override
    public final void o(de deVar, int i) {
        deVar.dismiss();
    }
}
