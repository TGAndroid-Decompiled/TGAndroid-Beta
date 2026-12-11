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
public final class gh3 {
    public boolean a;
    public final Object b;
    public final Object c;
    public final Object d;
    public Object e;
    public final Serializable f;
    public final Object g;
    public Object h;

    public gh3(AssetManager assetManager, Executor executor, l29 l29Var, String str, File file) {
        this.a = false;
        this.b = executor;
        this.c = l29Var;
        this.g = str;
        this.f = file;
        int i = Build.VERSION.SDK_INT;
        byte[] bArr = null;
        if (i >= 24 && i <= 34) {
            switch (i) {
                case 24:
                case 25:
                    bArr = dqd.e;
                    break;
                case 26:
                    bArr = dqd.d;
                    break;
                case 27:
                    bArr = dqd.c;
                    break;
                case 28:
                case 29:
                case 30:
                    bArr = dqd.b;
                    break;
                case 31:
                case 32:
                case 33:
                case 34:
                    bArr = dqd.a;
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
                ((l29) this.c).H();
                return null;
            }
            return null;
        }
    }

    public final void b(int i, Serializable serializable) {
        ((Executor) this.b).execute(new bf4(this, i, serializable, (byte) 1));
    }

    public final void c() {
        boolean f;
        int i;
        e55 e55Var = (e55) this.c;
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
                    if (r17.c == null) {
                        f = false;
                    } else {
                        f = r17.c().f();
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
                            ComponentName componentName = ((zg9) arrayList.get(i4)).r;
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
                        zg9 zg9Var = new zg9((Context) this.b, new ComponentName(serviceInfo.packageName, serviceInfo.name));
                        zg9Var.G = new e68(this, zg9Var);
                        if (!zg9Var.x) {
                            zg9Var.x = true;
                            zg9Var.r();
                        }
                        i = i2 + 1;
                        arrayList.add(i2, zg9Var);
                        e55Var.a(zg9Var, false);
                    } else if (i4 >= i2) {
                        zg9 zg9Var2 = (zg9) arrayList.get(i4);
                        if (!zg9Var2.x) {
                            zg9Var2.x = true;
                            zg9Var2.r();
                        }
                        if (zg9Var2.E == null && zg9Var2.x && (((n07) zg9Var2.h) != null || !zg9Var2.w.isEmpty())) {
                            zg9Var2.q();
                            zg9Var2.n();
                        }
                        i = i2 + 1;
                        Collections.swap(arrayList, i4, i2);
                    }
                    i2 = i;
                }
            }
            if (i2 < arrayList.size()) {
                for (int size3 = arrayList.size() - 1; size3 >= i2; size3--) {
                    zg9 zg9Var3 = (zg9) arrayList.get(size3);
                    o17 d = e55Var.d(zg9Var3);
                    if (d != null) {
                        zg9Var3.getClass();
                        r17.b();
                        zg9Var3.f = null;
                        zg9Var3.h(null);
                        e55Var.m(d, null);
                        e55Var.a.b(514, d);
                        e55Var.l.remove(d);
                    }
                    arrayList.remove(zg9Var3);
                    zg9Var3.G = null;
                    if (zg9Var3.x) {
                        zg9Var3.x = false;
                        zg9Var3.r();
                    }
                }
            }
        }
    }

    public gh3(Context context, e55 e55Var) {
        this.f = new ArrayList();
        this.g = new tk(this, (byte) 11);
        this.h = new ic7(this, (byte) 16);
        this.b = context;
        this.c = e55Var;
        this.d = new Handler();
        this.e = context.getPackageManager();
    }
}
