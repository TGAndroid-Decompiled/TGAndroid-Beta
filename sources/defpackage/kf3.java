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
public final class kf3 {
    public boolean a;
    public final Object b;
    public final Object c;
    public final Object d;
    public Object e;
    public final Serializable f;
    public final Object g;
    public Object h;

    public kf3(AssetManager assetManager, Executor executor, by8 by8Var, String str, File file) {
        this.a = false;
        this.b = executor;
        this.c = by8Var;
        this.g = str;
        this.f = file;
        int i = Build.VERSION.SDK_INT;
        byte[] bArr = null;
        if (i >= 24 && i <= 34) {
            switch (i) {
                case 24:
                case 25:
                    bArr = tld.e;
                    break;
                case 26:
                    bArr = tld.d;
                    break;
                case 27:
                    bArr = tld.c;
                    break;
                case 28:
                case 29:
                case 30:
                    bArr = tld.b;
                    break;
                case 31:
                case 32:
                case 33:
                case 34:
                    bArr = tld.a;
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
                ((by8) this.c).I();
                return null;
            }
            return null;
        }
    }

    public final void b(int i, Serializable serializable) {
        ((Executor) this.b).execute(new uc4(this, i, serializable, (byte) 1));
    }

    public final void c() {
        boolean f;
        int i;
        s15 s15Var = (s15) this.c;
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
                    if (qy6.c == null) {
                        f = false;
                    } else {
                        f = qy6.c().f();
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
                            ComponentName componentName = ((uc9) arrayList.get(i4)).r;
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
                        uc9 uc9Var = new uc9((Context) this.b, new ComponentName(serviceInfo.packageName, serviceInfo.name));
                        uc9Var.G = new o28(this, uc9Var);
                        if (!uc9Var.x) {
                            uc9Var.x = true;
                            uc9Var.r();
                        }
                        i = i2 + 1;
                        arrayList.add(i2, uc9Var);
                        s15Var.a(uc9Var, false);
                    } else if (i4 >= i2) {
                        uc9 uc9Var2 = (uc9) arrayList.get(i4);
                        if (!uc9Var2.x) {
                            uc9Var2.x = true;
                            uc9Var2.r();
                        }
                        if (uc9Var2.E == null && uc9Var2.x && (((mx6) uc9Var2.h) != null || !uc9Var2.w.isEmpty())) {
                            uc9Var2.q();
                            uc9Var2.n();
                        }
                        i = i2 + 1;
                        Collections.swap(arrayList, i4, i2);
                    }
                    i2 = i;
                }
            }
            if (i2 < arrayList.size()) {
                for (int size3 = arrayList.size() - 1; size3 >= i2; size3--) {
                    uc9 uc9Var3 = (uc9) arrayList.get(size3);
                    ny6 d = s15Var.d(uc9Var3);
                    if (d != null) {
                        uc9Var3.getClass();
                        qy6.b();
                        uc9Var3.f = null;
                        uc9Var3.h(null);
                        s15Var.m(d, null);
                        s15Var.a.b(514, d);
                        s15Var.l.remove(d);
                    }
                    arrayList.remove(uc9Var3);
                    uc9Var3.G = null;
                    if (uc9Var3.x) {
                        uc9Var3.x = false;
                        uc9Var3.r();
                    }
                }
            }
        }
    }

    public kf3(Context context, s15 s15Var) {
        this.f = new ArrayList();
        this.g = new ak(this, (byte) 11);
        this.h = new wk7(this, (byte) 15);
        this.b = context;
        this.c = s15Var;
        this.d = new Handler();
        this.e = context.getPackageManager();
    }
}
