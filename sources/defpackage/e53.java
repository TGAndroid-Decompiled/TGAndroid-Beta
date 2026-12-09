package defpackage;

import android.content.Context;
import android.content.pm.PackageInfo;
import android.content.pm.ServiceInfo;
import android.os.Build;
import android.os.Bundle;
import android.util.Log;
import java.util.ArrayList;
import java.util.List;
public final class e53 {
    public final Context a;

    public e53(Context context, byte b) {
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

    public static s43 a(e53 e53Var, Object obj) {
        if (obj.equals("androidx.credentials.TYPE_CLEAR_RESTORE_CREDENTIAL")) {
            return e53Var.c();
        }
        if (obj instanceof cz4) {
            for (r43 r43Var : ((cz4) obj).a) {
                if (r43Var instanceof ez4) {
                    return e53Var.c();
                }
            }
        }
        Context context = e53Var.a;
        context.getClass();
        if (!context.getPackageManager().hasSystemFeature("android.software.leanback") && !context.getPackageManager().hasSystemFeature("android.hardware.type.automotive")) {
            int i = Build.VERSION.SDK_INT;
            h53 h53Var = null;
            if (i >= 34) {
                h53 h53Var2 = new h53(context);
                if (h53Var2.isAvailableOnDevice()) {
                    h53Var = h53Var2;
                }
                if (h53Var == null) {
                    return e53Var.c();
                }
                return h53Var;
            } else if (i > 33) {
                return null;
            } else {
                return e53Var.c();
            }
        }
        return e53Var.c();
    }

    public final PackageInfo b(int i, String str) {
        return this.a.getPackageManager().getPackageInfo(str, i);
    }

    public final s43 c() {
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
        s43 s43Var = null;
        for (String str : k) {
            try {
                Object newInstance = Class.forName(str).getConstructor(Context.class).newInstance(context);
                newInstance.getClass();
                s43 s43Var2 = (s43) newInstance;
                if (!s43Var2.isAvailableOnDevice()) {
                    continue;
                } else if (s43Var != null) {
                    Log.i("CredProviderFactory", "Only one active OEM CredentialProvider allowed");
                    return null;
                } else {
                    s43Var = s43Var2;
                }
            } catch (Throwable unused) {
            }
        }
        return s43Var;
    }
}
