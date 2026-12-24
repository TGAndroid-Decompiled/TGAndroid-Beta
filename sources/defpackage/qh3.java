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
public final class qh3 {
    public boolean a;
    public final Object b;
    public final Object c;
    public final Object d;
    public Object e;
    public final Serializable f;
    public final Object g;
    public Object h;

    public qh3(AssetManager assetManager, Executor executor, l59 l59Var, String str, File file) {
        this.a = false;
        this.b = executor;
        this.c = l59Var;
        this.g = str;
        this.f = file;
        int i = Build.VERSION.SDK_INT;
        byte[] bArr = null;
        if (i >= 24 && i <= 34) {
            switch (i) {
                case 24:
                case 25:
                    bArr = pvd.e;
                    break;
                case 26:
                    bArr = pvd.d;
                    break;
                case 27:
                    bArr = pvd.c;
                    break;
                case 28:
                case 29:
                case 30:
                    bArr = pvd.b;
                    break;
                case 31:
                case 32:
                case 33:
                case 34:
                    bArr = pvd.a;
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
                ((l59) this.c).D();
                return null;
            }
            return null;
        }
    }

    public final void b(int i, Serializable serializable) {
        ((Executor) this.b).execute(new pf4(this, i, serializable, (byte) 1));
    }

    public final void c() {
        boolean f;
        int i;
        h65 h65Var = (h65) this.c;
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
                    if (u37.c == null) {
                        f = false;
                    } else {
                        f = u37.c().f();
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
                            ComponentName componentName = ((ck9) arrayList.get(i4)).r;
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
                        ck9 ck9Var = new ck9((Context) this.b, new ComponentName(serviceInfo.packageName, serviceInfo.name));
                        ck9Var.G = new gh9(this, ck9Var);
                        if (!ck9Var.x) {
                            ck9Var.x = true;
                            ck9Var.r();
                        }
                        i = i2 + 1;
                        arrayList.add(i2, ck9Var);
                        h65Var.a(ck9Var, false);
                    } else if (i4 >= i2) {
                        ck9 ck9Var2 = (ck9) arrayList.get(i4);
                        if (!ck9Var2.x) {
                            ck9Var2.x = true;
                            ck9Var2.r();
                        }
                        if (ck9Var2.E == null && ck9Var2.x && (((q27) ck9Var2.h) != null || !ck9Var2.w.isEmpty())) {
                            ck9Var2.q();
                            ck9Var2.n();
                        }
                        i = i2 + 1;
                        Collections.swap(arrayList, i4, i2);
                    }
                    i2 = i;
                }
            }
            if (i2 < arrayList.size()) {
                for (int size3 = arrayList.size() - 1; size3 >= i2; size3--) {
                    ck9 ck9Var3 = (ck9) arrayList.get(size3);
                    r37 d = h65Var.d(ck9Var3);
                    if (d != null) {
                        ck9Var3.getClass();
                        u37.b();
                        ck9Var3.f = null;
                        ck9Var3.h(null);
                        h65Var.m(d, null);
                        h65Var.a.b(514, d);
                        h65Var.l.remove(d);
                    }
                    arrayList.remove(ck9Var3);
                    ck9Var3.G = null;
                    if (ck9Var3.x) {
                        ck9Var3.x = false;
                        ck9Var3.r();
                    }
                }
            }
        }
    }

    public qh3(Context context, h65 h65Var) {
        this.f = new ArrayList();
        this.g = new uk(this, (byte) 11);
        this.h = new ke7(this, (byte) 16);
        this.b = context;
        this.c = h65Var;
        this.d = new Handler();
        this.e = context.getPackageManager();
    }
}
