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
public final class cc5 extends dc5 {
    public static final Object d = new Object();
    public static final cc5 e = new Object();
    public hj4 c;

    public static AlertDialog e(Activity activity, int i, nvd nvdVar, DialogInterface.OnCancelListener onCancelListener) {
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
        builder.setMessage(jvd.b(activity, i));
        builder.setOnCancelListener(onCancelListener);
        String c = jvd.c(activity, i);
        if (c != null) {
            builder.setPositiveButton(c, nvdVar);
        }
        String a = jvd.a(activity, i);
        if (a != null) {
            builder.setTitle(a);
        }
        Log.w("GoogleApiAvailability", dg9.m(i, "Creating dialog for Google Play services availability issue. ConnectionResult="), new IllegalArgumentException());
        return builder.create();
    }

    public static void h(Activity activity, AlertDialog alertDialog, String str, DialogInterface.OnCancelListener onCancelListener) {
        try {
            if (activity instanceof hy4) {
                iz4 s = ((hy4) activity).s();
                zzb zzbVar = new zzb();
                zkf.i(alertDialog, "Cannot display null dialog");
                alertDialog.setOnCancelListener(null);
                alertDialog.setOnDismissListener(null);
                zzbVar.E0 = alertDialog;
                zzbVar.F0 = onCancelListener;
                zzbVar.B0 = false;
                zzbVar.C0 = true;
                s.getClass();
                eg0 eg0Var = new eg0(s);
                eg0Var.o = true;
                eg0Var.f(0, zzbVar, str);
                eg0Var.e(false, true);
                return;
            }
        } catch (NoClassDefFoundError unused) {
        }
        FragmentManager fragmentManager = activity.getFragmentManager();
        ?? dialogFragment = new DialogFragment();
        zkf.i(alertDialog, "Cannot display null dialog");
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
        return super.c(context, dc5.a);
    }

    public final void d(GoogleApiActivity googleApiActivity, int i, GoogleApiActivity googleApiActivity2) {
        AlertDialog e2 = e(googleApiActivity, i, new nvd(super.a(i, googleApiActivity, "d"), googleApiActivity, (byte) 0), googleApiActivity2);
        if (e2 == null) {
            return;
        }
        h(googleApiActivity, e2, "GooglePlayServicesErrorDialog", googleApiActivity2);
    }

    public final void f(Activity activity, lg6 lg6Var, int i, DialogInterface.OnCancelListener onCancelListener) {
        AlertDialog e2 = e(activity, i, new nvd(super.a(i, activity, "d"), lg6Var, (byte) 1), onCancelListener);
        if (e2 == null) {
            return;
        }
        h(activity, e2, "GooglePlayServicesErrorDialog", onCancelListener);
    }

    public final void g(Context context, int i, PendingIntent pendingIntent) {
        String a;
        String e2;
        int i2;
        Log.w("GoogleApiAvailability", rl4.p(i, "GMS core API Availability. ConnectionResult=", ", tag=null"), new IllegalArgumentException());
        if (i == 18) {
            new fvd(this, context).sendEmptyMessageDelayed(1, 120000L);
        } else if (pendingIntent == null) {
            if (i == 6) {
                Log.w("GoogleApiAvailability", "Missing resolution for ConnectionResult.RESOLUTION_REQUIRED. Call GoogleApiAvailability#showErrorNotification(Context, ConnectionResult) instead.");
            }
        } else {
            if (i == 6) {
                a = jvd.f(context, "common_google_play_services_resolution_required_title");
            } else {
                a = jvd.a(context, i);
            }
            if (a == null) {
                a = context.getResources().getString(2131689566);
            }
            if (i != 6 && i != 19) {
                e2 = jvd.b(context, i);
            } else {
                e2 = jvd.e(context, "common_google_play_services_resolution_required_text", jvd.d(context));
            }
            Resources resources = context.getResources();
            Object systemService = context.getSystemService("notification");
            zkf.h(systemService);
            NotificationManager notificationManager = (NotificationManager) systemService;
            w38 w38Var = new w38(context, null);
            w38Var.t = true;
            w38Var.f(16, true);
            w38Var.e = w38.c(a);
            r38 r38Var = new r38((byte) 0);
            r38Var.f = w38.c(e2);
            w38Var.i(r38Var);
            PackageManager packageManager = context.getPackageManager();
            Boolean bool = y6f.a;
            if (bool == null) {
                bool = Boolean.valueOf(packageManager.hasSystemFeature("android.hardware.type.watch"));
                y6f.a = bool;
            }
            int i3 = 17301642;
            if (bool.booleanValue()) {
                int i4 = context.getApplicationInfo().icon;
                if (i4 != 0) {
                    i3 = i4;
                }
                w38Var.F.icon = i3;
                w38Var.j = 2;
                if (y6f.a(context)) {
                    w38Var.a(2131231015, pendingIntent, resources.getString(2131689574));
                } else {
                    w38Var.g = pendingIntent;
                }
            } else {
                w38Var.F.icon = 17301642;
                w38Var.k(resources.getString(2131689566));
                w38Var.F.when = System.currentTimeMillis();
                w38Var.g = pendingIntent;
                w38Var.d(e2);
            }
            if (vkf.a()) {
                zkf.k(vkf.a());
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
                w38Var.y = "com.google.android.gms.availability";
            }
            Notification b = w38Var.b();
            if (i != 1 && i != 2 && i != 3) {
                i2 = 39789;
            } else {
                xc5.a.set(false);
                i2 = 10436;
            }
            notificationManager.notify(i2, b);
        }
    }
}
