package defpackage;

import android.util.Log;
import android.view.WindowManager;
import android.window.OnBackInvokedDispatcher;
import com.google.android.gms.tasks.OnSuccessListener;
import java.io.IOException;
import java.util.Calendar;
import java.util.ConcurrentModificationException;
public final class jg implements bv7, nd, dv7, rf3, xx4, OnSuccessListener {
    public final byte a;

    public jg(bk bkVar) {
        this.a = (byte) 19;
    }

    public static OnBackInvokedDispatcher a(Object obj) {
        return (OnBackInvokedDispatcher) obj;
    }

    public static void b() {
        throw new ConcurrentModificationException();
    }

    public static void d(WindowManager.LayoutParams layoutParams, int i) {
        layoutParams.layoutInDisplayCutoutMode = i;
    }

    public static void f(Object obj, String str) {
        throw new IOException(str + obj);
    }

    @Override
    public final String c(int i) {
        int i2;
        switch (this.a) {
            case 0:
                return qf6.M0(2131747622, null);
            case 1:
                if (i == 0) {
                    return qf6.M0(2131748274, null);
                }
                Calendar calendar = Calendar.getInstance();
                int i3 = calendar.get(1);
                calendar.add(6, i);
                long timeInMillis = calendar.getTimeInMillis();
                if (calendar.get(1) == i3) {
                    return qf6.D0().z0().format(timeInMillis) + ", " + qf6.D0().v0().format(timeInMillis);
                }
                return qf6.D0().x0().format(timeInMillis);
            case 2:
                return String.format("%02d", Integer.valueOf(i));
            case 3:
                return String.format("%02d", Integer.valueOf(i));
            case 4:
                if (i == 0) {
                    return qf6.M0(2131748274, null);
                }
                Calendar calendar2 = Calendar.getInstance();
                int i4 = calendar2.get(1);
                calendar2.add(6, i);
                long timeInMillis2 = calendar2.getTimeInMillis();
                if (calendar2.get(1) == i4) {
                    if (i < 7) {
                        return qf6.D0().z0().format(timeInMillis2) + ", " + qf6.D0().v0().format(timeInMillis2);
                    }
                    return qf6.D0().v0().format(timeInMillis2);
                }
                return qf6.D0().x0().format(timeInMillis2);
            case 5:
                return String.format("%02d", Integer.valueOf(i));
            case 6:
                return String.format("%02d", Integer.valueOf(i));
            case 7:
            default:
                return String.format("%02d", Integer.valueOf(i));
            case 8:
                if (i == 0) {
                    return qf6.M0(2131745074, null);
                }
                if (i >= 1 && i < 16) {
                    return qf6.c0(i);
                }
                if (i == 16) {
                    return qf6.c0(30);
                }
                if (i == 17) {
                    return qf6.c0(60);
                }
                if (i == 18) {
                    return qf6.c0(3600);
                }
                if (i == 19) {
                    return qf6.c0(86400);
                }
                if (i == 20) {
                    return qf6.c0(604800);
                }
                return "";
            case 9:
                boolean z = qf6.c0;
                int i5 = 12;
                if (z) {
                    i2 = 24;
                } else {
                    i2 = 12;
                }
                int i6 = i % i2;
                if (i % 12 != 0 || z) {
                    i5 = i6;
                }
                String format = String.format("%02d", Integer.valueOf(i5));
                if (i >= 24) {
                    return qf6.a0(null, null, 2131752720, format);
                }
                return format;
            case 10:
                return String.format("%02d", Integer.valueOf(i));
            case 11:
                return String.valueOf(i);
            case 12:
                switch (i) {
                    case 0:
                        return qf6.M0(2131748832, null);
                    case 1:
                        return qf6.M0(2131750786, null);
                    case 2:
                        return qf6.M0(2131748426, null);
                    case 3:
                        return qf6.M0(2131754158, null);
                    case 4:
                        return qf6.M0(2131748405, null);
                    case 5:
                        return qf6.M0(2131748810, null);
                    case 6:
                        return qf6.M0(2131748812, null);
                    case 7:
                        return qf6.M0(2131753880, null);
                    case 8:
                        return qf6.M0(2131745278, null);
                    case 9:
                        return qf6.M0(2131747544, null);
                    case 10:
                        return qf6.M0(2131747549, null);
                    default:
                        return qf6.M0(2131751562, null);
                }
            case 13:
                return String.format("%02d", Integer.valueOf(i));
            case 14:
                return String.valueOf(i);
            case 15:
                return String.format("%02d", Integer.valueOf(i));
        }
    }

    @Override
    public final void i(f29 f29Var) {
        if (Log.isLoggable("FirebaseCrashlytics", 3)) {
            Log.d("FirebaseCrashlytics", "AnalyticsConnector now available.", null);
        }
        f29Var.get().getClass();
        throw new ClassCastException();
    }

    @Override
    public final Object j(Object obj) {
        Integer num = (Integer) obj;
        switch (this.a) {
            case 22:
                return "%s";
            default:
                return "%" + (num.intValue() + 1) + "$s";
        }
    }

    @Override
    public final void n(qd qdVar, int i) {
        switch (this.a) {
            case 7:
                qdVar.dismiss();
                return;
            case 17:
                qdVar.dismiss();
                return;
            default:
                qdVar.dismiss();
                return;
        }
    }

    @Override
    public final void onSuccess(Object obj) {
        Void r1 = (Void) obj;
        boolean z = e21.a;
        ve4.b("sms listener registered");
    }

    public jg(byte b) {
        this.a = b;
    }

    @Override
    public final void e(fv7 fv7Var, int i) {
    }
}
