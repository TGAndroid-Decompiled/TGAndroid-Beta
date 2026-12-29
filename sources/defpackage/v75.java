package defpackage;

import android.app.Activity;
import android.app.AlertDialog;
import android.app.DialogFragment;
import android.app.FragmentManager;
import android.app.Notification;
import android.app.NotificationChannel;
import android.app.NotificationManager;
import android.app.PendingIntent;
import android.content.Context;
import android.content.DialogInterface;
import android.content.Intent;
import android.content.pm.PackageManager;
import android.content.res.Resources;
import android.util.Log;
import android.util.TypedValue;
import com.google.android.gms.common.api.GoogleApiActivity;
public final class v75 extends w75 {
    public static final Object d = new Object();
    public static final v75 e = new Object();
    public if4 c;

    public static AlertDialog e(Activity activity, int i, x8g x8gVar, DialogInterface.OnCancelListener onCancelListener) {
        AlertDialog.Builder builder = null;
        if (i == 0) {
            return null;
        }
        TypedValue typedValue = new TypedValue();
        activity.getTheme().resolveAttribute(16843529, typedValue, true);
        if ("Theme.Dialog.Alert".equals(activity.getResources().getResourceEntryName(typedValue.resourceId))) {
            builder = new AlertDialog.Builder(activity, 5);
        }
        if (builder == null) {
            builder = new AlertDialog.Builder(activity);
        }
        builder.setMessage(t8g.b(activity, i));
        builder.setOnCancelListener(onCancelListener);
        String c = t8g.c(activity, i);
        if (c != null) {
            builder.setPositiveButton(c, x8gVar);
        }
        String a = t8g.a(activity, i);
        if (a != null) {
            builder.setTitle(a);
        }
        Log.w("GoogleApiAvailability", mob.j(i, "Creating dialog for Google Play services availability issue. ConnectionResult="), new IllegalArgumentException());
        return builder.create();
    }

    public static void h(Activity activity, AlertDialog alertDialog, String str, DialogInterface.OnCancelListener onCancelListener) {
        try {
            if (activity instanceof du4) {
                dv4 s = ((du4) activity).s();
                cqb cqbVar = new cqb();
                ryh.i(alertDialog, "Cannot display null dialog");
                alertDialog.setOnCancelListener(null);
                alertDialog.setOnDismissListener(null);
                cqbVar.E0 = alertDialog;
                cqbVar.F0 = onCancelListener;
                cqbVar.B0 = false;
                cqbVar.C0 = true;
                s.getClass();
                jf0 jf0Var = new jf0(s);
                jf0Var.o = true;
                jf0Var.f(0, cqbVar, str);
                jf0Var.e(false, true);
                return;
            }
        } catch (NoClassDefFoundError unused) {
        }
        FragmentManager fragmentManager = activity.getFragmentManager();
        ?? dialogFragment = new DialogFragment();
        ryh.i(alertDialog, "Cannot display null dialog");
        alertDialog.setOnCancelListener(null);
        alertDialog.setOnDismissListener(null);
        dialogFragment.a = alertDialog;
        dialogFragment.b = onCancelListener;
        dialogFragment.show(fragmentManager, str);
    }

    @Override
    public final Intent a(int i, Context context, String str) {
        return super.a(i, context, str);
    }

    @Override
    public final int b(Context context) {
        return super.c(context, w75.a);
    }

    public final void d(GoogleApiActivity googleApiActivity, int i, GoogleApiActivity googleApiActivity2) {
        AlertDialog e2 = e(googleApiActivity, i, new x8g(super.a(i, googleApiActivity, "d"), googleApiActivity, (byte) 0), googleApiActivity2);
        if (e2 == null) {
            return;
        }
        h(googleApiActivity, e2, "GooglePlayServicesErrorDialog", googleApiActivity2);
    }

    public final void f(Activity activity, fa6 fa6Var, int i, DialogInterface.OnCancelListener onCancelListener) {
        AlertDialog e2 = e(activity, i, new x8g(super.a(i, activity, "d"), fa6Var, (byte) 1), onCancelListener);
        if (e2 == null) {
            return;
        }
        h(activity, e2, "GooglePlayServicesErrorDialog", onCancelListener);
    }

    public final void g(Context context, int i, PendingIntent pendingIntent) {
        String a;
        String e2;
        int i2;
        Log.w("GoogleApiAvailability", sh4.p(i, "GMS core API Availability. ConnectionResult=", ", tag=null"), new IllegalArgumentException());
        if (i == 18) {
            new p8g(this, context).sendEmptyMessageDelayed(1, 120000L);
        } else if (pendingIntent == null) {
            if (i == 6) {
                Log.w("GoogleApiAvailability", "Missing resolution for ConnectionResult.RESOLUTION_REQUIRED. Call GoogleApiAvailability#showErrorNotification(Context, ConnectionResult) instead.");
            }
        } else {
            if (i == 6) {
                a = t8g.f(context, "common_google_play_services_resolution_required_title");
            } else {
                a = t8g.a(context, i);
            }
            if (a == null) {
                a = context.getResources().getString(2131689566);
            }
            if (i != 6 && i != 19) {
                e2 = t8g.b(context, i);
            } else {
                e2 = t8g.e(context, "common_google_play_services_resolution_required_text", t8g.d(context));
            }
            Resources resources = context.getResources();
            Object systemService = context.getSystemService("notification");
            ryh.h(systemService);
            NotificationManager notificationManager = (NotificationManager) systemService;
            rx7 rx7Var = new rx7(context, null);
            rx7Var.t = true;
            rx7Var.f(16, true);
            rx7Var.e = rx7.c(a);
            mx7 mx7Var = new mx7((byte) 0);
            mx7Var.f = rx7.c(e2);
            rx7Var.i(mx7Var);
            PackageManager packageManager = context.getPackageManager();
            Boolean bool = rkh.a;
            if (bool == null) {
                bool = Boolean.valueOf(packageManager.hasSystemFeature("android.hardware.type.watch"));
                rkh.a = bool;
            }
            int i3 = 17301642;
            if (bool.booleanValue()) {
                int i4 = context.getApplicationInfo().icon;
                if (i4 != 0) {
                    i3 = i4;
                }
                rx7Var.F.icon = i3;
                rx7Var.j = 2;
                if (rkh.a(context)) {
                    rx7Var.a(2131231015, pendingIntent, resources.getString(2131689574));
                } else {
                    rx7Var.g = pendingIntent;
                }
            } else {
                rx7Var.F.icon = 17301642;
                rx7Var.k(resources.getString(2131689566));
                rx7Var.F.when = System.currentTimeMillis();
                rx7Var.g = pendingIntent;
                rx7Var.d(e2);
            }
            if (kyh.a()) {
                ryh.k(kyh.a());
                synchronized (d) {
                }
                NotificationChannel notificationChannel = notificationManager.getNotificationChannel("com.google.android.gms.availability");
                String string = context.getResources().getString(2131689565);
                if (notificationChannel == null) {
                    notificationManager.createNotificationChannel(new NotificationChannel("com.google.android.gms.availability", string, 4));
                } else if (!string.contentEquals(notificationChannel.getName())) {
                    notificationChannel.setName(string);
                    notificationManager.createNotificationChannel(notificationChannel);
                }
                rx7Var.y = "com.google.android.gms.availability";
            }
            Notification b = rx7Var.b();
            if (i != 1 && i != 2 && i != 3) {
                i2 = 39789;
            } else {
                p85.a.set(false);
                i2 = 10436;
            }
            notificationManager.notify(i2, b);
        }
    }
}
