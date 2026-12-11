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
public final class l55 extends m55 {
    public static final Object d = new Object();
    public static final l55 e = new Object();
    public zd4 c;

    public static AlertDialog e(Activity activity, int i, igd igdVar, DialogInterface.OnCancelListener onCancelListener) {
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
        builder.setMessage(egd.b(activity, i));
        builder.setOnCancelListener(onCancelListener);
        String c = egd.c(activity, i);
        if (c != null) {
            builder.setPositiveButton(c, igdVar);
        }
        String a = egd.a(activity, i);
        if (a != null) {
            builder.setTitle(a);
        }
        Log.w("GoogleApiAvailability", gp9.k(i, "Creating dialog for Google Play services availability issue. ConnectionResult="), new IllegalArgumentException());
        return builder.create();
    }

    public static void h(Activity activity, AlertDialog alertDialog, String str, DialogInterface.OnCancelListener onCancelListener) {
        try {
            if (activity instanceof rs4) {
                tt4 s = ((rs4) activity).s();
                znb znbVar = new znb();
                f5f.i(alertDialog, "Cannot display null dialog");
                alertDialog.setOnCancelListener(null);
                alertDialog.setOnDismissListener(null);
                znbVar.B0 = alertDialog;
                znbVar.C0 = onCancelListener;
                znbVar.y0 = false;
                znbVar.z0 = true;
                s.getClass();
                se0 se0Var = new se0(s);
                se0Var.o = true;
                se0Var.f(0, znbVar, str);
                se0Var.e(false, true);
                return;
            }
        } catch (NoClassDefFoundError unused) {
        }
        FragmentManager fragmentManager = activity.getFragmentManager();
        ?? dialogFragment = new DialogFragment();
        f5f.i(alertDialog, "Cannot display null dialog");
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
        return super.c(context, m55.a);
    }

    public final void d(GoogleApiActivity googleApiActivity, int i, GoogleApiActivity googleApiActivity2) {
        AlertDialog e2 = e(googleApiActivity, i, new igd(super.a(i, googleApiActivity, "d"), googleApiActivity, (byte) 0), googleApiActivity2);
        if (e2 == null) {
            return;
        }
        h(googleApiActivity, e2, "GooglePlayServicesErrorDialog", googleApiActivity2);
    }

    public final void f(Activity activity, x86 x86Var, int i, DialogInterface.OnCancelListener onCancelListener) {
        AlertDialog e2 = e(activity, i, new igd(super.a(i, activity, "d"), x86Var, (byte) 1), onCancelListener);
        if (e2 == null) {
            return;
        }
        h(activity, e2, "GooglePlayServicesErrorDialog", onCancelListener);
    }

    public final void g(Context context, int i, PendingIntent pendingIntent) {
        String a;
        String e2;
        int i2;
        Log.w("GoogleApiAvailability", ah4.n(i, "GMS core API Availability. ConnectionResult=", ", tag=null"), new IllegalArgumentException());
        if (i == 18) {
            new agd(this, context).sendEmptyMessageDelayed(1, 120000L);
        } else if (pendingIntent == null) {
            if (i == 6) {
                Log.w("GoogleApiAvailability", "Missing resolution for ConnectionResult.RESOLUTION_REQUIRED. Call GoogleApiAvailability#showErrorNotification(Context, ConnectionResult) instead.");
            }
        } else {
            if (i == 6) {
                a = egd.f(context, "common_google_play_services_resolution_required_title");
            } else {
                a = egd.a(context, i);
            }
            if (a == null) {
                a = context.getResources().getString(2131689566);
            }
            if (i != 6 && i != 19) {
                e2 = egd.b(context, i);
            } else {
                e2 = egd.e(context, "common_google_play_services_resolution_required_text", egd.d(context));
            }
            Resources resources = context.getResources();
            Object systemService = context.getSystemService("notification");
            f5f.h(systemService);
            NotificationManager notificationManager = (NotificationManager) systemService;
            ev7 ev7Var = new ev7(context, null);
            ev7Var.t = true;
            ev7Var.f(16, true);
            ev7Var.e = ev7.c(a);
            zu7 zu7Var = new zu7((byte) 0);
            zu7Var.f = ev7.c(e2);
            ev7Var.i(zu7Var);
            PackageManager packageManager = context.getPackageManager();
            Boolean bool = fre.a;
            if (bool == null) {
                bool = Boolean.valueOf(packageManager.hasSystemFeature("android.hardware.type.watch"));
                fre.a = bool;
            }
            int i3 = 17301642;
            if (bool.booleanValue()) {
                int i4 = context.getApplicationInfo().icon;
                if (i4 != 0) {
                    i3 = i4;
                }
                ev7Var.F.icon = i3;
                ev7Var.j = 2;
                if (fre.a(context)) {
                    ev7Var.a(2131231014, pendingIntent, resources.getString(2131689574));
                } else {
                    ev7Var.g = pendingIntent;
                }
            } else {
                ev7Var.F.icon = 17301642;
                ev7Var.k(resources.getString(2131689566));
                ev7Var.F.when = System.currentTimeMillis();
                ev7Var.g = pendingIntent;
                ev7Var.d(e2);
            }
            if (a5f.a()) {
                f5f.k(a5f.a());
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
                ev7Var.y = "com.google.android.gms.availability";
            }
            Notification b = ev7Var.b();
            if (i != 1 && i != 2 && i != 3) {
                i2 = 39789;
            } else {
                f65.a.set(false);
                i2 = 10436;
            }
            notificationManager.notify(i2, b);
        }
    }
}
