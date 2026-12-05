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
public final class b45 extends c45 {
    public static final Object d = new Object();
    public static final b45 e = new Object();
    public sd4 c;

    public static AlertDialog e(Activity activity, int i, qfd qfdVar, DialogInterface.OnCancelListener onCancelListener) {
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
        builder.setMessage(mfd.b(activity, i));
        builder.setOnCancelListener(onCancelListener);
        String c = mfd.c(activity, i);
        if (c != null) {
            builder.setPositiveButton(c, qfdVar);
        }
        String a = mfd.a(activity, i);
        if (a != null) {
            builder.setTitle(a);
        }
        Log.w("GoogleApiAvailability", io9.j(i, "Creating dialog for Google Play services availability issue. ConnectionResult="), new IllegalArgumentException());
        return builder.create();
    }

    public static void h(Activity activity, AlertDialog alertDialog, String str, DialogInterface.OnCancelListener onCancelListener) {
        try {
            if (activity instanceof ls4) {
                mt4 u = ((ls4) activity).u();
                zmb zmbVar = new zmb();
                n4f.i(alertDialog, "Cannot display null dialog");
                alertDialog.setOnCancelListener(null);
                alertDialog.setOnDismissListener(null);
                zmbVar.B0 = alertDialog;
                zmbVar.C0 = onCancelListener;
                zmbVar.y0 = false;
                zmbVar.z0 = true;
                u.getClass();
                ie0 ie0Var = new ie0(u);
                ie0Var.o = true;
                ie0Var.f(0, zmbVar, str);
                ie0Var.e(false, true);
                return;
            }
        } catch (NoClassDefFoundError unused) {
        }
        FragmentManager fragmentManager = activity.getFragmentManager();
        ?? dialogFragment = new DialogFragment();
        n4f.i(alertDialog, "Cannot display null dialog");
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
        return super.c(context, c45.a);
    }

    public final void d(GoogleApiActivity googleApiActivity, int i, GoogleApiActivity googleApiActivity2) {
        AlertDialog e2 = e(googleApiActivity, i, new qfd(super.a(i, googleApiActivity, "d"), googleApiActivity, (byte) 0), googleApiActivity2);
        if (e2 == null) {
            return;
        }
        h(googleApiActivity, e2, "GooglePlayServicesErrorDialog", googleApiActivity2);
    }

    public final void f(Activity activity, n76 n76Var, int i, DialogInterface.OnCancelListener onCancelListener) {
        AlertDialog e2 = e(activity, i, new qfd(super.a(i, activity, "d"), n76Var, (byte) 1), onCancelListener);
        if (e2 == null) {
            return;
        }
        h(activity, e2, "GooglePlayServicesErrorDialog", onCancelListener);
    }

    public final void g(Context context, int i, PendingIntent pendingIntent) {
        String a;
        String e2;
        int i2;
        Log.w("GoogleApiAvailability", tg4.o(i, "GMS core API Availability. ConnectionResult=", ", tag=null"), new IllegalArgumentException());
        if (i == 18) {
            new ifd(this, context).sendEmptyMessageDelayed(1, 120000L);
        } else if (pendingIntent == null) {
            if (i == 6) {
                Log.w("GoogleApiAvailability", "Missing resolution for ConnectionResult.RESOLUTION_REQUIRED. Call GoogleApiAvailability#showErrorNotification(Context, ConnectionResult) instead.");
            }
        } else {
            if (i == 6) {
                a = mfd.f(context, "common_google_play_services_resolution_required_title");
            } else {
                a = mfd.a(context, i);
            }
            if (a == null) {
                a = context.getResources().getString(2131689566);
            }
            if (i != 6 && i != 19) {
                e2 = mfd.b(context, i);
            } else {
                e2 = mfd.e(context, "common_google_play_services_resolution_required_text", mfd.d(context));
            }
            Resources resources = context.getResources();
            Object systemService = context.getSystemService("notification");
            n4f.h(systemService);
            NotificationManager notificationManager = (NotificationManager) systemService;
            eu7 eu7Var = new eu7(context, null);
            eu7Var.t = true;
            eu7Var.f(16, true);
            eu7Var.e = eu7.c(a);
            zt7 zt7Var = new zt7((byte) 0);
            zt7Var.f = eu7.c(e2);
            eu7Var.i(zt7Var);
            PackageManager packageManager = context.getPackageManager();
            Boolean bool = pqe.a;
            if (bool == null) {
                bool = Boolean.valueOf(packageManager.hasSystemFeature("android.hardware.type.watch"));
                pqe.a = bool;
            }
            int i3 = 17301642;
            if (bool.booleanValue()) {
                int i4 = context.getApplicationInfo().icon;
                if (i4 != 0) {
                    i3 = i4;
                }
                eu7Var.F.icon = i3;
                eu7Var.j = 2;
                if (pqe.a(context)) {
                    eu7Var.a(2131231014, pendingIntent, resources.getString(2131689574));
                } else {
                    eu7Var.g = pendingIntent;
                }
            } else {
                eu7Var.F.icon = 17301642;
                eu7Var.k(resources.getString(2131689566));
                eu7Var.F.when = System.currentTimeMillis();
                eu7Var.g = pendingIntent;
                eu7Var.d(e2);
            }
            if (i4f.a()) {
                n4f.k(i4f.a());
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
                eu7Var.y = "com.google.android.gms.availability";
            }
            Notification b = eu7Var.b();
            if (i != 1 && i != 2 && i != 3) {
                i2 = 39789;
            } else {
                v45.a.set(false);
                i2 = 10436;
            }
            notificationManager.notify(i2, b);
        }
    }
}
