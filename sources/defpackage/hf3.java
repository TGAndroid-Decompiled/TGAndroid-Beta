package defpackage;

import android.content.ComponentName;
import android.content.Context;
import android.content.Intent;
import android.content.pm.PackageManager;
import android.content.pm.ResolveInfo;
import android.content.pm.ServiceInfo;
import android.content.res.AssetManager;
import android.os.Build;
import android.os.Handler;
import java.io.File;
import java.io.FileInputStream;
import java.io.FileNotFoundException;
import java.io.Serializable;
import java.util.ArrayList;
import java.util.Collections;
import java.util.concurrent.Executor;
public final class hf3 {
    public boolean a;
    public final Object b;
    public final Object c;
    public final Object d;
    public Object e;
    public final Serializable f;
    public final Object g;
    public Object h;

    public hf3(AssetManager assetManager, Executor executor, sw8 sw8Var, String str, File file) {
        this.a = false;
        this.b = executor;
        this.c = sw8Var;
        this.g = str;
        this.f = file;
        int i = Build.VERSION.SDK_INT;
        byte[] bArr = null;
        if (i >= 24 && i <= 34) {
            switch (i) {
                case 24:
                case 25:
                    bArr = yjd.e;
                    break;
                case 26:
                    bArr = yjd.d;
                    break;
                case 27:
                    bArr = yjd.c;
                    break;
                case 28:
                case 29:
                case 30:
                    bArr = yjd.b;
                    break;
                case 31:
                case 32:
                case 33:
                case 34:
                    bArr = yjd.a;
                    break;
            }
        }
        this.d = bArr;
    }

    public final FileInputStream a(AssetManager assetManager, String str) {
        try {
            return assetManager.openFd(str).createInputStream();
        } catch (FileNotFoundException e) {
            String message = e.getMessage();
            if (message != null && message.contains("compressed")) {
                ((sw8) this.c).I();
                return null;
            }
            return null;
        }
    }

    public final void b(int i, Serializable serializable) {
        ((Executor) this.b).execute(new oc4(this, i, serializable, (byte) 1));
    }

    public final void c() {
        boolean f;
        int i;
        x05 x05Var = (x05) this.c;
        PackageManager packageManager = (PackageManager) this.e;
        ArrayList arrayList = (ArrayList) this.f;
        if (this.a) {
            ArrayList arrayList2 = new ArrayList();
            if (Build.VERSION.SDK_INT >= 30) {
                Intent intent = new Intent("android.media.MediaRoute2ProviderService");
                ArrayList arrayList3 = new ArrayList();
                for (ResolveInfo resolveInfo : packageManager.queryIntentServices(intent, 0)) {
                    arrayList3.add(resolveInfo.serviceInfo);
                }
                arrayList2 = arrayList3;
            }
            int i2 = 0;
            for (ResolveInfo resolveInfo2 : packageManager.queryIntentServices(new Intent("android.media.MediaRouteProviderService"), 0)) {
                ServiceInfo serviceInfo = resolveInfo2.serviceInfo;
                if (serviceInfo != null) {
                    if (px6.c == null) {
                        f = false;
                    } else {
                        f = px6.c().f();
                    }
                    if (f && !arrayList2.isEmpty()) {
                        int size = arrayList2.size();
                        int i3 = 0;
                        while (i3 < size) {
                            Object obj = arrayList2.get(i3);
                            i3++;
                            ServiceInfo serviceInfo2 = (ServiceInfo) obj;
                            if (!serviceInfo.packageName.equals(serviceInfo2.packageName) || !serviceInfo.name.equals(serviceInfo2.name)) {
                            }
                        }
                    }
                    String str = serviceInfo.packageName;
                    String str2 = serviceInfo.name;
                    int size2 = arrayList.size();
                    int i4 = 0;
                    while (true) {
                        if (i4 < size2) {
                            ComponentName componentName = ((nb9) arrayList.get(i4)).r;
                            if (componentName.getPackageName().equals(str) && componentName.getClassName().equals(str2)) {
                                break;
                            }
                            i4++;
                        } else {
                            i4 = -1;
                            break;
                        }
                    }
                    if (i4 < 0) {
                        nb9 nb9Var = new nb9((Context) this.b, new ComponentName(serviceInfo.packageName, serviceInfo.name));
                        nb9Var.G = new t08(this, nb9Var);
                        if (!nb9Var.x) {
                            nb9Var.x = true;
                            nb9Var.r();
                        }
                        i = i2 + 1;
                        arrayList.add(i2, nb9Var);
                        x05Var.a(nb9Var, false);
                    } else if (i4 >= i2) {
                        nb9 nb9Var2 = (nb9) arrayList.get(i4);
                        if (!nb9Var2.x) {
                            nb9Var2.x = true;
                            nb9Var2.r();
                        }
                        if (nb9Var2.E == null && nb9Var2.x && (((kw6) nb9Var2.h) != null || !nb9Var2.w.isEmpty())) {
                            nb9Var2.q();
                            nb9Var2.n();
                        }
                        i = i2 + 1;
                        Collections.swap(arrayList, i4, i2);
                    }
                    i2 = i;
                }
            }
            if (i2 < arrayList.size()) {
                for (int size3 = arrayList.size() - 1; size3 >= i2; size3--) {
                    nb9 nb9Var3 = (nb9) arrayList.get(size3);
                    mx6 d = x05Var.d(nb9Var3);
                    if (d != null) {
                        nb9Var3.getClass();
                        px6.b();
                        nb9Var3.f = null;
                        nb9Var3.h(null);
                        x05Var.m(d, null);
                        x05Var.a.b(514, d);
                        x05Var.l.remove(d);
                    }
                    arrayList.remove(nb9Var3);
                    nb9Var3.G = null;
                    if (nb9Var3.x) {
                        nb9Var3.x = false;
                        nb9Var3.r();
                    }
                }
            }
        }
    }

    public hf3(Context context, x05 x05Var) {
        this.f = new ArrayList();
        this.g = new zj(this, (byte) 11);
        this.h = new uj7(this, (byte) 15);
        this.b = context;
        this.c = x05Var;
        this.d = new Handler();
        this.e = context.getPackageManager();
    }
}
