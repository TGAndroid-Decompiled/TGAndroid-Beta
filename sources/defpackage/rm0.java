package defpackage;

import android.content.Context;
import android.content.pm.PackageInfo;
import android.content.pm.ServiceInfo;
import android.os.Build;
import android.os.Bundle;
import android.util.Log;
import java.util.ArrayList;
import java.util.List;
public final class rm0 {
    public final Context a;

    public rm0(Context context, byte b) {
        switch (b) {
            case 1:
                context.getClass();
                this.a = context;
                return;
            default:
                context.getClass();
                this.a = context;
                return;
        }
    }

    public static k73 a(rm0 rm0Var, Object obj) {
        if (obj.equals("androidx.credentials.TYPE_CLEAR_RESTORE_CREDENTIAL")) {
            return rm0Var.c();
        }
        if (obj instanceof w45) {
            for (j73 j73Var : ((w45) obj).a) {
                if (j73Var instanceof y45) {
                    return rm0Var.c();
                }
            }
        }
        Context context = rm0Var.a;
        context.getClass();
        if (!context.getPackageManager().hasSystemFeature("android.software.leanback") && !context.getPackageManager().hasSystemFeature("android.hardware.type.automotive")) {
            int i = Build.VERSION.SDK_INT;
            y73 y73Var = null;
            if (i >= 34) {
                y73 y73Var2 = new y73(context);
                if (y73Var2.isAvailableOnDevice()) {
                    y73Var = y73Var2;
                }
                if (y73Var == null) {
                    return rm0Var.c();
                }
                return y73Var;
            } else if (i > 33) {
                return null;
            } else {
                return rm0Var.c();
            }
        }
        return rm0Var.c();
    }

    public static int b(defpackage.gx4 r5) {
        throw new UnsupportedOperationException("Method not decompiled: defpackage.rm0.b(gx4):int");
    }

    public final k73 c() {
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
        List<String> k = hq2.k(arrayList);
        if (k.isEmpty()) {
            return null;
        }
        k73 k73Var = null;
        for (String str : k) {
            try {
                Object newInstance = Class.forName(str).getConstructor(Context.class).newInstance(context);
                newInstance.getClass();
                k73 k73Var2 = (k73) newInstance;
                if (!k73Var2.isAvailableOnDevice()) {
                    continue;
                } else if (k73Var != null) {
                    Log.i("CredProviderFactory", "Only one active OEM CredentialProvider allowed");
                    return null;
                } else {
                    k73Var = k73Var2;
                }
            } catch (Throwable unused) {
            }
        }
        return k73Var;
    }
}
