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
public final class ua5 extends va5 {
    public static final Object d = new Object();
    public static final ua5 e = new Object();
    public di4 c;

    public static AlertDialog e(Activity activity, int i, atd atdVar, DialogInterface.OnCancelListener onCancelListener) {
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
        builder.setMessage(wsd.b(activity, i));
        builder.setOnCancelListener(onCancelListener);
        String c = wsd.c(activity, i);
        if (c != null) {
            builder.setPositiveButton(c, atdVar);
        }
        String a = wsd.a(activity, i);
        if (a != null) {
            builder.setTitle(a);
        }
        Log.w("GoogleApiAvailability", le9.l(i, "Creating dialog for Google Play services availability issue. ConnectionResult="), new IllegalArgumentException());
        return builder.create();
    }

    public static void h(Activity activity, AlertDialog alertDialog, String str, DialogInterface.OnCancelListener onCancelListener) {
        try {
            if (activity instanceof dx4) {
                ey4 s = ((dx4) activity).s();
                wxb wxbVar = new wxb();
                mif.i(alertDialog, "Cannot display null dialog");
                alertDialog.setOnCancelListener(null);
                alertDialog.setOnDismissListener(null);
                wxbVar.E0 = alertDialog;
                wxbVar.F0 = onCancelListener;
                wxbVar.B0 = false;
                wxbVar.C0 = true;
                s.getClass();
                ef0 ef0Var = new ef0(s);
                ef0Var.o = true;
                ef0Var.f(0, wxbVar, str);
                ef0Var.e(false, true);
                return;
            }
        } catch (NoClassDefFoundError unused) {
        }
        FragmentManager fragmentManager = activity.getFragmentManager();
        ?? dialogFragment = new DialogFragment();
        mif.i(alertDialog, "Cannot display null dialog");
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
        return super.c(context, va5.a);
    }

    public final void d(GoogleApiActivity googleApiActivity, int i, GoogleApiActivity googleApiActivity2) {
        AlertDialog e2 = e(googleApiActivity, i, new atd(super.a(i, googleApiActivity, "d"), googleApiActivity, (byte) 0), googleApiActivity2);
        if (e2 == null) {
            return;
        }
        h(googleApiActivity, e2, "GooglePlayServicesErrorDialog", googleApiActivity2);
    }

    public final void f(Activity activity, cf6 cf6Var, int i, DialogInterface.OnCancelListener onCancelListener) {
        AlertDialog e2 = e(activity, i, new atd(super.a(i, activity, "d"), cf6Var, (byte) 1), onCancelListener);
        if (e2 == null) {
            return;
        }
        h(activity, e2, "GooglePlayServicesErrorDialog", onCancelListener);
    }

    public final void g(Context context, int i, PendingIntent pendingIntent) {
        String a;
        String e2;
        int i2;
        Log.w("GoogleApiAvailability", nk4.p(i, "GMS core API Availability. ConnectionResult=", ", tag=null"), new IllegalArgumentException());
        if (i == 18) {
            new ssd(this, context).sendEmptyMessageDelayed(1, 120000L);
        } else if (pendingIntent == null) {
            if (i == 6) {
                Log.w("GoogleApiAvailability", "Missing resolution for ConnectionResult.RESOLUTION_REQUIRED. Call GoogleApiAvailability#showErrorNotification(Context, ConnectionResult) instead.");
            }
        } else {
            if (i == 6) {
                a = wsd.f(context, "common_google_play_services_resolution_required_title");
            } else {
                a = wsd.a(context, i);
            }
            if (a == null) {
                a = context.getResources().getString(2131689566);
            }
            if (i != 6 && i != 19) {
                e2 = wsd.b(context, i);
            } else {
                e2 = wsd.e(context, "common_google_play_services_resolution_required_text", wsd.d(context));
            }
            Resources resources = context.getResources();
            Object systemService = context.getSystemService("notification");
            mif.h(systemService);
            NotificationManager notificationManager = (NotificationManager) systemService;
            i28 i28Var = new i28(context, null);
            i28Var.t = true;
            i28Var.f(16, true);
            i28Var.e = i28.c(a);
            d28 d28Var = new d28((byte) 0);
            d28Var.f = i28.c(e2);
            i28Var.i(d28Var);
            PackageManager packageManager = context.getPackageManager();
            Boolean bool = l4f.a;
            if (bool == null) {
                bool = Boolean.valueOf(packageManager.hasSystemFeature("android.hardware.type.watch"));
                l4f.a = bool;
            }
            int i3 = 17301642;
            if (bool.booleanValue()) {
                int i4 = context.getApplicationInfo().icon;
                if (i4 != 0) {
                    i3 = i4;
                }
                i28Var.F.icon = i3;
                i28Var.j = 2;
                if (l4f.a(context)) {
                    i28Var.a(2131231014, pendingIntent, resources.getString(2131689574));
                } else {
                    i28Var.g = pendingIntent;
                }
            } else {
                i28Var.F.icon = 17301642;
                i28Var.k(resources.getString(2131689566));
                i28Var.F.when = System.currentTimeMillis();
                i28Var.g = pendingIntent;
                i28Var.d(e2);
            }
            if (iif.a()) {
                mif.k(iif.a());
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
                i28Var.y = "com.google.android.gms.availability";
            }
            Notification b = i28Var.b();
            if (i != 1 && i != 2 && i != 3) {
                i2 = 39789;
            } else {
                ob5.a.set(false);
                i2 = 10436;
            }
            notificationManager.notify(i2, b);
        }
    }
}
