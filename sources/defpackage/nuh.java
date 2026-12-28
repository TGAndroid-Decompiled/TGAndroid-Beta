package defpackage;

import android.app.Activity;
import android.content.Context;
import android.content.Intent;
import android.net.Uri;
import org.telegram.messenger.a;
import org.telegram.ui.ActionBar.AlertDialog$Builder;
import org.telegram.ui.LaunchActivity;
public abstract class nuh {
    public static int a = 1500;

    public static boolean a() {
        Activity activity = LaunchActivity.N1;
        if (activity == null) {
            activity = nm.X(a.b);
        }
        if (activity == null) {
            return false;
        }
        return activity.shouldShowRequestPermissionRationale("android.permission.POST_NOTIFICATIONS");
    }

    public static void b(String[] strArr, String[] strArr2, d8f d8fVar) {
        Activity activity = LaunchActivity.N1;
        if (activity == null) {
            activity = nm.X(a.b);
        }
        if (activity == null) {
            return;
        }
        for (String str : strArr) {
            if (activity.checkSelfPermission(str) != 0) {
                for (String str2 : strArr) {
                    if (activity.shouldShowRequestPermissionRationale(str2)) {
                        AlertDialog$Builder alertDialog$Builder = new AlertDialog$Builder(0, null, activity);
                        int i = aje.F5;
                        alertDialog$Builder.l(2131624137, 72, aje.v0(null, i, false), null);
                        alertDialog$Builder.m(i, null);
                        alertDialog$Builder.a.X = nm.X2(ki6.M0(2131746874, null));
                        alertDialog$Builder.j(ki6.M0(2131746865, null), new hg(activity, (byte) 3));
                        alertDialog$Builder.g(ki6.M0(2131751695, null), null);
                        alertDialog$Builder.a.show();
                        d8fVar.a(Boolean.FALSE);
                        return;
                    }
                }
                e(strArr2, new lf8(strArr2, activity, d8fVar, (byte) 1));
                return;
            }
        }
        d8fVar.a(Boolean.TRUE);
    }

    public static void c(int i, int i2, String[] strArr, String[] strArr2, d8f d8fVar) {
        Activity activity = LaunchActivity.N1;
        if (activity == null) {
            activity = nm.X(a.b);
        }
        if (activity == null) {
            return;
        }
        for (String str : strArr) {
            if (activity.checkSelfPermission(str) == 0) {
                d8fVar.a(Boolean.TRUE);
                return;
            }
        }
        for (String str2 : strArr) {
            if (!activity.shouldShowRequestPermissionRationale(str2)) {
                AlertDialog$Builder alertDialog$Builder = new AlertDialog$Builder(0, null, activity);
                int i3 = aje.F5;
                alertDialog$Builder.l(i, 72, aje.v0(null, i3, false), null);
                alertDialog$Builder.m(i3, null);
                alertDialog$Builder.a.X = nm.X2(ki6.M0(i2, null));
                alertDialog$Builder.j(ki6.M0(2131746865, null), new hg(activity, (byte) 2));
                alertDialog$Builder.g(ki6.M0(2131751695, null), null);
                alertDialog$Builder.a.show();
                d8fVar.a(Boolean.FALSE);
                return;
            }
        }
        e(strArr2, new lf8(strArr2, activity, d8fVar, (byte) 0));
    }

    public static boolean d(String str) {
        Context context = LaunchActivity.N1;
        if (context == null) {
            context = nm.X(a.b);
        }
        if (context != null && context.checkSelfPermission(str) == 0) {
            return true;
        }
        return false;
    }

    public static void e(String[] strArr, d8f d8fVar) {
        Activity activity = LaunchActivity.N1;
        if (activity == null) {
            activity = nm.X(a.b);
        }
        if (activity == null) {
            return;
        }
        int i = a;
        a = i + 1;
        uv7[] uv7VarArr = {new mf8(i, d8fVar, uv7VarArr)};
        yv7.e().a(uv7VarArr[0], yv7.y5);
        activity.requestPermissions(strArr, i);
    }

    public static void f() {
        Activity activity = LaunchActivity.N1;
        if (activity == null) {
            activity = nm.X(a.b);
        }
        if (activity == null) {
            return;
        }
        Intent intent = new Intent("android.settings.APPLICATION_DETAILS_SETTINGS");
        intent.setData(Uri.parse("package:" + a.b.getPackageName()));
        try {
            activity.startActivity(intent);
        } catch (Exception e) {
            tg4.g(e, true);
        }
    }
}
