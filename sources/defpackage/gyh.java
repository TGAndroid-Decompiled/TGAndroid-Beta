package defpackage;

import android.app.Activity;
import android.content.Context;
import android.content.Intent;
import android.net.Uri;
import org.telegram.messenger.a;
import org.telegram.ui.ActionBar.AlertDialog$Builder;
import org.telegram.ui.LaunchActivity;
public abstract class gyh {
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

    public static void b(String[] strArr, String[] strArr2, ubf ubfVar) {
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
                        int i = yle.F5;
                        alertDialog$Builder.l(2131624137, 72, yle.v0(null, i, false), null);
                        alertDialog$Builder.m(i, null);
                        alertDialog$Builder.a.X = nm.X2(fj6.M0(2131746841, null));
                        alertDialog$Builder.j(fj6.M0(2131746832, null), new hg(activity, (byte) 3));
                        alertDialog$Builder.g(fj6.M0(2131751695, null), null);
                        alertDialog$Builder.a.show();
                        ubfVar.a(Boolean.FALSE);
                        return;
                    }
                }
                e(strArr2, new dh8(strArr2, activity, ubfVar, (byte) 1));
                return;
            }
        }
        ubfVar.a(Boolean.TRUE);
    }

    public static void c(int i, int i2, String[] strArr, String[] strArr2, ubf ubfVar) {
        Activity activity = LaunchActivity.N1;
        if (activity == null) {
            activity = nm.X(a.b);
        }
        if (activity == null) {
            return;
        }
        for (String str : strArr) {
            if (activity.checkSelfPermission(str) == 0) {
                ubfVar.a(Boolean.TRUE);
                return;
            }
        }
        for (String str2 : strArr) {
            if (!activity.shouldShowRequestPermissionRationale(str2)) {
                AlertDialog$Builder alertDialog$Builder = new AlertDialog$Builder(0, null, activity);
                int i3 = yle.F5;
                alertDialog$Builder.l(i, 72, yle.v0(null, i3, false), null);
                alertDialog$Builder.m(i3, null);
                alertDialog$Builder.a.X = nm.X2(fj6.M0(i2, null));
                alertDialog$Builder.j(fj6.M0(2131746832, null), new hg(activity, (byte) 2));
                alertDialog$Builder.g(fj6.M0(2131751695, null), null);
                alertDialog$Builder.a.show();
                ubfVar.a(Boolean.FALSE);
                return;
            }
        }
        e(strArr2, new dh8(strArr2, activity, ubfVar, (byte) 0));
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

    public static void e(String[] strArr, ubf ubfVar) {
        Activity activity = LaunchActivity.N1;
        if (activity == null) {
            activity = nm.X(a.b);
        }
        if (activity == null) {
            return;
        }
        int i = a;
        a = i + 1;
        ax7[] ax7VarArr = {new eh8(i, ubfVar, ax7VarArr)};
        ex7.e().a(ax7VarArr[0], ex7.y5);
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
            ug4.g(e, true);
        }
    }
}
