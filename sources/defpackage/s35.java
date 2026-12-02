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
public final class s35 extends t35 {
    public static final Object d = new Object();
    public static final s35 e = new Object();
    public jd4 c;

    public static AlertDialog e(Activity activity, int i, ced cedVar, DialogInterface.OnCancelListener onCancelListener) {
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
        builder.setMessage(ydd.b(activity, i));
        builder.setOnCancelListener(onCancelListener);
        String c = ydd.c(activity, i);
        if (c != null) {
            builder.setPositiveButton(c, cedVar);
        }
        String a = ydd.a(activity, i);
        if (a != null) {
            builder.setTitle(a);
        }
        Log.w("GoogleApiAvailability", dn9.k(i, "Creating dialog for Google Play services availability issue. ConnectionResult="), new IllegalArgumentException());
        return builder.create();
    }

    public static void h(Activity activity, AlertDialog alertDialog, String str, DialogInterface.OnCancelListener onCancelListener) {
        try {
            if (activity instanceof cs4) {
                dt4 u = ((cs4) activity).u();
                mlb mlbVar = new mlb();
                v2f.i(alertDialog, "Cannot display null dialog");
                alertDialog.setOnCancelListener(null);
                alertDialog.setOnDismissListener(null);
                mlbVar.B0 = alertDialog;
                mlbVar.C0 = onCancelListener;
                mlbVar.y0 = false;
                mlbVar.z0 = true;
                u.getClass();
                he0 he0Var = new he0(u);
                he0Var.o = true;
                he0Var.f(0, mlbVar, str);
                he0Var.e(false, true);
                return;
            }
        } catch (NoClassDefFoundError unused) {
        }
        FragmentManager fragmentManager = activity.getFragmentManager();
        ?? dialogFragment = new DialogFragment();
        v2f.i(alertDialog, "Cannot display null dialog");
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
        return super.c(context, t35.a);
    }

    public final void d(GoogleApiActivity googleApiActivity, int i, GoogleApiActivity googleApiActivity2) {
        AlertDialog e2 = e(googleApiActivity, i, new ced(super.a(i, googleApiActivity, "d"), googleApiActivity, (byte) 0), googleApiActivity2);
        if (e2 == null) {
            return;
        }
        h(googleApiActivity, e2, "GooglePlayServicesErrorDialog", googleApiActivity2);
    }

    public final void f(Activity activity, d76 d76Var, int i, DialogInterface.OnCancelListener onCancelListener) {
        AlertDialog e2 = e(activity, i, new ced(super.a(i, activity, "d"), d76Var, (byte) 1), onCancelListener);
        if (e2 == null) {
            return;
        }
        h(activity, e2, "GooglePlayServicesErrorDialog", onCancelListener);
    }

    public final void g(Context context, int i, PendingIntent pendingIntent) {
        String a;
        String e2;
        int i2;
        Log.w("GoogleApiAvailability", jg4.n(i, "GMS core API Availability. ConnectionResult=", ", tag=null"), new IllegalArgumentException());
        if (i == 18) {
            new udd(this, context).sendEmptyMessageDelayed(1, 120000L);
        } else if (pendingIntent == null) {
            if (i == 6) {
                Log.w("GoogleApiAvailability", "Missing resolution for ConnectionResult.RESOLUTION_REQUIRED. Call GoogleApiAvailability#showErrorNotification(Context, ConnectionResult) instead.");
            }
        } else {
            if (i == 6) {
                a = ydd.f(context, "common_google_play_services_resolution_required_title");
            } else {
                a = ydd.a(context, i);
            }
            if (a == null) {
                a = context.getResources().getString(2131689566);
            }
            if (i != 6 && i != 19) {
                e2 = ydd.b(context, i);
            } else {
                e2 = ydd.e(context, "common_google_play_services_resolution_required_text", ydd.d(context));
            }
            Resources resources = context.getResources();
            Object systemService = context.getSystemService("notification");
            v2f.h(systemService);
            NotificationManager notificationManager = (NotificationManager) systemService;
            rs7 rs7Var = new rs7(context, null);
            rs7Var.t = true;
            rs7Var.f(16, true);
            rs7Var.e = rs7.c(a);
            ms7 ms7Var = new ms7((byte) 0);
            ms7Var.f = rs7.c(e2);
            rs7Var.i(ms7Var);
            PackageManager packageManager = context.getPackageManager();
            Boolean bool = ape.a;
            if (bool == null) {
                bool = Boolean.valueOf(packageManager.hasSystemFeature("android.hardware.type.watch"));
                ape.a = bool;
            }
            int i3 = 17301642;
            if (bool.booleanValue()) {
                int i4 = context.getApplicationInfo().icon;
                if (i4 != 0) {
                    i3 = i4;
                }
                rs7Var.F.icon = i3;
                rs7Var.j = 2;
                if (ape.a(context)) {
                    rs7Var.a(2131231014, pendingIntent, resources.getString(2131689574));
                } else {
                    rs7Var.g = pendingIntent;
                }
            } else {
                rs7Var.F.icon = 17301642;
                rs7Var.k(resources.getString(2131689566));
                rs7Var.F.when = System.currentTimeMillis();
                rs7Var.g = pendingIntent;
                rs7Var.d(e2);
            }
            if (o2f.a()) {
                v2f.k(o2f.a());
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
                rs7Var.y = "com.google.android.gms.availability";
            }
            Notification b = rs7Var.b();
            if (i != 1 && i != 2 && i != 3) {
                i2 = 39789;
            } else {
                m45.a.set(false);
                i2 = 10436;
            }
            notificationManager.notify(i2, b);
        }
    }
}
