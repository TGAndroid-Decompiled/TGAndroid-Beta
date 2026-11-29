package defpackage;

import android.util.Log;
import android.view.WindowManager;
import android.window.OnBackInvokedDispatcher;
import com.google.android.gms.tasks.OnSuccessListener;
import java.io.IOException;
import java.util.Calendar;
import java.util.ConcurrentModificationException;
public final class bh implements js7, fe, ls7, af3, fw4, OnSuccessListener {
    public final byte a;

    public bh(tk tkVar) {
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
                return nd6.M0(2131747603, null);
            case 1:
                if (i == 0) {
                    return nd6.M0(2131748253, null);
                }
                Calendar calendar = Calendar.getInstance();
                int i3 = calendar.get(1);
                calendar.add(6, i);
                long timeInMillis = calendar.getTimeInMillis();
                if (calendar.get(1) == i3) {
                    return nd6.D0().z0().format(timeInMillis) + ", " + nd6.D0().v0().format(timeInMillis);
                }
                return nd6.D0().x0().format(timeInMillis);
            case 2:
                return String.format("%02d", Integer.valueOf(i));
            case 3:
                return String.format("%02d", Integer.valueOf(i));
            case 4:
                if (i == 0) {
                    return nd6.M0(2131748253, null);
                }
                Calendar calendar2 = Calendar.getInstance();
                int i4 = calendar2.get(1);
                calendar2.add(6, i);
                long timeInMillis2 = calendar2.getTimeInMillis();
                if (calendar2.get(1) == i4) {
                    if (i < 7) {
                        return nd6.D0().z0().format(timeInMillis2) + ", " + nd6.D0().v0().format(timeInMillis2);
                    }
                    return nd6.D0().v0().format(timeInMillis2);
                }
                return nd6.D0().x0().format(timeInMillis2);
            case 5:
                return String.format("%02d", Integer.valueOf(i));
            case 6:
                return String.format("%02d", Integer.valueOf(i));
            case 7:
            default:
                return String.format("%02d", Integer.valueOf(i));
            case 8:
                if (i == 0) {
                    return nd6.M0(2131745057, null);
                }
                if (i >= 1 && i < 16) {
                    return nd6.c0(i);
                }
                if (i == 16) {
                    return nd6.c0(30);
                }
                if (i == 17) {
                    return nd6.c0(60);
                }
                if (i == 18) {
                    return nd6.c0(3600);
                }
                if (i == 19) {
                    return nd6.c0(86400);
                }
                if (i == 20) {
                    return nd6.c0(604800);
                }
                return "";
            case 9:
                boolean z = nd6.c0;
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
                    return nd6.a0(null, null, 2131752696, format);
                }
                return format;
            case 10:
                return String.format("%02d", Integer.valueOf(i));
            case 11:
                return String.valueOf(i);
            case 12:
                switch (i) {
                    case 0:
                        return nd6.M0(2131748808, null);
                    case 1:
                        return nd6.M0(2131750762, null);
                    case 2:
                        return nd6.M0(2131748405, null);
                    case 3:
                        return nd6.M0(2131754134, null);
                    case 4:
                        return nd6.M0(2131748384, null);
                    case 5:
                        return nd6.M0(2131748786, null);
                    case 6:
                        return nd6.M0(2131748788, null);
                    case 7:
                        return nd6.M0(2131753856, null);
                    case 8:
                        return nd6.M0(2131745261, null);
                    case 9:
                        return nd6.M0(2131747525, null);
                    case 10:
                        return nd6.M0(2131747530, null);
                    default:
                        return nd6.M0(2131751538, null);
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
    public final void g(kz8 kz8Var) {
        if (Log.isLoggable("FirebaseCrashlytics", 3)) {
            Log.d("FirebaseCrashlytics", "AnalyticsConnector now available.", null);
        }
        kz8Var.get().getClass();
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
    public final void onSuccess(Object obj) {
        Void r1 = (Void) obj;
        boolean z = f21.a;
        fd4.b("sms listener registered");
    }

    @Override
    public final void v(ie ieVar, int i) {
        switch (this.a) {
            case 7:
                ieVar.dismiss();
                return;
            case 17:
                ieVar.dismiss();
                return;
            default:
                ieVar.dismiss();
                return;
        }
    }

    public bh(byte b) {
        this.a = b;
    }

    @Override
    public final void e(ns7 ns7Var, int i) {
    }
}
