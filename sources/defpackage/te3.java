package defpackage;

import java.util.Calendar;
import java.util.Locale;
public final class te3 implements gc6, d68, we {
    public static final te3 b = new te3((byte) 0);
    public final byte a;

    public te3(byte b2) {
        this.a = b2;
    }

    @Override
    public final String c(int i) {
        switch (this.a) {
            case 17:
                return String.valueOf(i);
            case 18:
                switch (i) {
                    case 0:
                        return xo6.M0(2131748725, null);
                    case 1:
                        return xo6.M0(2131750752, null);
                    case 2:
                        return xo6.M0(2131748319, null);
                    case 3:
                        return xo6.M0(2131754126, null);
                    case 4:
                        return xo6.M0(2131748298, null);
                    case 5:
                        return xo6.M0(2131748703, null);
                    case 6:
                        return xo6.M0(2131748705, null);
                    case 7:
                        return xo6.M0(2131753849, null);
                    case 8:
                        return xo6.M0(2131745118, null);
                    case 9:
                        return xo6.M0(2131747392, null);
                    case 10:
                        return xo6.M0(2131747397, null);
                    default:
                        return xo6.M0(2131751528, null);
                }
            case 19:
                if (i == 0) {
                    return xo6.M0(2131748167, null);
                }
                Calendar calendar = Calendar.getInstance();
                int i2 = calendar.get(1);
                calendar.add(6, i);
                long timeInMillis = calendar.getTimeInMillis();
                if (calendar.get(1) == i2) {
                    return xo6.D0().z0().format(timeInMillis) + ", " + xo6.D0().v0().format(timeInMillis);
                }
                return xo6.D0().x0().format(timeInMillis);
            case 20:
            default:
                return xo6.G(i + 1, "Times", new Object[0]);
            case 21:
                return String.format("%02d", Integer.valueOf(i));
            case 22:
                return String.format("%02d", Integer.valueOf(i));
            case 23:
                Calendar calendar2 = Calendar.getInstance();
                calendar2.set(5, 1);
                calendar2.set(2, i);
                return calendar2.getDisplayName(2, 1, Locale.getDefault());
            case 24:
                return String.format("%02d", Integer.valueOf(i));
            case 25:
                return String.format("%02d", Integer.valueOf(i));
            case 26:
                if (i == 0) {
                    return xo6.M0(2131748167, null);
                }
                Calendar calendar3 = Calendar.getInstance();
                int i3 = calendar3.get(1);
                calendar3.add(6, i);
                long timeInMillis2 = calendar3.getTimeInMillis();
                if (calendar3.get(1) == i3) {
                    return xo6.D0().v0().format(timeInMillis2);
                }
                return xo6.D0().x0().format(timeInMillis2);
            case 27:
                return String.format("%02d", Integer.valueOf(i));
            case 28:
                return String.format("%02d", Integer.valueOf(i));
        }
    }

    @Override
    public final void j(Exception exc) {
        switch (this.a) {
            case 1:
                tk4.g(exc, true);
                return;
            default:
                tk4.g(exc, true);
                return;
        }
    }

    @Override
    public final void y(ef efVar, int i) {
        efVar.dismiss();
    }
}
