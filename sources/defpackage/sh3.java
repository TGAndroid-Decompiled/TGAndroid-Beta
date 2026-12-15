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
public final class sh3 {
    public boolean a;
    public final Object b;
    public final Object c;
    public final Object d;
    public Object e;
    public final Serializable f;
    public final Object g;
    public Object h;

    public sh3(AssetManager assetManager, Executor executor, s39 s39Var, String str, File file) {
        this.a = false;
        this.b = executor;
        this.c = s39Var;
        this.g = str;
        this.f = file;
        int i = Build.VERSION.SDK_INT;
        byte[] bArr = null;
        if (i >= 24 && i <= 34) {
            switch (i) {
                case 24:
                case 25:
                    bArr = hsd.e;
                    break;
                case 26:
                    bArr = hsd.d;
                    break;
                case 27:
                    bArr = hsd.c;
                    break;
                case 28:
                case 29:
                case 30:
                    bArr = hsd.b;
                    break;
                case 31:
                case 32:
                case 33:
                case 34:
                    bArr = hsd.a;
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
                ((s39) this.c).C();
                return null;
            }
            return null;
        }
    }

    public final void b(int i, Serializable serializable) {
        ((Executor) this.b).execute(new sf4(this, i, serializable, (byte) 1));
    }

    public final void c() {
        boolean f;
        int i;
        w55 w55Var = (w55) this.c;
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
                    if (p27.c == null) {
                        f = false;
                    } else {
                        f = p27.c().f();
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
                            ComponentName componentName = ((fi9) arrayList.get(i4)).r;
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
                        fi9 fi9Var = new fi9((Context) this.b, new ComponentName(serviceInfo.packageName, serviceInfo.name));
                        fi9Var.G = new y78(this, fi9Var);
                        if (!fi9Var.x) {
                            fi9Var.x = true;
                            fi9Var.r();
                        }
                        i = i2 + 1;
                        arrayList.add(i2, fi9Var);
                        w55Var.a(fi9Var, false);
                    } else if (i4 >= i2) {
                        fi9 fi9Var2 = (fi9) arrayList.get(i4);
                        if (!fi9Var2.x) {
                            fi9Var2.x = true;
                            fi9Var2.r();
                        }
                        if (fi9Var2.E == null && fi9Var2.x && (((l17) fi9Var2.h) != null || !fi9Var2.w.isEmpty())) {
                            fi9Var2.q();
                            fi9Var2.n();
                        }
                        i = i2 + 1;
                        Collections.swap(arrayList, i4, i2);
                    }
                    i2 = i;
                }
            }
            if (i2 < arrayList.size()) {
                for (int size3 = arrayList.size() - 1; size3 >= i2; size3--) {
                    fi9 fi9Var3 = (fi9) arrayList.get(size3);
                    m27 d = w55Var.d(fi9Var3);
                    if (d != null) {
                        fi9Var3.getClass();
                        p27.b();
                        fi9Var3.f = null;
                        fi9Var3.h(null);
                        w55Var.m(d, null);
                        w55Var.a.b(514, d);
                        w55Var.l.remove(d);
                    }
                    arrayList.remove(fi9Var3);
                    fi9Var3.G = null;
                    if (fi9Var3.x) {
                        fi9Var3.x = false;
                        fi9Var3.r();
                    }
                }
            }
        }
    }

    public sh3(Context context, w55 w55Var) {
        this.f = new ArrayList();
        this.g = new uk(this, (byte) 11);
        this.h = new hd7(this, (byte) 16);
        this.b = context;
        this.c = w55Var;
        this.d = new Handler();
        this.e = context.getPackageManager();
    }
}
