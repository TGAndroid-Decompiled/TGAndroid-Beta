package defpackage;

import android.util.Log;
import android.view.WindowManager;
import android.window.OnBackInvokedDispatcher;
import com.google.android.gms.tasks.OnSuccessListener;
import java.io.IOException;
import java.util.Calendar;
import java.util.ConcurrentModificationException;
public final class vg implements xx7, vd, zx7, ag3, py4, OnSuccessListener {
    public final byte a;

    public vg(nk nkVar) {
        this.a = (byte) 19;
    }

    public static OnBackInvokedDispatcher a(Object obj) {
        return (OnBackInvokedDispatcher) obj;
    }

    public static void b() {
        throw new ConcurrentModificationException();
    }

    public static void c(WindowManager.LayoutParams layoutParams, int i) {
        layoutParams.layoutInDisplayCutoutMode = i;
    }

    public static void f(Object obj, String str) {
        throw new IOException(str + obj);
    }

    @Override
    public final String d(int i) {
        int i2;
        switch (this.a) {
            case 0:
                return kh6.M0(2131747574, null);
            case 1:
                if (i == 0) {
                    return kh6.M0(2131748266, null);
                }
                Calendar calendar = Calendar.getInstance();
                int i3 = calendar.get(1);
                calendar.add(6, i);
                long timeInMillis = calendar.getTimeInMillis();
                if (calendar.get(1) == i3) {
                    return kh6.D0().z0().format(timeInMillis) + ", " + kh6.D0().v0().format(timeInMillis);
                }
                return kh6.D0().x0().format(timeInMillis);
            case 2:
                return String.format("%02d", Integer.valueOf(i));
            case 3:
                return String.format("%02d", Integer.valueOf(i));
            case 4:
                if (i == 0) {
                    return kh6.M0(2131748266, null);
                }
                Calendar calendar2 = Calendar.getInstance();
                int i4 = calendar2.get(1);
                calendar2.add(6, i);
                long timeInMillis2 = calendar2.getTimeInMillis();
                if (calendar2.get(1) == i4) {
                    if (i < 7) {
                        return kh6.D0().z0().format(timeInMillis2) + ", " + kh6.D0().v0().format(timeInMillis2);
                    }
                    return kh6.D0().v0().format(timeInMillis2);
                }
                return kh6.D0().x0().format(timeInMillis2);
            case 5:
                return String.format("%02d", Integer.valueOf(i));
            case 6:
                return String.format("%02d", Integer.valueOf(i));
            case 7:
            default:
                return String.format("%02d", Integer.valueOf(i));
            case 8:
                if (i == 0) {
                    return kh6.M0(2131745025, null);
                }
                if (i >= 1 && i < 16) {
                    return kh6.c0(i);
                }
                if (i == 16) {
                    return kh6.c0(30);
                }
                if (i == 17) {
                    return kh6.c0(60);
                }
                if (i == 18) {
                    return kh6.c0(3600);
                }
                if (i == 19) {
                    return kh6.c0(86400);
                }
                if (i == 20) {
                    return kh6.c0(604800);
                }
                return "";
            case 9:
                boolean z = kh6.c0;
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
                    return kh6.a0(null, null, 2131752721, format);
                }
                return format;
            case 10:
                return String.format("%02d", Integer.valueOf(i));
            case 11:
                return String.valueOf(i);
            case 12:
                switch (i) {
                    case 0:
                        return kh6.M0(2131748824, null);
                    case 1:
                        return kh6.M0(2131750787, null);
                    case 2:
                        return kh6.M0(2131748418, null);
                    case 3:
                        return kh6.M0(2131754158, null);
                    case 4:
                        return kh6.M0(2131748397, null);
                    case 5:
                        return kh6.M0(2131748802, null);
                    case 6:
                        return kh6.M0(2131748804, null);
                    case 7:
                        return kh6.M0(2131753880, null);
                    case 8:
                        return kh6.M0(2131745229, null);
                    case 9:
                        return kh6.M0(2131747496, null);
                    case 10:
                        return kh6.M0(2131747501, null);
                    default:
                        return kh6.M0(2131751563, null);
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
    public final void e(g59 g59Var) {
        if (Log.isLoggable("FirebaseCrashlytics", 3)) {
            Log.d("FirebaseCrashlytics", "AnalyticsConnector now available.", null);
        }
        g59Var.get().getClass();
        throw new ClassCastException();
    }

    @Override
    public final Object h(Object obj) {
        Integer num = (Integer) obj;
        switch (this.a) {
            case 22:
                return "%s";
            default:
                return "%" + (num.intValue() + 1) + "$s";
        }
    }

    @Override
    public final void m(de deVar, int i) {
        switch (this.a) {
            case 7:
                deVar.dismiss();
                return;
            case 17:
                deVar.dismiss();
                return;
            default:
                deVar.dismiss();
                return;
        }
    }

    @Override
    public final void onSuccess(Object obj) {
        Void r1 = (Void) obj;
        boolean z = o21.a;
        mf4.b("sms listener registered");
    }

    public vg(byte b) {
        this.a = b;
    }

    @Override
    public final void i(by7 by7Var, int i) {
    }
}
