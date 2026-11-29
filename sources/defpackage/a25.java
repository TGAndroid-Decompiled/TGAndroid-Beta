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
public final class a25 extends b25 {
    public static final Object d = new Object();
    public static final a25 e = new Object();
    public tb4 c;

    public static AlertDialog e(Activity activity, int i, tad tadVar, DialogInterface.OnCancelListener onCancelListener) {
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
        builder.setMessage(pad.b(activity, i));
        builder.setOnCancelListener(onCancelListener);
        String c = pad.c(activity, i);
        if (c != null) {
            builder.setPositiveButton(c, tadVar);
        }
        String a = pad.a(activity, i);
        if (a != null) {
            builder.setTitle(a);
        }
        Log.w("GoogleApiAvailability", mk9.k(i, "Creating dialog for Google Play services availability issue. ConnectionResult="), new IllegalArgumentException());
        return builder.create();
    }

    public static void h(Activity activity, AlertDialog alertDialog, String str, DialogInterface.OnCancelListener onCancelListener) {
        try {
            if (activity instanceof mq4) {
                nr4 u = ((mq4) activity).u();
                qib qibVar = new qib();
                hze.i(alertDialog, "Cannot display null dialog");
                alertDialog.setOnCancelListener(null);
                alertDialog.setOnDismissListener(null);
                qibVar.B0 = alertDialog;
                qibVar.C0 = onCancelListener;
                qibVar.y0 = false;
                qibVar.z0 = true;
                u.getClass();
                ke0 ke0Var = new ke0(u);
                ke0Var.o = true;
                ke0Var.f(0, qibVar, str);
                ke0Var.e(false, true);
                return;
            }
        } catch (NoClassDefFoundError unused) {
        }
        FragmentManager fragmentManager = activity.getFragmentManager();
        ?? dialogFragment = new DialogFragment();
        hze.i(alertDialog, "Cannot display null dialog");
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
        return super.c(context, b25.a);
    }

    public final void d(GoogleApiActivity googleApiActivity, int i, GoogleApiActivity googleApiActivity2) {
        AlertDialog e2 = e(googleApiActivity, i, new tad(super.a(i, googleApiActivity, "d"), googleApiActivity, (byte) 0), googleApiActivity2);
        if (e2 == null) {
            return;
        }
        h(googleApiActivity, e2, "GooglePlayServicesErrorDialog", googleApiActivity2);
    }

    public final void f(Activity activity, d56 d56Var, int i, DialogInterface.OnCancelListener onCancelListener) {
        AlertDialog e2 = e(activity, i, new tad(super.a(i, activity, "d"), d56Var, (byte) 1), onCancelListener);
        if (e2 == null) {
            return;
        }
        h(activity, e2, "GooglePlayServicesErrorDialog", onCancelListener);
    }

    public final void g(Context context, int i, PendingIntent pendingIntent) {
        String a;
        String e2;
        int i2;
        Log.w("GoogleApiAvailability", te4.n(i, "GMS core API Availability. ConnectionResult=", ", tag=null"), new IllegalArgumentException());
        if (i == 18) {
            new lad(this, context).sendEmptyMessageDelayed(1, 120000L);
        } else if (pendingIntent == null) {
            if (i == 6) {
                Log.w("GoogleApiAvailability", "Missing resolution for ConnectionResult.RESOLUTION_REQUIRED. Call GoogleApiAvailability#showErrorNotification(Context, ConnectionResult) instead.");
            }
        } else {
            if (i == 6) {
                a = pad.f(context, "common_google_play_services_resolution_required_title");
            } else {
                a = pad.a(context, i);
            }
            if (a == null) {
                a = context.getResources().getString(2131689566);
            }
            if (i != 6 && i != 19) {
                e2 = pad.b(context, i);
            } else {
                e2 = pad.e(context, "common_google_play_services_resolution_required_text", pad.d(context));
            }
            Resources resources = context.getResources();
            Object systemService = context.getSystemService("notification");
            hze.h(systemService);
            NotificationManager notificationManager = (NotificationManager) systemService;
            bq7 bq7Var = new bq7(context, null);
            bq7Var.t = true;
            bq7Var.f(16, true);
            bq7Var.e = bq7.c(a);
            wp7 wp7Var = new wp7((byte) 0);
            wp7Var.f = bq7.c(e2);
            bq7Var.i(wp7Var);
            PackageManager packageManager = context.getPackageManager();
            Boolean bool = nle.a;
            if (bool == null) {
                bool = Boolean.valueOf(packageManager.hasSystemFeature("android.hardware.type.watch"));
                nle.a = bool;
            }
            int i3 = 17301642;
            if (bool.booleanValue()) {
                int i4 = context.getApplicationInfo().icon;
                if (i4 != 0) {
                    i3 = i4;
                }
                bq7Var.F.icon = i3;
                bq7Var.j = 2;
                if (nle.a(context)) {
                    bq7Var.a(2131231012, pendingIntent, resources.getString(2131689574));
                } else {
                    bq7Var.g = pendingIntent;
                }
            } else {
                bq7Var.F.icon = 17301642;
                bq7Var.k(resources.getString(2131689566));
                bq7Var.F.when = System.currentTimeMillis();
                bq7Var.g = pendingIntent;
                bq7Var.d(e2);
            }
            if (bze.a()) {
                hze.k(bze.a());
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
                bq7Var.y = "com.google.android.gms.availability";
            }
            Notification b = bq7Var.b();
            if (i != 1 && i != 2 && i != 3) {
                i2 = 39789;
            } else {
                u25.a.set(false);
                i2 = 10436;
            }
            notificationManager.notify(i2, b);
        }
    }
}
