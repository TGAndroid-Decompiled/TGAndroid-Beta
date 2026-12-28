package defpackage;

import android.content.Context;
import android.content.pm.PackageInfo;
import android.content.pm.ServiceInfo;
import android.os.Build;
import android.os.Bundle;
import android.util.Log;
import java.util.ArrayList;
import java.util.List;
import java.util.concurrent.LinkedBlockingDeque;
import java.util.concurrent.ThreadPoolExecutor;
import java.util.concurrent.TimeUnit;
public final class s43 implements b14 {
    public final Context a;

    public s43(Context context, byte b) {
        switch (b) {
            case 1:
                this.a = context.getApplicationContext();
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

    public static g43 b(s43 s43Var, Object obj) {
        if (obj.equals("androidx.credentials.TYPE_CLEAR_RESTORE_CREDENTIAL")) {
            return s43Var.c();
        }
        if (obj instanceof s05) {
            for (f43 f43Var : ((s05) obj).a) {
                if (f43Var instanceof u05) {
                    return s43Var.c();
                }
            }
        }
        Context context = s43Var.a;
        context.getClass();
        if (!context.getPackageManager().hasSystemFeature("android.software.leanback") && !context.getPackageManager().hasSystemFeature("android.hardware.type.automotive")) {
            int i = Build.VERSION.SDK_INT;
            v43 v43Var = null;
            if (i >= 34) {
                v43 v43Var2 = new v43(context);
                if (v43Var2.isAvailableOnDevice()) {
                    v43Var = v43Var2;
                }
                if (v43Var == null) {
                    return s43Var.c();
                }
                return v43Var;
            } else if (i > 33) {
                return null;
            } else {
                return s43Var.c();
            }
        }
        return s43Var.c();
    }

    @Override
    public final void a(xih xihVar) {
        nt2 nt2Var = new nt2("EmojiCompatInitializer", (byte) 0);
        ThreadPoolExecutor threadPoolExecutor = new ThreadPoolExecutor(0, 1, 15L, TimeUnit.SECONDS, new LinkedBlockingDeque(), nt2Var);
        threadPoolExecutor.allowCoreThreadTimeOut(true);
        threadPoolExecutor.execute(new u03(this, xihVar, threadPoolExecutor, (byte) 19));
    }

    public final g43 c() {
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
        List<String> k = mn2.k(arrayList);
        if (k.isEmpty()) {
            return null;
        }
        g43 g43Var = null;
        for (String str : k) {
            try {
                Object newInstance = Class.forName(str).getConstructor(Context.class).newInstance(context);
                newInstance.getClass();
                g43 g43Var2 = (g43) newInstance;
                if (!g43Var2.isAvailableOnDevice()) {
                    continue;
                } else if (g43Var != null) {
                    Log.i("CredProviderFactory", "Only one active OEM CredentialProvider allowed");
                    return null;
                } else {
                    g43Var = g43Var2;
                }
            } catch (Throwable unused) {
            }
        }
        return g43Var;
    }
}
