package defpackage;

import android.content.Context;
import android.content.pm.PackageInfo;
import android.content.pm.ServiceInfo;
import android.os.Build;
import android.os.Bundle;
import android.util.Log;
import java.util.ArrayList;
import java.util.List;
public final class u43 implements abd {
    public final Context a;

    public u43(Context context) {
        context.getClass();
        this.a = context;
    }

    public static i43 b(u43 u43Var, Object obj) {
        if (obj.equals("androidx.credentials.TYPE_CLEAR_RESTORE_CREDENTIAL")) {
            return u43Var.d();
        }
        if (obj instanceof jy4) {
            for (h43 h43Var : ((jy4) obj).a) {
                if (h43Var instanceof ly4) {
                    return u43Var.d();
                }
            }
        }
        Context context = u43Var.a;
        context.getClass();
        if (!context.getPackageManager().hasSystemFeature("android.software.leanback") && !context.getPackageManager().hasSystemFeature("android.hardware.type.automotive")) {
            int i = Build.VERSION.SDK_INT;
            x43 x43Var = null;
            if (i >= 34) {
                x43 x43Var2 = new x43(context);
                if (x43Var2.isAvailableOnDevice()) {
                    x43Var = x43Var2;
                }
                if (x43Var == null) {
                    return u43Var.d();
                }
                return x43Var;
            } else if (i > 33) {
                return null;
            } else {
                return u43Var.d();
            }
        }
        return u43Var.d();
    }

    @Override
    public final Object a() {
        return this.a;
    }

    public final PackageInfo c(int i, String str) {
        return this.a.getPackageManager().getPackageInfo(str, i);
    }

    public final i43 d() {
        String string;
        Context context = this.a;
        PackageInfo packageInfo = context.getPackageManager().getPackageInfo(context.getPackageName(), 132);
        ArrayList arrayList = new ArrayList();
        ServiceInfo[] serviceInfoArr = packageInfo.services;
        if (serviceInfoArr != null) {
            for (ServiceInfo serviceInfo : serviceInfoArr) {
                Bundle bundle = serviceInfo.metaData;
                if (bundle != null && (string = bundle.getString("androidx.credentials.CREDENTIAL_PROVIDER_KEY")) != null) {
                    arrayList.add(string);
                }
            }
        }
        List<String> k = jn2.k(arrayList);
        if (k.isEmpty()) {
            return null;
        }
        i43 i43Var = null;
        for (String str : k) {
            try {
                Object newInstance = Class.forName(str).getConstructor(Context.class).newInstance(context);
                newInstance.getClass();
                i43 i43Var2 = (i43) newInstance;
                if (!i43Var2.isAvailableOnDevice()) {
                    continue;
                } else if (i43Var != null) {
                    Log.i("CredProviderFactory", "Only one active OEM CredentialProvider allowed");
                    return null;
                } else {
                    i43Var = i43Var2;
                }
            } catch (Throwable unused) {
            }
        }
        return i43Var;
    }
}
