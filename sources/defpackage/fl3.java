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
public final class fl3 {
    public boolean a;
    public final Object b;
    public final Object c;
    public final Object d;
    public Object e;
    public final Serializable f;
    public final Object g;
    public Object h;

    public fl3(AssetManager assetManager, Executor executor, xb9 xb9Var, String str, File file) {
        this.a = false;
        this.b = executor;
        this.c = xb9Var;
        this.g = str;
        this.f = file;
        int i = Build.VERSION.SDK_INT;
        byte[] bArr = null;
        if (i >= 24 && i <= 34) {
            switch (i) {
                case 24:
                case 25:
                    bArr = rof.e;
                    break;
                case 26:
                    bArr = rof.d;
                    break;
                case 27:
                    bArr = rof.c;
                    break;
                case 28:
                case 29:
                case 30:
                    bArr = rof.b;
                    break;
                case 31:
                case 32:
                case 33:
                case 34:
                    bArr = rof.a;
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
                ((xb9) this.c).d();
                return null;
            }
            return null;
        }
    }

    public final void b(int i, Serializable serializable) {
        ((Executor) this.b).execute(new ck4(this, i, serializable, (byte) 1));
    }

    public final void c() {
        boolean f;
        int i;
        pb5 pb5Var = (pb5) this.c;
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
                    if (n97.c == null) {
                        f = false;
                    } else {
                        f = n97.c().f();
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
                            ComponentName componentName = ((pq9) arrayList.get(i4)).r;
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
                        pq9 pq9Var = new pq9((Context) this.b, new ComponentName(serviceInfo.packageName, serviceInfo.name));
                        pq9Var.J = new ui9(this, pq9Var);
                        if (!pq9Var.x) {
                            pq9Var.x = true;
                            pq9Var.r();
                        }
                        i = i2 + 1;
                        arrayList.add(i2, pq9Var);
                        pb5Var.a(pq9Var, false);
                    } else if (i4 >= i2) {
                        pq9 pq9Var2 = (pq9) arrayList.get(i4);
                        if (!pq9Var2.x) {
                            pq9Var2.x = true;
                            pq9Var2.r();
                        }
                        if (pq9Var2.H == null && pq9Var2.x && (((j87) pq9Var2.h) != null || !pq9Var2.w.isEmpty())) {
                            pq9Var2.q();
                            pq9Var2.n();
                        }
                        i = i2 + 1;
                        Collections.swap(arrayList, i4, i2);
                    }
                    i2 = i;
                }
            }
            if (i2 < arrayList.size()) {
                for (int size3 = arrayList.size() - 1; size3 >= i2; size3--) {
                    pq9 pq9Var3 = (pq9) arrayList.get(size3);
                    k97 d = pb5Var.d(pq9Var3);
                    if (d != null) {
                        pq9Var3.getClass();
                        n97.b();
                        pq9Var3.f = null;
                        pq9Var3.h(null);
                        pb5Var.m(d, null);
                        pb5Var.a.b(514, d);
                        pb5Var.l.remove(d);
                    }
                    arrayList.remove(pq9Var3);
                    pq9Var3.J = null;
                    if (pq9Var3.x) {
                        pq9Var3.x = false;
                        pq9Var3.r();
                    }
                }
            }
        }
    }

    public fl3(Context context, pb5 pb5Var) {
        this.f = new ArrayList();
        this.g = new tl(this, (byte) 11);
        this.h = new ak7(this, (byte) 16);
        this.b = context;
        this.c = pb5Var;
        this.d = new Handler();
        this.e = context.getPackageManager();
    }
}
