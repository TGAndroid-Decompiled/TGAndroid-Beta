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
public final class gg3 {
    public boolean a;
    public final Object b;
    public final Object c;
    public final Object d;
    public Object e;
    public final Serializable f;
    public final Object g;
    public Object h;

    public gg3(AssetManager assetManager, Executor executor, cx8 cx8Var, String str, File file) {
        this.a = false;
        this.b = executor;
        this.c = cx8Var;
        this.g = str;
        this.f = file;
        int i = Build.VERSION.SDK_INT;
        byte[] bArr = null;
        if (i >= 24 && i <= 34) {
            switch (i) {
                case 24:
                case 25:
                    bArr = lkd.e;
                    break;
                case 26:
                    bArr = lkd.d;
                    break;
                case 27:
                    bArr = lkd.c;
                    break;
                case 28:
                case 29:
                case 30:
                    bArr = lkd.b;
                    break;
                case 31:
                case 32:
                case 33:
                case 34:
                    bArr = lkd.a;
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
                ((cx8) this.c).D();
                return null;
            }
            return null;
        }
    }

    public final void b(int i, Serializable serializable) {
        ((Executor) this.b).execute(new vc4(this, i, serializable, (byte) 1));
    }

    public final void c() {
        boolean f;
        int i;
        t15 t15Var = (t15) this.c;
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
                    if (iy6.c == null) {
                        f = false;
                    } else {
                        f = iy6.c().f();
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
                            ComponentName componentName = ((xb9) arrayList.get(i4)).r;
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
                        xb9 xb9Var = new xb9((Context) this.b, new ComponentName(serviceInfo.packageName, serviceInfo.name));
                        xb9Var.G = new y89(this, xb9Var);
                        if (!xb9Var.x) {
                            xb9Var.x = true;
                            xb9Var.r();
                        }
                        i = i2 + 1;
                        arrayList.add(i2, xb9Var);
                        t15Var.a(xb9Var, false);
                    } else if (i4 >= i2) {
                        xb9 xb9Var2 = (xb9) arrayList.get(i4);
                        if (!xb9Var2.x) {
                            xb9Var2.x = true;
                            xb9Var2.r();
                        }
                        if (xb9Var2.E == null && xb9Var2.x && (((ex6) xb9Var2.h) != null || !xb9Var2.w.isEmpty())) {
                            xb9Var2.q();
                            xb9Var2.n();
                        }
                        i = i2 + 1;
                        Collections.swap(arrayList, i4, i2);
                    }
                    i2 = i;
                }
            }
            if (i2 < arrayList.size()) {
                for (int size3 = arrayList.size() - 1; size3 >= i2; size3--) {
                    xb9 xb9Var3 = (xb9) arrayList.get(size3);
                    fy6 d = t15Var.d(xb9Var3);
                    if (d != null) {
                        xb9Var3.getClass();
                        iy6.b();
                        xb9Var3.f = null;
                        xb9Var3.h(null);
                        t15Var.m(d, null);
                        t15Var.a.b(514, d);
                        t15Var.l.remove(d);
                    }
                    arrayList.remove(xb9Var3);
                    xb9Var3.G = null;
                    if (xb9Var3.x) {
                        xb9Var3.x = false;
                        xb9Var3.r();
                    }
                }
            }
        }
    }

    public gg3(Context context, t15 t15Var) {
        this.f = new ArrayList();
        this.g = new al(this, (byte) 11);
        this.h = new pk7(this, (byte) 15);
        this.b = context;
        this.c = t15Var;
        this.d = new Handler();
        this.e = context.getPackageManager();
    }
}
