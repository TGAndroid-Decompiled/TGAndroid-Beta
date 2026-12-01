package defpackage;

import android.content.Context;
import android.content.pm.PackageInfo;
import android.content.pm.ServiceInfo;
import android.os.Build;
import android.os.Bundle;
import android.util.Log;
import java.util.ArrayList;
import java.util.List;
public final class b43 {
    public final Context a;

    public b43(Context context, byte b) {
        switch (b) {
            case 1:
                this.a = context;
                return;
            default:
                context.getClass();
                this.a = context;
                return;
        }
    }

    public static p33 a(b43 b43Var, Object obj) {
        if (obj.equals("androidx.credentials.TYPE_CLEAR_RESTORE_CREDENTIAL")) {
            return b43Var.c();
        }
        if (obj instanceof px4) {
            for (o33 o33Var : ((px4) obj).a) {
                if (o33Var instanceof rx4) {
                    return b43Var.c();
                }
            }
        }
        Context context = b43Var.a;
        context.getClass();
        if (!context.getPackageManager().hasSystemFeature("android.software.leanback") && !context.getPackageManager().hasSystemFeature("android.hardware.type.automotive")) {
            int i = Build.VERSION.SDK_INT;
            e43 e43Var = null;
            if (i >= 34) {
                e43 e43Var2 = new e43(context);
                if (e43Var2.isAvailableOnDevice()) {
                    e43Var = e43Var2;
                }
                if (e43Var == null) {
                    return b43Var.c();
                }
                return e43Var;
            } else if (i > 33) {
                return null;
            } else {
                return b43Var.c();
            }
        }
        return b43Var.c();
    }

    public final PackageInfo b(int i, String str) {
        return this.a.getPackageManager().getPackageInfo(str, i);
    }

    public final p33 c() {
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
        List<String> k = vm2.k(arrayList);
        if (k.isEmpty()) {
            return null;
        }
        p33 p33Var = null;
        for (String str : k) {
            try {
                Object newInstance = Class.forName(str).getConstructor(Context.class).newInstance(context);
                newInstance.getClass();
                p33 p33Var2 = (p33) newInstance;
                if (!p33Var2.isAvailableOnDevice()) {
                    continue;
                } else if (p33Var != null) {
                    Log.i("CredProviderFactory", "Only one active OEM CredentialProvider allowed");
                    return null;
                } else {
                    p33Var = p33Var2;
                }
            } catch (Throwable unused) {
            }
        }
        return p33Var;
    }
}
