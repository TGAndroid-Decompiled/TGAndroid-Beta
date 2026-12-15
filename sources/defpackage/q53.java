package defpackage;

import android.content.Context;
import android.content.pm.PackageInfo;
import android.content.pm.ServiceInfo;
import android.os.Build;
import android.os.Bundle;
import android.util.Log;
import java.util.ArrayList;
import java.util.List;
public final class q53 {
    public final Context a;

    public q53(Context context, byte b) {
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

    public static e53 a(q53 q53Var, Object obj) {
        if (obj.equals("androidx.credentials.TYPE_CLEAR_RESTORE_CREDENTIAL")) {
            return q53Var.c();
        }
        if (obj instanceof oz4) {
            for (d53 d53Var : ((oz4) obj).a) {
                if (d53Var instanceof qz4) {
                    return q53Var.c();
                }
            }
        }
        Context context = q53Var.a;
        context.getClass();
        if (!context.getPackageManager().hasSystemFeature("android.software.leanback") && !context.getPackageManager().hasSystemFeature("android.hardware.type.automotive")) {
            int i = Build.VERSION.SDK_INT;
            t53 t53Var = null;
            if (i >= 34) {
                t53 t53Var2 = new t53(context);
                if (t53Var2.isAvailableOnDevice()) {
                    t53Var = t53Var2;
                }
                if (t53Var == null) {
                    return q53Var.c();
                }
                return t53Var;
            } else if (i > 33) {
                return null;
            } else {
                return q53Var.c();
            }
        }
        return q53Var.c();
    }

    public final PackageInfo b(int i, String str) {
        return this.a.getPackageManager().getPackageInfo(str, i);
    }

    public final e53 c() {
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
        List<String> k = eo2.k(arrayList);
        if (k.isEmpty()) {
            return null;
        }
        e53 e53Var = null;
        for (String str : k) {
            try {
                Object newInstance = Class.forName(str).getConstructor(Context.class).newInstance(context);
                newInstance.getClass();
                e53 e53Var2 = (e53) newInstance;
                if (!e53Var2.isAvailableOnDevice()) {
                    continue;
                } else if (e53Var != null) {
                    Log.i("CredProviderFactory", "Only one active OEM CredentialProvider allowed");
                    return null;
                } else {
                    e53Var = e53Var2;
                }
            } catch (Throwable unused) {
            }
        }
        return e53Var;
    }
}
