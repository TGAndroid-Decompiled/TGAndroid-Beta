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
public final class e33 implements lz3 {
    public final Context a;

    public e33(Context context, byte b) {
        switch (b) {
            case 1:
                this.a = context.getApplicationContext();
                return;
            default:
                context.getClass();
                this.a = context;
                return;
        }
    }

    public static s23 b(e33 e33Var, Object obj) {
        if (obj.equals("androidx.credentials.TYPE_CLEAR_RESTORE_CREDENTIAL")) {
            return e33Var.c();
        }
        if (obj instanceof dy4) {
            for (r23 r23Var : ((dy4) obj).a) {
                if (r23Var instanceof fy4) {
                    return e33Var.c();
                }
            }
        }
        Context context = e33Var.a;
        context.getClass();
        if (!context.getPackageManager().hasSystemFeature("android.software.leanback") && !context.getPackageManager().hasSystemFeature("android.hardware.type.automotive")) {
            int i = Build.VERSION.SDK_INT;
            h33 h33Var = null;
            if (i >= 34) {
                h33 h33Var2 = new h33(context);
                if (h33Var2.isAvailableOnDevice()) {
                    h33Var = h33Var2;
                }
                if (h33Var == null) {
                    return e33Var.c();
                }
                return h33Var;
            } else if (i > 33) {
                return null;
            } else {
                return e33Var.c();
            }
        }
        return e33Var.c();
    }

    @Override
    public final void a(svh svhVar) {
        yr2 yr2Var = new yr2("EmojiCompatInitializer", (byte) 0);
        ThreadPoolExecutor threadPoolExecutor = new ThreadPoolExecutor(0, 1, 15L, TimeUnit.SECONDS, new LinkedBlockingDeque(), yr2Var);
        threadPoolExecutor.allowCoreThreadTimeOut(true);
        threadPoolExecutor.execute(new ov2(this, svhVar, threadPoolExecutor, (byte) 20));
    }

    public final s23 c() {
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
        List<String> k = zl2.k(arrayList);
        if (k.isEmpty()) {
            return null;
        }
        s23 s23Var = null;
        for (String str : k) {
            try {
                Object newInstance = Class.forName(str).getConstructor(Context.class).newInstance(context);
                newInstance.getClass();
                s23 s23Var2 = (s23) newInstance;
                if (!s23Var2.isAvailableOnDevice()) {
                    continue;
                } else if (s23Var != null) {
                    Log.i("CredProviderFactory", "Only one active OEM CredentialProvider allowed");
                    return null;
                } else {
                    s23Var = s23Var2;
                }
            } catch (Throwable unused) {
            }
        }
        return s23Var;
    }
}
