package defpackage;

import android.content.Context;
import android.content.pm.PackageInfo;
import android.content.pm.ServiceInfo;
import android.os.Build;
import android.os.Bundle;
import android.util.Log;
import java.util.ArrayList;
import java.util.List;
public final class fl0 {
    public final Context a;

    public fl0(Context context, byte b) {
        switch (b) {
            case 1:
                context.getClass();
                this.a = context;
                return;
            case 2:
                this.a = context;
                return;
            default:
                context.getClass();
                this.a = context;
                return;
        }
    }

    public static a53 a(fl0 fl0Var, Object obj) {
        if (obj.equals("androidx.credentials.TYPE_CLEAR_RESTORE_CREDENTIAL")) {
            return fl0Var.d();
        }
        if (obj instanceof xz4) {
            for (z43 z43Var : ((xz4) obj).a) {
                if (z43Var instanceof zz4) {
                    return fl0Var.d();
                }
            }
        }
        Context context = fl0Var.a;
        context.getClass();
        if (!context.getPackageManager().hasSystemFeature("android.software.leanback") && !context.getPackageManager().hasSystemFeature("android.hardware.type.automotive")) {
            int i = Build.VERSION.SDK_INT;
            o53 o53Var = null;
            if (i >= 34) {
                o53 o53Var2 = new o53(context);
                if (o53Var2.isAvailableOnDevice()) {
                    o53Var = o53Var2;
                }
                if (o53Var == null) {
                    return fl0Var.d();
                }
                return o53Var;
            } else if (i > 33) {
                return null;
            } else {
                return fl0Var.d();
            }
        }
        return fl0Var.d();
    }

    public static int c(defpackage.is4 r5) {
        throw new UnsupportedOperationException("Method not decompiled: defpackage.fl0.c(is4):int");
    }

    public final PackageInfo b(int i, String str) {
        return this.a.getPackageManager().getPackageInfo(str, i);
    }

    public final a53 d() {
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
        List<String> k = co2.k(arrayList);
        if (k.isEmpty()) {
            return null;
        }
        a53 a53Var = null;
        for (String str : k) {
            try {
                Object newInstance = Class.forName(str).getConstructor(Context.class).newInstance(context);
                newInstance.getClass();
                a53 a53Var2 = (a53) newInstance;
                if (!a53Var2.isAvailableOnDevice()) {
                    continue;
                } else if (a53Var != null) {
                    Log.i("CredProviderFactory", "Only one active OEM CredentialProvider allowed");
                    return null;
                } else {
                    a53Var = a53Var2;
                }
            } catch (Throwable unused) {
            }
        }
        return a53Var;
    }
}
