package defpackage;

import android.content.Context;
import android.content.pm.PackageInfo;
import android.content.pm.ServiceInfo;
import android.os.Build;
import android.os.Bundle;
import android.util.Log;
import java.util.ArrayList;
import java.util.List;
public final class rl0 implements xpd {
    public final Context a;

    public rl0(Context context, byte b) {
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

    public static i63 b(rl0 rl0Var, Object obj) {
        if (obj.equals("androidx.credentials.TYPE_CLEAR_RESTORE_CREDENTIAL")) {
            return rl0Var.d();
        }
        if (obj instanceof u35) {
            for (h63 h63Var : ((u35) obj).a) {
                if (h63Var instanceof w35) {
                    return rl0Var.d();
                }
            }
        }
        Context context = rl0Var.a;
        context.getClass();
        if (!context.getPackageManager().hasSystemFeature("android.software.leanback") && !context.getPackageManager().hasSystemFeature("android.hardware.type.automotive")) {
            int i = Build.VERSION.SDK_INT;
            w63 w63Var = null;
            if (i >= 34) {
                w63 w63Var2 = new w63(context);
                if (w63Var2.isAvailableOnDevice()) {
                    w63Var = w63Var2;
                }
                if (w63Var == null) {
                    return rl0Var.d();
                }
                return w63Var;
            } else if (i > 33) {
                return null;
            } else {
                return rl0Var.d();
            }
        }
        return rl0Var.d();
    }

    public static int c(defpackage.ew4 r5) {
        throw new UnsupportedOperationException("Method not decompiled: defpackage.rl0.c(ew4):int");
    }

    @Override
    public final Object a() {
        return this.a;
    }

    public final i63 d() {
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
        List<String> k = hp2.k(arrayList);
        if (k.isEmpty()) {
            return null;
        }
        i63 i63Var = null;
        for (String str : k) {
            try {
                Object newInstance = Class.forName(str).getConstructor(Context.class).newInstance(context);
                newInstance.getClass();
                i63 i63Var2 = (i63) newInstance;
                if (!i63Var2.isAvailableOnDevice()) {
                    continue;
                } else if (i63Var != null) {
                    Log.i("CredProviderFactory", "Only one active OEM CredentialProvider allowed");
                    return null;
                } else {
                    i63Var = i63Var2;
                }
            } catch (Throwable unused) {
            }
        }
        return i63Var;
    }
}
