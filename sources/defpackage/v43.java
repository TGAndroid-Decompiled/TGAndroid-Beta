package defpackage;

import android.content.Context;
import android.content.pm.PackageInfo;
import android.content.pm.ServiceInfo;
import android.os.Build;
import android.os.Bundle;
import android.util.Log;
import java.util.ArrayList;
import java.util.List;
public final class v43 implements zad {
    public final Context a;

    public v43(Context context) {
        context.getClass();
        this.a = context;
    }

    public static j43 b(v43 v43Var, Object obj) {
        if (obj.equals("androidx.credentials.TYPE_CLEAR_RESTORE_CREDENTIAL")) {
            return v43Var.d();
        }
        if (obj instanceof ky4) {
            for (i43 i43Var : ((ky4) obj).a) {
                if (i43Var instanceof my4) {
                    return v43Var.d();
                }
            }
        }
        Context context = v43Var.a;
        context.getClass();
        if (!context.getPackageManager().hasSystemFeature("android.software.leanback") && !context.getPackageManager().hasSystemFeature("android.hardware.type.automotive")) {
            int i = Build.VERSION.SDK_INT;
            y43 y43Var = null;
            if (i >= 34) {
                y43 y43Var2 = new y43(context);
                if (y43Var2.isAvailableOnDevice()) {
                    y43Var = y43Var2;
                }
                if (y43Var == null) {
                    return v43Var.d();
                }
                return y43Var;
            } else if (i > 33) {
                return null;
            } else {
                return v43Var.d();
            }
        }
        return v43Var.d();
    }

    @Override
    public final Object a() {
        return this.a;
    }

    public final PackageInfo c(int i, String str) {
        return this.a.getPackageManager().getPackageInfo(str, i);
    }

    public final j43 d() {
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
        List<String> k = kn2.k(arrayList);
        if (k.isEmpty()) {
            return null;
        }
        j43 j43Var = null;
        for (String str : k) {
            try {
                Object newInstance = Class.forName(str).getConstructor(Context.class).newInstance(context);
                newInstance.getClass();
                j43 j43Var2 = (j43) newInstance;
                if (!j43Var2.isAvailableOnDevice()) {
                    continue;
                } else if (j43Var != null) {
                    Log.i("CredProviderFactory", "Only one active OEM CredentialProvider allowed");
                    return null;
                } else {
                    j43Var = j43Var2;
                }
            } catch (Throwable unused) {
            }
        }
        return j43Var;
    }
}
