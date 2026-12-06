package defpackage;

import android.app.Activity;
import android.content.Context;
import android.content.Intent;
import android.net.Uri;
import org.telegram.messenger.a;
import org.telegram.ui.ActionBar.AlertDialog$Builder;
import org.telegram.ui.LaunchActivity;
public abstract class h4f {
    public static int a = 1500;

    public static boolean a() {
        Activity activity = LaunchActivity.H1;
        if (activity == null) {
            activity = ul.X(a.b);
        }
        if (activity == null) {
            return false;
        }
        return activity.shouldShowRequestPermissionRationale("android.permission.POST_NOTIFICATIONS");
    }

    public static void b(String[] strArr, String[] strArr2, mkc mkcVar) {
        Activity activity = LaunchActivity.H1;
        if (activity == null) {
            activity = ul.X(a.b);
        }
        if (activity == null) {
            return;
        }
        for (String str : strArr) {
            if (activity.checkSelfPermission(str) != 0) {
                for (String str2 : strArr) {
                    if (activity.shouldShowRequestPermissionRationale(str2)) {
                        AlertDialog$Builder alertDialog$Builder = new AlertDialog$Builder(0, null, activity);
                        int i = svb.L5;
                        alertDialog$Builder.l(2131624120, 72, svb.x0(null, i, false), null);
                        alertDialog$Builder.m(i, null);
                        alertDialog$Builder.a.U = ul.U2(fg6.M0(2131746984, null));
                        alertDialog$Builder.j(fg6.M0(2131746975, null), new cf(activity, (byte) 3));
                        alertDialog$Builder.g(fg6.M0(2131751730, null), null);
                        alertDialog$Builder.a.show();
                        mkcVar.a(Boolean.FALSE);
                        return;
                    }
                }
                e(strArr2, new nd8(strArr2, activity, mkcVar, (byte) 1));
                return;
            }
        }
        mkcVar.a(Boolean.TRUE);
    }

    public static void c(int i, int i2, String[] strArr, String[] strArr2, mkc mkcVar) {
        Activity activity = LaunchActivity.H1;
        if (activity == null) {
            activity = ul.X(a.b);
        }
        if (activity == null) {
            return;
        }
        for (String str : strArr) {
            if (activity.checkSelfPermission(str) == 0) {
                mkcVar.a(Boolean.TRUE);
                return;
            }
        }
        for (String str2 : strArr) {
            if (!activity.shouldShowRequestPermissionRationale(str2)) {
                AlertDialog$Builder alertDialog$Builder = new AlertDialog$Builder(0, null, activity);
                int i3 = svb.L5;
                alertDialog$Builder.l(i, 72, svb.x0(null, i3, false), null);
                alertDialog$Builder.m(i3, null);
                alertDialog$Builder.a.U = ul.U2(fg6.M0(i2, null));
                alertDialog$Builder.j(fg6.M0(2131746975, null), new cf(activity, (byte) 2));
                alertDialog$Builder.g(fg6.M0(2131751730, null), null);
                alertDialog$Builder.a.show();
                mkcVar.a(Boolean.FALSE);
                return;
            }
        }
        e(strArr2, new nd8(strArr2, activity, mkcVar, (byte) 0));
    }

    public static boolean d(String str) {
        Context context = LaunchActivity.H1;
        if (context == null) {
            context = ul.X(a.b);
        }
        if (context != null && context.checkSelfPermission(str) == 0) {
            return true;
        }
        return false;
    }

    public static void e(String[] strArr, mkc mkcVar) {
        Activity activity = LaunchActivity.H1;
        if (activity == null) {
            activity = ul.X(a.b);
        }
        if (activity == null) {
            return;
        }
        int i = a;
        a = i + 1;
        ut7[] ut7VarArr = {new od8(i, mkcVar, ut7VarArr)};
        yt7.e().a(ut7VarArr[0], yt7.u5);
        activity.requestPermissions(strArr, i);
    }

    public static void f() {
        Activity activity = LaunchActivity.H1;
        if (activity == null) {
            activity = ul.X(a.b);
        }
        if (activity == null) {
            return;
        }
        Intent intent = new Intent("android.settings.APPLICATION_DETAILS_SETTINGS");
        intent.setData(Uri.parse("package:" + a.b.getPackageName()));
        try {
            activity.startActivity(intent);
        } catch (Exception e) {
            if4.g(e, true);
        }
    }
}
