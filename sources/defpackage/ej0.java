package defpackage;

import android.content.Context;
import android.content.pm.PackageInfo;
import android.content.pm.ServiceInfo;
import android.os.Build;
import android.os.Bundle;
import android.util.Log;
import java.util.ArrayList;
import java.util.List;
public final class ej0 {
    public final Context a;

    public ej0(Context context, byte b) {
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

    public static v23 a(ej0 ej0Var, Object obj) {
        if (obj.equals("androidx.credentials.TYPE_CLEAR_RESTORE_CREDENTIAL")) {
            return ej0Var.b();
        }
        if (obj instanceof sw4) {
            for (u23 u23Var : ((sw4) obj).a) {
                if (u23Var instanceof uw4) {
                    return ej0Var.b();
                }
            }
        }
        Context context = ej0Var.a;
        context.getClass();
        if (!context.getPackageManager().hasSystemFeature("android.software.leanback") && !context.getPackageManager().hasSystemFeature("android.hardware.type.automotive")) {
            int i = Build.VERSION.SDK_INT;
            j33 j33Var = null;
            if (i >= 34) {
                j33 j33Var2 = new j33(context);
                if (j33Var2.isAvailableOnDevice()) {
                    j33Var = j33Var2;
                }
                if (j33Var == null) {
                    return ej0Var.b();
                }
                return j33Var;
            } else if (i > 33) {
                return null;
            } else {
                return ej0Var.b();
            }
        }
        return ej0Var.b();
    }

    public final v23 b() {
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
        List<String> k = cm2.k(arrayList);
        if (k.isEmpty()) {
            return null;
        }
        v23 v23Var = null;
        for (String str : k) {
            try {
                Object newInstance = Class.forName(str).getConstructor(Context.class).newInstance(context);
                newInstance.getClass();
                v23 v23Var2 = (v23) newInstance;
                if (!v23Var2.isAvailableOnDevice()) {
                    continue;
                } else if (v23Var != null) {
                    Log.i("CredProviderFactory", "Only one active OEM CredentialProvider allowed");
                    return null;
                } else {
                    v23Var = v23Var2;
                }
            } catch (Throwable unused) {
            }
        }
        return v23Var;
    }
}
