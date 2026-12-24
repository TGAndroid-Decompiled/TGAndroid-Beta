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
public final class ml3 {
    public boolean a;
    public final Object b;
    public final Object c;
    public final Object d;
    public Object e;
    public final Serializable f;
    public final Object g;
    public Object h;

    public ml3(AssetManager assetManager, Executor executor, bc9 bc9Var, String str, File file) {
        this.a = false;
        this.b = executor;
        this.c = bc9Var;
        this.g = str;
        this.f = file;
        int i = Build.VERSION.SDK_INT;
        byte[] bArr = null;
        if (i >= 24 && i <= 34) {
            switch (i) {
                case 24:
                case 25:
                    bArr = d5e.e;
                    break;
                case 26:
                    bArr = d5e.d;
                    break;
                case 27:
                    bArr = d5e.c;
                    break;
                case 28:
                case 29:
                case 30:
                    bArr = d5e.b;
                    break;
                case 31:
                case 32:
                case 33:
                case 34:
                    bArr = d5e.a;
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
                ((bc9) this.c).h();
                return null;
            }
            return null;
        }
    }

    public final void b(int i, Serializable serializable) {
        ((Executor) this.b).execute(new jk4(this, i, serializable, (byte) 1));
    }

    public final void c() {
        boolean f;
        int i;
        vb5 vb5Var = (vb5) this.c;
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
                    if (v97.c == null) {
                        f = false;
                    } else {
                        f = v97.c().f();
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
                            ComponentName componentName = ((vq9) arrayList.get(i4)).r;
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
                        vq9 vq9Var = new vq9((Context) this.b, new ComponentName(serviceInfo.packageName, serviceInfo.name));
                        vq9Var.J = new jk9(this, vq9Var);
                        if (!vq9Var.x) {
                            vq9Var.x = true;
                            vq9Var.r();
                        }
                        i = i2 + 1;
                        arrayList.add(i2, vq9Var);
                        vb5Var.a(vq9Var, false);
                    } else if (i4 >= i2) {
                        vq9 vq9Var2 = (vq9) arrayList.get(i4);
                        if (!vq9Var2.x) {
                            vq9Var2.x = true;
                            vq9Var2.r();
                        }
                        if (vq9Var2.H == null && vq9Var2.x && (((q87) vq9Var2.h) != null || !vq9Var2.w.isEmpty())) {
                            vq9Var2.q();
                            vq9Var2.n();
                        }
                        i = i2 + 1;
                        Collections.swap(arrayList, i4, i2);
                    }
                    i2 = i;
                }
            }
            if (i2 < arrayList.size()) {
                for (int size3 = arrayList.size() - 1; size3 >= i2; size3--) {
                    vq9 vq9Var3 = (vq9) arrayList.get(size3);
                    s97 d = vb5Var.d(vq9Var3);
                    if (d != null) {
                        vq9Var3.getClass();
                        v97.b();
                        vq9Var3.f = null;
                        vq9Var3.h(null);
                        vb5Var.m(d, null);
                        vb5Var.a.b(514, d);
                        vb5Var.l.remove(d);
                    }
                    arrayList.remove(vq9Var3);
                    vq9Var3.J = null;
                    if (vq9Var3.x) {
                        vq9Var3.x = false;
                        vq9Var3.r();
                    }
                }
            }
        }
    }

    public ml3(Context context, vb5 vb5Var) {
        this.f = new ArrayList();
        this.g = new vl(this, (byte) 11);
        this.h = new kk7(this, (byte) 16);
        this.b = context;
        this.c = vb5Var;
        this.d = new Handler();
        this.e = context.getPackageManager();
    }
}
