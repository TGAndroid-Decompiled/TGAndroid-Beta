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
public final class t43 implements c14 {
    public final Context a;

    public t43(Context context, byte b) {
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

    public static h43 b(t43 t43Var, Object obj) {
        if (obj.equals("androidx.credentials.TYPE_CLEAR_RESTORE_CREDENTIAL")) {
            return t43Var.c();
        }
        if (obj instanceof t05) {
            for (g43 g43Var : ((t05) obj).a) {
                if (g43Var instanceof v05) {
                    return t43Var.c();
                }
            }
        }
        Context context = t43Var.a;
        context.getClass();
        if (!context.getPackageManager().hasSystemFeature("android.software.leanback") && !context.getPackageManager().hasSystemFeature("android.hardware.type.automotive")) {
            int i = Build.VERSION.SDK_INT;
            w43 w43Var = null;
            if (i >= 34) {
                w43 w43Var2 = new w43(context);
                if (w43Var2.isAvailableOnDevice()) {
                    w43Var = w43Var2;
                }
                if (w43Var == null) {
                    return t43Var.c();
                }
                return w43Var;
            } else if (i > 33) {
                return null;
            } else {
                return t43Var.c();
            }
        }
        return t43Var.c();
    }

    @Override
    public final void a(pmh pmhVar) {
        ot2 ot2Var = new ot2("EmojiCompatInitializer", (byte) 0);
        ThreadPoolExecutor threadPoolExecutor = new ThreadPoolExecutor(0, 1, 15L, TimeUnit.SECONDS, new LinkedBlockingDeque(), ot2Var);
        threadPoolExecutor.allowCoreThreadTimeOut(true);
        threadPoolExecutor.execute(new ex2(this, pmhVar, threadPoolExecutor, (byte) 20));
    }

    public final h43 c() {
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
        List<String> k = nn2.k(arrayList);
        if (k.isEmpty()) {
            return null;
        }
        h43 h43Var = null;
        for (String str : k) {
            try {
                Object newInstance = Class.forName(str).getConstructor(Context.class).newInstance(context);
                newInstance.getClass();
                h43 h43Var2 = (h43) newInstance;
                if (!h43Var2.isAvailableOnDevice()) {
                    continue;
                } else if (h43Var != null) {
                    Log.i("CredProviderFactory", "Only one active OEM CredentialProvider allowed");
                    return null;
                } else {
                    h43Var = h43Var2;
                }
            } catch (Throwable unused) {
            }
        }
        return h43Var;
    }
}
