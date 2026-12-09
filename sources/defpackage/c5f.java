package defpackage;

import android.app.Activity;
import android.content.Context;
import android.content.Intent;
import android.net.Uri;
import org.telegram.messenger.a;
import org.telegram.ui.ActionBar.AlertDialog$Builder;
import org.telegram.ui.LaunchActivity;
public abstract class c5f {
    public static int a = 1500;

    public static boolean a() {
        Activity activity = LaunchActivity.H1;
        if (activity == null) {
            activity = bm.X(a.b);
        }
        if (activity == null) {
            return false;
        }
        return activity.shouldShowRequestPermissionRationale("android.permission.POST_NOTIFICATIONS");
    }

    public static void b(String[] strArr, String[] strArr2, glc glcVar) {
        Activity activity = LaunchActivity.H1;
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
                        int i = nwb.L5;
                        alertDialog$Builder.l(2131624120, 72, nwb.x0(null, i, false), null);
                        alertDialog$Builder.m(i, null);
                        alertDialog$Builder.a.U = bm.V2(kh6.M0(2131746975, null));
                        alertDialog$Builder.j(kh6.M0(2131746966, null), new jf(activity, (byte) 3));
                        alertDialog$Builder.g(kh6.M0(2131751730, null), null);
                        alertDialog$Builder.a.show();
                        glcVar.a(Boolean.FALSE);
                        return;
                    }
                }
                e(strArr2, new se8(strArr2, activity, glcVar, (byte) 1));
                return;
            }
        }
        glcVar.a(Boolean.TRUE);
    }

    public static void c(int i, int i2, String[] strArr, String[] strArr2, glc glcVar) {
        Activity activity = LaunchActivity.H1;
        if (activity == null) {
            activity = bm.X(a.b);
        }
        if (activity == null) {
            return;
        }
        for (String str : strArr) {
            if (activity.checkSelfPermission(str) == 0) {
                glcVar.a(Boolean.TRUE);
                return;
            }
        }
        for (String str2 : strArr) {
            if (!activity.shouldShowRequestPermissionRationale(str2)) {
                AlertDialog$Builder alertDialog$Builder = new AlertDialog$Builder(0, null, activity);
                int i3 = nwb.L5;
                alertDialog$Builder.l(i, 72, nwb.x0(null, i3, false), null);
                alertDialog$Builder.m(i3, null);
                alertDialog$Builder.a.U = bm.V2(kh6.M0(i2, null));
                alertDialog$Builder.j(kh6.M0(2131746966, null), new jf(activity, (byte) 2));
                alertDialog$Builder.g(kh6.M0(2131751730, null), null);
                alertDialog$Builder.a.show();
                glcVar.a(Boolean.FALSE);
                return;
            }
        }
        e(strArr2, new se8(strArr2, activity, glcVar, (byte) 0));
    }

    public static boolean d(String str) {
        Context context = LaunchActivity.H1;
        if (context == null) {
            context = bm.X(a.b);
        }
        if (context != null && context.checkSelfPermission(str) == 0) {
            return true;
        }
        return false;
    }

    public static void e(String[] strArr, glc glcVar) {
        Activity activity = LaunchActivity.H1;
        if (activity == null) {
            activity = bm.X(a.b);
        }
        if (activity == null) {
            return;
        }
        int i = a;
        a = i + 1;
        zu7[] zu7VarArr = {new te8(i, glcVar, zu7VarArr, (byte) 0)};
        dv7.e().a(zu7VarArr[0], dv7.u5);
        activity.requestPermissions(strArr, i);
    }

    public static void f() {
        Activity activity = LaunchActivity.H1;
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
            mf4.g(e, true);
        }
    }
}
