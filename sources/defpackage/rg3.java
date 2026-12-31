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
public final class rg3 {
    public boolean a;
    public final Object b;
    public final Object c;
    public final Object d;
    public Object e;
    public final Serializable f;
    public final Object g;
    public Object h;

    public rg3(AssetManager assetManager, Executor executor, oz8 oz8Var, String str, File file) {
        this.a = false;
        this.b = executor;
        this.c = oz8Var;
        this.g = str;
        this.f = file;
        int i = Build.VERSION.SDK_INT;
        byte[] bArr = null;
        if (i >= 24 && i <= 34) {
            switch (i) {
                case 24:
                case 25:
                    bArr = iqg.e;
                    break;
                case 26:
                    bArr = iqg.d;
                    break;
                case 27:
                    bArr = iqg.c;
                    break;
                case 28:
                case 29:
                case 30:
                    bArr = iqg.b;
                    break;
                case 31:
                case 32:
                case 33:
                case 34:
                    bArr = iqg.a;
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
                ((oz8) this.c).z();
                return null;
            }
            return null;
        }
    }

    public final void b(int i, Serializable serializable) {
        ((Executor) this.b).execute(new he4(this, i, serializable, (byte) 1));
    }

    public final void c() {
        boolean f;
        int i;
        t45 t45Var = (t45) this.c;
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
                    if (zz6.c == null) {
                        f = false;
                    } else {
                        f = zz6.c().f();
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
                            ComponentName componentName = ((sd9) arrayList.get(i4)).r;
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
                        sd9 sd9Var = new sd9((Context) this.b, new ComponentName(serviceInfo.packageName, serviceInfo.name));
                        sd9Var.J = new s09(this, sd9Var);
                        if (!sd9Var.x) {
                            sd9Var.x = true;
                            sd9Var.r();
                        }
                        i = i2 + 1;
                        arrayList.add(i2, sd9Var);
                        t45Var.a(sd9Var, false);
                    } else if (i4 >= i2) {
                        sd9 sd9Var2 = (sd9) arrayList.get(i4);
                        if (!sd9Var2.x) {
                            sd9Var2.x = true;
                            sd9Var2.r();
                        }
                        if (sd9Var2.H == null && sd9Var2.x && (((vy6) sd9Var2.h) != null || !sd9Var2.w.isEmpty())) {
                            sd9Var2.q();
                            sd9Var2.n();
                        }
                        i = i2 + 1;
                        Collections.swap(arrayList, i4, i2);
                    }
                    i2 = i;
                }
            }
            if (i2 < arrayList.size()) {
                for (int size3 = arrayList.size() - 1; size3 >= i2; size3--) {
                    sd9 sd9Var3 = (sd9) arrayList.get(size3);
                    wz6 d = t45Var.d(sd9Var3);
                    if (d != null) {
                        sd9Var3.getClass();
                        zz6.b();
                        sd9Var3.f = null;
                        sd9Var3.h(null);
                        t45Var.m(d, null);
                        t45Var.a.b(514, d);
                        t45Var.l.remove(d);
                    }
                    arrayList.remove(sd9Var3);
                    sd9Var3.J = null;
                    if (sd9Var3.x) {
                        sd9Var3.x = false;
                        sd9Var3.r();
                    }
                }
            }
        }
    }

    public rg3(Context context, t45 t45Var) {
        this.f = new ArrayList();
        this.g = new il(this, (byte) 11);
        this.h = new js6(this, (byte) 20);
        this.b = context;
        this.c = t45Var;
        this.d = new Handler();
        this.e = context.getPackageManager();
    }
}
