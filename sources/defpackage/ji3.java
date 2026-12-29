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
public final class ji3 {
    public boolean a;
    public final Object b;
    public final Object c;
    public final Object d;
    public Object e;
    public final Serializable f;
    public final Object g;
    public Object h;

    public ji3(AssetManager assetManager, Executor executor, u49 u49Var, String str, File file) {
        this.a = false;
        this.b = executor;
        this.c = u49Var;
        this.g = str;
        this.f = file;
        int i = Build.VERSION.SDK_INT;
        byte[] bArr = null;
        if (i >= 24 && i <= 34) {
            switch (i) {
                case 24:
                case 25:
                    bArr = rig.e;
                    break;
                case 26:
                    bArr = rig.d;
                    break;
                case 27:
                    bArr = rig.c;
                    break;
                case 28:
                case 29:
                case 30:
                    bArr = rig.b;
                    break;
                case 31:
                case 32:
                case 33:
                case 34:
                    bArr = rig.a;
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
                ((u49) this.c).T();
                return null;
            }
            return null;
        }
    }

    public final void b(int i, Serializable serializable) {
        ((Executor) this.b).execute(new lg4(this, i, serializable, (byte) 1));
    }

    public final void c() {
        boolean f;
        int i;
        n75 n75Var = (n75) this.c;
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
                    if (x37.c == null) {
                        f = false;
                    } else {
                        f = x37.c().f();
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
                            ComponentName componentName = ((cj9) arrayList.get(i4)).r;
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
                        cj9 cj9Var = new cj9((Context) this.b, new ComponentName(serviceInfo.packageName, serviceInfo.name));
                        cj9Var.J = new o79(this, cj9Var);
                        if (!cj9Var.x) {
                            cj9Var.x = true;
                            cj9Var.r();
                        }
                        i = i2 + 1;
                        arrayList.add(i2, cj9Var);
                        n75Var.a(cj9Var, false);
                    } else if (i4 >= i2) {
                        cj9 cj9Var2 = (cj9) arrayList.get(i4);
                        if (!cj9Var2.x) {
                            cj9Var2.x = true;
                            cj9Var2.r();
                        }
                        if (cj9Var2.H == null && cj9Var2.x && (((s27) cj9Var2.h) != null || !cj9Var2.w.isEmpty())) {
                            cj9Var2.q();
                            cj9Var2.n();
                        }
                        i = i2 + 1;
                        Collections.swap(arrayList, i4, i2);
                    }
                    i2 = i;
                }
            }
            if (i2 < arrayList.size()) {
                for (int size3 = arrayList.size() - 1; size3 >= i2; size3--) {
                    cj9 cj9Var3 = (cj9) arrayList.get(size3);
                    u37 d = n75Var.d(cj9Var3);
                    if (d != null) {
                        cj9Var3.getClass();
                        x37.b();
                        cj9Var3.f = null;
                        cj9Var3.h(null);
                        n75Var.m(d, null);
                        n75Var.a.b(514, d);
                        n75Var.l.remove(d);
                    }
                    arrayList.remove(cj9Var3);
                    cj9Var3.J = null;
                    if (cj9Var3.x) {
                        cj9Var3.x = false;
                        cj9Var3.r();
                    }
                }
            }
        }
    }

    public ji3(Context context, n75 n75Var) {
        this.f = new ArrayList();
        this.g = new gl(this, (byte) 11);
        this.h = new hw6(this, (byte) 20);
        this.b = context;
        this.c = n75Var;
        this.d = new Handler();
        this.e = context.getPackageManager();
    }
}
