package defpackage;

import android.app.Activity;
import android.content.Context;
import android.content.Intent;
import android.net.Uri;
import org.telegram.messenger.a;
import org.telegram.ui.ActionBar.AlertDialog$Builder;
import org.telegram.ui.LaunchActivity;
public abstract class kye {
    public static int a = 1500;

    public static boolean a() {
        Activity activity = LaunchActivity.H1;
        if (activity == null) {
            activity = gl.X(a.b);
        }
        if (activity == null) {
            return false;
        }
        return activity.shouldShowRequestPermissionRationale("android.permission.POST_NOTIFICATIONS");
    }

    public static void b(String[] strArr, String[] strArr2, gfc gfcVar) {
        Activity activity = LaunchActivity.H1;
        if (activity == null) {
            activity = gl.X(a.b);
        }
        if (activity == null) {
            return;
        }
        for (String str : strArr) {
            if (activity.checkSelfPermission(str) != 0) {
                for (String str2 : strArr) {
                    if (activity.shouldShowRequestPermissionRationale(str2)) {
                        AlertDialog$Builder alertDialog$Builder = new AlertDialog$Builder(0, null, activity);
                        int i = pqb.L5;
                        alertDialog$Builder.l(2131624119, 72, pqb.w0(null, i, false), null);
                        alertDialog$Builder.m(i, null);
                        alertDialog$Builder.a.U = gl.T2(sc6.M0(2131747028, null));
                        alertDialog$Builder.j(sc6.M0(2131747019, null), new ne(activity, (byte) 3));
                        alertDialog$Builder.g(sc6.M0(2131751729, null), null);
                        alertDialog$Builder.a.show();
                        gfcVar.a(Boolean.FALSE);
                        return;
                    }
                }
                e(strArr2, new w88(strArr2, activity, gfcVar, (byte) 1));
                return;
            }
        }
        gfcVar.a(Boolean.TRUE);
    }

    public static void c(int i, int i2, String[] strArr, String[] strArr2, gfc gfcVar) {
        Activity activity = LaunchActivity.H1;
        if (activity == null) {
            activity = gl.X(a.b);
        }
        if (activity == null) {
            return;
        }
        for (String str : strArr) {
            if (activity.checkSelfPermission(str) == 0) {
                gfcVar.a(Boolean.TRUE);
                return;
            }
        }
        for (String str2 : strArr) {
            if (!activity.shouldShowRequestPermissionRationale(str2)) {
                AlertDialog$Builder alertDialog$Builder = new AlertDialog$Builder(0, null, activity);
                int i3 = pqb.L5;
                alertDialog$Builder.l(i, 72, pqb.w0(null, i3, false), null);
                alertDialog$Builder.m(i3, null);
                alertDialog$Builder.a.U = gl.T2(sc6.M0(i2, null));
                alertDialog$Builder.j(sc6.M0(2131747019, null), new ne(activity, (byte) 2));
                alertDialog$Builder.g(sc6.M0(2131751729, null), null);
                alertDialog$Builder.a.show();
                gfcVar.a(Boolean.FALSE);
                return;
            }
        }
        e(strArr2, new w88(strArr2, activity, gfcVar, (byte) 0));
    }

    public static boolean d(String str) {
        Context context = LaunchActivity.H1;
        if (context == null) {
            context = gl.X(a.b);
        }
        if (context != null && context.checkSelfPermission(str) == 0) {
            return true;
        }
        return false;
    }

    public static void e(String[] strArr, gfc gfcVar) {
        Activity activity = LaunchActivity.H1;
        if (activity == null) {
            activity = gl.X(a.b);
        }
        if (activity == null) {
            return;
        }
        int i = a;
        a = i + 1;
        ap7[] ap7VarArr = {new x88(i, gfcVar, ap7VarArr)};
        ep7.e().a(ap7VarArr[0], ep7.s5);
        activity.requestPermissions(strArr, i);
    }

    public static void f() {
        Activity activity = LaunchActivity.H1;
        if (activity == null) {
            activity = gl.X(a.b);
        }
        if (activity == null) {
            return;
        }
        Intent intent = new Intent("android.settings.APPLICATION_DETAILS_SETTINGS");
        intent.setData(Uri.parse("package:" + a.b.getPackageName()));
        try {
            activity.startActivity(intent);
        } catch (Exception e) {
            yc4.g(e, true);
        }
    }
}
