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

    public static m73 a(rm0 rm0Var, Object obj) {
        if (obj.equals("androidx.credentials.TYPE_CLEAR_RESTORE_CREDENTIAL")) {
            return rm0Var.c();
        }
        if (obj instanceof y45) {
            for (l73 l73Var : ((y45) obj).a) {
                if (l73Var instanceof a55) {
                    return rm0Var.c();
                }
            }
        }
        Context context = rm0Var.a;
        context.getClass();
        if (!context.getPackageManager().hasSystemFeature("android.software.leanback") && !context.getPackageManager().hasSystemFeature("android.hardware.type.automotive")) {
            int i = Build.VERSION.SDK_INT;
            a83 a83Var = null;
            if (i >= 34) {
                a83 a83Var2 = new a83(context);
                if (a83Var2.isAvailableOnDevice()) {
                    a83Var = a83Var2;
                }
                if (a83Var == null) {
                    return rm0Var.c();
                }
                return a83Var;
            } else if (i > 33) {
                return null;
            } else {
                return rm0Var.c();
            }
        }
        return rm0Var.c();
    }

    public static int b(defpackage.ix4 r5) {
        throw new UnsupportedOperationException("Method not decompiled: defpackage.rm0.b(ix4):int");
    }

    public final m73 c() {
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
        List<String> k = jq2.k(arrayList);
        if (k.isEmpty()) {
            return null;
        }
        m73 m73Var = null;
        for (String str : k) {
            try {
                Object newInstance = Class.forName(str).getConstructor(Context.class).newInstance(context);
                newInstance.getClass();
                m73 m73Var2 = (m73) newInstance;
                if (!m73Var2.isAvailableOnDevice()) {
                    continue;
                } else if (m73Var != null) {
                    Log.i("CredProviderFactory", "Only one active OEM CredentialProvider allowed");
                    return null;
                } else {
                    m73Var = m73Var2;
                }
            } catch (Throwable unused) {
            }
        }
        return m73Var;
    }
}
