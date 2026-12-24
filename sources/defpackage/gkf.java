package defpackage;

import android.content.Context;
import android.content.pm.PackageManager;
import android.os.IBinder;
import android.os.IInterface;
import android.os.Parcel;
import android.os.RemoteException;
import android.util.Log;
public abstract class gkf {
    public static Context a;
    public static lce b;

    public static lce a(Context context) {
        Class cls;
        Class cls2;
        lce lceVar;
        raf.h(context);
        Log.d("gkf", "preferredRenderer: null");
        lce lceVar2 = b;
        if (lceVar2 == null) {
            int i = i75.e;
            int c = i75.c(context, 13400000);
            if (c == 0) {
                Log.i("gkf", "Making Creator dynamically");
                ClassLoader classLoader = b(context).getClassLoader();
                try {
                    raf.h(classLoader);
                    try {
                        try {
                            IBinder iBinder = (IBinder) classLoader.loadClass("com.google.android.gms.maps.internal.CreatorImpl").newInstance();
                            if (iBinder == null) {
                                lceVar = 0;
                            } else {
                                IInterface queryLocalInterface = iBinder.queryLocalInterface("com.google.android.gms.maps.internal.ICreator");
                                if (queryLocalInterface instanceof lce) {
                                    lceVar = (lce) queryLocalInterface;
                                } else {
                                    lceVar = new iid(iBinder, "com.google.android.gms.maps.internal.ICreator", (byte) 6);
                                }
                            }
                            b = lceVar;
                            try {
                                Context b2 = b(context);
                                b2.getClass();
                                o08 o08Var = new o08(b2.getResources());
                                Parcel R = lceVar.R();
                                xzd.c(R, o08Var);
                                R.writeInt(12451000);
                                lceVar.V(R, 6);
                                return b;
                            } catch (RemoteException e) {
                                hed.g(e);
                                return null;
                            }
                        } catch (InstantiationException unused) {
                            throw new IllegalStateException("Unable to instantiate the dynamic class ".concat(cls2.getName()));
                        }
                    } catch (IllegalAccessException unused2) {
                        throw new IllegalStateException("Unable to call the default constructor of ".concat(cls.getName()));
                    }
                } catch (ClassNotFoundException unused3) {
                    cub.b("Unable to find dynamic class com.google.android.gms.maps.internal.CreatorImpl");
                    return null;
                }
            }
            throw new h75(c);
        }
        return lceVar2;
    }

    public static Context b(Context context) {
        Context context2;
        Context context3 = a;
        if (context3 == null) {
            context.getApplicationContext();
            try {
                context2 = xv3.c(context, xv3.b, "com.google.android.gms.maps_dynamite").a;
            } catch (Exception e) {
                try {
                    if (!"com.google.android.gms.maps_dynamite".equals("com.google.android.gms.maps_dynamite")) {
                        try {
                            Log.d("gkf", "Attempting to load maps_dynamite again.");
                            context2 = xv3.c(context, xv3.b, "com.google.android.gms.maps_dynamite").a;
                        } catch (Exception e2) {
                            Log.e("gkf", "Failed to load maps module, use pre-Chimera", e2);
                            int i = i75.e;
                            context2 = context.createPackageContext("com.google.android.gms", 3);
                        }
                    } else {
                        Log.e("gkf", "Failed to load maps module, use pre-Chimera", e);
                        int i2 = i75.e;
                        context2 = context.createPackageContext("com.google.android.gms", 3);
                    }
                } catch (PackageManager.NameNotFoundException unused) {
                    context2 = null;
                }
            }
            a = context2;
            return context2;
        }
        return context3;
    }
}
