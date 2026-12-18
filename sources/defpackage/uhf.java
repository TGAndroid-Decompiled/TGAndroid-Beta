package defpackage;

import android.app.Activity;
import android.content.Context;
import android.content.Intent;
import android.net.Uri;
import org.telegram.messenger.a;
import org.telegram.ui.ActionBar.AlertDialog$Builder;
import org.telegram.ui.LaunchActivity;
public abstract class uhf {
    public static int a = 1500;

    public static boolean a() {
        Activity activity = LaunchActivity.L1;
        if (activity == null) {
            activity = cm.X(a.b);
        }
        if (activity == null) {
            return false;
        }
        return activity.shouldShowRequestPermissionRationale("android.permission.POST_NOTIFICATIONS");
    }

    public static void b(String[] strArr, String[] strArr2, yvc yvcVar) {
        Activity activity = LaunchActivity.L1;
        if (activity == null) {
            activity = cm.X(a.b);
        }
        if (activity == null) {
            return;
        }
        for (String str : strArr) {
            if (activity.checkSelfPermission(str) != 0) {
                for (String str2 : strArr) {
                    if (activity.shouldShowRequestPermissionRationale(str2)) {
                        AlertDialog$Builder alertDialog$Builder = new AlertDialog$Builder(0, null, activity);
                        int i = j6c.F5;
                        alertDialog$Builder.l(2131624136, 72, j6c.v0(null, i, false), null);
                        alertDialog$Builder.m(i, null);
                        alertDialog$Builder.a.X = cm.V2(on6.M0(2131746915, null));
                        alertDialog$Builder.j(on6.M0(2131746906, null), new kf(activity, (byte) 3));
                        alertDialog$Builder.g(on6.M0(2131751731, null), null);
                        alertDialog$Builder.a.show();
                        yvcVar.a(Boolean.FALSE);
                        return;
                    }
                }
                e(strArr2, new hm8(strArr2, activity, yvcVar, (byte) 1));
                return;
            }
        }
        yvcVar.a(Boolean.TRUE);
    }

    public static void c(int i, int i2, String[] strArr, String[] strArr2, yvc yvcVar) {
        Activity activity = LaunchActivity.L1;
        if (activity == null) {
            activity = cm.X(a.b);
        }
        if (activity == null) {
            return;
        }
        for (String str : strArr) {
            if (activity.checkSelfPermission(str) == 0) {
                yvcVar.a(Boolean.TRUE);
                return;
            }
        }
        for (String str2 : strArr) {
            if (!activity.shouldShowRequestPermissionRationale(str2)) {
                AlertDialog$Builder alertDialog$Builder = new AlertDialog$Builder(0, null, activity);
                int i3 = j6c.F5;
                alertDialog$Builder.l(i, 72, j6c.v0(null, i3, false), null);
                alertDialog$Builder.m(i3, null);
                alertDialog$Builder.a.X = cm.V2(on6.M0(i2, null));
                alertDialog$Builder.j(on6.M0(2131746906, null), new kf(activity, (byte) 2));
                alertDialog$Builder.g(on6.M0(2131751731, null), null);
                alertDialog$Builder.a.show();
                yvcVar.a(Boolean.FALSE);
                return;
            }
        }
        e(strArr2, new hm8(strArr2, activity, yvcVar, (byte) 0));
    }

    public static boolean d(String str) {
        Context context = LaunchActivity.L1;
        if (context == null) {
            context = cm.X(a.b);
        }
        if (context != null && context.checkSelfPermission(str) == 0) {
            return true;
        }
        return false;
    }

    public static void e(String[] strArr, yvc yvcVar) {
        Activity activity = LaunchActivity.L1;
        if (activity == null) {
            activity = cm.X(a.b);
        }
        if (activity == null) {
            return;
        }
        int i = a;
        a = i + 1;
        r18[] r18VarArr = {new im8(i, yvcVar, r18VarArr)};
        v18.e().a(r18VarArr[0], v18.u5);
        activity.requestPermissions(strArr, i);
    }

    public static void f() {
        Activity activity = LaunchActivity.L1;
        if (activity == null) {
            activity = cm.X(a.b);
        }
        if (activity == null) {
            return;
        }
        Intent intent = new Intent("android.settings.APPLICATION_DETAILS_SETTINGS");
        intent.setData(Uri.parse("package:" + a.b.getPackageName()));
        try {
            activity.startActivity(intent);
        } catch (Exception e) {
            pj4.g(e, true);
        }
    }
}
