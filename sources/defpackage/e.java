package defpackage;

import java.util.Calendar;
import java.util.Locale;
public final class e implements g26, ku7, ed {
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
                        return ve6.M0(2131748832, null);
                    case 1:
                        return ve6.M0(2131750786, null);
                    case 2:
                        return ve6.M0(2131748429, null);
                    case 3:
                        return ve6.M0(2131754158, null);
                    case 4:
                        return ve6.M0(2131748408, null);
                    case 5:
                        return ve6.M0(2131748810, null);
                    case 6:
                        return ve6.M0(2131748812, null);
                    case 7:
                        return ve6.M0(2131753880, null);
                    case 8:
                        return ve6.M0(2131745285, null);
                    case 9:
                        return ve6.M0(2131747549, null);
                    case 10:
                        return ve6.M0(2131747554, null);
                    default:
                        return ve6.M0(2131751562, null);
                }
            case 18:
                if (i == 0) {
                    return ve6.M0(2131748277, null);
                }
                Calendar calendar = Calendar.getInstance();
                int i2 = calendar.get(1);
                calendar.add(6, i);
                long timeInMillis = calendar.getTimeInMillis();
                if (calendar.get(1) == i2) {
                    return ve6.D0().z0().format(timeInMillis) + ", " + ve6.D0().v0().format(timeInMillis);
                }
                return ve6.D0().x0().format(timeInMillis);
            case 19:
            default:
                return ve6.G(i + 1, "Minutes", new Object[0]);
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
                    return ve6.M0(2131748277, null);
                }
                Calendar calendar3 = Calendar.getInstance();
                int i3 = calendar3.get(1);
                calendar3.add(6, i);
                long timeInMillis2 = calendar3.getTimeInMillis();
                if (calendar3.get(1) == i3) {
                    return ve6.D0().v0().format(timeInMillis2);
                }
                return ve6.D0().x0().format(timeInMillis2);
            case 26:
                return String.format("%02d", Integer.valueOf(i));
            case 27:
                return String.format("%02d", Integer.valueOf(i));
            case 28:
                return ve6.G(i + 1, "Times", new Object[0]);
        }
    }

    @Override
    public final void o(Exception exc) {
        switch (this.a) {
            case 0:
                ae4.g(exc, true);
                return;
            default:
                ae4.g(exc, true);
                return;
        }
    }

    @Override
    public final void r(hd hdVar, int i) {
        hdVar.dismiss();
    }
}
