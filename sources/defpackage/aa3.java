package defpackage;

import java.util.Calendar;
import java.util.Locale;
public final class aa3 implements r26, rv7, te {
    public static final aa3 b = new aa3((byte) 0);
    public final byte a;

    public aa3(byte b2) {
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
                        return rf6.M0(2131748728, null);
                    case 1:
                        return rf6.M0(2131750752, null);
                    case 2:
                        return rf6.M0(2131748289, null);
                    case 3:
                        return rf6.M0(2131754126, null);
                    case 4:
                        return rf6.M0(2131748268, null);
                    case 5:
                        return rf6.M0(2131748706, null);
                    case 6:
                        return rf6.M0(2131748708, null);
                    case 7:
                        return rf6.M0(2131753849, null);
                    case 8:
                        return rf6.M0(2131745088, null);
                    case 9:
                        return rf6.M0(2131747362, null);
                    case 10:
                        return rf6.M0(2131747367, null);
                    default:
                        return rf6.M0(2131751528, null);
                }
            case 19:
                if (i == 0) {
                    return rf6.M0(2131748137, null);
                }
                Calendar calendar = Calendar.getInstance();
                int i2 = calendar.get(1);
                calendar.add(6, i);
                long timeInMillis = calendar.getTimeInMillis();
                if (calendar.get(1) == i2) {
                    return rf6.D0().z0().format(timeInMillis) + ", " + rf6.D0().v0().format(timeInMillis);
                }
                return rf6.D0().x0().format(timeInMillis);
            case 20:
            default:
                return rf6.G(i + 1, "Times", new Object[0]);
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
                    return rf6.M0(2131748137, null);
                }
                Calendar calendar3 = Calendar.getInstance();
                int i3 = calendar3.get(1);
                calendar3.add(6, i);
                long timeInMillis2 = calendar3.getTimeInMillis();
                if (calendar3.get(1) == i3) {
                    return rf6.D0().v0().format(timeInMillis2);
                }
                return rf6.D0().x0().format(timeInMillis2);
            case 27:
                return String.format("%02d", Integer.valueOf(i));
            case 28:
                return String.format("%02d", Integer.valueOf(i));
        }
    }

    @Override
    public final void m(Exception exc) {
        switch (this.a) {
            case 1:
                qe4.g(exc, true);
                return;
            default:
                qe4.g(exc, true);
                return;
        }
    }

    @Override
    public final void q(bf bfVar, int i) {
        bfVar.dismiss();
    }
}
