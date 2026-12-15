package defpackage;

import android.app.Activity;
import android.content.Context;
import android.content.Intent;
import android.net.Uri;
import org.telegram.messenger.a;
import org.telegram.ui.ActionBar.AlertDialog$Builder;
import org.telegram.ui.LaunchActivity;
public abstract class b7f {
    public static int a = 1500;

    public static boolean a() {
        Activity activity = LaunchActivity.I1;
        if (activity == null) {
            activity = bm.X(a.b);
        }
        if (activity == null) {
            return false;
        }
        return activity.shouldShowRequestPermissionRationale("android.permission.POST_NOTIFICATIONS");
    }

    public static void b(String[] strArr, String[] strArr2, cnc cncVar) {
        Activity activity = LaunchActivity.I1;
        if (activity == null) {
            activity = bm.X(a.b);
        }
        if (activity == null) {
            return;
        }
        for (String str : strArr) {
            if (activity.checkSelfPermission(str) != 0) {
                for (String str2 : strArr) {
                    if (activity.shouldShowRequestPermissionRationale(str2)) {
                        AlertDialog$Builder alertDialog$Builder = new AlertDialog$Builder(0, null, activity);
                        int i = gyb.F5;
                        alertDialog$Builder.l(2131624120, 72, gyb.v0(null, i, false), null);
                        alertDialog$Builder.m(i, null);
                        alertDialog$Builder.a.U = bm.V2(ki6.M0(2131746951, null));
                        alertDialog$Builder.j(ki6.M0(2131746942, null), new jf(activity, (byte) 3));
                        alertDialog$Builder.g(ki6.M0(2131751731, null), null);
                        alertDialog$Builder.a.show();
                        cncVar.a(Boolean.FALSE);
                        return;
                    }
                }
                e(strArr2, new rf8(strArr2, activity, cncVar, (byte) 1));
                return;
            }
        }
        cncVar.a(Boolean.TRUE);
    }

    public static void c(int i, int i2, String[] strArr, String[] strArr2, cnc cncVar) {
        Activity activity = LaunchActivity.I1;
        if (activity == null) {
            activity = bm.X(a.b);
        }
        if (activity == null) {
            return;
        }
        for (String str : strArr) {
            if (activity.checkSelfPermission(str) == 0) {
                cncVar.a(Boolean.TRUE);
                return;
            }
        }
        for (String str2 : strArr) {
            if (!activity.shouldShowRequestPermissionRationale(str2)) {
                AlertDialog$Builder alertDialog$Builder = new AlertDialog$Builder(0, null, activity);
                int i3 = gyb.F5;
                alertDialog$Builder.l(i, 72, gyb.v0(null, i3, false), null);
                alertDialog$Builder.m(i3, null);
                alertDialog$Builder.a.U = bm.V2(ki6.M0(i2, null));
                alertDialog$Builder.j(ki6.M0(2131746942, null), new jf(activity, (byte) 2));
                alertDialog$Builder.g(ki6.M0(2131751731, null), null);
                alertDialog$Builder.a.show();
                cncVar.a(Boolean.FALSE);
                return;
            }
        }
        e(strArr2, new rf8(strArr2, activity, cncVar, (byte) 0));
    }

    public static boolean d(String str) {
        Context context = LaunchActivity.I1;
        if (context == null) {
            context = bm.X(a.b);
        }
        if (context != null && context.checkSelfPermission(str) == 0) {
            return true;
        }
        return false;
    }

    public static void e(String[] strArr, cnc cncVar) {
        Activity activity = LaunchActivity.I1;
        if (activity == null) {
            activity = bm.X(a.b);
        }
        if (activity == null) {
            return;
        }
        int i = a;
        a = i + 1;
        qv7[] qv7VarArr = {new sf8(i, cncVar, qv7VarArr)};
        uv7.e().a(qv7VarArr[0], uv7.u5);
        activity.requestPermissions(strArr, i);
    }

    public static void f() {
        Activity activity = LaunchActivity.I1;
        if (activity == null) {
            activity = bm.X(a.b);
        }
        if (activity == null) {
            return;
        }
        Intent intent = new Intent("android.settings.APPLICATION_DETAILS_SETTINGS");
        intent.setData(Uri.parse("package:" + a.b.getPackageName()));
        try {
            activity.startActivity(intent);
        } catch (Exception e) {
            cg4.g(e, true);
        }
    }
}
