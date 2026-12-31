package defpackage;

import android.app.Activity;
import android.content.Context;
import android.content.Intent;
import android.net.Uri;
import org.telegram.messenger.a;
import org.telegram.ui.ActionBar.AlertDialog$Builder;
import org.telegram.ui.LaunchActivity;
public abstract class l6i {
    public static int a = 1500;

    public static boolean a() {
        Activity activity = LaunchActivity.N1;
        if (activity == null) {
            activity = pm.X(a.b);
        }
        if (activity == null) {
            return false;
        }
        return activity.shouldShowRequestPermissionRationale("android.permission.POST_NOTIFICATIONS");
    }

    public static void b(String[] strArr, String[] strArr2, yjf yjfVar) {
        Activity activity = LaunchActivity.N1;
        if (activity == null) {
            activity = pm.X(a.b);
        }
        if (activity == null) {
            return;
        }
        for (String str : strArr) {
            if (activity.checkSelfPermission(str) != 0) {
                for (String str2 : strArr) {
                    if (activity.shouldShowRequestPermissionRationale(str2)) {
                        AlertDialog$Builder alertDialog$Builder = new AlertDialog$Builder(0, null, activity);
                        int i = ave.F5;
                        alertDialog$Builder.l(2131624137, 72, ave.v0(null, i, false), null);
                        alertDialog$Builder.m(i, null);
                        alertDialog$Builder.a.X = pm.X2(rf6.M0(2131746841, null));
                        alertDialog$Builder.j(rf6.M0(2131746832, null), new ig(activity, (byte) 5));
                        alertDialog$Builder.g(rf6.M0(2131751695, null), null);
                        alertDialog$Builder.a.show();
                        yjfVar.a(Boolean.FALSE);
                        return;
                    }
                }
                e(strArr2, new hc8(strArr2, activity, yjfVar, (byte) 1));
                return;
            }
        }
        yjfVar.a(Boolean.TRUE);
    }

    public static void c(int i, int i2, String[] strArr, String[] strArr2, yjf yjfVar) {
        Activity activity = LaunchActivity.N1;
        if (activity == null) {
            activity = pm.X(a.b);
        }
        if (activity == null) {
            return;
        }
        for (String str : strArr) {
            if (activity.checkSelfPermission(str) == 0) {
                yjfVar.a(Boolean.TRUE);
                return;
            }
        }
        for (String str2 : strArr) {
            if (!activity.shouldShowRequestPermissionRationale(str2)) {
                AlertDialog$Builder alertDialog$Builder = new AlertDialog$Builder(0, null, activity);
                int i3 = ave.F5;
                alertDialog$Builder.l(i, 72, ave.v0(null, i3, false), null);
                alertDialog$Builder.m(i3, null);
                alertDialog$Builder.a.X = pm.X2(rf6.M0(i2, null));
                alertDialog$Builder.j(rf6.M0(2131746832, null), new ig(activity, (byte) 4));
                alertDialog$Builder.g(rf6.M0(2131751695, null), null);
                alertDialog$Builder.a.show();
                yjfVar.a(Boolean.FALSE);
                return;
            }
        }
        e(strArr2, new hc8(strArr2, activity, yjfVar, (byte) 0));
    }

    public static boolean d(String str) {
        Context context = LaunchActivity.N1;
        if (context == null) {
            context = pm.X(a.b);
        }
        if (context != null && context.checkSelfPermission(str) == 0) {
            return true;
        }
        return false;
    }

    public static void e(String[] strArr, yjf yjfVar) {
        Activity activity = LaunchActivity.N1;
        if (activity == null) {
            activity = pm.X(a.b);
        }
        if (activity == null) {
            return;
        }
        int i = a;
        a = i + 1;
        ss7[] ss7VarArr = {new ic8(i, yjfVar, ss7VarArr)};
        ws7.e().a(ss7VarArr[0], ws7.y5);
        activity.requestPermissions(strArr, i);
    }

    public static void f() {
        Activity activity = LaunchActivity.N1;
        if (activity == null) {
            activity = pm.X(a.b);
        }
        if (activity == null) {
            return;
        }
        Intent intent = new Intent("android.settings.APPLICATION_DETAILS_SETTINGS");
        intent.setData(Uri.parse("package:" + a.b.getPackageName()));
        try {
            activity.startActivity(intent);
        } catch (Exception e) {
            qe4.g(e, true);
        }
    }
}
