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
public final class hk3 {
    public boolean a;
    public final Object b;
    public final Object c;
    public final Object d;
    public Object e;
    public final Serializable f;
    public final Object g;
    public Object h;

    public hk3(AssetManager assetManager, Executor executor, ma9 ma9Var, String str, File file) {
        this.a = false;
        this.b = executor;
        this.c = ma9Var;
        this.g = str;
        this.f = file;
        int i = Build.VERSION.SDK_INT;
        byte[] bArr = null;
        if (i >= 24 && i <= 34) {
            switch (i) {
                case 24:
                case 25:
                    bArr = p2e.e;
                    break;
                case 26:
                    bArr = p2e.d;
                    break;
                case 27:
                    bArr = p2e.c;
                    break;
                case 28:
                case 29:
                case 30:
                    bArr = p2e.b;
                    break;
                case 31:
                case 32:
                case 33:
                case 34:
                    bArr = p2e.a;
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
                ((ma9) this.c).w();
                return null;
            }
            return null;
        }
    }

    public final void b(int i, Serializable serializable) {
        ((Executor) this.b).execute(new fj4(this, i, serializable, (byte) 1));
    }

    public final void c() {
        boolean f;
        int i;
        la5 la5Var = (la5) this.c;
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
                    if (j87.c == null) {
                        f = false;
                    } else {
                        f = j87.c().f();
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
                            ComponentName componentName = ((cp9) arrayList.get(i4)).r;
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
                        cp9 cp9Var = new cp9((Context) this.b, new ComponentName(serviceInfo.packageName, serviceInfo.name));
                        cp9Var.J = new dp9(this, cp9Var);
                        if (!cp9Var.x) {
                            cp9Var.x = true;
                            cp9Var.r();
                        }
                        i = i2 + 1;
                        arrayList.add(i2, cp9Var);
                        la5Var.a(cp9Var, false);
                    } else if (i4 >= i2) {
                        cp9 cp9Var2 = (cp9) arrayList.get(i4);
                        if (!cp9Var2.x) {
                            cp9Var2.x = true;
                            cp9Var2.r();
                        }
                        if (cp9Var2.H == null && cp9Var2.x && (((f77) cp9Var2.h) != null || !cp9Var2.w.isEmpty())) {
                            cp9Var2.q();
                            cp9Var2.n();
                        }
                        i = i2 + 1;
                        Collections.swap(arrayList, i4, i2);
                    }
                    i2 = i;
                }
            }
            if (i2 < arrayList.size()) {
                for (int size3 = arrayList.size() - 1; size3 >= i2; size3--) {
                    cp9 cp9Var3 = (cp9) arrayList.get(size3);
                    g87 d = la5Var.d(cp9Var3);
                    if (d != null) {
                        cp9Var3.getClass();
                        j87.b();
                        cp9Var3.f = null;
                        cp9Var3.h(null);
                        la5Var.m(d, null);
                        la5Var.a.b(514, d);
                        la5Var.l.remove(d);
                    }
                    arrayList.remove(cp9Var3);
                    cp9Var3.J = null;
                    if (cp9Var3.x) {
                        cp9Var3.x = false;
                        cp9Var3.r();
                    }
                }
            }
        }
    }

    public hk3(Context context, la5 la5Var) {
        this.f = new ArrayList();
        this.g = new vk(this, (byte) 11);
        this.h = new zi7(this, (byte) 16);
        this.b = context;
        this.c = la5Var;
        this.d = new Handler();
        this.e = context.getPackageManager();
    }
}
