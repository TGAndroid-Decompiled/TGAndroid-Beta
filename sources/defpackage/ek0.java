package defpackage;

import android.content.Context;
import android.content.pm.PackageInfo;
import android.content.pm.ServiceInfo;
import android.os.Build;
import android.os.Bundle;
import android.util.Log;
import java.util.ArrayList;
import java.util.List;
public final class ek0 {
    public final Context a;

    public ek0(Context context, byte b) {
        switch (b) {
            case 1:
                context.getClass();
                this.a = context;
                return;
            default:
                this.a = context.getApplicationContext();
                return;
        }
    }

    public static r33 a(ek0 ek0Var, Object obj) {
        if (obj.equals("androidx.credentials.TYPE_CLEAR_RESTORE_CREDENTIAL")) {
            return ek0Var.b();
        }
        if (obj instanceof sw4) {
            for (q33 q33Var : ((sw4) obj).a) {
                if (q33Var instanceof uw4) {
                    return ek0Var.b();
                }
            }
        }
        Context context = ek0Var.a;
        context.getClass();
        if (!context.getPackageManager().hasSystemFeature("android.software.leanback") && !context.getPackageManager().hasSystemFeature("android.hardware.type.automotive")) {
            int i = Build.VERSION.SDK_INT;
            f43 f43Var = null;
            if (i >= 34) {
                f43 f43Var2 = new f43(context);
                if (f43Var2.isAvailableOnDevice()) {
                    f43Var = f43Var2;
                }
                if (f43Var == null) {
                    return ek0Var.b();
                }
                return f43Var;
            } else if (i > 33) {
                return null;
            } else {
                return ek0Var.b();
            }
        }
        return ek0Var.b();
    }

    public final r33 b() {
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
        List<String> k = zm2.k(arrayList);
        if (k.isEmpty()) {
            return null;
        }
        r33 r33Var = null;
        for (String str : k) {
            try {
                Object newInstance = Class.forName(str).getConstructor(Context.class).newInstance(context);
                newInstance.getClass();
                r33 r33Var2 = (r33) newInstance;
                if (!r33Var2.isAvailableOnDevice()) {
                    continue;
                } else if (r33Var != null) {
                    Log.i("CredProviderFactory", "Only one active OEM CredentialProvider allowed");
                    return null;
                } else {
                    r33Var = r33Var2;
                }
            } catch (Throwable unused) {
            }
        }
        return r33Var;
    }
}
