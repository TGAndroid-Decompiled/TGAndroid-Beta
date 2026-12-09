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
public final class hh3 {
    public boolean a;
    public final Object b;
    public final Object c;
    public final Object d;
    public Object e;
    public final Serializable f;
    public final Object g;
    public Object h;

    public hh3(AssetManager assetManager, Executor executor, w29 w29Var, String str, File file) {
        this.a = false;
        this.b = executor;
        this.c = w29Var;
        this.g = str;
        this.f = file;
        int i = Build.VERSION.SDK_INT;
        byte[] bArr = null;
        if (i >= 24 && i <= 34) {
            switch (i) {
                case 24:
                case 25:
                    bArr = kqd.e;
                    break;
                case 26:
                    bArr = kqd.d;
                    break;
                case 27:
                    bArr = kqd.c;
                    break;
                case 28:
                case 29:
                case 30:
                    bArr = kqd.b;
                    break;
                case 31:
                case 32:
                case 33:
                case 34:
                    bArr = kqd.a;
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
                ((w29) this.c).C();
                return null;
            }
            return null;
        }
    }

    public final void b(int i, Serializable serializable) {
        ((Executor) this.b).execute(new cf4(this, i, serializable, (byte) 1));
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
                    if (d27.c == null) {
                        f = false;
                    } else {
                        f = d27.c().f();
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
                            ComponentName componentName = ((ih9) arrayList.get(i4)).r;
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
                        ih9 ih9Var = new ih9((Context) this.b, new ComponentName(serviceInfo.packageName, serviceInfo.name));
                        ih9Var.G = new p68(this, ih9Var);
                        if (!ih9Var.x) {
                            ih9Var.x = true;
                            ih9Var.r();
                        }
                        i = i2 + 1;
                        arrayList.add(i2, ih9Var);
                        e55Var.a(ih9Var, false);
                    } else if (i4 >= i2) {
                        ih9 ih9Var2 = (ih9) arrayList.get(i4);
                        if (!ih9Var2.x) {
                            ih9Var2.x = true;
                            ih9Var2.r();
                        }
                        if (ih9Var2.E == null && ih9Var2.x && (((z07) ih9Var2.h) != null || !ih9Var2.w.isEmpty())) {
                            ih9Var2.q();
                            ih9Var2.n();
                        }
                        i = i2 + 1;
                        Collections.swap(arrayList, i4, i2);
                    }
                    i2 = i;
                }
            }
            if (i2 < arrayList.size()) {
                for (int size3 = arrayList.size() - 1; size3 >= i2; size3--) {
                    ih9 ih9Var3 = (ih9) arrayList.get(size3);
                    a27 d = e55Var.d(ih9Var3);
                    if (d != null) {
                        ih9Var3.getClass();
                        d27.b();
                        ih9Var3.f = null;
                        ih9Var3.h(null);
                        e55Var.m(d, null);
                        e55Var.a.b(514, d);
                        e55Var.l.remove(d);
                    }
                    arrayList.remove(ih9Var3);
                    ih9Var3.G = null;
                    if (ih9Var3.x) {
                        ih9Var3.x = false;
                        ih9Var3.r();
                    }
                }
            }
        }
    }

    public hh3(Context context, e55 e55Var) {
        this.f = new ArrayList();
        this.g = new uk(this, (byte) 11);
        this.h = new va7(this, (byte) 17);
        this.b = context;
        this.c = e55Var;
        this.d = new Handler();
        this.e = context.getPackageManager();
    }
}
