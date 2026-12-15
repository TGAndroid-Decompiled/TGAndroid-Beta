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
public final class d65 extends e65 {
    public static final Object d = new Object();
    public static final d65 e = new Object();
    public pe4 c;

    public static AlertDialog e(Activity activity, int i, jid jidVar, DialogInterface.OnCancelListener onCancelListener) {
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
        builder.setMessage(fid.b(activity, i));
        builder.setOnCancelListener(onCancelListener);
        String c = fid.c(activity, i);
        if (c != null) {
            builder.setPositiveButton(c, jidVar);
        }
        String a = fid.a(activity, i);
        if (a != null) {
            builder.setTitle(a);
        }
        Log.w("GoogleApiAvailability", ps9.j(i, "Creating dialog for Google Play services availability issue. ConnectionResult="), new IllegalArgumentException());
        return builder.create();
    }

    public static void h(Activity activity, AlertDialog alertDialog, String str, DialogInterface.OnCancelListener onCancelListener) {
        try {
            if (activity instanceof gt4) {
                iu4 t = ((gt4) activity).t();
                rpb rpbVar = new rpb();
                j7f.i(alertDialog, "Cannot display null dialog");
                alertDialog.setOnCancelListener(null);
                alertDialog.setOnDismissListener(null);
                rpbVar.B0 = alertDialog;
                rpbVar.C0 = onCancelListener;
                rpbVar.y0 = false;
                rpbVar.z0 = true;
                t.getClass();
                te0 te0Var = new te0(t);
                te0Var.o = true;
                te0Var.f(0, rpbVar, str);
                te0Var.e(false, true);
                return;
            }
        } catch (NoClassDefFoundError unused) {
        }
        FragmentManager fragmentManager = activity.getFragmentManager();
        ?? dialogFragment = new DialogFragment();
        j7f.i(alertDialog, "Cannot display null dialog");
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
        return super.c(context, e65.a);
    }

    public final void d(GoogleApiActivity googleApiActivity, int i, GoogleApiActivity googleApiActivity2) {
        AlertDialog e2 = e(googleApiActivity, i, new jid(super.a(i, googleApiActivity, "d"), googleApiActivity, (byte) 0), googleApiActivity2);
        if (e2 == null) {
            return;
        }
        h(googleApiActivity, e2, "GooglePlayServicesErrorDialog", googleApiActivity2);
    }

    public final void f(Activity activity, v96 v96Var, int i, DialogInterface.OnCancelListener onCancelListener) {
        AlertDialog e2 = e(activity, i, new jid(super.a(i, activity, "d"), v96Var, (byte) 1), onCancelListener);
        if (e2 == null) {
            return;
        }
        h(activity, e2, "GooglePlayServicesErrorDialog", onCancelListener);
    }

    public final void g(Context context, int i, PendingIntent pendingIntent) {
        String a;
        String e2;
        int i2;
        Log.w("GoogleApiAvailability", io4.n(i, "GMS core API Availability. ConnectionResult=", ", tag=null"), new IllegalArgumentException());
        if (i == 18) {
            new bid(this, context).sendEmptyMessageDelayed(1, 120000L);
        } else if (pendingIntent == null) {
            if (i == 6) {
                Log.w("GoogleApiAvailability", "Missing resolution for ConnectionResult.RESOLUTION_REQUIRED. Call GoogleApiAvailability#showErrorNotification(Context, ConnectionResult) instead.");
            }
        } else {
            if (i == 6) {
                a = fid.f(context, "common_google_play_services_resolution_required_title");
            } else {
                a = fid.a(context, i);
            }
            if (a == null) {
                a = context.getResources().getString(2131689566);
            }
            if (i != 6 && i != 19) {
                e2 = fid.b(context, i);
            } else {
                e2 = fid.e(context, "common_google_play_services_resolution_required_text", fid.d(context));
            }
            Resources resources = context.getResources();
            Object systemService = context.getSystemService("notification");
            j7f.h(systemService);
            NotificationManager notificationManager = (NotificationManager) systemService;
            ew7 ew7Var = new ew7(context, null);
            ew7Var.t = true;
            ew7Var.f(16, true);
            ew7Var.e = ew7.c(a);
            zv7 zv7Var = new zv7((byte) 0);
            zv7Var.f = ew7.c(e2);
            ew7Var.i(zv7Var);
            PackageManager packageManager = context.getPackageManager();
            Boolean bool = ote.a;
            if (bool == null) {
                bool = Boolean.valueOf(packageManager.hasSystemFeature("android.hardware.type.watch"));
                ote.a = bool;
            }
            int i3 = 17301642;
            if (bool.booleanValue()) {
                int i4 = context.getApplicationInfo().icon;
                if (i4 != 0) {
                    i3 = i4;
                }
                ew7Var.F.icon = i3;
                ew7Var.j = 2;
                if (ote.a(context)) {
                    ew7Var.a(2131231014, pendingIntent, resources.getString(2131689574));
                } else {
                    ew7Var.g = pendingIntent;
                }
            } else {
                ew7Var.F.icon = 17301642;
                ew7Var.k(resources.getString(2131689566));
                ew7Var.F.when = System.currentTimeMillis();
                ew7Var.g = pendingIntent;
                ew7Var.d(e2);
            }
            if (e7f.a()) {
                j7f.k(e7f.a());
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
                ew7Var.y = "com.google.android.gms.availability";
            }
            Notification b = ew7Var.b();
            if (i != 1 && i != 2 && i != 3) {
                i2 = 39789;
            } else {
                x65.a.set(false);
                i2 = 10436;
            }
            notificationManager.notify(i2, b);
        }
    }
}
