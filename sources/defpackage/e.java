package defpackage;

import java.util.Calendar;
import java.util.Locale;
public final class e implements p36, sw7, td {
    public final byte a;

    public e(byte b) {
        this.a = b;
    }

    @Override
    public final String d(int i) {
        switch (this.a) {
            case 16:
                return String.valueOf(i);
            case 17:
                switch (i) {
                    case 0:
                        return fg6.M0(2131748833, null);
                    case 1:
                        return fg6.M0(2131750787, null);
                    case 2:
                        return fg6.M0(2131748427, null);
                    case 3:
                        return fg6.M0(2131754158, null);
                    case 4:
                        return fg6.M0(2131748406, null);
                    case 5:
                        return fg6.M0(2131748811, null);
                    case 6:
                        return fg6.M0(2131748813, null);
                    case 7:
                        return fg6.M0(2131753880, null);
                    case 8:
                        return fg6.M0(2131745238, null);
                    case 9:
                        return fg6.M0(2131747505, null);
                    case 10:
                        return fg6.M0(2131747510, null);
                    default:
                        return fg6.M0(2131751563, null);
                }
            case 18:
                if (i == 0) {
                    return fg6.M0(2131748275, null);
                }
                Calendar calendar = Calendar.getInstance();
                int i2 = calendar.get(1);
                calendar.add(6, i);
                long timeInMillis = calendar.getTimeInMillis();
                if (calendar.get(1) == i2) {
                    return fg6.D0().z0().format(timeInMillis) + ", " + fg6.D0().v0().format(timeInMillis);
                }
                return fg6.D0().x0().format(timeInMillis);
            case 19:
            default:
                return fg6.G(i + 1, "Times", new Object[0]);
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
                    return fg6.M0(2131748275, null);
                }
                Calendar calendar3 = Calendar.getInstance();
                int i3 = calendar3.get(1);
                calendar3.add(6, i);
                long timeInMillis2 = calendar3.getTimeInMillis();
                if (calendar3.get(1) == i3) {
                    return fg6.D0().v0().format(timeInMillis2);
                }
                return fg6.D0().x0().format(timeInMillis2);
            case 26:
                return String.format("%02d", Integer.valueOf(i));
            case 27:
                return String.format("%02d", Integer.valueOf(i));
        }
    }

    @Override
    public final void n(Exception exc) {
        switch (this.a) {
            case 0:
                if4.g(exc, true);
                return;
            default:
                if4.g(exc, true);
                return;
        }
    }

    @Override
    public final void r(wd wdVar, int i) {
        wdVar.dismiss();
    }
}
