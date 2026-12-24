package defpackage;

import android.app.Activity;
import android.content.Context;
import android.content.Intent;
import android.net.Uri;
import org.telegram.messenger.a;
import org.telegram.ui.ActionBar.AlertDialog$Builder;
import org.telegram.ui.LaunchActivity;
public abstract class hkf {
    public static int a = 1500;

    public static boolean a() {
        Activity activity = LaunchActivity.O1;
        if (activity == null) {
            activity = cn.X(a.b);
        }
        if (activity == null) {
            return false;
        }
        return activity.shouldShowRequestPermissionRationale("android.permission.POST_NOTIFICATIONS");
    }

    public static void b(String[] strArr, String[] strArr2, kyc kycVar) {
        Activity activity = LaunchActivity.O1;
        if (activity == null) {
            activity = cn.X(a.b);
        }
        if (activity == null) {
            return;
        }
        for (String str : strArr) {
            if (activity.checkSelfPermission(str) != 0) {
                for (String str2 : strArr) {
                    if (activity.shouldShowRequestPermissionRationale(str2)) {
                        AlertDialog$Builder alertDialog$Builder = new AlertDialog$Builder(0, null, activity);
                        int i = l8c.F5;
                        alertDialog$Builder.l(2131624137, 72, l8c.v0(null, i, false), null);
                        alertDialog$Builder.m(i, null);
                        alertDialog$Builder.a.X = cn.W2(xo6.M0(2131746871, null));
                        alertDialog$Builder.j(xo6.M0(2131746862, null), new kg(activity, (byte) 3));
                        alertDialog$Builder.g(xo6.M0(2131751695, null), null);
                        alertDialog$Builder.a.show();
                        kycVar.a(Boolean.FALSE);
                        return;
                    }
                }
                e(strArr2, new tn8(strArr2, activity, kycVar, (byte) 1));
                return;
            }
        }
        kycVar.a(Boolean.TRUE);
    }

    public static void c(int i, int i2, String[] strArr, String[] strArr2, kyc kycVar) {
        Activity activity = LaunchActivity.O1;
        if (activity == null) {
            activity = cn.X(a.b);
        }
        if (activity == null) {
            return;
        }
        for (String str : strArr) {
            if (activity.checkSelfPermission(str) == 0) {
                kycVar.a(Boolean.TRUE);
                return;
            }
        }
        for (String str2 : strArr) {
            if (!activity.shouldShowRequestPermissionRationale(str2)) {
                AlertDialog$Builder alertDialog$Builder = new AlertDialog$Builder(0, null, activity);
                int i3 = l8c.F5;
                alertDialog$Builder.l(i, 72, l8c.v0(null, i3, false), null);
                alertDialog$Builder.m(i3, null);
                alertDialog$Builder.a.X = cn.W2(xo6.M0(i2, null));
                alertDialog$Builder.j(xo6.M0(2131746862, null), new kg(activity, (byte) 2));
                alertDialog$Builder.g(xo6.M0(2131751695, null), null);
                alertDialog$Builder.a.show();
                kycVar.a(Boolean.FALSE);
                return;
            }
        }
        e(strArr2, new tn8(strArr2, activity, kycVar, (byte) 0));
    }

    public static boolean d(String str) {
        Context context = LaunchActivity.O1;
        if (context == null) {
            context = cn.X(a.b);
        }
        if (context != null && context.checkSelfPermission(str) == 0) {
            return true;
        }
        return false;
    }

    public static void e(String[] strArr, kyc kycVar) {
        Activity activity = LaunchActivity.O1;
        if (activity == null) {
            activity = cn.X(a.b);
        }
        if (activity == null) {
            return;
        }
        int i = a;
        a = i + 1;
        f38[] f38VarArr = {new un8(i, kycVar, f38VarArr)};
        j38.e().a(f38VarArr[0], j38.y5);
        activity.requestPermissions(strArr, i);
    }

    public static void f() {
        Activity activity = LaunchActivity.O1;
        if (activity == null) {
            activity = cn.X(a.b);
        }
        if (activity == null) {
            return;
        }
        Intent intent = new Intent("android.settings.APPLICATION_DETAILS_SETTINGS");
        intent.setData(Uri.parse("package:" + a.b.getPackageName()));
        try {
            activity.startActivity(intent);
        } catch (Exception e) {
            tk4.g(e, true);
        }
    }
}
