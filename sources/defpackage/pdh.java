package defpackage;

import android.content.Context;
import android.content.pm.PackageManager;
import android.os.IBinder;
import android.os.IInterface;
import android.os.Parcel;
import android.os.RemoteException;
import android.util.Log;
public abstract class pdh {
    public static Context a;
    public static f5g b;

    public static f5g a(Context context) {
        Class cls;
        Class cls2;
        f5g f5gVar;
        g4h.h(context);
        Log.d("pdh", "preferredRenderer: null");
        f5g f5gVar2 = b;
        if (f5gVar2 == null) {
            int i = rc5.e;
            int c = rc5.c(context, 13400000);
            if (c == 0) {
                Log.i("pdh", "Making Creator dynamically");
                ClassLoader classLoader = b(context).getClassLoader();
                try {
                    g4h.h(classLoader);
                    try {
                        try {
                            IBinder iBinder = (IBinder) classLoader.loadClass("com.google.android.gms.maps.internal.CreatorImpl").newInstance();
                            if (iBinder == null) {
                                f5gVar = 0;
                            } else {
                                IInterface queryLocalInterface = iBinder.queryLocalInterface("com.google.android.gms.maps.internal.ICreator");
                                if (queryLocalInterface instanceof f5g) {
                                    f5gVar = (f5g) queryLocalInterface;
                                } else {
                                    f5gVar = new ebf(iBinder, "com.google.android.gms.maps.internal.ICreator", (byte) 6);
                                }
                            }
                            b = f5gVar;
                            try {
                                Context b2 = b(context);
                                b2.getClass();
                                v68 v68Var = new v68(b2.getResources());
                                Parcel R = f5gVar.R();
                                qsf.c(R, v68Var);
                                R.writeInt(12451000);
                                f5gVar.V(R, 6);
                                return b;
                            } catch (RemoteException e) {
                                yaf.j(e);
                                return null;
                            }
                        } catch (InstantiationException unused) {
                            throw new IllegalStateException("Unable to instantiate the dynamic class ".concat(cls2.getName()));
                        }
                    } catch (IllegalAccessException unused2) {
                        throw new IllegalStateException("Unable to call the default constructor of ".concat(cls.getName()));
                    }
                } catch (ClassNotFoundException unused3) {
                    dld.b("Unable to find dynamic class com.google.android.gms.maps.internal.CreatorImpl");
                    return null;
                }
            }
            throw new qc5(c);
        }
        return f5gVar2;
    }

    public static Context b(Context context) {
        Context context2;
        Context context3 = a;
        if (context3 == null) {
            context.getApplicationContext();
            try {
                context2 = lz3.c(context, lz3.b, "com.google.android.gms.maps_dynamite").a;
            } catch (Exception e) {
                try {
                    if (!"com.google.android.gms.maps_dynamite".equals("com.google.android.gms.maps_dynamite")) {
                        try {
                            Log.d("pdh", "Attempting to load maps_dynamite again.");
                            context2 = lz3.c(context, lz3.b, "com.google.android.gms.maps_dynamite").a;
                        } catch (Exception e2) {
                            Log.e("pdh", "Failed to load maps module, use pre-Chimera", e2);
                            int i = rc5.e;
                            context2 = context.createPackageContext("com.google.android.gms", 3);
                        }
                    } else {
                        Log.e("pdh", "Failed to load maps module, use pre-Chimera", e);
                        int i2 = rc5.e;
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
