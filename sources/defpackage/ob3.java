package defpackage;

import java.util.Calendar;
import java.util.Locale;
public final class ob3 implements a66, sy7, re {
    public static final ob3 b = new ob3((byte) 0);
    public final byte a;

    public ob3(byte b2) {
        this.a = b2;
    }

    @Override
    public final String b(int i) {
        switch (this.a) {
            case 17:
                return String.valueOf(i);
            case 18:
                switch (i) {
                    case 0:
                        return ki6.M0(2131748728, null);
                    case 1:
                        return ki6.M0(2131750752, null);
                    case 2:
                        return ki6.M0(2131748322, null);
                    case 3:
                        return ki6.M0(2131754126, null);
                    case 4:
                        return ki6.M0(2131748301, null);
                    case 5:
                        return ki6.M0(2131748706, null);
                    case 6:
                        return ki6.M0(2131748708, null);
                    case 7:
                        return ki6.M0(2131753849, null);
                    case 8:
                        return ki6.M0(2131745121, null);
                    case 9:
                        return ki6.M0(2131747395, null);
                    case 10:
                        return ki6.M0(2131747400, null);
                    default:
                        return ki6.M0(2131751528, null);
                }
            case 19:
                if (i == 0) {
                    return ki6.M0(2131748170, null);
                }
                Calendar calendar = Calendar.getInstance();
                int i2 = calendar.get(1);
                calendar.add(6, i);
                long timeInMillis = calendar.getTimeInMillis();
                if (calendar.get(1) == i2) {
                    return ki6.D0().z0().format(timeInMillis) + ", " + ki6.D0().v0().format(timeInMillis);
                }
                return ki6.D0().x0().format(timeInMillis);
            case 20:
            default:
                return ki6.G(i + 1, "Times", new Object[0]);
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
                    return ki6.M0(2131748170, null);
                }
                Calendar calendar3 = Calendar.getInstance();
                int i3 = calendar3.get(1);
                calendar3.add(6, i);
                long timeInMillis2 = calendar3.getTimeInMillis();
                if (calendar3.get(1) == i3) {
                    return ki6.D0().v0().format(timeInMillis2);
                }
                return ki6.D0().x0().format(timeInMillis2);
            case 27:
                return String.format("%02d", Integer.valueOf(i));
            case 28:
                return String.format("%02d", Integer.valueOf(i));
        }
    }

    @Override
    public final void o(Exception exc) {
        switch (this.a) {
            case 1:
                tg4.g(exc, true);
                return;
            default:
                tg4.g(exc, true);
                return;
        }
    }

    @Override
    public final void u(ze zeVar, int i) {
        zeVar.dismiss();
    }
}
