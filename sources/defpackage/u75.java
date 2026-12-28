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
public final class u75 extends v75 {
    public static final Object d = new Object();
    public static final u75 e = new Object();
    public hf4 c;

    public static AlertDialog e(Activity activity, int i, d5g d5gVar, DialogInterface.OnCancelListener onCancelListener) {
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
        builder.setMessage(z4g.b(activity, i));
        builder.setOnCancelListener(onCancelListener);
        String c = z4g.c(activity, i);
        if (c != null) {
            builder.setPositiveButton(c, d5gVar);
        }
        String a = z4g.a(activity, i);
        if (a != null) {
            builder.setTitle(a);
        }
        Log.w("GoogleApiAvailability", emb.j(i, "Creating dialog for Google Play services availability issue. ConnectionResult="), new IllegalArgumentException());
        return builder.create();
    }

    public static void h(Activity activity, AlertDialog alertDialog, String str, DialogInterface.OnCancelListener onCancelListener) {
        try {
            if (activity instanceof cu4) {
                cv4 s = ((cu4) activity).s();
                unb unbVar = new unb();
                dvh.i(alertDialog, "Cannot display null dialog");
                alertDialog.setOnCancelListener(null);
                alertDialog.setOnDismissListener(null);
                unbVar.E0 = alertDialog;
                unbVar.F0 = onCancelListener;
                unbVar.B0 = false;
                unbVar.C0 = true;
                s.getClass();
                jf0 jf0Var = new jf0(s);
                jf0Var.o = true;
                jf0Var.f(0, unbVar, str);
                jf0Var.e(false, true);
                return;
            }
        } catch (NoClassDefFoundError unused) {
        }
        FragmentManager fragmentManager = activity.getFragmentManager();
        ?? dialogFragment = new DialogFragment();
        dvh.i(alertDialog, "Cannot display null dialog");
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
        return super.c(context, v75.a);
    }

    public final void d(GoogleApiActivity googleApiActivity, int i, GoogleApiActivity googleApiActivity2) {
        AlertDialog e2 = e(googleApiActivity, i, new d5g(super.a(i, googleApiActivity, "d"), googleApiActivity, (byte) 0), googleApiActivity2);
        if (e2 == null) {
            return;
        }
        h(googleApiActivity, e2, "GooglePlayServicesErrorDialog", googleApiActivity2);
    }

    public final void f(Activity activity, ba6 ba6Var, int i, DialogInterface.OnCancelListener onCancelListener) {
        AlertDialog e2 = e(activity, i, new d5g(super.a(i, activity, "d"), ba6Var, (byte) 1), onCancelListener);
        if (e2 == null) {
            return;
        }
        h(activity, e2, "GooglePlayServicesErrorDialog", onCancelListener);
    }

    public final void g(Context context, int i, PendingIntent pendingIntent) {
        String a;
        String e2;
        int i2;
        Log.w("GoogleApiAvailability", rh4.p(i, "GMS core API Availability. ConnectionResult=", ", tag=null"), new IllegalArgumentException());
        if (i == 18) {
            new v4g(this, context).sendEmptyMessageDelayed(1, 120000L);
        } else if (pendingIntent == null) {
            if (i == 6) {
                Log.w("GoogleApiAvailability", "Missing resolution for ConnectionResult.RESOLUTION_REQUIRED. Call GoogleApiAvailability#showErrorNotification(Context, ConnectionResult) instead.");
            }
        } else {
            if (i == 6) {
                a = z4g.f(context, "common_google_play_services_resolution_required_title");
            } else {
                a = z4g.a(context, i);
            }
            if (a == null) {
                a = context.getResources().getString(2131689566);
            }
            if (i != 6 && i != 19) {
                e2 = z4g.b(context, i);
            } else {
                e2 = z4g.e(context, "common_google_play_services_resolution_required_text", z4g.d(context));
            }
            Resources resources = context.getResources();
            Object systemService = context.getSystemService("notification");
            dvh.h(systemService);
            NotificationManager notificationManager = (NotificationManager) systemService;
            lw7 lw7Var = new lw7(context, null);
            lw7Var.t = true;
            lw7Var.f(16, true);
            lw7Var.e = lw7.c(a);
            gw7 gw7Var = new gw7((byte) 0);
            gw7Var.f = lw7.c(e2);
            lw7Var.i(gw7Var);
            PackageManager packageManager = context.getPackageManager();
            Boolean bool = bhh.a;
            if (bool == null) {
                bool = Boolean.valueOf(packageManager.hasSystemFeature("android.hardware.type.watch"));
                bhh.a = bool;
            }
            int i3 = 17301642;
            if (bool.booleanValue()) {
                int i4 = context.getApplicationInfo().icon;
                if (i4 != 0) {
                    i3 = i4;
                }
                lw7Var.F.icon = i3;
                lw7Var.j = 2;
                if (bhh.a(context)) {
                    lw7Var.a(2131231015, pendingIntent, resources.getString(2131689574));
                } else {
                    lw7Var.g = pendingIntent;
                }
            } else {
                lw7Var.F.icon = 17301642;
                lw7Var.k(resources.getString(2131689566));
                lw7Var.F.when = System.currentTimeMillis();
                lw7Var.g = pendingIntent;
                lw7Var.d(e2);
            }
            if (suh.a()) {
                dvh.k(suh.a());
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
                lw7Var.y = "com.google.android.gms.availability";
            }
            Notification b = lw7Var.b();
            if (i != 1 && i != 2 && i != 3) {
                i2 = 39789;
            } else {
                o85.a.set(false);
                i2 = 10436;
            }
            notificationManager.notify(i2, b);
        }
    }
}
