package defpackage;

import android.app.Activity;
import android.content.Context;
import android.content.Intent;
import android.net.Uri;
import org.telegram.messenger.a;
import org.telegram.ui.ActionBar.AlertDialog$Builder;
import org.telegram.ui.LaunchActivity;
public abstract class e0f {
    public static int a = 1500;

    public static boolean a() {
        Activity activity = LaunchActivity.H1;
        if (activity == null) {
            activity = hl.X(a.b);
        }
        if (activity == null) {
            return false;
        }
        return activity.shouldShowRequestPermissionRationale("android.permission.POST_NOTIFICATIONS");
    }

    public static void b(String[] strArr, String[] strArr2, ngc ngcVar) {
        Activity activity = LaunchActivity.H1;
        if (activity == null) {
            activity = hl.X(a.b);
        }
        if (activity == null) {
            return;
        }
        for (String str : strArr) {
            if (activity.checkSelfPermission(str) != 0) {
                for (String str2 : strArr) {
                    if (activity.shouldShowRequestPermissionRationale(str2)) {
                        AlertDialog$Builder alertDialog$Builder = new AlertDialog$Builder(0, null, activity);
                        int i = xrb.L5;
                        alertDialog$Builder.l(2131624119, 72, xrb.w0(null, i, false), null);
                        alertDialog$Builder.m(i, null);
                        alertDialog$Builder.a.U = hl.T2(xd6.M0(2131747028, null));
                        alertDialog$Builder.j(xd6.M0(2131747019, null), new oe(activity, (byte) 3));
                        alertDialog$Builder.g(xd6.M0(2131751729, null), null);
                        alertDialog$Builder.a.show();
                        ngcVar.a(Boolean.FALSE);
                        return;
                    }
                }
                e(strArr2, new da8(strArr2, activity, ngcVar, (byte) 1));
                return;
            }
        }
        ngcVar.a(Boolean.TRUE);
    }

    public static void c(int i, int i2, String[] strArr, String[] strArr2, ngc ngcVar) {
        Activity activity = LaunchActivity.H1;
        if (activity == null) {
            activity = hl.X(a.b);
        }
        if (activity == null) {
            return;
        }
        for (String str : strArr) {
            if (activity.checkSelfPermission(str) == 0) {
                ngcVar.a(Boolean.TRUE);
                return;
            }
        }
        for (String str2 : strArr) {
            if (!activity.shouldShowRequestPermissionRationale(str2)) {
                AlertDialog$Builder alertDialog$Builder = new AlertDialog$Builder(0, null, activity);
                int i3 = xrb.L5;
                alertDialog$Builder.l(i, 72, xrb.w0(null, i3, false), null);
                alertDialog$Builder.m(i3, null);
                alertDialog$Builder.a.U = hl.T2(xd6.M0(i2, null));
                alertDialog$Builder.j(xd6.M0(2131747019, null), new oe(activity, (byte) 2));
                alertDialog$Builder.g(xd6.M0(2131751729, null), null);
                alertDialog$Builder.a.show();
                ngcVar.a(Boolean.FALSE);
                return;
            }
        }
        e(strArr2, new da8(strArr2, activity, ngcVar, (byte) 0));
    }

    public static boolean d(String str) {
        Context context = LaunchActivity.H1;
        if (context == null) {
            context = hl.X(a.b);
        }
        if (context != null && context.checkSelfPermission(str) == 0) {
            return true;
        }
        return false;
    }

    public static void e(String[] strArr, ngc ngcVar) {
        Activity activity = LaunchActivity.H1;
        if (activity == null) {
            activity = hl.X(a.b);
        }
        if (activity == null) {
            return;
        }
        int i = a;
        a = i + 1;
        hq7[] hq7VarArr = {new ea8(i, ngcVar, hq7VarArr)};
        lq7.e().a(hq7VarArr[0], lq7.s5);
        activity.requestPermissions(strArr, i);
    }

    public static void f() {
        Activity activity = LaunchActivity.H1;
        if (activity == null) {
            activity = hl.X(a.b);
        }
        if (activity == null) {
            return;
        }
        Intent intent = new Intent("android.settings.APPLICATION_DETAILS_SETTINGS");
        intent.setData(Uri.parse("package:" + a.b.getPackageName()));
        try {
            activity.startActivity(intent);
        } catch (Exception e) {
            ed4.g(e, true);
        }
    }
}
