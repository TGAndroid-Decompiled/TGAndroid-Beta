package defpackage;

import android.content.Context;
import android.content.pm.PackageInfo;
import android.content.pm.ServiceInfo;
import android.os.Build;
import android.os.Bundle;
import android.util.Log;
import java.util.ArrayList;
import java.util.List;
public final class c53 {
    public final Context a;

    public c53(Context context, byte b) {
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

    public static q43 a(c53 c53Var, Object obj) {
        if (obj.equals("androidx.credentials.TYPE_CLEAR_RESTORE_CREDENTIAL")) {
            return c53Var.c();
        }
        if (obj instanceof az4) {
            for (p43 p43Var : ((az4) obj).a) {
                if (p43Var instanceof cz4) {
                    return c53Var.c();
                }
            }
        }
        Context context = c53Var.a;
        context.getClass();
        if (!context.getPackageManager().hasSystemFeature("android.software.leanback") && !context.getPackageManager().hasSystemFeature("android.hardware.type.automotive")) {
            int i = Build.VERSION.SDK_INT;
            f53 f53Var = null;
            if (i >= 34) {
                f53 f53Var2 = new f53(context);
                if (f53Var2.isAvailableOnDevice()) {
                    f53Var = f53Var2;
                }
                if (f53Var == null) {
                    return c53Var.c();
                }
                return f53Var;
            } else if (i > 33) {
                return null;
            } else {
                return c53Var.c();
            }
        }
        return c53Var.c();
    }

    public final PackageInfo b(int i, String str) {
        return this.a.getPackageManager().getPackageInfo(str, i);
    }

    public final q43 c() {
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
        List<String> k = sn2.k(arrayList);
        if (k.isEmpty()) {
            return null;
        }
        q43 q43Var = null;
        for (String str : k) {
            try {
                Object newInstance = Class.forName(str).getConstructor(Context.class).newInstance(context);
                newInstance.getClass();
                q43 q43Var2 = (q43) newInstance;
                if (!q43Var2.isAvailableOnDevice()) {
                    continue;
                } else if (q43Var != null) {
                    Log.i("CredProviderFactory", "Only one active OEM CredentialProvider allowed");
                    return null;
                } else {
                    q43Var = q43Var2;
                }
            } catch (Throwable unused) {
            }
        }
        return q43Var;
    }
}
