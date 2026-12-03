package defpackage;

import android.app.Activity;
import android.content.Context;
import android.content.Intent;
import android.net.Uri;
import org.telegram.messenger.a;
import org.telegram.ui.ActionBar.AlertDialog$Builder;
import org.telegram.ui.LaunchActivity;
public abstract class h2f {
    public static int a = 1500;

    public static boolean a() {
        Activity activity = LaunchActivity.H1;
        if (activity == null) {
            activity = ol.X(a.b);
        }
        if (activity == null) {
            return false;
        }
        return activity.shouldShowRequestPermissionRationale("android.permission.POST_NOTIFICATIONS");
    }

    public static void b(String[] strArr, String[] strArr2, pic picVar) {
        Activity activity = LaunchActivity.H1;
        if (activity == null) {
            activity = ol.X(a.b);
        }
        if (activity == null) {
            return;
        }
        for (String str : strArr) {
            if (activity.checkSelfPermission(str) != 0) {
                for (String str2 : strArr) {
                    if (activity.shouldShowRequestPermissionRationale(str2)) {
                        AlertDialog$Builder alertDialog$Builder = new AlertDialog$Builder(0, null, activity);
                        int i = wtb.L5;
                        alertDialog$Builder.l(2131624119, 72, wtb.w0(null, i, false), null);
                        alertDialog$Builder.m(i, null);
                        alertDialog$Builder.a.U = ol.T2(of6.M0(2131747023, null));
                        alertDialog$Builder.j(of6.M0(2131747014, null), new ve(activity, (byte) 3));
                        alertDialog$Builder.g(of6.M0(2131751729, null), null);
                        alertDialog$Builder.a.show();
                        picVar.a(Boolean.FALSE);
                        return;
                    }
                }
                e(strArr2, new xb8(strArr2, activity, picVar, (byte) 1));
                return;
            }
        }
        picVar.a(Boolean.TRUE);
    }

    public static void c(int i, int i2, String[] strArr, String[] strArr2, pic picVar) {
        Activity activity = LaunchActivity.H1;
        if (activity == null) {
            activity = ol.X(a.b);
        }
        if (activity == null) {
            return;
        }
        for (String str : strArr) {
            if (activity.checkSelfPermission(str) == 0) {
                picVar.a(Boolean.TRUE);
                return;
            }
        }
        for (String str2 : strArr) {
            if (!activity.shouldShowRequestPermissionRationale(str2)) {
                AlertDialog$Builder alertDialog$Builder = new AlertDialog$Builder(0, null, activity);
                int i3 = wtb.L5;
                alertDialog$Builder.l(i, 72, wtb.w0(null, i3, false), null);
                alertDialog$Builder.m(i3, null);
                alertDialog$Builder.a.U = ol.T2(of6.M0(i2, null));
                alertDialog$Builder.j(of6.M0(2131747014, null), new ve(activity, (byte) 2));
                alertDialog$Builder.g(of6.M0(2131751729, null), null);
                alertDialog$Builder.a.show();
                picVar.a(Boolean.FALSE);
                return;
            }
        }
        e(strArr2, new xb8(strArr2, activity, picVar, (byte) 0));
    }

    public static boolean d(String str) {
        Context context = LaunchActivity.H1;
        if (context == null) {
            context = ol.X(a.b);
        }
        if (context != null && context.checkSelfPermission(str) == 0) {
            return true;
        }
        return false;
    }

    public static void e(String[] strArr, pic picVar) {
        Activity activity = LaunchActivity.H1;
        if (activity == null) {
            activity = ol.X(a.b);
        }
        if (activity == null) {
            return;
        }
        int i = a;
        a = i + 1;
        zr7[] zr7VarArr = {new yb8(i, picVar, zr7VarArr)};
        ds7.e().a(zr7VarArr[0], ds7.s5);
        activity.requestPermissions(strArr, i);
    }

    public static void f() {
        Activity activity = LaunchActivity.H1;
        if (activity == null) {
            activity = ol.X(a.b);
        }
        if (activity == null) {
            return;
        }
        Intent intent = new Intent("android.settings.APPLICATION_DETAILS_SETTINGS");
        intent.setData(Uri.parse("package:" + a.b.getPackageName()));
        try {
            activity.startActivity(intent);
        } catch (Exception e) {
            ue4.g(e, true);
        }
    }
}
